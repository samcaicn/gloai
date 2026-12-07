package com.yunke.mqtt;
public final class MqttManager$listenNetworkState$1$invokeSuspend$$inlined$filter$1$2$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    synthetic Object result;
    final synthetic com.yunke.mqtt.d this$0;

    public MqttManager$listenNetworkState$1$invokeSuspend$$inlined$filter$1$2$1(com.yunke.mqtt.d p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.emit(0, this);
    }
}
