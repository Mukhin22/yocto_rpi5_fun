SUMMARY = "Wi-Fi autoconnect config for Raspberry Pi"
LICENSE = "CLOSED"

SRC_URI = " \
    file://wpa_supplicant-wlan0.conf \
    file://wpa_supplicant@wlan0.service \
"

S = "${UNPACKDIR}"

inherit systemd

do_install() {
    install -d ${D}${sysconfdir}
    install -m 0600 ${UNPACKDIR}/wpa_supplicant-wlan0.conf \
        ${D}${sysconfdir}/wpa_supplicant-wlan0.conf

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/wpa_supplicant@wlan0.service \
        ${D}${systemd_system_unitdir}/wpa_supplicant@wlan0.service
}

SYSTEMD_SERVICE:${PN} = "wpa_supplicant@wlan0.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

RDEPENDS:${PN} += "wpa-supplicant"

FILES:${PN} += " \
    ${sysconfdir}/wpa_supplicant-wlan0.conf \
    ${systemd_system_unitdir}/wpa_supplicant@wlan0.service \
"