package com.lge.factory.atcommand;

/* JADX INFO: loaded from: classes.dex */
public enum AtCmdHandlerList {
    VERSION_REQ(VersionHandler.class),
    VERSION_SW_REQ(VersionHandler.class),
    VERSION_NAVI_REQ(VersionHandler.class),
    VERSION_MAP_REQ(VersionHandler.class),
    VERSION_BT_REQ(VersionHandler.class),
    VERSION_DAB_REQ(VersionHandler.class),
    VERSION_MICOM_REQ(VersionHandler.class),
    VERSION_GPS_REQ(VersionHandler.class),
    VERSION_FPGA_REQ(VersionHandler.class),
    VERSION_BIOS_REQ(VersionHandler.class),
    VERSION_VR_REQ(VersionHandler.class),
    VERSION_TTS_REQ(VersionHandler.class),
    VERSION_GRACENOTE_REQ(VersionHandler.class);

    public final Class mClass;

    AtCmdHandlerList(Class clazz) {
        this.mClass = clazz;
    }

    public static AtCmdHandlerList getAtCmdHandlerList(String cmd) {
        for (AtCmdHandlerList element : values()) {
            if (cmd.equals(element.name())) {
                return element;
            }
        }
        return null;
    }
}
