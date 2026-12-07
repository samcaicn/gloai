package com.yunke.enterprise.service.common.telephoney;
public class BatteryStateListener extends android.content.BroadcastReceiver {
    private static final String TAG = "DeviceStatusMonitor:BatteryStateListener";
    private final android.content.Context mContext;
    private int sBatteryLevel;
    private com.yunke.enterprise.service.common.performance.DeviceStatus sBatteryStatus;
    private boolean sCharging;
    private final java.util.concurrent.atomic.AtomicBoolean sRegister;

    static bridge synthetic java.util.concurrent.atomic.AtomicBoolean -$$Nest$fgetsRegister(com.yunke.enterprise.service.common.telephoney.BatteryStateListener p0)
    {
        return p0.sRegister;
    }

    static bridge synthetic void -$$Nest$mregisterInner(com.yunke.enterprise.service.common.telephoney.BatteryStateListener p0, android.content.Context p1)
    {
        p0.registerInner(p1);
        return;
    }

    static bridge synthetic void -$$Nest$munregisterInner(com.yunke.enterprise.service.common.telephoney.BatteryStateListener p0, android.content.Context p1)
    {
        p0.unregisterInner(p1);
        return;
    }

    static bridge synthetic void -$$Nest$mupdateStatus(com.yunke.enterprise.service.common.telephoney.BatteryStateListener p0, android.content.Intent p1)
    {
        p0.updateStatus(p1);
        return;
    }

    public BatteryStateListener(android.content.Context p3)
    {
        this.sRegister = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.sBatteryLevel = -1;
        this.mContext = p3;
        return;
    }

    private com.yunke.enterprise.service.common.performance.DeviceStatus getCurrentStatus()
    {
        try {
            com.yunke.enterprise.service.common.performance.DeviceStatus v0_7 = this.mContext.registerReceiver(0, new android.content.IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (com.yunke.enterprise.service.common.performance.DeviceStatus v0_5) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:BatteryStateListener", "getCurrentStatus cause error ", v0_5);
            return com.yunke.enterprise.service.common.performance.DeviceStatus.BATTERY_DISCHARGING;
        }
        if (v0_7 != null) {
            boolean v1_3 = this.isCharging(v0_7);
            int v3_0 = -1;
            float v2_1 = v0_7.getIntExtra("level", -1);
            com.yunke.enterprise.service.common.performance.DeviceStatus v0_1 = v0_7.getIntExtra("scale", -1);
            if ((v2_1 >= 0) && (v0_1 > null)) {
                v3_0 = ((int) ((((float) v2_1) * 1120403456) / ((float) v0_1)));
            }
            this.sCharging = v1_3;
            if (v3_0 >= 0) {
                this.sBatteryLevel = v3_0;
            }
            com.yunke.enterprise.service.common.performance.DeviceStatus v0_3;
            if (!v1_3) {
                v0_3 = com.yunke.enterprise.service.common.performance.DeviceStatus.BATTERY_DISCHARGING;
            } else {
                v0_3 = com.yunke.enterprise.service.common.performance.DeviceStatus.BATTERY_CHARGING;
            }
            if (v3_0 >= 0) {
                v0_3.level = v3_0;
            }
            return v0_3;
        } else {
            return com.yunke.enterprise.service.common.performance.DeviceStatus.BATTERY_DISCHARGING;
        }
    }

    private boolean isCharging(android.content.Intent p4)
    {
        int v0 = 0;
        try {
            Throwable v4_1 = p4.getIntExtra("status", -1);
        } catch (Throwable v4_2) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:BatteryStateListener", "isCharging cause error ", v4_2);
            return 0;
        }
        if ((v4_1 == 2) || (v4_1 == 5)) {
            v0 = 1;
        }
        return v0;
    }

    private void registerInner(android.content.Context p3)
    {
        try {
            android.content.IntentFilter v0_1 = new android.content.IntentFilter();
            v0_1.addAction("android.intent.action.BATTERY_CHANGED");
            v0_1.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            v0_1.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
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

    private void updateStatus(android.content.Intent p6)
    {
        if (p6 != null) {
            try {
                int v1_2 = -1;
                int v0_7 = p6.getIntExtra("level", -1);
                int v2_2 = p6.getIntExtra("scale", -1);
            } catch (com.yunke.enterprise.service.common.performance.DeviceStatus v6_6) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:BatteryStateListener", "updateStatus cause error ", v6_6);
                return;
            }
            if ((v0_7 >= 0) && (v2_2 > 0)) {
                v1_2 = ((int) ((((float) v0_7) * 1120403456) / ((float) v2_2)));
            }
            int v0_6;
            com.yunke.enterprise.service.common.performance.DeviceStatus v6_1 = this.isCharging(p6);
            int v2_0 = 0;
            if (this.sBatteryStatus != null) {
                if (v6_1 == this.sCharging) {
                    v0_6 = 0;
                } else {
                    v0_6 = 1;
                }
            } else {
            }
            int v4 = this.sBatteryLevel;
            if ((v4 < 0) || ((v1_2 >= 0) && (v1_2 != v4))) {
                v2_0 = 1;
            }
            if ((v0_6 != 0) || (v2_0 != 0)) {
                this.sCharging = v6_1;
                if (v1_2 >= 0) {
                    this.sBatteryLevel = v1_2;
                }
                if (v0_6 == 0) {
                    this.sBatteryStatus = com.yunke.enterprise.service.common.performance.DeviceStatus.BATTERY_LEVEL_CHANGED;
                } else {
                    com.yunke.enterprise.service.common.performance.DeviceStatus v6_3;
                    if (v6_1 == null) {
                        v6_3 = com.yunke.enterprise.service.common.performance.DeviceStatus.BATTERY_DISCHARGING;
                    } else {
                        v6_3 = com.yunke.enterprise.service.common.performance.DeviceStatus.BATTERY_CHARGING;
                    }
                    this.sBatteryStatus = v6_3;
                }
                if (v1_2 >= 0) {
                    this.sBatteryStatus.level = v1_2;
                }
                this.onStatusChanged(this.sBatteryStatus);
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public com.yunke.enterprise.service.common.performance.DeviceStatus getStatus()
    {
        if (this.sBatteryStatus == null) {
            this.sBatteryStatus = this.getCurrentStatus();
        }
        return this.sBatteryStatus;
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        if (p4 != null) {
            try {
                com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor:BatteryStateListener", new StringBuilder("onReceive: ").append(p4.getAction()).toString());
                this.updateStatus(p4);
            } catch (Throwable v4_1) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:BatteryStateListener", "onReceive cause error ", v4_1);
            }
            return;
        } else {
            return;
        }
    }

    public void onStatusChanged(com.yunke.enterprise.service.common.performance.DeviceStatus p1)
    {
        return;
    }

    public void register(android.content.Context p2)
    {
        this.register(p2, 1);
        return;
    }

    public void register(android.content.Context p2, boolean p3)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.telephoney.BatteryStateListener$1(this, p2, p3));
        return;
    }

    public void unregister(android.content.Context p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.telephoney.BatteryStateListener$2(this, p2));
        return;
    }
}
