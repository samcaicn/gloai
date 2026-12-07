package com.yunke.helper.script.wechat;
final class WechatWindowSearchSendMessageScript$pushLog$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    Object c;
    int d;
    final synthetic com.yunke.common.net.request.AutoReplyMatchingContentBody e;
    final synthetic String f;
    final synthetic Boolean g;

    WechatWindowSearchSendMessageScript$pushLog$2(com.yunke.common.net.request.AutoReplyMatchingContentBody p1, String p2, Boolean p3, kotlin.coroutines.Continuation p4)
    {
        this.e = p1;
        this.f = p2;
        this.g = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$pushLog$2(this.e, this.f, this.g, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$pushLog$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_0 = this.d;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$pushLog$2$1$1 v2_0 = 1;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            Object v7_6 = this.e;
            Object v1_7 = this.f;
            Boolean v3 = this.g;
            this.a = v7_6;
            this.b = v1_7;
            this.c = v3;
            this.d = 1;
            kotlinx.coroutines.CancellableContinuationImpl v4_1 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(this), 1);
            v4_1.initCancellability();
            if (v1_7.length() != 0) {
                v2_0 = 0;
            }
            v7_6.setSendStatus(v2_0);
            v7_6.setSendReason(v1_7);
            Object v1_2 = com.yunke.util.GsonUtils.a.d(v7_6);
            com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$pushLog$2$1$1 v2_2 = new StringBuilder();
            v2_2.append("---准备上传的数据---");
            v2_2.append(v1_2);
            com.yunke.util.j.d(v2_2.toString());
            Object v1_5 = com.yunke.common.net.d.witchNewWxz().P(v7_6);
            v1_5.enqueue(new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$pushLog$2$1$1(v3, v7_6, v4_1));
            v4_1.invokeOnCancellation(new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$pushLog$2$a(v1_5));
            Object v7_3 = v4_1.getResult();
            if (v7_3 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (v7_3 != v0_0) {
                return v7_3;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                String v0 = ((String) this.b);
                kotlin.ResultKt.throwOnFailure(p7);
                return p7;
            }
        }
    }
}
