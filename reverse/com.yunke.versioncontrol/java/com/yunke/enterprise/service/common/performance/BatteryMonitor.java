package com.yunke.enterprise.service.common.performance;
public class BatteryMonitor {
    private static final String TAG = "BatteryMonitor";
    private final android.content.BroadcastReceiver batteryReceiver;
    private boolean isMonitoring;
    private final android.content.Context mContext;

    public BatteryMonitor(android.content.Context p2)
    {
        this.isMonitoring = 0;
        this.batteryReceiver = new com.yunke.enterprise.service.common.performance.BatteryMonitor$1(this);
        this.mContext = p2.getApplicationContext();
        return;
    }

    public static bridge synthetic boolean a(com.yunke.enterprise.service.common.performance.BatteryMonitor p0, android.content.Intent p1)
    {
        return p0.isCharging(p1);
    }

    public static bridge synthetic void b(com.yunke.enterprise.service.common.performance.BatteryMonitor p0, float p1, boolean p2)
    {
        p0.onBatteryChanged(p1, p2);
        return;
    }

    private boolean isCharging(android.content.Intent p3)
    {
        int v3_2 = p3.getIntExtra("status", -1);
        if ((v3_2 != 2) && (v3_2 != 5)) {
            return 0;
        } else {
            return 1;
        }
    }

    private void onBatteryChanged(float p3, boolean p4)
    {
        StringBuilder v0_1 = new StringBuilder("onBatteryChanged isCharging: ");
        v0_1.append(p4);
        v0_1.append(" percentage: ");
        v0_1.append(p3);
        com.elvishew.xlog.XLog$Log.i("BatteryMonitor", v0_1.toString());
        return;
    }

    public boolean isMonitoring()
    {
        return this.isMonitoring;
    }

    public void startMonitoring()
    {
        if (!this.isMonitoring) {
            int v0_3 = new android.content.IntentFilter();
            v0_3.addAction("android.intent.action.BATTERY_CHANGED");
            v0_3.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            v0_3.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
            this.mContext.registerReceiver(this.batteryReceiver, v0_3);
            this.isMonitoring = 1;
        }
        return;
    }

    public void stopMonitoring()
    {
        if (this.isMonitoring) {
            this.mContext.unregisterReceiver(this.batteryReceiver);
            this.isMonitoring = 0;
        }
        return;
    }
}
