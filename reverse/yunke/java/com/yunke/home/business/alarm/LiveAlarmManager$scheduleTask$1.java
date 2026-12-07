package com.yunke.home.business.alarm;
final class LiveAlarmManager$scheduleTask$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    int label;
    synthetic Object result;
    final synthetic com.yunke.home.business.alarm.LiveAlarmManager this$0;

    public LiveAlarmManager$scheduleTask$1(com.yunke.home.business.alarm.LiveAlarmManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.home.business.alarm.LiveAlarmManager.l(this.this$0, 0, this);
    }
}
