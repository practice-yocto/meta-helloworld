DESCRIPTION = "Simple hello world application example"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://COPYING;md5=6b652ccc7fc86c216e56ed9189dfbf3d"

SRC_URI = "\
    file://helloworld.c \
    file://COPYING \
    file://helloworld.service \
    "
S = "${WORKDIR}"

inherit systemd
SYSTEMD_SERVICE:${PN} = "helloworld.service"
SYSTEMD_AUTO_ENABLE = "enable"

do_compile() {
    ${CC} helloworld.c ${LDFLAGS} -o helloworld
}

do_install() {
    # Install the binary
    install -d ${D}${bindir}
    install -m 0755 helloworld ${D}${bindir}

    # Install the systemd service file
    install -d ${D}${systemd_system_unitdir}
    install -m 0644 helloworld.service ${D}${systemd_system_unitdir}
}

FILESEXTRAPATHS:prepend := "${THISDIR}/source:"
FILES:${PN} += "${bindir}/helloworld"
FILES:${PN} += "${systemd_system_unitdir}/helloworld.service"
