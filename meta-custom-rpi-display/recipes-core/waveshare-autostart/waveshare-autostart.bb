SUMMARY = "Autostart X session for Waveshare LCD"
LICENSE = "CLOSED"

SRC_URI = "file://bash_profile"

S = "${UNPACKDIR}"

do_install() {
    install -d ${D}/root
    install -m 0644 ${UNPACKDIR}/bash_profile ${D}/root/.bash_profile
}

FILES:${PN} = "/root/.bash_profile"