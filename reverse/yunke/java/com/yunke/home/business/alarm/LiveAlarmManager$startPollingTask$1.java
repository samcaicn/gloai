package com.yunke.home.business.alarm;
final class LiveAlarmManager$startPollingTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.business.alarm.LiveAlarmManager this$0;

    public LiveAlarmManager$startPollingTask$1(com.yunke.home.business.alarm.LiveAlarmManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.home.business.alarm.LiveAlarmManager$startPollingTask$1 v0_1 = new com.yunke.home.business.alarm.LiveAlarmManager$startPollingTask$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.business.alarm.LiveAlarmManager$startPollingTask$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlinx.coroutines.m0 v1_0;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.m0 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p7);
            v1_0 = ((kotlinx.coroutines.m0) this.L$0);
            this.L$0 = v1_0;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(10000, this) != v0) {
                if (!kotlinx.coroutines.n0.e(v1_0)) {
                    return kotlin.l.a;
                } else {
                    Object v7_4 = this.this$0;
                    this.L$0 = v1_0;
                    this.label = 2;
                    if (com.yunke.home.business.alarm.LiveAlarmManager.k(v7_4, this) != v0) {
                        this.L$0 = v1_0;
                        this.label = 3;
                        if (kotlinx.coroutines.DelayKt.b(480000, this) == v0) {
                        }
                    }
                }
            }
        } else {
            if (v1_2 != 1) {
                if (v1_2 == 2) {
                    v1_0 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p7);
                } else {
                    if (v1_2 != 3) {
                        IllegalStateException v6_1 = new IllegalStateException;
                        v6_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v6_1;
                    }
                }
            }
            v1_0 = ((kotlinx.coroutines.m0) this.L$0);
            kotlin.e.b(p7);
        }
        return v0;
    }
}
