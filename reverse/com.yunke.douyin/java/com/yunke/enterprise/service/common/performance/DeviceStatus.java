package com.yunke.enterprise.service.common.performance;
public final enum class DeviceStatus extends java.lang.Enum {
    private static final synthetic com.yunke.enterprise.service.common.performance.DeviceStatus[] $VALUES;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus BATTERY_CHARGING;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus BATTERY_DISCHARGING;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus BATTERY_LEVEL_CHANGED;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus CALL_IDLE;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus CALL_IN_CALL;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus DEFAULT;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus NETWORK_MOBILE;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus NETWORK_NONE;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus NETWORK_OTHER;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus NETWORK_WIFI;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus PACKAGE_INSTALLED;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus PACKAGE_REMOVED;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus PACKAGE_REPLACED;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus SCREEN_SCREEN_OFF;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus SCREEN_SCREEN_ON_LOCKED;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatus SCREEN_UNLOCK_STATUS;
    public final String description;
    public int level;
    public String packageName;
    public final int status;

    private static synthetic com.yunke.enterprise.service.common.performance.DeviceStatus[] $values()
    {
        com.yunke.enterprise.service.common.performance.DeviceStatus v2 = com.yunke.enterprise.service.common.performance.DeviceStatus.SCREEN_SCREEN_ON_LOCKED;
        com.yunke.enterprise.service.common.performance.DeviceStatus v4 = com.yunke.enterprise.service.common.performance.DeviceStatus.CALL_IDLE;
        com.yunke.enterprise.service.common.performance.DeviceStatus v6 = com.yunke.enterprise.service.common.performance.DeviceStatus.NETWORK_WIFI;
        com.yunke.enterprise.service.common.performance.DeviceStatus v8 = com.yunke.enterprise.service.common.performance.DeviceStatus.NETWORK_OTHER;
        com.yunke.enterprise.service.common.performance.DeviceStatus v10 = com.yunke.enterprise.service.common.performance.DeviceStatus.BATTERY_CHARGING;
        com.yunke.enterprise.service.common.performance.DeviceStatus v12 = com.yunke.enterprise.service.common.performance.DeviceStatus.BATTERY_LEVEL_CHANGED;
        com.yunke.enterprise.service.common.performance.DeviceStatus v14 = com.yunke.enterprise.service.common.performance.DeviceStatus.PACKAGE_REMOVED;
        return new com.yunke.enterprise.service.common.performance.DeviceStatus[] {com.yunke.enterprise.service.common.performance.DeviceStatus.DEFAULT, com.yunke.enterprise.service.common.performance.DeviceStatus.PACKAGE_REPLACED});
    }

    static DeviceStatus()
    {
        com.yunke.enterprise.service.common.performance.DeviceStatus.DEFAULT = new com.yunke.enterprise.service.common.performance.DeviceStatus("DEFAULT", 0, 0, "默认状态");
        com.yunke.enterprise.service.common.performance.DeviceStatus.SCREEN_UNLOCK_STATUS = new com.yunke.enterprise.service.common.performance.DeviceStatus("SCREEN_UNLOCK_STATUS", 1, 100, "亮屏解锁状态");
        com.yunke.enterprise.service.common.performance.DeviceStatus.SCREEN_SCREEN_ON_LOCKED = new com.yunke.enterprise.service.common.performance.DeviceStatus("SCREEN_SCREEN_ON_LOCKED", 2, 101, "亮屏未解锁状态");
        com.yunke.enterprise.service.common.performance.DeviceStatus.SCREEN_SCREEN_OFF = new com.yunke.enterprise.service.common.performance.DeviceStatus("SCREEN_SCREEN_OFF", 3, 102, "灭屏状态");
        com.yunke.enterprise.service.common.performance.DeviceStatus.CALL_IDLE = new com.yunke.enterprise.service.common.performance.DeviceStatus("CALL_IDLE", 4, 200, "无通话");
        com.yunke.enterprise.service.common.performance.DeviceStatus.CALL_IN_CALL = new com.yunke.enterprise.service.common.performance.DeviceStatus("CALL_IN_CALL", 5, 201, "通话中");
        com.yunke.enterprise.service.common.performance.DeviceStatus.NETWORK_WIFI = new com.yunke.enterprise.service.common.performance.DeviceStatus("NETWORK_WIFI", 6, 300, "WIFI");
        com.yunke.enterprise.service.common.performance.DeviceStatus.NETWORK_MOBILE = new com.yunke.enterprise.service.common.performance.DeviceStatus("NETWORK_MOBILE", 7, 301, "移动网络");
        com.yunke.enterprise.service.common.performance.DeviceStatus.NETWORK_OTHER = new com.yunke.enterprise.service.common.performance.DeviceStatus("NETWORK_OTHER", 8, 302, "其他网络");
        com.yunke.enterprise.service.common.performance.DeviceStatus.NETWORK_NONE = new com.yunke.enterprise.service.common.performance.DeviceStatus("NETWORK_NONE", 9, 303, "无网络");
        com.yunke.enterprise.service.common.performance.DeviceStatus.BATTERY_CHARGING = new com.yunke.enterprise.service.common.performance.DeviceStatus("BATTERY_CHARGING", 10, 400, "充电中");
        com.yunke.enterprise.service.common.performance.DeviceStatus.BATTERY_DISCHARGING = new com.yunke.enterprise.service.common.performance.DeviceStatus("BATTERY_DISCHARGING", 11, 401, "未充电");
        com.yunke.enterprise.service.common.performance.DeviceStatus[] v0_28 = new com.yunke.enterprise.service.common.performance.DeviceStatus;
        v0_28("BATTERY_LEVEL_CHANGED", 12, 402, "电量变化", 0);
        com.yunke.enterprise.service.common.performance.DeviceStatus.BATTERY_LEVEL_CHANGED = v0_28;
        com.yunke.enterprise.service.common.performance.DeviceStatus.PACKAGE_INSTALLED = new com.yunke.enterprise.service.common.performance.DeviceStatus("PACKAGE_INSTALLED", 13, 500, "应用安装");
        com.yunke.enterprise.service.common.performance.DeviceStatus.PACKAGE_REMOVED = new com.yunke.enterprise.service.common.performance.DeviceStatus("PACKAGE_REMOVED", 14, 501, "应用卸载");
        com.yunke.enterprise.service.common.performance.DeviceStatus.PACKAGE_REPLACED = new com.yunke.enterprise.service.common.performance.DeviceStatus("PACKAGE_REPLACED", 15, 502, "应用覆盖安装");
        com.yunke.enterprise.service.common.performance.DeviceStatus.$VALUES = com.yunke.enterprise.service.common.performance.DeviceStatus.$values();
        return;
    }

    private DeviceStatus(String p7, int p8, int p9, String p10)
    {
        this(p7, p8, p9, p10, 0);
        return;
    }

    private DeviceStatus(String p1, int p2, int p3, String p4, int p5)
    {
        super(p1, p2);
        super.status = p3;
        super.description = p4;
        super.level = p5;
        return;
    }

    public static com.yunke.enterprise.service.common.performance.DeviceStatus valueOf(String p1)
    {
        return ((com.yunke.enterprise.service.common.performance.DeviceStatus) Enum.valueOf(com.yunke.enterprise.service.common.performance.DeviceStatus, p1));
    }

    public static com.yunke.enterprise.service.common.performance.DeviceStatus[] values()
    {
        return ((com.yunke.enterprise.service.common.performance.DeviceStatus[]) com.yunke.enterprise.service.common.performance.DeviceStatus.$VALUES.clone());
    }
}
