package com.yunke.lib_call.earphone.hub;
public final class EarphoneHubService extends android.app.Service {

    public EarphoneHubService()
    {
        return;
    }

    public final android.os.IBinder onBind(android.content.Intent p3)
    {
        tg1 v3_1;
        if (p3 == null) {
            v3_1 = 0;
        } else {
            v3_1 = p3.getAction();
        }
        ec4.w("服务被绑定 action=", v3_1, "EarphoneHubSvc");
        return nr1.i.i(this).h;
    }

    public final boolean onUnbind(android.content.Intent p4)
    {
        com.yunke.lib_common.util.LogUtil.w("EarphoneHubSvc", "全部客户端已解绑");
        int v3_2 = nr1.i.i(this);
        java.util.Iterator v4_7 = v3_2.d.values();
        v4_7.getClass();
        java.util.Iterator v4_4 = ((Iterable) kotlin.collections.CollectionsKt.toList(((Iterable) v4_7))).iterator();
        while (v4_4.hasNext()) {
            ir1 v1_2 = ((ir1) v4_4.next());
            v1_2.getClass();
            v3_2.i(v1_2, "全部客户端已解绑", 0);
        }
        return 0;
    }
}
