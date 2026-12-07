package com.yunke.enterprise.service.common.screen;
public class DeviceScreenMonitor extends android.content.BroadcastReceiver {
    private static final String TAG = "DeviceStatusMonitor:DeviceScreenMonitor";
    private final android.content.Context mContext;
    private final java.util.concurrent.atomic.AtomicBoolean sRegister;
    private com.yunke.enterprise.service.common.performance.DeviceStatus sScreenStatus;

    public DeviceScreenMonitor(android.content.Context p3)
    {
        this.sRegister = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.mContext = p3;
        return;
    }

    public static bridge synthetic java.util.concurrent.atomic.AtomicBoolean a(com.yunke.enterprise.service.common.screen.DeviceScreenMonitor p0)
    {
        return p0.sRegister;
    }

    public static bridge synthetic void b(com.yunke.enterprise.service.common.screen.DeviceScreenMonitor p0, android.content.Context p1)
    {
        p0.registerInner(p1);
        return;
    }

    public static bridge synthetic void c(com.yunke.enterprise.service.common.screen.DeviceScreenMonitor p0, android.content.Context p1)
    {
        p0.unregisterInner(p1);
        return;
    }

    public static bridge synthetic void d(com.yunke.enterprise.service.common.screen.DeviceScreenMonitor p0)
    {
        p0.updateStatus();
        return;
    }

    private com.yunke.enterprise.service.common.performance.DeviceStatus getCurrentStatus(android.content.Context p2)
    {
        if (!com.yunke.enterprise.service.common.manager.YkScreenManager.isUnlockState()) {
            if (!com.yunke.enterprise.service.common.manager.YkScreenManager.isScreenOn(p2)) {
                return com.yunke.enterprise.service.common.performance.DeviceStatus.SCREEN_SCREEN_OFF;
            } else {
                return com.yunke.enterprise.service.common.performance.DeviceStatus.SCREEN_SCREEN_ON_LOCKED;
            }
        } else {
            return com.yunke.enterprise.service.common.performance.DeviceStatus.SCREEN_UNLOCK_STATUS;
        }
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

    private void updateStatus()
    {
        try {
            Throwable v0_1 = this.getCurrentStatus(this.mContext);
            String v1_0 = this.sScreenStatus;
        } catch (Throwable v0_2) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:DeviceScreenMonitor", "updateStatus cause error ", v0_2);
            return;
        }
        if ((v1_0 != null) && (v0_1 == v1_0)) {
            return;
        } else {
            this.sScreenStatus = v0_1;
            this.onStatusChanged(v0_1);
            return;
        }
    }

    public com.yunke.enterprise.service.common.performance.DeviceStatus getStatus()
    {
        if (this.sScreenStatus == null) {
            try {
                this.sScreenStatus = this.getCurrentStatus(this.mContext);
            } catch (com.yunke.enterprise.service.common.performance.DeviceStatus v0_5) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:DeviceScreenMonitor", "getStatus cause error ", v0_5);
                this.sScreenStatus = com.yunke.enterprise.service.common.performance.DeviceStatus.SCREEN_SCREEN_OFF;
            }
        }
        return this.sScreenStatus;
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        if (p4 != null) {
            try {
                StringBuilder v1_1 = new StringBuilder("onReceive: ");
                v1_1.append(p4.getAction());
                com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor:DeviceScreenMonitor", v1_1.toString());
                this.updateStatus();
                return;
            } catch (Throwable v4_1) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:DeviceScreenMonitor", "onReceive cause error ", v4_1);
            }
        }
        return;
    }

    public void onStatusChanged(com.yunke.enterprise.service.common.performance.DeviceStatus p3)
    {
        String v0_1 = new StringBuilder("onStatusChanged: ");
        v0_1.append(p3);
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor:DeviceScreenMonitor", v0_1.toString());
        return;
    }

    public void register(android.content.Context p2)
    {
        this.register(p2, 1);
        return;
    }

    public void register(android.content.Context p2, boolean p3)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.screen.DeviceScreenMonitor$1(this, p2, p3));
        return;
    }

    public void unregister(android.content.Context p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.screen.DeviceScreenMonitor$2(this, p2));
        return;
    }
}
