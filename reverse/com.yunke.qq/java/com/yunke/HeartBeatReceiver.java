package com.yunke;
public class HeartBeatReceiver extends android.content.BroadcastReceiver {
    private static final String TAG = "HeartBeatReceiver";

    public HeartBeatReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        com.android.mydb.YunkeThreadManager$ThreadPool v4_2;
        com.yunke.HeartBeatReceiver$1 v0_4 = new StringBuilder("Received broadcast: ");
        if (p4 == null) {
            v4_2 = "null";
        } else {
            v4_2 = p4.getAction();
        }
        v0_4.append(v4_2);
        com.elvishew.xlog.XLog$Log.d("HeartBeatReceiver", v0_4.toString());
        com.android.mydb.YunkeThreadManager.getThreadPool().execute(new com.yunke.HeartBeatReceiver$1(this, p3));
        return;
    }
}
