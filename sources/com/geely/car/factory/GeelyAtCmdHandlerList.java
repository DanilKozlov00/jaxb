package com.geely.car.factory;

/* JADX INFO: loaded from: classes.dex */
public enum GeelyAtCmdHandlerList {
    SET_ENABLE_REQ(AutoTestStartHandler.class),
    BOOTING_STATE_REQ(AutoTestStartHandler.class),
    WRITE_PN_F18C_REQ(PartNumberHandler.class),
    READ_PN_F18C_REQ(PartNumberHandler.class),
    WRITE_PN_F1AA_REQ(PartNumberHandler.class),
    READ_PN_F1AA_REQ(PartNumberHandler.class),
    WRITE_PN_F1AB_REQ(PartNumberHandler.class),
    READ_PN_F1AB_REQ(PartNumberHandler.class),
    CAR_CONFIG_READ_REQ(CarConfigHandler.class),
    GPS_RESULT_VALUE_REQ(GPSHandler.class),
    GYRO_RESULT_VALUE_REQ(GPSHandler.class),
    GET_MODE_REQ(ModeTrackVolumeHandler.class),
    MODE_CHANGE_REQ(ModeTrackVolumeHandler.class),
    SEEK_UP_REQ(ModeTrackVolumeHandler.class),
    SEEK_DOWN_REQ(ModeTrackVolumeHandler.class),
    TRACK_UP_REQ(ModeTrackVolumeHandler.class),
    TRACK_DOWN_REQ(ModeTrackVolumeHandler.class),
    VOLUME_LEVEL_REQ(ModeTrackVolumeHandler.class),
    VOLUME_LEVEL_UP_REQ(ModeTrackVolumeHandler.class),
    VOLUME_LEVEL_DOWN_REQ(ModeTrackVolumeHandler.class),
    VOLUME_LEVEL_FIX_REQ(ModeTrackVolumeHandler.class),
    CSD_BRIGHTNESS_REQ(ModeTrackVolumeHandler.class),
    CSD_BRIGHTNESS_FIX_REQ(ModeTrackVolumeHandler.class),
    BT_BOOT_CHECK_REQ(BluetoothHandler.class),
    BT_CONNECT_MAC_REQ(BluetoothHandler.class),
    BT_RESET_REQ(BluetoothHandler.class),
    BT_CONNECT_REQ(BluetoothHandler.class),
    BT_CONNECTION_CHECK_REQ(BluetoothHandler.class),
    BT_VOLUME_LEVEL_FIX_REQ(BluetoothHandler.class),
    BT_CALL_ACCEPT_REQ(BluetoothHandler.class),
    BT_RSSI_REQ(BluetoothHandler.class),
    BT_DISCONNECT_REQ(BluetoothHandler.class),
    BT_FILE_PATH_CHECK_REQ(BluetoothHandler.class),
    GET_FREQUENCY_REQ(RadioHandler.class),
    TUNER_MAIN_CURRENT_REQ(RadioHandler.class),
    TUNER_MAIN_AMPLITUDE_REQ(RadioHandler.class),
    FM_FREQ_FIX_REQ(RadioHandler.class),
    AM_FREQ_FIX_REQ(RadioHandler.class),
    WRITE_WIP_ID_REQ(WipIDHandler.class),
    READ_WIP_ID_REQ(WipIDHandler.class),
    MP_MODE_ON_REQ(MpModeHandler.class),
    MP_MODE_OFF_REQ(MpModeHandler.class),
    DTC_REQ(DTCHandler.class),
    DTC_RESULT_REQ(DTCHandler.class),
    VERSION_REQ(VersionHandler.class),
    VERSION_SW_REQ(VersionHandler.class),
    VERSION_GPS_REQ(VersionHandler.class),
    VERSION_MICOM_REQ(VersionHandler.class),
    VERSION_KERNEL_REQ(VersionHandler.class),
    VERSION_VR_REQ(VersionHandler.class),
    VERSION_TTS_REQ(VersionHandler.class),
    CCSM_SW_REQ(VersionHandler.class),
    WPC_SW_REQ(VersionHandler.class),
    TEM_SW_REQ(VersionHandler.class),
    FACTORY_INIT_REQ(InitializationHandler.class),
    FACTORY_INIT_FINISH_REQ(InitializationHandler.class),
    REAR_ON_REQ(CameraHandler.class),
    REAR_OFF_REQ(CameraHandler.class),
    DVR_ON_REQ(CameraHandler.class),
    DVR_OFF_REQ(CameraHandler.class),
    DVR_CHECK_REQ(CameraHandler.class),
    USB_CHECK_REQ(USBHandler.class),
    WIFI_START_REQ(WifiHandler.class),
    WIFI_AP_SEARCH_REQ(WifiHandler.class),
    WIFI_AP_CONNECTION_REQ(WifiHandler.class),
    WIFI_INIT_REQ(WifiHandler.class),
    ENABLE_SECURE_BOOT_KEY_REQ(KeyHandler.class),
    CHECK_SECURE_BOOT_KEY_REQ(KeyHandler.class),
    ATTESTATION_PROVISIONING_KEY_REQ(KeyHandler.class),
    ATTESTATION_PROVISIONING_CHECK_REQ(KeyHandler.class),
    DIM_ON_REQ(DIMHandler.class),
    DIM_OFF_REQ(DIMHandler.class);

    public final Class mClass;

    GeelyAtCmdHandlerList(Class className) {
        this.mClass = className;
    }

    public static GeelyAtCmdHandlerList getAtCmdHandlerList(String cmd) {
        for (GeelyAtCmdHandlerList element : values()) {
            if (cmd.equals(element.name())) {
                return element;
            }
        }
        return null;
    }
}
