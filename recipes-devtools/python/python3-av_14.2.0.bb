SUMMARY = "Pythonic bindings for FFmpeg's libraries (PyAV)"
HOMEPAGE = "https://github.com/PyAV-Org/PyAV"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=a9c4cea4308c4521674ecd7c3255d8af"

# 14.2.0 is the newest PyAV that builds with walnascar's Cython 3.0
# (later releases need Cython >= 3.1). It needs FFmpeg 7.
PYPI_PACKAGE = "av"
SRC_URI[sha256sum] = "132b5d52ca262b97b0356e8f48cbbe54d0ac232107a722ab8cc8c0c19eafa17b"

inherit pypi python_setuptools_build_meta pkgconfig

# setup.py finds FFmpeg with pkg-config.
DEPENDS += "python3-cython-native ffmpeg"

RDEPENDS:${PN} += " \
    python3-core \
    python3-io \
    python3-logging \
    python3-numbers \
"
