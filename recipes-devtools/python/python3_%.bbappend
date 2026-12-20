# Build CPython against the BlueZ headers (bluez5-headers, not bluez5:
# that would be a dependency loop) so the socket module has
# AF_BLUETOOTH (RFCOMM, L2CAP, HCI). Calculinux's python3 lacks it.
# Check on the device: python3 -c "import socket; print(socket.AF_BLUETOOTH)"
DEPENDS:append:class-target = " bluez5-headers"
CPPFLAGS:append:class-target = " -I${STAGING_INCDIR}/bluez5-headers"

# Sort above Calculinux's own build of the same version, so opkg upgrades
# to this one.
PR:append:class-target = ".lex1"
