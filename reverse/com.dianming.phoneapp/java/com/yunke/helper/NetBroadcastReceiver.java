package com.yunke.helper;
public class NetBroadcastReceiver extends android.content.BroadcastReceiver {

    public NetBroadcastReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p1, android.content.Intent p2)
    {
        com.yunke.common.i$a v1_3 = ((android.net.ConnectivityManager) p1.getSystemService("connectivity"));
        if (v1_3 != null) {
            com.yunke.common.i$a v1_4 = v1_3.getActiveNetworkInfo();
            if ((v1_4 != null) && (v1_4.isAvailable())) {
                com.yunke.common.i.c().v();
            }
        }
        return;
    }
}
