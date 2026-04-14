SUMMARY = "Xorg framebuffer config for Waveshare LCD"
LICENSE = "CLOSED"

SRC_URI = "file://99-fbturbo.conf"

S = "${UNPACKDIR}"

do_install() {
    install -d ${D}/usr/share/X11/xorg.conf.d
    install -m 0644 ${UNPACKDIR}/99-fbturbo.conf ${D}/usr/share/X11/xorg.conf.d/99-fbturbo.conf
}

FILES:${PN} = "/usr/share/X11/xorg.conf.d/99-fbturbo.conf"