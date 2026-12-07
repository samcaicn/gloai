package com.yunke.home.business.alarm;
final class LiveAlarmManager$startPrepareLiveTimer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic kotlinx.coroutines.u1 $prevJob;
    final synthetic long $remainTime;
    final synthetic String $targetStart;
    final synthetic long $targetTaskId;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.business.alarm.LiveAlarmManager this$0;

    public LiveAlarmManager$startPrepareLiveTimer$1(kotlinx.coroutines.u1 p1, com.yunke.home.business.alarm.LiveAlarmManager p2, long p3, long p5, String p7, com.yunke.api.live.model.LiveInfo p8, kotlin.coroutines.c p9)
    {
        this.$prevJob = p1;
        this.this$0 = p2;
        this.$remainTime = p3;
        this.$targetTaskId = p5;
        this.$targetStart = p7;
        this.$liveInfo = p8;
        super(2, p9);
        return;
    }

    public final kotlin.coroutines.c create(Object p11, kotlin.coroutines.c p12)
    {
        com.yunke.home.business.alarm.LiveAlarmManager$startPrepareLiveTimer$1 v0_1 = new com.yunke.home.business.alarm.LiveAlarmManager$startPrepareLiveTimer$1(this.$prevJob, this.this$0, this.$remainTime, this.$targetTaskId, this.$targetStart, this.$liveInfo, p12);
        v0_1.L$0 = p11;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.business.alarm.LiveAlarmManager$startPrepareLiveTimer$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        com.yunke.api.live.model.LiveInfo v1_1;
        Object v13_17;
        timber.log.Timber$a v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.model.LiveInfo v1_3 = this.label;
        try {
            if (v1_3 == null) {
                kotlin.e.b(p13);
                v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                Object v13_9 = this.$prevJob;
                if (v13_9 == null) {
                    if (kotlinx.coroutines.n0.e(v1_1)) {
                        com.yunke.home.business.alarm.LiveAlarmManager.a(this.this$0);
                        if (this.$remainTime <= 0) {
                            if (kotlinx.coroutines.n0.e(v1_1)) {
                                Object v13_20 = com.yunke.home.business.alarm.LiveAlarmManager.f(this.this$0);
                                if (v13_20 != null) {
                                    if (v13_20.longValue() == this.$targetTaskId) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.business.alarm.LiveAlarmManager.g(this.this$0), this.$targetStart)) {
                                            Object v13_25 = this.this$0;
                                            com.yunke.api.live.model.LiveInfo v1_7 = this.$liveInfo;
                                            this.L$0 = 0;
                                            this.label = 3;
                                            if (com.yunke.home.business.alarm.LiveAlarmManager.i(v13_25, v1_7, this) != v0_0) {
                                                long v4_1 = kotlin.ranges.a.e(this.$liveInfo.getTaskInfo().getRemainStopTime(), 30000);
                                                this.label = 4;
                                                if (kotlinx.coroutines.DelayKt.b(v4_1, this) != v0_0) {
                                                    this.this$0.u();
                                                } else {
                                                    return v0_0;
                                                }
                                            } else {
                                                return v0_0;
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                                v13_17 = kotlin.l.a;
                                com.yunke.home.business.alarm.LiveAlarmManager.j(this.this$0);
                                return v13_17;
                            } else {
                                v13_17 = kotlin.l.a;
                                com.yunke.home.business.alarm.LiveAlarmManager.j(this.this$0);
                                return v13_17;
                            }
                        } else {
                            Object v13_15 = timber.log.Timber.a.v("ALARM");
                            long v6_4 = (this.$remainTime / ((long) 1000));
                            long v8_3 = this.$targetTaskId;
                            StringBuilder v10_1 = new StringBuilder();
                            v10_1.append("启动定时直播：剩余");
                            v10_1.append(v6_4);
                            v10_1.append("秒 taskId=");
                            v10_1.append(v8_3);
                            long v7_0 = new Object[0];
                            v13_15.k(v10_1.toString(), v7_0);
                            long v6_7 = this.$remainTime;
                            this.L$0 = v1_1;
                            this.label = 2;
                            if (kotlinx.coroutines.DelayKt.b(v6_7, this) != v0_0) {
                            } else {
                                return v0_0;
                            }
                        }
                    } else {
                        v13_17 = kotlin.l.a;
                        com.yunke.home.business.alarm.LiveAlarmManager.j(this.this$0);
                        return v13_17;
                    }
                } else {
                    this.L$0 = v1_1;
                    this.label = 1;
                    if (kotlinx.coroutines.w1.g(v13_9, this) != v0_0) {
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_3 == 1) {
                    v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p13);
                } else {
                    if (v1_3 == 2) {
                        v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                        kotlin.e.b(p13);
                    } else {
                        if (v1_3 == 3) {
                            kotlin.e.b(p13);
                        } else {
                            if (v1_3 != 4) {
                                kotlin.l v12_1 = new IllegalStateException;
                                v12_1("call to \'resume\' before \'invoke\' with coroutine");
                                throw v12_1;
                            } else {
                                kotlin.e.b(p13);
                            }
                        }
                    }
                }
            }
        } catch (Object v13_7) {
            throw v13_7;
        } catch (Object v13_6) {
            Object[] v2_0 = new Object[0];
            timber.log.Timber.a.t(v13_6, "startPrepareLiveTimer", v2_0);
        } catch (Object v13_8) {
            com.yunke.home.business.alarm.LiveAlarmManager.j(this.this$0);
            throw v13_8;
        }
        com.yunke.home.business.alarm.LiveAlarmManager.j(this.this$0);
        return kotlin.l.a;
    }
}
