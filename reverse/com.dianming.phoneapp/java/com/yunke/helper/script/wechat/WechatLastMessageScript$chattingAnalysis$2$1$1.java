package com.yunke.helper.script.wechat;
public final class WechatLastMessageScript$chattingAnalysis$2$1$1 extends com.yunke.net.a {
    final synthetic kotlin.coroutines.Continuation a;

    WechatLastMessageScript$chattingAnalysis$2$1$1(kotlin.coroutines.Continuation p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStringDataEntity p4)
    {
        super.onError(p4);
        this.a.resumeWith(kotlin.Result.constructor-impl(new kotlin.Pair(Boolean.FALSE, "提问异常")));
        return;
    }

    public void b(com.yunke.entity.YunkeStringDataEntity p6)
    {
        kotlin.Pair v2_3;
        kotlin.coroutines.Continuation v0_2 = com.yunke.helper.script.Script.a.n();
        String v1 = 0;
        if (p6 == null) {
            v2_3 = 0;
        } else {
            v2_3 = p6.getData();
        }
        Boolean v3_2 = new StringBuilder();
        v3_2.append("----分析---");
        v3_2.append(v2_3);
        com.yunke.util.j.c(v0_2, v3_2.toString());
        kotlin.coroutines.Continuation v0_1 = this.a;
        if (p6 != null) {
            v1 = p6.getData();
        }
        v0_1.resumeWith(kotlin.Result.constructor-impl(new kotlin.Pair(Boolean.TRUE, String.valueOf(v1))));
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStringDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        super.onFailure(p3, p4);
        this.a.resumeWith(kotlin.Result.constructor-impl(new kotlin.Pair(Boolean.FALSE, "网络异常")));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStringDataEntity) p1));
        return;
    }
}
