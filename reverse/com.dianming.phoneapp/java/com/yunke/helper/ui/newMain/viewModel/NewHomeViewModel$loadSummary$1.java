package com.yunke.helper.ui.newMain.viewModel;
final class NewHomeViewModel$loadSummary$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel b;

    NewHomeViewModel$loadSummary$1(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$loadSummary$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$loadSummary$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p15)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p15);
                kotlin.Unit v15_13 = com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel.d(this.b);
                this.a = 1;
                p15 = v15_13.c(this);
                if (p15 != v0_0) {
                    kotlin.Unit v15_7 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.TodayTaskSummaryEntity) p15));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p15);
                }
            }
        } catch (String v0_5) {
            v15_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5));
        } catch (String v0_4) {
            throw v0_4;
        } catch (String v0_3) {
            v15_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_3));
        }
        if (kotlin.Result.isSuccess-impl(v15_7)) {
            String v1_3 = ((com.yunke.common.net.entity.TodayTaskSummaryEntity) v15_7);
            String v0_7 = com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel.e(this.b);
            do {
                int v7_5;
                boolean v3_0 = v0_7.getValue();
                com.yunke.helper.ui.newMain.model.HomeHeaderUiState v4_1 = ((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) v3_0);
                int v6 = v1_3.getTodayDeadlineTaskCount();
                int v5_1 = new Integer[3];
                v5_1[0] = kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_3.getTodayPendingTaskCount());
                v5_1[1] = kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_3.getPendingWakeupFriendCount());
                int v7_4 = v4_1.k();
                if (2 > kotlin.collections.CollectionsKt.getLastIndex(v7_4)) {
                    v7_5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                } else {
                    v7_5 = v7_4.get(2);
                }
                v5_1[2] = v7_5;
            } while(!v0_7.compareAndSet(v3_0, com.yunke.helper.ui.newMain.model.HomeHeaderUiState.i(v4_1, 0, v6, 0, kotlin.collections.CollectionsKt.listOf(v5_1), 0, 0, 0, 117, 0)));
        }
        kotlin.Unit v15_14 = kotlin.Result.exceptionOrNull-impl(v15_7);
        if (v15_14 != null) {
            String v0_9 = new StringBuilder();
            v0_9.append("今日概览拉取失败，保留旧值：");
            v0_9.append(v15_14);
            com.yunke.util.j.a("NewHomeViewModel", v0_9.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
