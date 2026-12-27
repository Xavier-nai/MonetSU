# Disclaimer and Safety Notice

[简体中文](DISCLAIMER.md) · [Return to MonetSU](README.en.md)

> MonetSU is an open-source tool for Android device management, application authorization, development and debugging, and lawful research. ADB, Root, and device-owner privileges may affect an entire device and its data. Understand the risks and obtain lawful authorization before using them.

## 1. Lawful use and authorization boundaries

- Users and integrating developers should comply with applicable laws, device-management policies, and relevant service terms. Use the software only in environments and on devices that you own or for which you have lawful permission to manage, test, or operate. Respect the scope, duration, and revocation of that permission.
- Installing MonetSU, receiving Android debugging authorization or Root privileges, or selecting Allow in the app does not by itself establish legal authorization to access another person's device, account, data, network, or other system.
- The project does not encourage, endorse, or assist unlawful conduct, including unauthorized access or control, unlawful acquisition or disclosure of personal information, credential theft, privacy violations, fraud, malicious surveillance, malware deployment, damage to data or normal system operation, or circumvention of legally established security measures.
- Conduct lawful security research and testing within the expressly authorized scope. Disclose security issues responsibly and do not exploit them to harm others.

## 2. Privileges and operational risks

- MonetSU provides capabilities through user-authorized ADB, existing Root access, or applicable device-management roles. Actual privileges depend on the service identity, Android version, manufacturer implementation, and device security policy. Having a privilege does not establish that an operation is safe, lawful, or officially supported.
- Verify the requesting application's name, package, developer, and purpose. Grant only necessary permissions to trusted apps and plugins, prefer the least privileged mode, deny unclear requests, revoke permissions that are no longer required, stop the service, and disable unused debugging or network listeners.
- Shell commands, scripts, ADB plugins, application freezing, permission changes, accessibility management, and device-owner operations may result in data loss, system malfunction, restricted device functionality, or inability to uninstall or use some apps normally. Read the instructions, check commands and targets, back up important data, and understand recovery or removal procedures before proceeding. Avoid exposing ADB ports on public or untrusted networks.

## 3. Public distribution and independent third-party responsibility

- MonetSU is distributed publicly as open-source software with public API documentation. Its role is to manage existing device privileges and make relevant interfaces available subject to user authorization. Public distribution and general API documentation do not imply individual technical assistance, commissioned development, joint operation, or endorsement of any third-party software by the maintainers.
- When a third-party developer obtains user-authorized ADB / Root privileges through MonetSU, the third-party software determines and performs its own operations. Its developers, operators, and actual actors are responsible under applicable law for its design, commands and scripts, collection and processing of data, distribution and operation, and compliance with law. MonetSU makes no warranty as to the third-party software’s own content, security, quality, or lawfulness. To the extent permitted by applicable law, the maintainers are not liable for a third party’s independent conduct or its consequences merely because that party uses the MonetSU interfaces; this does not exclude any liability that the maintainers are required by law to bear.
- Third-party apps, scripts, modules, automation tasks, and derivative builds are maintained by their respective developers or distributors. Compatibility with the MonetSU API, Shizuku API, or Dhizuku interfaces does not constitute review, warranty, or endorsement by the MonetSU project.
- Integrating developers should clearly disclose the purpose and risks of privileges, follow informed authorization and least-privilege principles, respect denial and revocation, and avoid deceptive, concealed, or unauthorized acquisition or delegation of privileges or unlawful collection, processing, or transmission of user information.
- Users should assess the source and trustworthiness of third-party content and bear responsibility under applicable law for operations they choose, authorize, and execute. Third-party developers and distributors are responsible under applicable law for their own products, modifications, distributions, and conduct.
- Unofficial builds, re-signed packages, modifications, and third-party distributions may behave differently from official versions. Obtain packages through the project's listed release channels and verify their origin and signature.

## 4. Disclaimer of warranty and limitation of liability

- MonetSU is provided under its applicable open-source licenses. The main project is licensed under the [Apache License 2.0](LICENSE); relevant APIs and third-party components are subject to their respective licenses, as described in the [API license](api/LICENSE) and [NOTICE](NOTICE).
- Except as required by applicable law or expressly agreed in writing, the software is provided as is, without express or implied warranties, including warranties of availability, accuracy, compatibility, absence of errors, or fitness for a particular purpose.
- To the extent permitted by applicable law, the liability of developers, maintainers, and contributors is limited in accordance with the applicable licenses, including Sections 7 and 8 of Apache-2.0. Users, integrating developers, and third-party distributors remain responsible for their own conduct and the consequences for which they are legally responsible.
- Nothing in this notice excludes or limits liability that cannot lawfully be excluded or limited, affects statutory rights under applicable law, or attempts to exempt any person from civil, administrative, or criminal liability for that person's own unlawful conduct.

## 5. Reporting security issues

If you discover an authorization problem, security vulnerability, or suspected misuse, stop the relevant operation promptly, revoke unnecessary authorization, and preserve any necessary diagnostic information. Refer to the project's [security policy](SECURITY.md) and use an appropriate non-public channel to report vulnerabilities to the maintainers. Do not post credentials, pairing codes, personal data, or actionable exploit details that could harm others in public issue trackers.

This notice explains lawful-use obligations, security risks, and liability boundaries. It does not modify, impose additional restrictions on, or replace the existing open-source licenses. Rights to use, modify, and redistribute the source remain governed by the respective applicable licenses.
