package com.yunke.helper.script.aggregateChat;
public final class WechatAggregateChat$updateMsgId$2 extends com.yunke.net.a {

    WechatAggregateChat$updateMsgId$2()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeStringDataEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("---updateMsgId---onError--");
        v0_2.append(v3_2);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStringDataEntity p3)
    {
        String v3_1 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("---updateMsgId---onSuccess--");
        v0_2.append(v3_1);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStringDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        String v2_2 = p3.getMessage();
        if (v2_2 == null) {
            v2_2 = "";
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("---updateMsgId---onFailure--");
        v3_1.append(v2_2);
        com.yunke.util.j.d(v3_1.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStringDataEntity) p1));
        return;
    }
}
