package com.yunke.helper.ui.newMain.repository;
final class TaskStatRepository$getTaskCalendar$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic java.time.YearMonth c;

    TaskStatRepository$getTaskCalendar$2(java.time.YearMonth p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskCalendar$2 v0_1 = new com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskCalendar$2(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskCalendar$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        java.util.ArrayList v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.time.LocalDate v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            java.util.Set v10_5 = ((kotlinx.coroutines.CoroutineScope) this.b);
            java.time.LocalDate v1_8 = com.yunke.common.net.d.with();
            String v3_1 = new com.yunke.common.net.request.CalendarDateBody();
            String v4_1 = this.c.getYear();
            int v5_1 = this.c.getMonthValue();
            int v6_1 = new StringBuilder();
            v6_1.append(v4_1);
            v6_1.append("-");
            v6_1.append(v5_1);
            v6_1.append("-01");
            String v3_2 = v3_1.startDate(v6_1.toString());
            int v5_5 = this.c.getYear();
            int v6_3 = this.c.getMonthValue();
            int v7_1 = this.c.lengthOfMonth();
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append(v5_5);
            v8_1.append("-");
            v8_1.append(v6_3);
            v8_1.append("-");
            v8_1.append(v7_1);
            java.time.LocalDate v1_3 = v1_8.V(v3_2.endDate(v8_1.toString()));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "with()\n                .…h()}\"),\n                )");
            this.b = v10_5;
            this.a = 1;
            p10 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v1_3, this);
            if (p10 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
            }
        }
        java.util.Set v10_6 = ((com.yunke.entity.YunkeDataListEntity) p10).getData();
        if (v10_6 == null) {
            v10_6 = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.ArrayList v0_4 = new java.util.ArrayList();
        java.util.Set v10_7 = v10_6.iterator();
        while (v10_7.hasNext()) {
            try {
                java.time.LocalDate v1_0 = kotlin.Result.constructor-impl(java.time.LocalDate.parse(((com.yunke.common.net.entity.TaskCalendarEntity) v10_7.next()).getDate()));
            } catch (java.time.LocalDate v1_10) {
                v1_0 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_10));
            }
            if (kotlin.Result.isFailure-impl(v1_0)) {
                v1_0 = 0;
            }
            java.time.LocalDate v1_1 = ((java.time.LocalDate) v1_0);
            if (v1_1 != null) {
                v0_4.add(v1_1);
            }
        }
        return kotlin.collections.CollectionsKt.toSet(v0_4);
    }
}
