package com.yunke.helper.ui.newMain.repository;
public final class TaskStatRepository {
    private static final com.yunke.helper.ui.newMain.repository.TaskStatRepository$Companion a = None;
    public static final int b = 0;
    public static final long c = 20000;

    static TaskStatRepository()
    {
        com.yunke.helper.ui.newMain.repository.TaskStatRepository.a = new com.yunke.helper.ui.newMain.repository.TaskStatRepository$Companion(0);
        return;
    }

    public TaskStatRepository()
    {
        return;
    }

    public final Object a(java.time.LocalDate p5, int p6, int p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.ui.newMain.repository.TaskStatRepository$getNewTask$1 v0_2;
        if (!(p8 instanceof com.yunke.helper.ui.newMain.repository.TaskStatRepository$getNewTask$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.TaskStatRepository$getNewTask$1(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.TaskStatRepository$getNewTask$1) p8);
            Object v1_2 = ((com.yunke.helper.ui.newMain.repository.TaskStatRepository$getNewTask$1) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.TaskStatRepository$getNewTask$1) p8).c = (v1_2 - -2147483648);
            }
        }
        java.util.List v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            java.util.List v8_3 = new com.yunke.helper.ui.newMain.repository.TaskStatRepository$getNewTask$2(p6, p7, p5, 0);
            v0_2.c = 1;
            v8_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v8_3, v0_2);
            if (v8_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        java.util.List v8_4 = ((java.util.List) v8_1);
        if (v8_4 == null) {
            throw new java.io.IOException("任务时间线请求超时");
        } else {
            return v8_4;
        }
    }

    public final Object b(java.time.YearMonth p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskCalendar$1 v0_2;
        if (!(p6 instanceof com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskCalendar$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskCalendar$1(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskCalendar$1) p6);
            Object v1_2 = ((com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskCalendar$1) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskCalendar$1) p6).c = (v1_2 - -2147483648);
            }
        }
        java.util.Set v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            java.util.Set v6_3 = new com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskCalendar$2(p5, 0);
            v0_2.c = 1;
            v6_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v6_3, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        java.util.Set v6_5 = ((java.util.Set) v6_1);
        if (v6_5 != null) {
            return v6_5;
        } else {
            return kotlin.collections.SetsKt.emptySet();
        }
    }

    public final Object c(int p5, int p6, int p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskStatList$1 v0_2;
        if (!(p8 instanceof com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskStatList$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskStatList$1(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskStatList$1) p8);
            Object v1_2 = ((com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskStatList$1) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskStatList$1) p8).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.common.net.entity.TaskStatListEntity v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.common.net.entity.TaskStatListEntity v8_3 = new com.yunke.helper.ui.newMain.repository.TaskStatRepository$getTaskStatList$2(p5, p6, p7, 0);
            v0_2.c = 1;
            v8_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v8_3, v0_2);
            if (v8_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        com.yunke.common.net.entity.TaskStatListEntity v8_4 = ((com.yunke.common.net.entity.TaskStatListEntity) v8_1);
        if (v8_4 == null) {
            throw new java.io.IOException("任务列表请求超时");
        } else {
            return v8_4;
        }
    }
}
