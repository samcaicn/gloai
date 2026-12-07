package com.yunke.mqtt;
final class MqttManager$sendHearBeat$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.mqtt.f this$0;

    public MqttManager$sendHearBeat$1(com.yunke.mqtt.f p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.mqtt.MqttManager$sendHearBeat$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.mqtt.MqttManager$sendHearBeat$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            com.yunke.mqtt.f v4_1 = new IllegalStateException;
            v4_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_1;
        } else {
            kotlin.e.b(p5);
            boolean v0_1 = this.this$0.f;
            if (v0_1) {
                String v1_1 = new org.eclipse.paho.client.mqttv3.MqttMessage();
                boolean v2_1 = "{}".getBytes(kotlin.text.c.b);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getBytes(...)");
                v1_1.setPayload(v2_1);
                v1_1.setQos(0);
                boolean v2_3 = this.this$0.a;
                if ((!v2_3) || (v2_3.isConnected() != 1)) {
                    if (!com.android.sdk.net.NetContext.Companion.get().isConnected()) {
                        return kotlin.l.a;
                    } else {
                        com.yunke.mqtt.f.a(this.this$0);
                        return kotlin.l.a;
                    }
                } else {
                    com.yunke.mqtt.f v4_4 = this.this$0.a;
                    if (v4_4 == null) {
                        return kotlin.l.a;
                    } else {
                        v4_4.publish(v0_1, v1_1);
                        return kotlin.l.a;
                    }
                }
            } else {
                return kotlin.l.a;
            }
        }
    }
}
