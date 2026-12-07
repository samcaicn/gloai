package com.yunke.live.business.upgrade;
public final class UpgradeService {
    public static final com.yunke.live.business.upgrade.UpgradeService a;

    static UpgradeService()
    {
        com.yunke.live.business.upgrade.UpgradeService.a = new com.yunke.live.business.upgrade.UpgradeService();
        return;
    }

    private UpgradeService()
    {
        return;
    }

    public final Object a(android.content.Context p7, kotlin.coroutines.c p8)
    {
        Object[] v0_5;
        if (!(p8 instanceof com.yunke.live.business.upgrade.UpgradeService$startScheduleWork$1)) {
            v0_5 = new com.yunke.live.business.upgrade.UpgradeService$startScheduleWork$1(this, p8);
        } else {
            v0_5 = ((com.yunke.live.business.upgrade.UpgradeService$startScheduleWork$1) p8);
            String v1_3 = ((com.yunke.live.business.upgrade.UpgradeService$startScheduleWork$1) p8).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.upgrade.UpgradeService$startScheduleWork$1) p8).label = (v1_3 - -2147483648);
            }
        }
        kotlin.l v6_6;
        String v8_3 = v0_5.result;
        String v1_2 = kotlin.coroutines.intrinsics.a.e();
        Class v2_1 = v0_5.label;
        if (v2_1 == null) {
            kotlin.e.b(v8_3);
            v0_5.L$0 = p7;
            v0_5.label = 1;
            if (this.b(p7, v0_5) != v1_2) {
                v0_5.L$0 = p7;
                v0_5.label = 2;
                if (kotlinx.coroutines.DelayKt.b(2000, v0_5) != v1_2) {
                    v6_6 = p7;
                } else {
                    return v1_2;
                }
            }
        } else {
            if (v2_1 == 1) {
                p7 = ((android.content.Context) v0_5.L$0);
                kotlin.e.b(v8_3);
            } else {
                if (v2_1 != 2) {
                    kotlin.l v6_7 = new IllegalStateException;
                    v6_7("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_7;
                } else {
                    v6_6 = ((android.content.Context) v0_5.L$0);
                    kotlin.e.b(v8_3);
                }
            }
        }
        String v8_6 = new androidx.work.Constraints$Builder().build();
        Object[] v0_8 = new kotlin.Pair[] {kotlin.f.a("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", v6_6.getPackageName()), kotlin.f.a("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", androidx.work.multiprocess.RemoteWorkerService.getName())});
        String v1_8 = new androidx.work.Data$Builder();
        Class v2_0 = 0;
        while (v2_0 < 2) {
            Object v4_0 = v0_8[v2_0];
            v1_8.put(((String) v4_0.getFirst()), v4_0.getSecond());
            v2_0++;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8.build(), "dataBuilder.build()");
        Object[] v0_10 = java.util.concurrent.TimeUnit.MINUTES;
        androidx.work.WorkManager.getInstance(v6_6).enqueue(((androidx.work.PeriodicWorkRequest) ((androidx.work.PeriodicWorkRequest$Builder) ((androidx.work.PeriodicWorkRequest$Builder) ((androidx.work.PeriodicWorkRequest$Builder) new androidx.work.PeriodicWorkRequest$Builder(com.yunke.live.business.upgrade.CheckUpdateWorker, 40, v0_10).setInitialDelay(40, v0_10)).setConstraints(v8_6)).addTag("check_upgrade")).build()));
        kotlin.l v6_10 = timber.log.Timber.a;
        Object[] v0_15 = new Object[0];
        v6_10.k("startScheduleWork", v0_15);
        String v8_14 = com.android.lib.base.utils.a.h();
        Object[] v0_1 = new StringBuilder();
        v0_1.append("isAppForeground: ");
        v0_1.append(v8_14);
        Object[] v0_2 = new Object[0];
        v6_10.k(v0_1.toString(), v0_2);
        return kotlin.l.a;
    }

    public final Object b(android.content.Context p3, kotlin.coroutines.c p4)
    {
        String v0_1 = new Object[0];
        timber.log.Timber.a.k("stopScheduleWork", v0_1);
        try {
            androidx.work.WorkManager.getInstance(p3).cancelAllWorkByTag("check_upgrade");
        } catch (kotlin.l v2_3) {
            Object[] v4_1 = new Object[0];
            timber.log.Timber.a.t(v2_3, "停止定时检查更新任务失败", v4_1);
        }
        return kotlin.l.a;
    }
}
