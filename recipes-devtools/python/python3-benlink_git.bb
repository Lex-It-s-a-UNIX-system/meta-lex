SUMMARY = "Bluetooth library for Benshi radios (Vero VR-N76, RadioOddity GA5WB, BTech UV-Pro)"
HOMEPAGE = "https://github.com/khusmann/benlink"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=86d3f3a95c324c9479bd8986968f4327"

# Not the 0.1.1 release on PyPI: it cannot decode the VR-N76's reply to
# GET_DEV_INFO. This commit can.
PV = "0.1.1+git"
SRC_URI = "git://github.com/khusmann/benlink.git;protocol=https;branch=main"
SRCREV = "c4b9d22112402ea193d376f412bc028d1778fdb4"

S = "${WORKDIR}/git"

inherit python_setuptools_build_meta

RDEPENDS:${PN} += " \
    python3-asyncio \
    python3-bleak \
    python3-pydantic \
    python3-typing-extensions \
"
