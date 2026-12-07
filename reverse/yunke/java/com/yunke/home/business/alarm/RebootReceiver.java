package com.yunke.home.business.alarm;
public final class RebootReceiver extends android.content.BroadcastReceiver {

    public RebootReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        String v2_2;
        timber.log.Timber$b v1_1 = timber.log.Timber.a.v("RebootReceiver");
        if (p3 == null) {
            v2_2 = 0;
        } else {
            v2_2 = p3.getAction();
        }
        Object[] v3_4 = new StringBuilder();
        v3_4.append("home onReceive:");
        v3_4.append(v2_2);
        Object[] v3_2 = new Object[0];
        v1_1.k(v3_4.toString(), v3_2);
        return;
    }
}
