SUMMARY = "Framebuffer copy utility for SPI displays"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/GPL-2.0-only;md5=801f80980d171dd6425610833a22dbe6"

SRC_URI = "git://github.com/juj/fbcp-ili9341.git;branch=master;protocol=https"
SRCREV = "d0ebacf7c1f30b19b50997ebb67ba4f70ab95368"

inherit cmake

EXTRA_OECMAKE += "\
    -DSPI_BUS_CLOCK_DIVISOR=20 \
    -DDISPLAY_ROTATE_270_DEGREES=ON \
    -DCMAKE_POLICY_VERSION_MINIMUM=3.5 \
    -DILI9341=ON \
"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${B}/fbcp-ili9341 ${D}${bindir}/fbcp
}