package com.yunke.helper.script.whatsApp;
public final class WhatsAppMassMessagingScript$updateAddStatus$2 extends com.yunke.net.a {

    WhatsAppMassMessagingScript$updateAddStatus$2()
    {
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p4)
    {
        super.onError(p4);
        String v0_1 = com.yunke.helper.script.Script.a.n();
        String v4_2 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("----WhatsApp--onError--");
        v1_2.append(v4_2);
        com.yunke.util.j.c(v0_1, v1_2.toString());
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p2)
    {
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----WhatsApp--onSuccess");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----WhatsApp--onFailure--");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
