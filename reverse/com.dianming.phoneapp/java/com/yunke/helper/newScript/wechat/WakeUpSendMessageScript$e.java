package com.yunke.helper.newScript.wechat;
final class WakeUpSendMessageScript$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.helper.newScript.wechat.WakeUpSendMessageScript b;

    WakeUpSendMessageScript$e(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$e(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$e) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        int v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            com.yunke.helper.newScript.wechat.WakeUpSendMessageScript v11_6 = this.b;
            String v1_1 = com.yunke.helper.newScript.wechat.WakeUpSendMessageScript.T(v11_6);
            com.yunke.helper.newScript.core.LoopBatch v4_1 = com.yunke.helper.newScript.wechat.WakeUpSendMessageScript.R(this.b);
            this.a = 1;
            p11 = com.yunke.helper.newScript.wechat.WakeUpSendMessageScript.Q(v11_6, v1_1, v4_1, 50, this);
            if (p11 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
            }
        }
        int v6;
        if (((java.util.List) p11).size() != 50) {
            v6 = 0;
        } else {
            v6 = 1;
        }
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript v11_5 = this.b;
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript.a0(v11_5, (com.yunke.helper.newScript.wechat.WakeUpSendMessageScript.R(v11_5) + 1));
        return new com.yunke.helper.newScript.core.LoopBatch(((java.util.List) p11), v6, 0, 4, 0);
    }
}
