SUMMARY = "BlueZ C headers only, for building CPython with AF_BLUETOOTH"
DESCRIPTION = "Installs <bluetooth/*.h> under ${includedir}/bluez5-headers from the BlueZ sources without \
building BlueZ. python3 cannot depend on bluez5 itself: bluez5 needs \
libical, which needs python3 (a dependency loop)."
HOMEPAGE = "https://www.bluez.org"
LICENSE = "LGPL-2.1-or-later"
LIC_FILES_CHKSUM = "file://COPYING.LIB;md5=fb504b67c50331fc78734fed90fb0e09"

SRC_URI = "${KERNELORG_MIRROR}/linux/bluetooth/bluez-${PV}.tar.xz"
SRC_URI[sha256sum] = "4164a5303a9f71c70f48c03ff60be34231b568d93a9ad5e79928d34e6aa0ea8a"

S = "${WORKDIR}/bluez-${PV}"

INHIBIT_DEFAULT_DEPS = "1"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

# A directory of their own, so they never clash with bluez5's copies in a
# sysroot that has both. Use them with -I${STAGING_INCDIR}/bluez5-headers.
do_install() {
    install -d ${D}${includedir}/bluez5-headers/bluetooth
    install -m 0644 ${S}/lib/*.h ${D}${includedir}/bluez5-headers/bluetooth/
}

# Headers only: everything goes in -dev, nothing is installed on the device.
ALLOW_EMPTY:${PN} = "1"
