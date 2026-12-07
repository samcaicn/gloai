package com.yunke.repository.net.util;
final class FlowKtxKt$launchFlow$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 $startCallback;
    int label;

    FlowKtxKt$launchFlow$2(kotlin.jvm.functions.Function0 p1, kotlin.coroutines.Continuation p2)
    {
        this.$startCallback = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.repository.net.util.FlowKtxKt$launchFlow$2(this.$startCallback, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.FlowCollector) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.FlowCollector p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.repository.net.util.FlowKtxKt$launchFlow$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            kotlin.Unit v2_4 = this.$startCallback;
            if (v2_4 != null) {
                v2_4.invoke();
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
