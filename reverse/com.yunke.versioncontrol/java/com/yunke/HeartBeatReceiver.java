package com.yunke;
public class HeartBeatReceiver extends android.content.BroadcastReceiver {

    public HeartBeatReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        if (p3) {
            boolean v3_1 = p3.getAction();
            if (!android.text.TextUtils.isEmpty(v3_1)) {
                v3_1.getClass();
                if (v3_1.equals("com.yunke.heart.beat")) {
                    com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.watchAsync(p2);
                    return;
                }
            }
        }
        return;
    }
}
