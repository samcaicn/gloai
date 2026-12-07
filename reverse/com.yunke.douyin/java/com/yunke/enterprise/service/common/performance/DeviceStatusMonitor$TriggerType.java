package com.yunke.enterprise.service.common.performance;
public final enum class DeviceStatusMonitor$TriggerType extends java.lang.Enum {
    private static final synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType[] $VALUES;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType BATTERY;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType CALL;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType INIT;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType NETWORK;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType PACKAGE;
    public static final enum com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType SCREEN;

    private static synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType[] $values()
    {
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType v2 = com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.CALL;
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType v4 = com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.BATTERY;
        return new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType[] {com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.INIT, com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.PACKAGE});
    }

    static DeviceStatusMonitor$TriggerType()
    {
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.INIT = new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType("INIT", 0);
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.SCREEN = new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType("SCREEN", 1);
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.CALL = new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType("CALL", 2);
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.NETWORK = new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType("NETWORK", 3);
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.BATTERY = new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType("BATTERY", 4);
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.PACKAGE = new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType("PACKAGE", 5);
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.$VALUES = com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.$values();
        return;
    }

    private DeviceStatusMonitor$TriggerType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType valueOf(String p1)
    {
        return ((com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType) Enum.valueOf(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType, p1));
    }

    public static com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType[] values()
    {
        return ((com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType[]) com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.$VALUES.clone());
    }
}
