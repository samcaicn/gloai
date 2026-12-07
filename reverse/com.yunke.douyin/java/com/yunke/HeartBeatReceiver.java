package com.yunke;
public class HeartBeatReceiver extends android.content.BroadcastReceiver {
    private static final String TAG = "HeartBeatReceiver";

    public HeartBeatReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p11, android.content.Intent p12)
    {
        com.elvishew.xlog.XLog$Log.d("HeartBeatReceiver", new StringBuilder("Received broadcast: ").append(p12.getAction()).toString());
        try {
            android.content.Intent v12_2;
            String v2_0 = System.currentTimeMillis();
            long v4_1 = com.android.mydb.util.SharedPreferenceUtil.getSharedPreferencesLong(p11, 0, "beatInfo", "beatTime", 0);
            String v2_2 = (v2_0 - v4_1);
        } catch (Exception v11_1) {
            com.elvishew.xlog.XLog$Log.e("HeartBeatReceiver", new StringBuilder("startForegroundService caught > ").append(v11_1.toString()).toString(), v11_1);
            return;
        }
        if (v2_2 < 3660000) {
            v12_2 = 0;
        } else {
            v12_2 = 1;
        }
        com.elvishew.xlog.XLog$Log.d("HeartBeatReceiver", new StringBuilder("beat check: beatTime=").append(v4_1).append(" delta=").append(v2_2).append("ms(").append((v2_2 / 60000)).append("min) needStart=").append(v12_2).toString());
        if (v12_2 == null) {
            return;
        } else {
            com.elvishew.xlog.XLog$Log.d("HeartBeatReceiver", "beat -> startForegroundService(DouYinService)");
            p11.startForegroundService(new android.content.Intent(p11, com.android.mydb.service.DouYinService));
            return;
        }
    }
}
