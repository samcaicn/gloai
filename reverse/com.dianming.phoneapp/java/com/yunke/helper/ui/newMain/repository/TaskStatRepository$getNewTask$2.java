package com.yunke.helper.ui.newMain.repository;
final class TaskStatRepository$getNewTask$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic int b;
    final synthetic int c;
    final synthetic java.time.LocalDate d;

    TaskStatRepository$getNewTask$2(int p1, int p2, java.time.LocalDate p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.repository.TaskStatRepository$getNewTask$2(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.repository.TaskStatRepository$getNewTask$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p9);
            java.util.List v9_1 = com.yunke.common.net.d.with();
            String v1_3 = new com.yunke.common.net.request.TaskNewBody().isPageAble(kotlin.coroutines.jvm.internal.Boxing.boxInt(1)).pageNum(kotlin.coroutines.jvm.internal.Boxing.boxInt(this.b)).pageSize(kotlin.coroutines.jvm.internal.Boxing.boxInt(this.c));
            Integer v3_6 = this.d.getYear();
            int v4_1 = this.d.getMonthValue();
            int v5_1 = this.d.getDayOfMonth();
            int v6_1 = new StringBuilder();
            v6_1.append(v3_6);
            v6_1.append("-");
            v6_1.append(v4_1);
            v6_1.append("-");
            v6_1.append(v5_1);
            String v1_4 = v1_3.createTimeStart(v6_1.toString());
            int v4_4 = this.d.getYear();
            int v5_3 = this.d.getMonthValue();
            int v6_3 = this.d.getDayOfMonth();
            StringBuilder v7_1 = new StringBuilder();
            v7_1.append(v4_4);
            v7_1.append("-");
            v7_1.append(v5_3);
            v7_1.append("-");
            v7_1.append(v6_3);
            java.util.List v9_2 = v9_1.b0(v1_4.createTimeEnd(v7_1.toString()).setCompletedExpiredStoppedStatus(kotlin.coroutines.jvm.internal.Boxing.boxInt(1)));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "with()\n                .…tus(1),\n                )");
            this.a = 1;
            p9 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v9_2, this);
            if (p9 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p9);
            }
        }
        java.util.List v9_8;
        java.util.List v9_7 = ((com.yunke.entity.YunkeListEntity) ((com.yunke.entity.YunkeDataEntity) p9).getData());
        if (v9_7 == null) {
            v9_8 = 0;
        } else {
            v9_8 = v9_7.getDataDataList();
        }
        if (v9_8 == null) {
            v9_8 = kotlin.collections.CollectionsKt.emptyList();
        }
        return v9_8;
    }
}
