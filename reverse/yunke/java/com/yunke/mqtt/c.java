package com.yunke.mqtt;
public final class c implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.mqtt.f a;

    public c(com.yunke.mqtt.f p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(kotlin.coroutines.c p7)
    {
        com.yunke.mqtt.MqttManager$listenNetworkState$1$2$emit$1 v0_2;
        if (!(p7 instanceof com.yunke.mqtt.MqttManager$listenNetworkState$1$2$emit$1)) {
            v0_2 = new com.yunke.mqtt.MqttManager$listenNetworkState$1$2$emit$1(this, p7);
        } else {
            v0_2 = ((com.yunke.mqtt.MqttManager$listenNetworkState$1$2$emit$1) p7);
            Object v1_2 = ((com.yunke.mqtt.MqttManager$listenNetworkState$1$2$emit$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.mqtt.MqttManager$listenNetworkState$1$2$emit$1) p7).label = (v1_2 - -2147483648);
            }
        }
        boolean v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v7_1);
            v0_2.L$0 = this;
            v0_2.label = 1;
            if (kotlinx.coroutines.DelayKt.b(10000, v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                this = ((com.yunke.mqtt.c) v0_2.L$0);
                kotlin.e.b(v7_1);
            }
        }
        boolean v7_5 = this.a.a;
        if ((!v7_5) || (v7_5.isConnected() != 1)) {
            com.yunke.mqtt.f.a(this.a);
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        ((Boolean) p1).getClass();
        return this.a(p2);
    }
}
