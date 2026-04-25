DESCRIPTION = "Simple hello world application example"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://COPYING;md5=6b652ccc7fc86c216e56ed9189dfbf3d"

SRC_URI = "\
    file://helloworld.c \
    file://COPYING \    
    "
S = "${WORKDIR}"

do_compile() {
    ${CC} helloworld.c ${LDFLAGS} -o helloworld
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 helloworld ${D}${bindir}
}

FILESEXTRAPATHS:prepend := "${THISDIR}/source:"
FILES:${PN} += "${bindir}/helloworld"
