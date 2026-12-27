FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"
do_install:append() {
    echo "=================================================" > ${D}${sysconfdir}/issue
    echo "   SATAVAHANA CORE v0.1.0 (ARM64 / NVMe)         " >> ${D}${sysconfdir}/issue
    echo "   Node: jetson-satavahana | maint: g.yerramsetti" >> ${D}${sysconfdir}/issue
    echo "=================================================" >> ${D}${sysconfdir}/issue
    cp ${D}${sysconfdir}/issue ${D}${sysconfdir}/issue.net
}
