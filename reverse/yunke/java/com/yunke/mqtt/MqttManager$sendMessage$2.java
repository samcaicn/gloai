package com.yunke.mqtt;
final class MqttManager$sendMessage$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $message;
    final synthetic j4.p $onMessageConfirmCallback;
    final synthetic String $topic;
    int label;
    final synthetic com.yunke.mqtt.f this$0;

    public MqttManager$sendMessage$2(String p1, com.yunke.mqtt.f p2, String p3, j4.p p4, kotlin.coroutines.c p5)
    {
        this.$message = p1;
        this.this$0 = p2;
        this.$topic = p3;
        this.$onMessageConfirmCallback = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.mqtt.MqttManager$sendMessage$2(this.$message, this.this$0, this.$topic, this.$onMessageConfirmCallback, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.mqtt.MqttManager$sendMessage$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v5_1 = new IllegalStateException;
            v5_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_1;
        } else {
            kotlin.e.b(p6);
            j4.p v0_1 = new org.eclipse.paho.client.mqttv3.MqttMessage();
            Boolean v1_1 = this.$message.getBytes(kotlin.text.c.b);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getBytes(...)");
            v0_1.setPayload(v1_1);
            v0_1.setQos(0);
            Boolean v1_3 = this.this$0.a;
            if ((v1_3 != null) && (v1_3.isConnected() == 1)) {
                Boolean v1_6 = this.this$0.a;
                if ((v1_6 != null) && (v1_6.publish(this.$topic, v0_1) != null)) {
                    this.$onMessageConfirmCallback.invoke(d4.a.a(1), 0);
                    this = kotlin.l.a;
                    return this;
                }
            }
            this.$onMessageConfirmCallback.invoke(d4.a.a(0), 0);
            return kotlin.l.a;
        }
    }
}
