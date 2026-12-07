package com.yunke.home.business.alarm;
final class LiveAlarmManager$getSchedulingTaskFromRemote$isLiving$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public LiveAlarmManager$getSchedulingTaskFromRemote$isLiving$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.home.business.alarm.LiveAlarmManager$getSchedulingTaskFromRemote$isLiving$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.business.alarm.LiveAlarmManager$getSchedulingTaskFromRemote$isLiving$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p1)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v0_6 = new IllegalStateException;
            v0_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v0_6;
        } else {
            kotlin.e.b(p1);
            return d4.a.a(com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isLiving());
        }
    }
}
