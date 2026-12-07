package com.yunke.repository.net.util;
final class FlowKtxKt$launchFlow$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3 {
    final synthetic kotlin.jvm.functions.Function0 $completeCallback;
    int label;

    FlowKtxKt$launchFlow$3(kotlin.jvm.functions.Function0 p1, kotlin.coroutines.Continuation p2)
    {
        this.$completeCallback = p1;
        super(3, p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.invoke(((kotlinx.coroutines.flow.FlowCollector) p1), ((Throwable) p2), ((kotlin.coroutines.Continuation) p3));
    }

    public final Object invoke(kotlinx.coroutines.flow.FlowCollector p1, Throwable p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.repository.net.util.FlowKtxKt$launchFlow$3(this.$completeCallback, p3).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            kotlin.Unit v2_4 = this.$completeCallback;
            if (v2_4 != null) {
                v2_4.invoke();
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
