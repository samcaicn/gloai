package com.yunke.helper.ui.newMain.viewModel;
final class WorkBenchViewModel$refreshFrequency$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel c;

    WorkBenchViewModel$refreshFrequency$1(com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel$refreshFrequency$1 v0_1 = new com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel$refreshFrequency$1(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel$refreshFrequency$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.Result$Companion v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Result$Companion v1 = this.a;
        try {
            if (v1 == null) {
                kotlin.ResultKt.throwOnFailure(p4);
                kotlin.Unit v4_1 = com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel.b(this.c);
                this.a = 1;
                if (v4_1.p(this) != v0_0) {
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_0;
                }
            } else {
                if (v1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p4);
                }
            }
        } catch (kotlin.Unit v4_5) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_5));
        }
        return kotlin.Unit.INSTANCE;
    }
}
