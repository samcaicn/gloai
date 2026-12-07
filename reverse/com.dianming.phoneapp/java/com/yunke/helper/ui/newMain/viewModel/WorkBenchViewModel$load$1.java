package com.yunke.helper.ui.newMain.viewModel;
final class WorkBenchViewModel$load$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel c;

    WorkBenchViewModel$load$1(com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel$load$1 v0_1 = new com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel$load$1(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel$load$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.Unit v6_9;
        Throwable v0_2;
        Throwable v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v1_4 = this.a;
        try {
            if (v1_4 == null) {
                kotlin.ResultKt.throwOnFailure(p6);
                kotlin.Unit v6_1 = com.yunke.common.utils.b0.h("KEY_NEW_FUNCTION_SETTING", "");
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel.a(this.c))) {
                    com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel.d(this.c, v6_1);
                    kotlin.Unit v6_3 = com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel.c(this.c);
                    try {
                        java.util.List v1_6 = com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel.b(this.c);
                        this.b = v6_3;
                        this.a = 1;
                        java.util.List v1_7 = v1_6.k(this);
                    } catch (Throwable v0_1) {
                        v0_2 = v6_3;
                        kotlin.Unit v6_4 = v0_1;
                        v6_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_4));
                    }
                    if (v1_7 != v0_0) {
                        v0_2 = v6_3;
                        p6 = v1_7;
                        v6_9 = kotlin.Result.constructor-impl(((java.util.List) p6));
                    } else {
                        return v0_0;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v1_4 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_2 = ((kotlinx.coroutines.flow.MutableStateFlow) this.b);
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        } catch (kotlin.Unit v6_4) {
        }
        java.util.List v1_8 = kotlin.collections.CollectionsKt.emptyList();
        if (kotlin.Result.isFailure-impl(v6_9)) {
            v6_9 = v1_8;
        }
        v0_2.setValue(v6_9);
        return kotlin.Unit.INSTANCE;
    }
}
