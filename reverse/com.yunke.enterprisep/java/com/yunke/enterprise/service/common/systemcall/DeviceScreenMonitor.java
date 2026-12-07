package com.yunke.enterprise.service.common.systemcall;
public class DeviceScreenMonitor extends android.content.BroadcastReceiver {
    private static final String TAG = "DeviceStatusMonitor:DeviceScreenMonitor";
    private final android.content.Context mContext;
    private final java.util.concurrent.atomic.AtomicBoolean sRegister;
    private Integer sScreenStatus;

    public DeviceScreenMonitor(android.content.Context p3)
    {
        this.sRegister = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.mContext = p3;
        return;
    }

    public static bridge synthetic java.util.concurrent.atomic.AtomicBoolean a(com.yunke.enterprise.service.common.systemcall.DeviceScreenMonitor p0)
    {
        return p0.sRegister;
    }

    public static bridge synthetic void b(com.yunke.enterprise.service.common.systemcall.DeviceScreenMonitor p0, android.content.Context p1)
    {
        p0.registerInner(p1);
        return;
    }

    public static bridge synthetic void c(com.yunke.enterprise.service.common.systemcall.DeviceScreenMonitor p0, android.content.Context p1)
    {
        p0.unregisterInner(p1);
        return;
    }

    private void registerInner(android.content.Context p3)
    {
        try {
            android.content.IntentFilter v0_1 = new android.content.IntentFilter();
            v0_1.addAction("android.intent.action.SCREEN_ON");
            v0_1.addAction("android.intent.action.SCREEN_OFF");
            v0_1.addAction("android.intent.action.USER_PRESENT");
            p3.registerReceiver(this, v0_1);
        } catch (Throwable) {
        }
        this.updateStatus(p3);
        return;
    }

    private void unregisterInner(android.content.Context p1)
    {
        try {
            p1.unregisterReceiver(this);
        } catch (Throwable) {
        }
        return;
    }

    private void updateStatus(android.content.Context p2)
    {
        int v2_2;
        if (!com.yunke.enterprise.service.common.manager.YkScreenManager.isUnlockState()) {
            if (!com.yunke.enterprise.service.common.manager.YkScreenManager.isScreenOn(p2)) {
                v2_2 = 2;
            } else {
                v2_2 = 1;
            }
        } else {
            v2_2 = 0;
        }
        Integer v0_3 = this.sScreenStatus;
        if ((v0_3 == null) || (v2_2 != v0_3.intValue())) {
            this.sScreenStatus = Integer.valueOf(v2_2);
            this.onStatusChanged(v2_2);
        }
        return;
    }

    public int getStatus()
    {
        if (this.sScreenStatus == null) {
            this.updateStatus(this.mContext);
        }
        return this.sScreenStatus.intValue();
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        String v0_1 = new StringBuilder("onReceive: ");
        v0_1.append(p4.getAction());
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor:DeviceScreenMonitor", v0_1.toString());
        this.updateStatus(p3);
        return;
    }

    public void onStatusChanged(int p3)
    {
        String v0_1 = new StringBuilder("onStatusChanged: ");
        v0_1.append(p3);
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor:DeviceScreenMonitor", v0_1.toString());
        return;
    }

    public void register(android.content.Context p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.systemcall.DeviceScreenMonitor$1(this, p2));
        return;
    }

    public void unregister(android.content.Context p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.systemcall.DeviceScreenMonitor$2(this, p2));
        return;
    }
}
