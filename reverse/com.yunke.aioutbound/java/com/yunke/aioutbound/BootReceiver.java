package com.yunke.aioutbound;
public final class BootReceiver extends android.content.BroadcastReceiver {

    public BootReceiver()
    {
        return;
    }

    public final void onReceive(android.content.Context p1, android.content.Intent p2)
    {
        if (p2 == null) {
            this = 0;
        } else {
            this = p2.getAction();
        }
        ec4.w("onReceive:", this, "BootReceiver");
        return;
    }
}
