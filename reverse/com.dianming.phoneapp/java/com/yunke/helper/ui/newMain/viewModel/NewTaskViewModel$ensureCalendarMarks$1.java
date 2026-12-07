package com.yunke.helper.ui.newMain.viewModel;
final class NewTaskViewModel$ensureCalendarMarks$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel c;
    final synthetic java.time.YearMonth d;

    NewTaskViewModel$ensureCalendarMarks$1(com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel p1, java.time.YearMonth p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel$ensureCalendarMarks$1 v0_1 = new com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel$ensureCalendarMarks$1(this.c, this.d, p5);
        v0_1.b = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel$ensureCalendarMarks$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p18)
    {
        com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel v2_1;
        kotlin.Unit v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel v2_3 = this.a;
        try {
            if (v2_3 == null) {
                kotlin.ResultKt.throwOnFailure(p18);
                com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState v4_0 = this.d;
                com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel v2_0 = com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel.c(this.c);
                this.a = 1;
                v2_1 = v2_0.b(v4_0, this);
                if (v2_1 != v0_0) {
                    kotlin.Unit v0_5 = kotlin.Result.constructor-impl(((java.util.Set) v2_1));
                } else {
                    return v0_0;
                }
            } else {
                if (v2_3 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p18);
                    v2_1 = p18;
                }
            }
        } catch (kotlin.Unit v0_3) {
            v0_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_3));
        }
        com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel v2_5 = this.c;
        if (kotlin.Result.isSuccess-impl(v0_5)) {
            com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel.a(v2_5).put(this.d, ((java.util.Set) v0_5));
            kotlin.Unit v0_7 = com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel.d(v2_5);
            do {
                boolean v3_2 = v0_7.getValue();
            } while(!v0_7.compareAndSet(v3_2, com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState.l(((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) v3_2), 0, 0, 0, 0, 0, 0, 0, 0, 0, kotlin.collections.CollectionsKt.toSet(kotlin.collections.CollectionsKt.flatten(com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel.a(v2_5).values())), 511, 0)));
        }
        return kotlin.Unit.INSTANCE;
    }
}
