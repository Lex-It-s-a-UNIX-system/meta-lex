# maturin names extension modules with a multiarch tag, e.g.
# _pydantic_core.cpython-313-arm-linux-musleabihf.so, but Calculinux's
# Python only accepts .cpython-313.so, .abi3.so and .so
# (importlib.machinery.EXTENSION_SUFFIXES has no multiarch entry), so the
# import fails. Rename them to the plain suffix.

PY_EXT_TAG = "cpython-${@d.getVar('PYTHON_BASEVERSION').replace('.', '')}"

do_install:append() {
    find ${D}${PYTHON_SITEPACKAGES_DIR} -name "*.${PY_EXT_TAG}-*.so" | while read -r f; do
        mv "$f" "${f%%.${PY_EXT_TAG}-*.so}.${PY_EXT_TAG}.so"
    done
}

# Sort above the unfixed build of the same version.
PR:append = ".lex1"
