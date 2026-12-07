package com.yunke.helper.script;
final class WechatGetChattingContentScript$chattingAnalysis$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    WechatGetChattingContentScript$chattingAnalysis$2(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.script.WechatGetChattingContentScript$chattingAnalysis$2(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.WechatGetChattingContentScript$chattingAnalysis$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            kotlin.Unit v2_5 = com.yunke.common.net.d.witchNewWxz();
            com.yunke.helper.script.WechatGetChattingContentScript$chattingAnalysis$2$1 v0_1 = com.yunke.helper.script.WechatGetChattingContentScript.a();
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                v0_1 = 0;
            }
            v2_5.B0(v0_1).enqueue(new com.yunke.helper.script.WechatGetChattingContentScript$chattingAnalysis$2$1());
            return kotlin.Unit.INSTANCE;
        }
    }
}
