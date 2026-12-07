package com.yunke.home;
public final class MainProcessReceiver extends android.content.BroadcastReceiver {

    public MainProcessReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        try {
            String v2_1;
            if (p3 == null) {
                v2_1 = 0;
            } else {
                v2_1 = p3.getAction();
            }
        } catch (kotlin.l v1_2) {
            kotlin.Result.constructor-impl(kotlin.e.a(v1_2));
            return;
        }
        Object[] v3_2 = new StringBuilder();
        v3_2.append("onReceive:");
        v3_2.append(v2_1);
        Object[] v3_4 = new Object[0];
        timber.log.Timber.a.a(v3_2.toString(), v3_4);
        kotlin.Result.constructor-impl(kotlin.l.a);
        return;
    }
}
