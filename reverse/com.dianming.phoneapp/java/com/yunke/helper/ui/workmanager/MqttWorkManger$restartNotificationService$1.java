package com.yunke.helper.ui.workmanager;
final class MqttWorkManger$restartNotificationService$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.ui.workmanager.MqttWorkManger d;
    int e;

    MqttWorkManger$restartNotificationService$1(com.yunke.helper.ui.workmanager.MqttWorkManger p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.ui.workmanager.MqttWorkManger.f(this.d, this);
    }
}
