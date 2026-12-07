package com.yunke.helper.ui.newMain.viewModel;
final class NewHomeViewModel$loadSummary$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel b;

    NewHomeViewModel$loadSummary$2(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$loadSummary$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$loadSummary$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p15)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(p15);
                kotlin.Unit v15_13 = com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel.d(this.b);
                this.a = 1;
                p15 = v15_13.a(this);
                if (p15 != v0_0) {
                    kotlin.Unit v15_7 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.TodayAchievementSummaryEntity) p15));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p15);
                }
            }
        } catch (String v0_7) {
            v15_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_7));
        } catch (String v0_6) {
            throw v0_6;
        } catch (String v0_5) {
            v15_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5));
        }
        if (kotlin.Result.isSuccess-impl(v15_7)) {
            String v1_4 = ((com.yunke.common.net.entity.TodayAchievementSummaryEntity) v15_7);
            String v0_9 = com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel.e(this.b);
            do {
                int v6_3;
                boolean v3_0 = v0_9.getValue();
                com.yunke.helper.ui.newMain.model.HomeHeaderUiState v4_1 = ((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) v3_0);
                int v5_1 = new Integer[3];
                v5_1[0] = kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_4.getTodayCompletedTaskCount());
                int v6_2 = v4_1.n();
                if (1 > kotlin.collections.CollectionsKt.getLastIndex(v6_2)) {
                    v6_3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                } else {
                    v6_3 = v6_2.get(1);
                }
                int v6_5;
                v5_1[1] = v6_3;
                int v6_4 = v4_1.n();
                if (2 > kotlin.collections.CollectionsKt.getLastIndex(v6_4)) {
                    v6_5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                } else {
                    v6_5 = v6_4.get(2);
                }
                v5_1[2] = v6_5;
            } while(!v0_9.compareAndSet(v3_0, com.yunke.helper.ui.newMain.model.HomeHeaderUiState.i(v4_1, 0, 0, 0, 0, kotlin.collections.CollectionsKt.listOf(v5_1), 0, 0, 111, 0)));
        }
        kotlin.Unit v15_14 = kotlin.Result.exceptionOrNull-impl(v15_7);
        if (v15_14 != null) {
            String v0_2 = new StringBuilder();
            v0_2.append("今日成果概览拉取失败，保留旧值：");
            v0_2.append(v15_14);
            com.yunke.util.j.a("NewHomeViewModel", v0_2.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
