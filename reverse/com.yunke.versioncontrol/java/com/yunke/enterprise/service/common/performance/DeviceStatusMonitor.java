package com.yunke.enterprise.service.common.performance;
public class DeviceStatusMonitor {
    public static final String TAG = "DeviceStatusMonitor";
    private static final java.util.List mStatusCallbackList;
    private static final com.yunke.enterprise.service.common.Singleton singleton;
    private final Runnable runnable;
    private final com.yunke.enterprise.service.common.telephoney.BatteryStateListener sBatteryStateListener;
    private final com.yunke.enterprise.service.common.screen.DeviceScreenMonitor sDeviceScreenMonitor;
    private volatile com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType sLastTriggerType;
    private final com.yunke.enterprise.service.common.net.NetworkStateListener sNetworkStateListener;
    private final com.yunke.enterprise.service.common.packagechange.PackageStateListener sPackageStateListener;
    private final com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener sPhoneCallStateListener;

    static DeviceStatusMonitor()
    {
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.singleton = new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$1();
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.mStatusCallbackList = new java.util.ArrayList();
        return;
    }

    private DeviceStatusMonitor()
    {
        this.sLastTriggerType = com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.INIT;
        this.runnable = new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$9(this);
        android.content.Context v0_8 = new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$2(this, com.yunke.enterprise.service.common.AppEnv.getContext());
        this.sDeviceScreenMonitor = v0_8;
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$3 v1_1 = new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$3(this, com.yunke.enterprise.service.common.AppEnv.getContext());
        this.sPhoneCallStateListener = v1_1;
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$4 v2_2 = new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$4(this, com.yunke.enterprise.service.common.AppEnv.getContext());
        this.sNetworkStateListener = v2_2;
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$5 v3_2 = new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$5(this, com.yunke.enterprise.service.common.AppEnv.getContext());
        this.sBatteryStateListener = v3_2;
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$6 v4_2 = new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$6(this);
        this.sPackageStateListener = v4_2;
        v0_8.register(com.yunke.enterprise.service.common.AppEnv.getContext(), 0);
        v1_1.register(com.yunke.enterprise.service.common.AppEnv.getContext(), 0);
        v2_2.register(com.yunke.enterprise.service.common.AppEnv.getContext(), 0);
        v3_2.register(com.yunke.enterprise.service.common.AppEnv.getContext(), 0);
        v4_2.register(com.yunke.enterprise.service.common.AppEnv.getContext(), 0);
        return;
    }

    public synthetic DeviceStatusMonitor(int p1)
    {
        return;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType a(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor p0)
    {
        return p0.sLastTriggerType;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.performance.DeviceStatusInfo b(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor p0)
    {
        return p0.getStatus();
    }

    public static bridge synthetic java.util.List c()
    {
        return com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.mStatusCallbackList;
    }

    public static com.yunke.enterprise.service.common.performance.DeviceStatusMonitor get()
    {
        return ((com.yunke.enterprise.service.common.performance.DeviceStatusMonitor) com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.singleton.get());
    }

    private com.yunke.enterprise.service.common.performance.DeviceStatusInfo getStatus()
    {
        com.yunke.enterprise.service.common.performance.DeviceStatus v3 = com.yunke.enterprise.service.common.performance.DeviceStatus.CALL_IDLE;
        com.yunke.enterprise.service.common.performance.DeviceStatus v5 = com.yunke.enterprise.service.common.performance.DeviceStatus.BATTERY_DISCHARGING;
        try {
            String v2_4 = this.sDeviceScreenMonitor.getStatus();
        } catch (Throwable v0_9) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor", "getStatus screen cause error ", v0_9);
        }
        com.yunke.enterprise.service.common.performance.DeviceStatus v9 = v2_4;
        try {
            v3 = this.sPhoneCallStateListener.getStatus();
        } catch (Throwable v0_1) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor", "getStatus call cause error ", v0_1);
        }
        com.yunke.enterprise.service.common.performance.DeviceStatus v10 = v3;
        try {
            com.yunke.enterprise.service.common.performance.DeviceStatus v4 = this.sNetworkStateListener.getStatus();
        } catch (Throwable v0_3) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor", "getStatus network cause error ", v0_3);
        }
        com.yunke.enterprise.service.common.performance.DeviceStatus v11 = v4;
        try {
            v5 = this.sBatteryStateListener.getStatus();
        } catch (Throwable v0_5) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor", "getStatus battery cause error ", v0_5);
        }
        com.yunke.enterprise.service.common.performance.DeviceStatus v12 = v5;
        try {
            com.yunke.enterprise.service.common.performance.DeviceStatus v6 = this.sPackageStateListener.getStatus();
        } catch (Throwable v0_7) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor", "getStatus package cause error ", v0_7);
        }
        return new com.yunke.enterprise.service.common.performance.DeviceStatusInfo(v9, v10, v11, v12, v6);
    }

    public void notifyCallback(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType p1)
    {
        if (p1 != null) {
            this.sLastTriggerType = p1;
        }
        this.runnable.run();
        return;
    }

    public void register(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$StatusCallback p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$7(this, p2));
        return;
    }

    public void unregister(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$StatusCallback p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$8(this, p2));
        return;
    }
}
