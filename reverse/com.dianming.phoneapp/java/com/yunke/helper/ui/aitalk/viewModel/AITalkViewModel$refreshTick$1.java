package com.yunke.helper.ui.aitalk.viewModel;
final class AITalkViewModel$refreshTick$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    int b;
    private synthetic Object c;

    AITalkViewModel$refreshTick$1(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$refreshTick$1 v0_1 = new com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$refreshTick$1(p3);
        v0_1.c = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.FlowCollector) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.FlowCollector p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$refreshTick$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        Object v8_3;
        Object v4_1;
        int v1_0;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = this.b;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p8);
            v8_3 = ((kotlinx.coroutines.flow.FlowCollector) this.c);
            v1_0 = 0;
            Object v4_3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_0);
            this.c = v8_3;
            this.a = v1_0;
            this.b = 1;
            if (v8_3.emit(v4_3, this) != v0_0) {
                v4_1 = v8_3;
                this.c = v4_1;
                this.a = v1_0;
                this.b = 2;
                if (kotlinx.coroutines.DelayKt.delay(60000, this) == v0_0) {
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_0 = this.a;
                v4_1 = ((kotlinx.coroutines.flow.FlowCollector) this.c);
                kotlin.ResultKt.throwOnFailure(p8);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_0 = this.a;
                    v4_1 = ((kotlinx.coroutines.flow.FlowCollector) this.c);
                    kotlin.ResultKt.throwOnFailure(p8);
                    v8_3 = v4_1;
                    v1_0++;
                }
            }
        }
        return v0_0;
    }
}
