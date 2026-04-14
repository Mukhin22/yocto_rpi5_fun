SUMMARY = "Touchscreen calibration for ADS7846"
LICENSE = "CLOSED"

SRC_URI = "file://99-calibration.conf"

S = "${UNPACKDIR}"

do_install() {
    install -d ${D}/etc/X11/xorg.conf.d
    install -m 0644 ${UNPACKDIR}/99-calibration.conf ${D}/etc/X11/xorg.conf.d/99-calibration.conf
}

FILES:${PN} = "/etc/X11/xorg.conf.d/99-calibration.conf"