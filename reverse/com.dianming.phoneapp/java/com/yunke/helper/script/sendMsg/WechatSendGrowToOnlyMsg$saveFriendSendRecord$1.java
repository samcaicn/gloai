package com.yunke.helper.script.sendMsg;
public final class WechatSendGrowToOnlyMsg$saveFriendSendRecord$1 extends com.yunke.net.a {

    WechatSendGrowToOnlyMsg$saveFriendSendRecord$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("----saveFriendSendRecord--onError--");
        v0_2.append(v3_2);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p3)
    {
        String v3_1 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("----saveFriendSendRecord--onSuccess--");
        v0_2.append(v3_1);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        String v2_2 = p3.getMessage();
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append("----saveFriendSendRecord--onFailure--");
        v3_2.append(v2_2);
        com.yunke.util.j.d(v3_2.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
