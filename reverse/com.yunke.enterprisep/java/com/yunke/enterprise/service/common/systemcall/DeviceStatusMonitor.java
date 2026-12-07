package com.yunke.enterprise.service.common.systemcall;
public class DeviceStatusMonitor {
    public static final String TAG = "DeviceStatusMonitor";
    private static final java.util.List mStatusCallbackList;
    private static final com.yunke.enterprise.service.common.Singleton singleton;
    private final Runnable runnable;
    private final com.yunke.enterprise.service.common.systemcall.DeviceScreenMonitor sDeviceScreenMonitor;
    private final com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener sPhoneCallStateListener;

    public static DeviceStatusMonitor()
    {
        com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor.singleton = new com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$1();
        com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor.mStatusCallbackList = new java.util.ArrayList();
        return;
    }

    private DeviceStatusMonitor()
    {
        this.runnable = new com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$6(this);
        android.content.Context v0_4 = new com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$2(this, com.yunke.enterprise.service.common.AppEnv.getContext());
        this.sDeviceScreenMonitor = v0_4;
        com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$3 v1_0 = new com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$3(this, com.yunke.enterprise.service.common.AppEnv.getContext());
        this.sPhoneCallStateListener = v1_0;
        v0_4.register(com.yunke.enterprise.service.common.AppEnv.getContext());
        v1_0.register(com.yunke.enterprise.service.common.AppEnv.getContext());
        return;
    }

    public synthetic DeviceStatusMonitor(int p1)
    {
        return;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.systemcall.DeviceStatusInfo a(com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor p0)
    {
        return p0.getStatus();
    }

    public static bridge synthetic java.util.List b()
    {
        return com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor.mStatusCallbackList;
    }

    public static com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor get()
    {
        return ((com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor) com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor.singleton.get());
    }

    private com.yunke.enterprise.service.common.systemcall.DeviceStatusInfo getStatus()
    {
        return new com.yunke.enterprise.service.common.systemcall.DeviceStatusInfo(this.sDeviceScreenMonitor.getStatus(), this.sPhoneCallStateListener.getStatus());
    }

    public void notifyCallback()
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.removeCallbacks(this.runnable);
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(this.runnable, 200);
        return;
    }

    public void register(com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$StatusCallback p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$4(this, p2));
        return;
    }

    public void unregister(com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$StatusCallback p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$5(this, p2));
        return;
    }
}
