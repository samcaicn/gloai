package com.yunke.helper.script.wechat;
public final class WechatSendMoneyScript$getNewMoneyData$2$1 extends com.yunke.net.a {
    final synthetic kotlinx.coroutines.CompletableDeferred a;

    WechatSendMoneyScript$getNewMoneyData$2$1(kotlinx.coroutines.CompletableDeferred p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p4)
    {
        super.onError(p4);
        int v0_2 = com.yunke.helper.script.Script.a.n();
        kotlinx.coroutines.CompletableDeferred v4_3 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("--getNewMoneyData-onError--");
        v1_2.append(v4_3);
        com.yunke.util.j.c(v0_2, v1_2.toString());
        this.a.complete(0);
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p5)
    {
        kotlinx.coroutines.CompletableDeferred v0_3 = com.yunke.helper.script.Script.a.n();
        String v1_2 = com.yunke.util.GsonUtils.a.d(p5);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("--getNewMoneyData-onSuccess--");
        v2_1.append(v1_2);
        com.yunke.util.j.c(v0_3, v2_1.toString());
        if ((p5 == null) || (p5.getData() == null)) {
            this.a.complete(0);
            return;
        } else {
            this.a.complete(p5.getData());
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        super.onFailure(p3, p4);
        kotlinx.coroutines.CompletableDeferred v3_3 = com.yunke.helper.script.Script.a.n();
        int v4_3 = p4.getMessage();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("--getNewMoneyData-onFailure--");
        v0_2.append(v4_3);
        com.yunke.util.j.c(v3_3, v0_2.toString());
        this.a.complete(0);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
