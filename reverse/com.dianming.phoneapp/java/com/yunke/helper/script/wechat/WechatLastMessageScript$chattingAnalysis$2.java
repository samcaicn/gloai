package com.yunke.helper.script.wechat;
final class WechatLastMessageScript$chattingAnalysis$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody c;

    WechatLastMessageScript$chattingAnalysis$2(com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.wechat.WechatLastMessageScript$chattingAnalysis$2(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatLastMessageScript$chattingAnalysis$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = this.b;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            IllegalStateException v4_5 = this.c;
            this.a = v4_5;
            this.b = 1;
            Object v1_0 = new kotlin.coroutines.SafeContinuation(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(this));
            com.yunke.common.net.d.witchNewWxz().B0(v4_5).enqueue(new com.yunke.helper.script.wechat.WechatLastMessageScript$chattingAnalysis$2$1$1(v1_0));
            IllegalStateException v4_2 = v1_0.getOrThrow();
            if (v4_2 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (v4_2 != v0_0) {
                return v4_2;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
                return p4;
            }
        }
    }
}
