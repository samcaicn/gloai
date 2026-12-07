package com.yunke.home.business.alarm;
public final class LiveAlarmManager {
    public static final com.yunke.home.business.alarm.LiveAlarmManager$Companion Companion;
    public final android.content.Context a;
    public final com.yunke.home.business.schedule.ScheduleRepository b;
    public final com.yunke.home.business.download.TaskDownloadManager c;
    public final j4.a d;
    public final j4.l e;
    public final java.util.concurrent.atomic.AtomicBoolean f;
    public Long g;
    public String h;
    public kotlinx.coroutines.u1 i;
    public kotlinx.coroutines.u1 j;
    public final kotlin.c k;

    static LiveAlarmManager()
    {
        com.yunke.home.business.alarm.LiveAlarmManager.Companion = new com.yunke.home.business.alarm.LiveAlarmManager$Companion(0);
        return;
    }

    public LiveAlarmManager(android.content.Context p2, com.yunke.home.business.schedule.ScheduleRepository p3, com.yunke.home.business.download.TaskDownloadManager p4, j4.a p5, j4.l p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "scheduleRepository");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskDownloadManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "isPreparingProvider");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "toLiveChecker");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.k = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, com.yunke.home.business.alarm.LiveAlarmManager$partialWakeLock$2.INSTANCE);
        return;
    }

    public static final synthetic void a(com.yunke.home.business.alarm.LiveAlarmManager p0)
    {
        p0.m();
        return;
    }

    public static final synthetic void b(com.yunke.home.business.alarm.LiveAlarmManager p0)
    {
        p0.n();
        return;
    }

    public static final synthetic Object c(com.yunke.home.business.alarm.LiveAlarmManager p0, com.yunke.api.live.model.LiveInfo p1, long p2, kotlin.coroutines.c p4)
    {
        return p0.o(p1, p2, p4);
    }

    public static final synthetic com.yunke.home.business.schedule.ScheduleRepository d(com.yunke.home.business.alarm.LiveAlarmManager p0)
    {
        return p0.b;
    }

    public static final synthetic Object e(com.yunke.home.business.alarm.LiveAlarmManager p0, kotlin.coroutines.c p1)
    {
        return p0.r(p1);
    }

    public static final synthetic Long f(com.yunke.home.business.alarm.LiveAlarmManager p0)
    {
        return p0.g;
    }

    public static final synthetic String g(com.yunke.home.business.alarm.LiveAlarmManager p0)
    {
        return p0.h;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean h(com.yunke.home.business.alarm.LiveAlarmManager p0)
    {
        return p0.f;
    }

    public static final synthetic Object i(com.yunke.home.business.alarm.LiveAlarmManager p0, com.yunke.api.live.model.LiveInfo p1, kotlin.coroutines.c p2)
    {
        return p0.t(p1, p2);
    }

    public static final synthetic void j(com.yunke.home.business.alarm.LiveAlarmManager p0)
    {
        p0.v();
        return;
    }

    public static final synthetic Object k(com.yunke.home.business.alarm.LiveAlarmManager p0, kotlin.coroutines.c p1)
    {
        return p0.w(p1);
    }

    public static final synthetic Object l(com.yunke.home.business.alarm.LiveAlarmManager p0, com.yunke.api.live.model.LiveInfo p1, kotlin.coroutines.c p2)
    {
        return p0.x(p1, p2);
    }

    public final void A(com.yunke.api.live.model.LiveInfo p15, long p16)
    {
        kotlinx.coroutines.u1 v1 = this.i;
        this.g = Long.valueOf(p15.getTaskInfo().getTaskId());
        this.h = p15.getTaskInfo().getStart();
        this.i = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.home.business.alarm.LiveAlarmManager$startPrepareLiveTimer$1(v1, this, p16, p15.getTaskInfo().getTaskId(), p15.getTaskInfo().getStart(), p15, 0), 3, 0);
        return;
    }

    public final void B()
    {
        kotlinx.coroutines.u1 v0 = this.j;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        this.j = 0;
        return;
    }

    public final void C(android.content.Context p3)
    {
        android.app.KeyguardManager$KeyguardLock v2_0 = com.yunke.base.utils.ServiceManager.a;
        v2_0.c().newWakeLock(805306394, "YKDirector::WakeLock").acquire(600000);
        try {
            android.app.KeyguardManager$KeyguardLock v2_1 = v2_0.b();
        } catch (android.app.KeyguardManager$KeyguardLock v2_3) {
            timber.log.Timber.a.s(v2_3);
            return;
        }
        if (v2_1.isKeyguardLocked()) {
            v2_1.newKeyguardLock("YKDirector::KeyguardLock").disableKeyguard();
        }
        return;
    }

    public final void m()
    {
        if (!this.q().isHeld()) {
            this.q().acquire();
        }
        return;
    }

    public final void n()
    {
        this.g = 0;
        this.h = 0;
        kotlinx.coroutines.u1 v1 = this.i;
        if (v1 != null) {
            kotlinx.coroutines.u1$a.b(v1, 0, 1, 0);
        }
        this.i = 0;
        return;
    }

    public final Object o(com.yunke.api.live.model.LiveInfo p14, long p15, kotlin.coroutines.c p17)
    {
        Object v1_1;
        if (!(p17 instanceof com.yunke.home.business.alarm.LiveAlarmManager$checkStartLiveRequirements$1)) {
            v1_1 = new com.yunke.home.business.alarm.LiveAlarmManager$checkStartLiveRequirements$1(this, p17);
        } else {
            v1_1 = ((com.yunke.home.business.alarm.LiveAlarmManager$checkStartLiveRequirements$1) p17);
            long v2_8 = ((com.yunke.home.business.alarm.LiveAlarmManager$checkStartLiveRequirements$1) p17).label;
            if ((v2_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.business.alarm.LiveAlarmManager$checkStartLiveRequirements$1) p17).label = (v2_8 - -2147483648);
            }
        }
        Exception v13_6;
        com.yunke.home.business.alarm.LiveAlarmManager$checkStartLiveRequirements$1 v8 = v1_1;
        timber.log.Timber$b v0_5 = v8.result;
        Object v1_2 = kotlin.coroutines.intrinsics.a.e();
        long v2_5 = v8.label;
        try {
            if (v2_5 == 0) {
                kotlin.e.b(v0_5);
                if (p14.isLiveTask()) {
                    if (p15 > 900000) {
                        return d4.a.a(1);
                    } else {
                        v8.L$0 = p14;
                        v8.label = 2;
                        v0_5 = this.p(p14, v8);
                        if (v0_5 != v1_2) {
                            Exception v13_27 = ((Number) v0_5).intValue();
                            long v2_10 = new StringBuilder();
                            v2_10.append("checkResult：");
                            v2_10.append(v13_27);
                            String v4_0 = new Object[0];
                            timber.log.Timber.a.a(v2_10.toString(), v4_0);
                            if (v13_27 == null) {
                                return d4.a.a(1);
                            } else {
                                try {
                                    long v2_2 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                                    Exception v13_3 = com.yunke.base.YKAppContext.Companion.getContext();
                                    String v4_1 = p14.getRealRoomCode();
                                    com.yunke.api.live.model.LivePlatform v5_0 = p14.getTaskInfo().getLivePlatform();
                                    v8.L$0 = p14;
                                    v8.label = 3;
                                } catch (timber.log.Timber$b v0_2) {
                                    Exception v14_1 = v0_2;
                                    v13_6 = p14;
                                    timber.log.Timber.a.v("liveAlarm").s(v14_1);
                                    com.yunke.base.YKAppContext.Companion.getContext().getLiveService().stopTask(v13_6);
                                    Exception v14_6 = new com.yunke.home.data.HomeLiveRepository();
                                    long v2_4 = v13_6.getTaskInfo().getTaskId();
                                    v8.L$0 = 0;
                                    v8.label = 4;
                                    if (v14_6.w(v2_4, v8) == v1_2) {
                                        return v1_2;
                                    }
                                }
                                if (v2_2.i(v13_3, v4_1, v5_0, "open_live", "图层授权失败，请检查网络", v8) != v1_2) {
                                    v13_6 = p14;
                                }
                            }
                        }
                    }
                } else {
                    Exception v13_13 = p14.getRoomNumber();
                    if ((v13_13 != null) && (v13_13.length() != 0)) {
                        return d4.a.a(1);
                    } else {
                        long v2_7 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                        com.yunke.base.YKAppContext v3_2 = com.yunke.base.YKAppContext.Companion.getContext();
                        String v4_3 = p14.getRealRoomCode();
                        Exception v13_18 = p14.getTaskInfo().getLivePlatform();
                        v8.L$0 = p14;
                        v8.label = 1;
                        if (v2_7.i(v3_2, v4_3, v13_18, "platform_warning", "房间链接为空", v8) != v1_2) {
                            com.yunke.base.YKAppContext.Companion.getContext().getLiveService().stopTask(p14);
                            return d4.a.a(0);
                        }
                    }
                }
            } else {
                if (v2_5 == 1) {
                    p14 = ((com.yunke.api.live.model.LiveInfo) v8.L$0);
                    kotlin.e.b(v0_5);
                    com.yunke.base.YKAppContext.Companion.getContext().getLiveService().stopTask(p14);
                    return d4.a.a(0);
                } else {
                    if (v2_5 == 2) {
                        p14 = ((com.yunke.api.live.model.LiveInfo) v8.L$0);
                        kotlin.e.b(v0_5);
                    } else {
                        if (v2_5 == 3) {
                            v13_6 = ((com.yunke.api.live.model.LiveInfo) v8.L$0);
                            try {
                                kotlin.e.b(v0_5);
                            } catch (timber.log.Timber$b v0_3) {
                                v14_1 = v0_3;
                            }
                        } else {
                            if (v2_5 != 4) {
                                Exception v13_11 = new IllegalStateException;
                                v13_11("call to \'resume\' before \'invoke\' with coroutine");
                                throw v13_11;
                            } else {
                                kotlin.e.b(v0_5);
                            }
                        }
                    }
                }
            }
        } catch (timber.log.Timber$b v0_9) {
            timber.log.Timber.a.v("liveAlarm").s(v0_9);
            com.yunke.base.YKAppContext.Companion.getContext().getLiveService().stopTask(p14);
            return d4.a.a(0);
        }
        return d4.a.a(0);
    }

    public final Object p(com.yunke.api.live.model.LiveInfo p5, kotlin.coroutines.c p6)
    {
        if (p5.getTaskInfo().getRemainStopTime() >= 300000) {
            if ((!p5.getTaskInfo().isLiveAction()) || (p5.getTaskInfo().hasPaster())) {
                return d4.a.c(0);
            } else {
                return d4.a.c(0);
            }
        } else {
            return d4.a.c(1);
        }
    }

    public final android.os.PowerManager$WakeLock q()
    {
        android.os.PowerManager$WakeLock v1_2 = this.k.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getValue(...)");
        return ((android.os.PowerManager$WakeLock) v1_2);
    }

    public final Object r(kotlin.coroutines.c p9)
    {
        boolean v0_2;
        if (!(p9 instanceof com.yunke.home.business.alarm.LiveAlarmManager$getSchedulingTaskFromRemote$1)) {
            v0_2 = new com.yunke.home.business.alarm.LiveAlarmManager$getSchedulingTaskFromRemote$1(this, p9);
        } else {
            v0_2 = ((com.yunke.home.business.alarm.LiveAlarmManager$getSchedulingTaskFromRemote$1) p9);
            Object[] v1_2 = ((com.yunke.home.business.alarm.LiveAlarmManager$getSchedulingTaskFromRemote$1) p9).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.business.alarm.LiveAlarmManager$getSchedulingTaskFromRemote$1) p9).label = (v1_2 - -2147483648);
            }
        }
        boolean v0_4;
        kotlin.l v8_2;
        com.yunke.home.business.download.TaskDownloadManager v9_1 = v0_2.result;
        Object[] v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.business.alarm.LiveAlarmManager$getSchedulingTaskFromRemote$isLiving$1 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v9_1);
                com.yunke.home.business.download.TaskDownloadManager v9_2 = kotlinx.coroutines.x0.b();
                com.yunke.home.business.alarm.LiveAlarmManager$getSchedulingTaskFromRemote$isLiving$1 v2_2 = new com.yunke.home.business.alarm.LiveAlarmManager$getSchedulingTaskFromRemote$schedulingTaskResponse$1(this, 0);
                v0_2.L$0 = this;
                v0_2.label = 1;
                v9_1 = kotlinx.coroutines.g.e(v9_2, v2_2, v0_2);
                if (v9_1 != v1_1) {
                    com.yunke.home.business.download.TaskDownloadManager v9_3 = ((com.yunke.api.live.model.CurrentTaskResponse) v9_1);
                    this.u();
                    if (v9_3 != null) {
                        try {
                            com.yunke.home.business.alarm.LiveAlarmManager$getSchedulingTaskFromRemote$isLiving$1 v2_4 = new com.yunke.home.business.alarm.LiveAlarmManager$getSchedulingTaskFromRemote$isLiving$1(0);
                            v0_2.L$0 = this;
                            v0_2.L$1 = v9_3;
                            v0_2.label = 2;
                            boolean v0_3 = kotlinx.coroutines.TimeoutKt.c(1000, v2_4, v0_2);
                        } catch (Exception) {
                            v0_4 = this;
                            v8_2 = v9_3;
                            com.yunke.home.business.download.TaskDownloadManager v9_6 = 0;
                            if (v9_6 == null) {
                                if (v8_2.isLiveTask()) {
                                    if ((com.yunke.api.live.LiveConfig.a.y()) || (((Boolean) v0_4.d.invoke()).booleanValue())) {
                                        return kotlin.l.a;
                                    } else {
                                        v0_4.c.d(v8_2);
                                        return kotlin.l.a;
                                    }
                                } else {
                                }
                            }
                            return kotlin.l.a;
                        }
                        if (v0_3 != v1_1) {
                            v0_4 = this;
                            v8_2 = v9_3;
                            v9_1 = v0_3;
                            v9_6 = ((Boolean) v9_1).booleanValue();
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return v1_1;
                }
            } else {
                if (v2_0 == 1) {
                    this = ((com.yunke.home.business.alarm.LiveAlarmManager) v0_2.L$0);
                    kotlin.e.b(v9_1);
                } else {
                    if (v2_0 != 2) {
                        kotlin.l v8_3 = new IllegalStateException;
                        v8_3("call to \'resume\' before \'invoke\' with coroutine");
                        throw v8_3;
                    } else {
                        v8_2 = ((com.yunke.api.live.model.CurrentTaskResponse) v0_2.L$1);
                        v0_4 = ((com.yunke.home.business.alarm.LiveAlarmManager) v0_2.L$0);
                        kotlin.e.b(v9_1);
                    }
                }
            }
        } catch (kotlin.l v8_5) {
            Object[] v1_3 = new Object[0];
            timber.log.Timber.a.t(v8_5, "getSchedulingTaskFromRemote error", v1_3);
        } catch (Exception) {
        }
        return kotlin.l.a;
    }

    public final void s()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.home.business.alarm.LiveAlarmManager$getTask$1(this, 0), 3, 0);
        return;
    }

    public final Object t(com.yunke.api.live.model.LiveInfo p19, kotlin.coroutines.c p20)
    {
        kotlin.l v3_1;
        kotlin.l v0_0 = this;
        timber.log.Timber$a v1_0 = p19;
        if (!(p20 instanceof com.yunke.home.business.alarm.LiveAlarmManager$prepareLive$1)) {
            v3_1 = new com.yunke.home.business.alarm.LiveAlarmManager$prepareLive$1(this, p20);
        } else {
            v3_1 = ((com.yunke.home.business.alarm.LiveAlarmManager$prepareLive$1) p20);
            Object[] v4_4 = ((com.yunke.home.business.alarm.LiveAlarmManager$prepareLive$1) p20).label;
            if ((v4_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.business.alarm.LiveAlarmManager$prepareLive$1) p20).label = (v4_4 - -2147483648);
            }
        }
        kotlin.l v3_3;
        kotlin.l v0_1;
        String v2_12;
        String v2_0 = v3_1.result;
        Object[] v4_2 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.DouyinWssRepository v5_8 = v3_1.label;
        try {
            if (v5_8 == null) {
                kotlin.e.b(v2_0);
                v2_12 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
                if (!v2_12.isLiving()) {
                    if (!((Boolean) v0_0.d.invoke()).booleanValue()) {
                        if (!v1_0.isLiveTask()) {
                            com.yunke.home.data.DouyinWssRepository v5_4 = v1_0.getRoomNumber();
                            if ((v5_4 != null) && (v5_4.length() != 0)) {
                                com.yunke.home.data.DouyinWssRepository v5_7 = new com.yunke.home.data.DouyinWssRepository();
                                String v7_0 = v1_0.getRoomNumber();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_0);
                                v3_1.L$0 = v0_0;
                                v3_1.L$1 = v1_0;
                                v3_1.L$2 = v2_12;
                                v3_1.label = 3;
                                kotlin.l v3_2 = v5_7.c(v7_0, v3_1);
                                if (v3_2 != v4_2) {
                                    v3_3 = v0_0;
                                    v0_1 = v2_12;
                                    v2_0 = v3_2;
                                    String v2_2 = ((com.yunke.api.rpa.model.DYWssInfo) v2_0);
                                    v1_0.setRoomNumber(v2_2.getRoom_id());
                                    String v2_3 = v2_2.getRoom_id();
                                    if (v2_3 != null) {
                                        if (v2_3.length() != 0) {
                                            v0_0 = v3_3;
                                        } else {
                                        }
                                    }
                                    Object[] v4_3 = new Object[0];
                                    timber.log.Timber.a.r("抖音RoomId为空", v4_3);
                                    v0_1.stopTask(v1_0);
                                    return kotlin.l.a;
                                } else {
                                    return v4_2;
                                }
                            } else {
                                return kotlin.l.a;
                            }
                        }
                    } else {
                        String v2_1 = new Object[0];
                        timber.log.Timber.a.a("prepareLive：正在手动准备直播, 忽略", v2_1);
                        return kotlin.l.a;
                    }
                } else {
                    if (!p19.isLiveTask()) {
                        com.yunke.home.data.DouyinWssRepository v5_11 = v2_12.getLivingInfo();
                        if ((v5_11 == null) || (v5_11.isLiveTask() != 1)) {
                            if (v5_11 != null) {
                                com.yunke.home.data.DouyinWssRepository v5_12 = v5_11.getTaskInfo();
                                if ((v5_12 != null) && (p19.getTaskInfo().getTaskId() == v5_12.getTaskId())) {
                                }
                            }
                            v2_12.stopCurrentLive();
                            v3_1.L$0 = this;
                            v3_1.L$1 = p19;
                            v3_1.L$2 = v2_12;
                            v3_1.label = 2;
                            if (kotlinx.coroutines.DelayKt.b(8000, v3_1) != v4_2) {
                            }
                        } else {
                            timber.log.Timber$a v1_5 = new Object[0];
                            timber.log.Timber.a.a("prepareLive：正在直播中, 忽略", v1_5);
                            return kotlin.l.a;
                        }
                    } else {
                        com.yunke.home.data.DouyinWssRepository v5_15 = v2_12.getLivingInfo();
                        if ((v5_15 == null) || (v5_15.isLiveTask())) {
                            timber.log.Timber$a v1_6 = new Object[0];
                            timber.log.Timber.a.a("prepareLive：正在直播中, 忽略", v1_6);
                            return kotlin.l.a;
                        } else {
                            v2_12.stopCurrentLive();
                            v3_1.L$0 = this;
                            v3_1.L$1 = p19;
                            v3_1.L$2 = v2_12;
                            v3_1.label = 1;
                            if (kotlinx.coroutines.DelayKt.b(8000, v3_1) != v4_2) {
                            }
                        }
                    }
                }
            } else {
                if ((v5_8 == 1) || (v5_8 == 2)) {
                    kotlin.l v0_18 = ((com.yunke.api.live.LiveService) v3_1.L$2);
                    v1_0 = ((com.yunke.api.live.model.LiveInfo) v3_1.L$1);
                    com.yunke.home.data.DouyinWssRepository v5_20 = ((com.yunke.home.business.alarm.LiveAlarmManager) v3_1.L$0);
                    kotlin.e.b(v2_0);
                    v2_12 = v0_18;
                    v0_0 = v5_20;
                } else {
                    if (v5_8 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_1 = ((com.yunke.api.live.LiveService) v3_1.L$2);
                        v1_0 = ((com.yunke.api.live.model.LiveInfo) v3_1.L$1);
                        v3_3 = ((com.yunke.home.business.alarm.LiveAlarmManager) v3_1.L$0);
                        kotlin.e.b(v2_0);
                    }
                }
            }
        } catch (kotlin.l v0_10) {
            timber.log.Timber.a.s(v0_10);
            return kotlin.l.a;
        }
        com.yunke.home.business.download.oss.OSSDownloadManager.Companion.getInstance().e();
        v0_0.C(v0_0.a);
        v0_0.e.invoke(v1_0);
        return kotlin.l.a;
    }

    public final void u()
    {
        kotlinx.coroutines.m0 v1_4 = this.f.get();
        int v2_3 = new StringBuilder();
        v2_3.append("refreshTimer :");
        v2_3.append(v1_4);
        int v3_0 = new Object[0];
        timber.log.Timber.a.k(v2_3.toString(), v3_0);
        if (this.f.compareAndSet(0, 1)) {
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.home.business.alarm.LiveAlarmManager$refreshTimer$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void v()
    {
        if (this.q().isHeld()) {
            this.q().release();
        }
        return;
    }

    public final Object w(kotlin.coroutines.c p2)
    {
        if (!((Boolean) this.d.invoke()).booleanValue()) {
            kotlin.l v1_3 = this.r(p2);
            if (v1_3 != kotlin.coroutines.intrinsics.a.e()) {
                return kotlin.l.a;
            } else {
                return v1_3;
            }
        } else {
            return kotlin.l.a;
        }
    }

    public final Object x(com.yunke.api.live.model.LiveInfo p20, kotlin.coroutines.c p21)
    {
        StringBuilder v3_2;
        Object v0_0 = this;
        String v1_0 = p20;
        if (!(p21 instanceof com.yunke.home.business.alarm.LiveAlarmManager$scheduleTask$1)) {
            v3_2 = new com.yunke.home.business.alarm.LiveAlarmManager$scheduleTask$1(this, p21);
        } else {
            v3_2 = ((com.yunke.home.business.alarm.LiveAlarmManager$scheduleTask$1) p21);
            long v4_3 = ((com.yunke.home.business.alarm.LiveAlarmManager$scheduleTask$1) p21).label;
            if ((v4_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.business.alarm.LiveAlarmManager$scheduleTask$1) p21).label = (v4_3 - -2147483648);
            }
        }
        long v8_2;
        long v4_0;
        Object[] v2_3 = v3_2.result;
        long v4_2 = kotlin.coroutines.intrinsics.a.e();
        int v5_0 = v3_2.label;
        if (v5_0 == 0) {
            kotlin.e.b(v2_3);
            long v11 = System.currentTimeMillis();
            long v13 = p20.getTaskInfo().getStartTime();
            long v8_4 = p20.getTaskInfo().getEndTime();
            if ((v13 > v11) || (v11 >= v8_4)) {
                if (v11 >= v13) {
                    this.n();
                    return kotlin.l.a;
                } else {
                    v8_2 = (v13 - v11);
                    String v10_1 = p20.getTaskInfo().getTaskId();
                    Object[] v2_11 = this.g;
                    if ((v2_11 == null) || ((v10_1 != v2_11.longValue()) || (!kotlin.jvm.internal.Intrinsics.areEqual(p20.getTaskInfo().getStart(), this.h)))) {
                        v3_2.L$0 = this;
                        v3_2.L$1 = p20;
                        v3_2.J$0 = v13;
                        v3_2.J$1 = v8_2;
                        v3_2.label = 3;
                        v2_3 = this.o(p20, v8_2, v3_2);
                        if (v2_3 != v4_2) {
                            v4_0 = v13;
                            if (((Boolean) v2_3).booleanValue()) {
                                v0_0.A(v1_0, v8_2);
                                Object v0_7 = timber.log.Timber.a.v("ALARM");
                                String v1_3 = v1_0.getTaskInfo().getTaskId();
                                StringBuilder v3_5 = new StringBuilder();
                                v3_5.append("发现待执行任务：");
                                v3_5.append(v1_3);
                                v3_5.append("，开始时间：");
                                v3_5.append(v4_0);
                                Object[] v2_2 = new Object[0];
                                v0_7.k(v3_5.toString(), v2_2);
                                return kotlin.l.a;
                            } else {
                                v0_0.n();
                                return kotlin.l.a;
                            }
                        }
                    } else {
                        v3_2.label = 2;
                        if (this.o(p20, v8_2, v3_2) != v4_2) {
                            return kotlin.l.a;
                        }
                    }
                }
            } else {
                Object[] v2_18 = timber.log.Timber.a.v("ALARM");
                int v5_4 = new StringBuilder();
                v5_4.append("开始执行任务： ");
                v5_4.append(v11);
                v5_4.append(", ");
                v5_4.append(v13);
                v5_4.append(", ");
                v5_4.append(v8_4);
                Object[] v6_2 = new Object[0];
                v2_18.k(v5_4.toString(), v6_2);
                this.n();
                v3_2.label = 1;
                if (this.t(p20, v3_2) != v4_2) {
                    return kotlin.l.a;
                }
            }
            return v4_2;
        } else {
            if (v5_0 == 1) {
                kotlin.e.b(v2_3);
                return kotlin.l.a;
            } else {
                if (v5_0 == 2) {
                    kotlin.e.b(v2_3);
                    return kotlin.l.a;
                } else {
                    if (v5_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        Object v0_5 = v3_2.J$1;
                        v4_0 = v3_2.J$0;
                        long v8_1 = ((com.yunke.api.live.model.LiveInfo) v3_2.L$1);
                        StringBuilder v3_3 = ((com.yunke.home.business.alarm.LiveAlarmManager) v3_2.L$0);
                        kotlin.e.b(v2_3);
                        v1_0 = v8_1;
                        v8_2 = v0_5;
                        v0_0 = v3_3;
                    }
                }
            }
        }
    }

    public final void y()
    {
        this.z();
        this.u();
        return;
    }

    public final void z()
    {
        this.B();
        this.j = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.home.business.alarm.LiveAlarmManager$startPollingTask$1(this, 0), 3, 0);
        return;
    }
}
