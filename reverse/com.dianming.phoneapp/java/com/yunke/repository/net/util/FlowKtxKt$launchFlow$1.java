package com.yunke.repository.net.util;
final class FlowKtxKt$launchFlow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function1 $requestBlock;
    private synthetic Object L$0;
    int label;

    FlowKtxKt$launchFlow$1(kotlin.jvm.functions.Function1 p1, kotlin.coroutines.Continuation p2)
    {
        this.$requestBlock = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.repository.net.util.FlowKtxKt$launchFlow$1 v0_1 = new com.yunke.repository.net.util.FlowKtxKt$launchFlow$1(this.$requestBlock, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.FlowCollector) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.FlowCollector p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.repository.net.util.FlowKtxKt$launchFlow$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlinx.coroutines.flow.FlowCollector v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.flow.FlowCollector v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            v1_1 = ((kotlinx.coroutines.flow.FlowCollector) this.L$0);
            kotlin.Unit v5_1 = this.$requestBlock;
            this.L$0 = v1_1;
            this.label = 1;
            p5 = v5_1.invoke(this);
            if (p5 != v0_0) {
                this.L$0 = 0;
                this.label = 2;
                if (v1_1.emit(p5, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_2 == 1) {
                v1_1 = ((kotlinx.coroutines.flow.FlowCollector) this.L$0);
                kotlin.ResultKt.throwOnFailure(p5);
            } else {
                if (v1_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p5);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
