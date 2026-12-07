package com.yunke.home.business.schedule;
public final class MainProcessScheduleCoordinator implements k2.a {
    public static final com.yunke.home.business.schedule.MainProcessScheduleCoordinator a;
    public static final java.util.concurrent.atomic.AtomicBoolean b;
    public static final java.util.concurrent.atomic.AtomicBoolean c;
    public static com.yunke.home.business.download.TaskDownloadManager d;
    public static com.yunke.home.business.alarm.LiveAlarmManager e;
    public static com.yunke.home.business.schedule.ScheduleRepository f;
    public static com.yunke.home.business.report.EndLiveDataReportService g;

    static MainProcessScheduleCoordinator()
    {
        com.yunke.home.business.schedule.MainProcessScheduleCoordinator.a = new com.yunke.home.business.schedule.MainProcessScheduleCoordinator();
        com.yunke.home.business.schedule.MainProcessScheduleCoordinator.b = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.home.business.schedule.MainProcessScheduleCoordinator.c = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    private MainProcessScheduleCoordinator()
    {
        return;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean d()
    {
        return com.yunke.home.business.schedule.MainProcessScheduleCoordinator.c;
    }

    public void a(boolean p1)
    {
        com.yunke.home.business.schedule.MainProcessScheduleCoordinator.c.set(p1);
        return;
    }

    public void b()
    {
        if (com.yunke.home.business.schedule.MainProcessScheduleCoordinator.b.get()) {
            int v0_2 = com.yunke.home.business.schedule.MainProcessScheduleCoordinator.e;
            if (v0_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveAlarmManager");
                v0_2 = 0;
            }
            v0_2.s();
            return;
        } else {
            return;
        }
    }

    public Object c(boolean p5, kotlin.coroutines.c p6)
    {
        com.yunke.home.business.schedule.MainProcessScheduleCoordinator$getPreLiveInfoList$1 v0_2;
        if (!(p6 instanceof com.yunke.home.business.schedule.MainProcessScheduleCoordinator$getPreLiveInfoList$1)) {
            v0_2 = new com.yunke.home.business.schedule.MainProcessScheduleCoordinator$getPreLiveInfoList$1(this, p6);
        } else {
            v0_2 = ((com.yunke.home.business.schedule.MainProcessScheduleCoordinator$getPreLiveInfoList$1) p6);
            int v1_2 = ((com.yunke.home.business.schedule.MainProcessScheduleCoordinator$getPreLiveInfoList$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.business.schedule.MainProcessScheduleCoordinator$getPreLiveInfoList$1) p6).label = (v1_2 - -2147483648);
            }
        }
        java.util.List v4_1 = v0_2.result;
        String v6_1 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = v0_2.label;
        try {
            if (v1_1 == 0) {
                kotlin.e.b(v4_1);
                if (com.yunke.home.business.schedule.MainProcessScheduleCoordinator.b.get()) {
                    java.util.List v4_4 = com.yunke.home.business.schedule.MainProcessScheduleCoordinator.f;
                    if (v4_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("scheduleRepository");
                        v4_4 = 0;
                    }
                    v0_2.Z$0 = p5;
                    v0_2.label = 1;
                    v4_1 = v4_4.c(p5, v0_2);
                    if (v4_1 == v6_1) {
                        return v6_1;
                    }
                } else {
                    return 0;
                }
            } else {
                if (v1_1 != 1) {
                    java.util.List v4_6 = new IllegalStateException;
                    v4_6("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_6;
                } else {
                    p5 = v0_2.Z$0;
                    kotlin.e.b(v4_1);
                }
            }
        } catch (java.util.List v4_7) {
            timber.log.Timber.a.v("MainProcessSchedule").s(v4_7);
            return 0;
        }
        if (p5 != null) {
            com.yunke.home.business.schedule.MainProcessScheduleCoordinator.a.f();
        }
        return ((java.util.List) v4_1);
    }

    public void e(android.app.Application p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "application");
        if (com.yunke.home.business.schedule.MainProcessScheduleCoordinator.b.compareAndSet(0, 1)) {
            String v6;
            timber.log.Timber$b v10_14 = new com.yunke.home.business.schedule.ScheduleRepository;
            String v2 = 0;
            v10_14(0, 1, 0);
            com.yunke.home.business.schedule.MainProcessScheduleCoordinator.f = v10_14;
            timber.log.Timber$b v10_1 = new com.yunke.home.business.download.TaskDownloadManager;
            v10_1(com.yunke.home.business.schedule.MainProcessScheduleCoordinator$init$1.INSTANCE, com.yunke.home.business.schedule.MainProcessScheduleCoordinator$init$2.INSTANCE);
            com.yunke.home.business.schedule.MainProcessScheduleCoordinator.d = v10_1;
            timber.log.Timber$b v10_2 = com.yunke.home.business.schedule.MainProcessScheduleCoordinator.f;
            if (v10_2 != null) {
                v6 = v10_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("scheduleRepository");
                v6 = 0;
            }
            com.yunke.home.business.download.TaskDownloadManager v7;
            timber.log.Timber$b v10_5 = com.yunke.home.business.schedule.MainProcessScheduleCoordinator.d;
            if (v10_5 != null) {
                v7 = v10_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskDownloadManager");
                v7 = 0;
            }
            com.yunke.home.business.schedule.MainProcessScheduleCoordinator.e = new com.yunke.home.business.alarm.LiveAlarmManager(p11, v6, v7, com.yunke.home.business.schedule.MainProcessScheduleCoordinator$init$3.INSTANCE, new com.yunke.home.business.schedule.MainProcessScheduleCoordinator$init$4(p11));
            timber.log.Timber$b v10_6 = com.yunke.home.business.schedule.MainProcessScheduleCoordinator.d;
            if (v10_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskDownloadManager");
                v10_6 = 0;
            }
            v10_6.e();
            timber.log.Timber$b v10_7 = com.yunke.home.business.schedule.MainProcessScheduleCoordinator.e;
            if (v10_7 != null) {
                v2 = v10_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveAlarmManager");
            }
            v2.y();
            timber.log.Timber$b v10_9 = new com.yunke.home.business.report.EndLiveDataReportService;
            v10_9();
            com.yunke.home.business.schedule.MainProcessScheduleCoordinator.g = v10_9;
            v10_9.e();
            timber.log.Timber$b v10_10 = new com.yunke.home.business.schedule.MainProcessScheduleCoordinator$a;
            v10_10();
            p11.registerReceiver(v10_10, new android.content.IntentFilter("com.yunke.director.action.REFRESH_REMOTE_TASK"));
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.v("MainProcessSchedule").k("initialized", v0_1);
        }
        return;
    }

    public void f()
    {
        if (com.yunke.home.business.schedule.MainProcessScheduleCoordinator.b.get()) {
            int v0_2 = com.yunke.home.business.schedule.MainProcessScheduleCoordinator.e;
            if (v0_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveAlarmManager");
                v0_2 = 0;
            }
            v0_2.u();
            return;
        } else {
            return;
        }
    }
}
