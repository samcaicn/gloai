package com.yunke;
public class HeartBeatReceiver extends android.content.BroadcastReceiver {
    private static final String TAG = "HeartBeatReceiver";

    public HeartBeatReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        com.elvishew.xlog.XLog$Log.d("HeartBeatReceiver", new StringBuilder().append("Received broadcast: ").append(p3.getAction()).toString());
        return;
    }
}
