package com.yunke.mqtt;
final class MqttManager$listenNetworkState$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.mqtt.f this$0;

    public MqttManager$listenNetworkState$2(com.yunke.mqtt.f p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.mqtt.MqttManager$listenNetworkState$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.mqtt.MqttManager$listenNetworkState$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p6);
        } else {
            if (v1 != 1) {
                kotlin.l v5_3 = new IllegalStateException;
                v5_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_3;
            } else {
                kotlin.e.b(p6);
                com.yunke.mqtt.f v6_2 = this.this$0.a;
                if ((v6_2 == null) || (v6_2.isConnected() != 1)) {
                    com.yunke.mqtt.f.a(this.this$0);
                } else {
                    return kotlin.l.a;
                }
            }
        }
        if (!this.this$0.c) {
            return kotlin.l.a;
        } else {
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(60000, this) != v0) {
            } else {
                return v0;
            }
        }
    }
}
