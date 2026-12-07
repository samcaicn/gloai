package com.yunke.home.business.alarm;
final class LiveAlarmManager$refreshTimer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.business.alarm.LiveAlarmManager this$0;

    public LiveAlarmManager$refreshTimer$1(com.yunke.home.business.alarm.LiveAlarmManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.business.alarm.LiveAlarmManager$refreshTimer$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.business.alarm.LiveAlarmManager$refreshTimer$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.business.alarm.LiveAlarmManager v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p6);
                Object v6_1 = com.yunke.home.business.alarm.LiveAlarmManager.d(this.this$0);
                this.label = 1;
                p6 = v6_1.b(this);
                if (p6 != v0_0) {
                    if (((com.yunke.api.live.model.LiveInfo) p6) != null) {
                        com.yunke.home.business.alarm.LiveAlarmManager v1_0 = this.this$0;
                        this.label = 2;
                        if (com.yunke.home.business.alarm.LiveAlarmManager.l(v1_0, ((com.yunke.api.live.model.LiveInfo) p6), this) == v0_0) {
                            return v0_0;
                        }
                    } else {
                        com.yunke.home.business.alarm.LiveAlarmManager v1_2 = new Object[0];
                        timber.log.Timber.a.p("liveInfo == null", v1_2);
                        com.yunke.home.business.alarm.LiveAlarmManager.b(this.this$0);
                        com.yunke.home.business.alarm.LiveAlarmManager.h(this.this$0).set(0);
                        return kotlin.l.a;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(p6);
                } else {
                    if (v1_1 != 2) {
                        kotlin.l v5_3 = new IllegalStateException;
                        v5_3("call to \'resume\' before \'invoke\' with coroutine");
                        throw v5_3;
                    } else {
                        kotlin.e.b(p6);
                    }
                }
            }
        } catch (Object v6_8) {
            Object[] v2_1 = new Object[0];
            timber.log.Timber.a.t(v6_8, "refreshTimer error", v2_1);
        } catch (Object v6_9) {
            com.yunke.home.business.alarm.LiveAlarmManager.h(this.this$0).set(0);
            throw v6_9;
        }
        com.yunke.home.business.alarm.LiveAlarmManager.h(this.this$0).set(0);
        return kotlin.l.a;
    }
}
