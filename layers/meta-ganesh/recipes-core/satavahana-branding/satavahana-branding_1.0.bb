SUMMARY = "Satavahana Core OS (Gayatri) branding, XFCE config, and autostart"
LICENSE = "CLOSED"

SRC_URI = " \
    file://20-modesetting.conf \
    file://matchbox-keyboard.desktop \
    file://os-release-satavahana \
    file://neofetch-config.conf \
"

S = "${WORKDIR}"

do_install() {
    # 1. Xorg modesetting config (no AIGLX crash)
    install -d ${D}${sysconfdir}/X11/xorg.conf.d
    install -m 0644 ${WORKDIR}/20-modesetting.conf ${D}${sysconfdir}/X11/xorg.conf.d/20-modesetting.conf

    # 2. XFCE autostart for matchbox-keyboard (for root and any new user)
    install -d ${D}/root/.config/autostart
    install -m 0644 ${WORKDIR}/matchbox-keyboard.desktop ${D}/root/.config/autostart/matchbox-keyboard.desktop

    install -d ${D}${sysconfdir}/xdg/autostart
    install -m 0644 ${WORKDIR}/matchbox-keyboard.desktop ${D}${sysconfdir}/xdg/autostart/matchbox-keyboard.desktop

    # 3. .xinitrc to auto-launch XFCE
    install -d ${D}/root
    printf '#!/bin/sh\nexec startxfce4\n' > ${D}/root/.xinitrc
    chmod 0755 ${D}/root/.xinitrc

    # 4. Custom os-release branding (Codename: Gayatri, Author: Ganesh Yerramsetti)
    install -d ${D}${sysconfdir}
    install -m 0644 ${WORKDIR}/os-release-satavahana ${D}${sysconfdir}/os-release-satavahana

    # 5. Neofetch config showing Owner & Codename
    install -d ${D}/root/.config/neofetch
    install -m 0644 ${WORKDIR}/neofetch-config.conf ${D}/root/.config/neofetch/config.conf
}

FILES:${PN} += " \
    ${sysconfdir}/X11/xorg.conf.d/20-modesetting.conf \
    ${sysconfdir}/xdg/autostart/matchbox-keyboard.desktop \
    ${sysconfdir}/os-release-satavahana \
    /root/.config/autostart/matchbox-keyboard.desktop \
    /root/.config/neofetch/config.conf \
    /root/.xinitrc \
"
