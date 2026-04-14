FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI += " file://waveshare32b.dtbo"

RPI_EXTRA_CONFIG:append = "\n\
# Enable VC4 Graphics\n\
dtoverlay=vc4-kms-v3d\n\
dtparam=spi=on\n\
dtoverlay=waveshare32b\n\
hdmi_force_hotplug=1\n\
max_usb_current=1\n\
hdmi_group=2\n\
hdmi_mode=87\n\
hdmi_cvt 640 480 60 6 0 0 0\n\
hdmi_drive=2\n\
display_rotate=0\n\
"

RPI_EXTRA_IMAGE_BOOT_FILES:append = " waveshare32b.dtbo;overlays/waveshare32b.dtbo"

WAVESHARE32B_DTBO := "${@bb.utils.which(d.getVar('FILESPATH'), 'waveshare32b.dtbo') or ''}"

do_deploy:append() {
    install -Dm0644 ${WAVESHARE32B_DTBO} ${DEPLOYDIR}/waveshare32b.dtbo
}