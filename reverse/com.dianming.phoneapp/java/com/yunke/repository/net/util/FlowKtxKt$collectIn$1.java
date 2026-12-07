package com.yunke.repository.net.util;
final class FlowKtxKt$collectIn$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic androidx.lifecycle.LifecycleOwner $lifecycleOwner;
    final synthetic kotlin.jvm.functions.Function1 $listenerBuilder;
    final synthetic androidx.lifecycle.Lifecycle$State $minActiveState;
    final synthetic kotlinx.coroutines.flow.Flow $this_collectIn;
    int label;

    FlowKtxKt$collectIn$1(kotlinx.coroutines.flow.Flow p1, androidx.lifecycle.LifecycleOwner p2, androidx.lifecycle.Lifecycle$State p3, kotlin.jvm.functions.Function1 p4, kotlin.coroutines.Continuation p5)
    {
        this.$this_collectIn = p1;
        this.$lifecycleOwner = p2;
        this.$minActiveState = p3;
        this.$listenerBuilder = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.repository.net.util.FlowKtxKt$collectIn$1(this.$this_collectIn, this.$lifecycleOwner, this.$minActiveState, this.$listenerBuilder, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.repository.net.util.FlowKtxKt$collectIn$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.net.util.FlowKtxKt$collectIn$1$1 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            kotlin.Unit v5_6 = this.$this_collectIn;
            com.yunke.repository.net.util.FlowKtxKt$collectIn$1$1 v1_4 = this.$lifecycleOwner.getLifecycle();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "lifecycleOwner.lifecycle");
            kotlin.Unit v5_1 = androidx.lifecycle.FlowExtKt.flowWithLifecycle(v5_6, v1_4, this.$minActiveState);
            com.yunke.repository.net.util.FlowKtxKt$collectIn$1$1 v1_1 = new com.yunke.repository.net.util.FlowKtxKt$collectIn$1$1(this.$listenerBuilder);
            this.label = 1;
            if (v5_1.collect(v1_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
