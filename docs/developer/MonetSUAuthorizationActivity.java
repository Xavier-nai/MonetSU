// MonetSU authorization example. See LICENSE and NOTICE in the repository root.
package com.example.monetsuclient;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.monetcarlos.monetsu.MonetSU;

public final class MonetSUAuthorizationActivity extends Activity {
    private static final int REQUEST_CODE = 1001;

    private TextView status;
    private Button authorize;
    private boolean attached;
    private boolean pending;

    private final MonetSU.OnBinderReceivedListener binderReceived = () -> {
        attached = true;
        pending = false;
        refreshState();
    };

    private final MonetSU.OnBinderDeadListener binderDead = () -> {
        attached = false;
        pending = false;
        refreshState();
    };

    private final MonetSU.OnRequestPermissionResultListener permissionResult =
            (requestCode, grantResult) -> {
                if (requestCode != REQUEST_CODE) return;
                pending = false;
                if (grantResult == PackageManager.PERMISSION_GRANTED) {
                    refreshState();
                } else if (attached && MonetSU.pingBinder()) {
                    authorize.setEnabled(true);
                    status.setText("MonetSU authorization denied");
                } else {
                    refreshState();
                }
            };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        status = new TextView(this);
        authorize = new Button(this);
        authorize.setText("Request MonetSU authorization");
        authorize.setEnabled(false);
        authorize.setOnClickListener(v -> requestAuthorization());

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.addView(status);
        layout.addView(authorize);
        setContentView(layout);

        // Register before any request; default callbacks run on the main thread.
        MonetSU.addRequestPermissionResultListener(permissionResult);
        MonetSU.addBinderDeadListener(binderDead);
        MonetSU.addBinderReceivedListenerSticky(binderReceived);
        refreshState();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshState();
    }

    private boolean isConnected() {
        return attached && MonetSU.pingBinder();
    }

    private void requestAuthorization() {
        if (pending || !isConnected()) {
            refreshState();
            return;
        }
        try {
            if (MonetSU.checkSelfPermission() == PackageManager.PERMISSION_GRANTED) {
                refreshState();
                return;
            }
            // Respect a previous denial; do not repeatedly open the prompt.
            if (MonetSU.shouldShowRequestPermissionRationale()) {
                status.setText("Permission denied. Review this app in MonetSU.");
                return;
            }
            pending = true;
            authorize.setEnabled(false);
            status.setText("Waiting for your decision in MonetSU");
            // Only invoked by the user's button press.
            MonetSU.requestPermission(REQUEST_CODE);
        } catch (RuntimeException error) {
            pending = false;
            refreshState();
        }
    }

    private void refreshState() {
        if (status == null) return;

        if (!isConnected()) {
            authorize.setEnabled(false);
            status.setText("Start MonetSU and reopen this app.");
            return;
        }
        try {
            authorize.setEnabled(!pending);
            if (pending) {
                status.setText("Waiting for your decision in MonetSU");
            } else if (MonetSU.checkSelfPermission() == PackageManager.PERMISSION_GRANTED) {
                // Read-only verification; do not execute privileged operations just
                // because a Binder has been received.
                status.setText("Authorized. Service UID: " + MonetSU.getUid());
            } else {
                status.setText("Connected. Authorization required.");
            }
        } catch (RuntimeException error) {
            attached = false;
            pending = false;
            authorize.setEnabled(false);
            status.setText("Service unavailable. Reopen after reconnecting.");
        }
    }

    @Override
    protected void onDestroy() {
        MonetSU.removeBinderReceivedListener(binderReceived);
        MonetSU.removeBinderDeadListener(binderDead);
        MonetSU.removeRequestPermissionResultListener(permissionResult);
        super.onDestroy();
    }
}
