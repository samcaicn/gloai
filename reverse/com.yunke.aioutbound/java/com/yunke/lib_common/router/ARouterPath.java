package com.yunke.lib_common.router;
public final class ARouterPath {
    public static final String BLE_DEVICE_ACTIVITY = "/Ble/BleDeviceActivity";
    public static final String EARPHONE_DEVICE_ACTIVITY = "/Ble/EarphoneDeviceActivity";
    public static final com.yunke.lib_common.router.ARouterPath INSTANCE = None;
    public static final String OTA_UPGRADE_ACTIVITY = "/Ble/OtaUpgradeActivity";

    static ARouterPath()
    {
        com.yunke.lib_common.router.ARouterPath.INSTANCE = new com.yunke.lib_common.router.ARouterPath();
        return;
    }

    private ARouterPath()
    {
        return;
    }
}
