package com.yunke.helper.ui.newMain.repository;
public final class HomeSummaryRepository {
    public static final int a;

    static HomeSummaryRepository()
    {
        return;
    }

    public HomeSummaryRepository()
    {
        return;
    }

    public final Object a(kotlin.coroutines.Continuation p7)
    {
        com.yunke.common.net.entity.TodayAchievementSummaryEntity v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayAchievementSummary$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayAchievementSummary$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayAchievementSummary$1) p7);
            int v1_2 = ((com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayAchievementSummary$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayAchievementSummary$1) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.common.net.entity.TodayAchievementSummaryEntity v7_1 = v0_2.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.common.net.entity.TodayAchievementSummaryEntity v7_3 = com.yunke.common.net.d.with().X(new com.yunke.common.net.request.EmptyBody());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "with().getTodayAchievementSummary(EmptyBody())");
            v0_2.c = 1;
            v7_1 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v7_3, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.common.net.entity.TodayAchievementSummaryEntity v7_8 = ((com.yunke.common.net.entity.TodayAchievementSummaryEntity) ((com.yunke.entity.YunkeDataEntity) v7_1).getData());
        if (v7_8 != null) {
            return v7_8;
        } else {
            return new com.yunke.common.net.entity.TodayAchievementSummaryEntity(0, 0, 0, 7, 0);
        }
    }

    public final Object b(kotlin.coroutines.Continuation p11)
    {
        long v0_2;
        if (!(p11 instanceof com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayReachSummary$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayReachSummary$1(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayReachSummary$1) p11);
            long v1_2 = ((com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayReachSummary$1) p11).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayReachSummary$1) p11).c = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v11_1 = v0_2.a;
        long v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            java.util.Iterator v11_3 = com.yunke.common.net.d.y().b(new com.yunke.common.net.request.TodayAccountsBody(0, 0, 3, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_3, "witchQuarkus().todayAccounts(TodayAccountsBody())");
            v0_2.c = 1;
            v11_1 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v11_3, v0_2);
            if (v11_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v11_1);
            }
        }
        java.util.Iterator v11_7 = ((com.yunke.entity.YunkeDataListEntity) v11_1).getData();
        if (v11_7 == null) {
            v11_7 = kotlin.collections.CollectionsKt.emptyList();
        }
        long v0_5 = kotlin.collections.CollectionsKt.filterNotNull(v11_7).iterator();
        long v4_1 = 0;
        while (v0_5.hasNext()) {
            v4_1 += ((com.yunke.common.net.entity.TodayAccountEntity) v0_5.next()).getPendingReachCount();
        }
        long v0_7 = kotlin.collections.CollectionsKt.filterNotNull(v11_7).iterator();
        long v6_0 = 0;
        while (v0_7.hasNext()) {
            v6_0 += ((com.yunke.common.net.entity.TodayAccountEntity) v0_7.next()).getCommunicateCount();
        }
        java.util.Iterator v11_9 = kotlin.collections.CollectionsKt.filterNotNull(v11_7).iterator();
        long v8_0 = 0;
        while (v11_9.hasNext()) {
            v8_0 += ((com.yunke.common.net.entity.TodayAccountEntity) v11_9.next()).getNewFriendCount();
        }
        return new com.yunke.helper.ui.newMain.repository.TodayReachSummary(v4_1, v6_0, v8_0);
    }

    public final Object c(kotlin.coroutines.Continuation p8)
    {
        com.yunke.common.net.entity.TodayTaskSummaryEntity v0_2;
        if (!(p8 instanceof com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayTaskSummary$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayTaskSummary$1(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayTaskSummary$1) p8);
            int v1_2 = ((com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayTaskSummary$1) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.HomeSummaryRepository$getTodayTaskSummary$1) p8).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.common.net.entity.TodayTaskSummaryEntity v8_1 = v0_2.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.common.net.entity.TodayTaskSummaryEntity v8_3 = com.yunke.common.net.d.with().e1();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "with().getTodayTaskSummary()");
            v0_2.c = 1;
            v8_1 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v8_3, v0_2);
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
        com.yunke.common.net.entity.TodayTaskSummaryEntity v8_8 = ((com.yunke.common.net.entity.TodayTaskSummaryEntity) ((com.yunke.entity.YunkeDataEntity) v8_1).getData());
        if (v8_8 != null) {
            return v8_8;
        } else {
            return new com.yunke.common.net.entity.TodayTaskSummaryEntity(0, 0, 0, 0, 15, 0);
        }
    }
}
