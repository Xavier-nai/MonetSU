#!/usr/bin/env python3
"""Refresh the local Gitee release badge from Gitee's public latest-release API.

On failure the last known good image remains unchanged. Run after publishing
a Gitee release; no repository token is needed to read the release metadata.
"""
import json
import re
import sys
from pathlib import Path
from urllib.error import URLError
from urllib.request import Request, urlopen
from xml.sax.saxutils import escape

ENDPOINTS = (
    "https://api.gitee.com/api/v5/repos/monetcarlos/monetsu/releases/latest",
    "https://gitee.com/api/v5/repos/monetcarlos/monetsu/releases/latest",
)
TARGET = Path(__file__).with_name("download-gitee.svg")


def read_latest():
    for endpoint in ENDPOINTS:
        try:
            request = Request(endpoint, headers={"User-Agent": "MonetSU-release-badge/1.0", "Accept": "application/json"})
            with urlopen(request, timeout=15) as response:
                release = json.load(response)
            tag = release.get("tag_name", "")
            if re.fullmatch(r"[vV]?\d+(?:\.\d+){1,4}(?:[-+][A-Za-z0-9.-]{1,24})?", tag):
                return tag
        except (URLError, TimeoutError, ValueError, AttributeError):
            continue
    raise RuntimeError("Gitee latest release unavailable; keeping the existing badge")


def render(tag):
    label_width = 39
    text_width = max(41, round(len(tag) * 6.45))
    value_width = text_width + 10
    width = label_width + value_width
    value_center = label_width + value_width / 2
    tag = escape(tag)
    return f'''<svg xmlns="http://www.w3.org/2000/svg" width="{width}" height="20" viewBox="0 0 {width} 20" role="img" aria-label="Gitee: {tag}">
  <title>Gitee: {tag}</title>
  <defs>
    <clipPath id="clip"><rect width="{width}" height="20" rx="3"/></clipPath>
    <linearGradient id="shade" x2="0" y2="100%"><stop offset="0" stop-color="#bbb" stop-opacity=".1"/><stop offset="1" stop-opacity=".1"/></linearGradient>
  </defs>
  <g clip-path="url(#clip)">
    <rect width="{label_width}" height="20" fill="#343e50"/>
    <rect x="{label_width}" width="{value_width}" height="20" fill="#aa403d"/>
    <rect width="{width}" height="20" fill="url(#shade)"/>
  </g>
  <g font-family="Verdana,Geneva,DejaVu Sans,sans-serif" font-size="11" text-anchor="middle" fill="#fff">
    <g fill="#010101" opacity=".3"><text x="20.5" y="15">Gitee</text><text x="{value_center:g}" y="15">{tag}</text></g>
    <text x="20.5" y="14">Gitee</text><text x="{value_center:g}" y="14">{tag}</text>
  </g>
</svg>
'''


if __name__ == "__main__":
    try:
        version = read_latest()
    except RuntimeError as error:
        print(error, file=sys.stderr)
        sys.exit(1)
    image = render(version)
    if not TARGET.exists() or TARGET.read_text() != image:
        TARGET.write_text(image, encoding="utf-8")
    print(version)
