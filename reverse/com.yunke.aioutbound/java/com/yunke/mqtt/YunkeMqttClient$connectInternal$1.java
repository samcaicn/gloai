package com.yunke.mqtt;
public final class YunkeMqttClient$connectInternal$1 implements org.eclipse.paho.client.mqttv3.IMqttActionListener {
    public final synthetic com.yunke.mqtt.YunkeMqttClient a;

    public YunkeMqttClient$connectInternal$1(com.yunke.mqtt.YunkeMqttClient p1)
    {
        this.a = p1;
        return;
    }

    public final void onFailure(org.eclipse.paho.client.mqttv3.IMqttToken p6, Throwable p7)
    {
        long v6_0 = wk4.a;
        v6_0.g("YunkeMqttClient");
        int v2_9 = new Object[0];
        mi4.c(v2_9);
        this.a.j(com.yunke.mqtt.MqttConnectionState.e);
        int v2_1 = this.a.j;
        if (v2_1 != 0) {
            v2_1.e(p7);
        }
        if (!this.a.o) {
            if (((p7 instanceof org.eclipse.paho.client.mqttv3.MqttException)) && (((org.eclipse.paho.client.mqttv3.MqttException) p7).getReasonCode() == 32111)) {
                v6_0.g("YunkeMqttClient");
                com.yunke.mqtt.YunkeMqttClient v0_1 = new Object[0];
                mi4.h(v0_1);
                this.a.d = 0;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(String.valueOf(p7), "无权连接 (5)")) {
                String v7_4 = this.a.i;
                if (v7_4 != null) {
                    v7_4.g();
                    v6_0.g("ReconnectManager");
                    long v6_1 = new Object[0];
                    mi4.h(v6_1);
                }
            }
            this.a.h();
            com.yunke.mqtt.manager.ReconnectManager v5_2 = this.a.i;
            if ((v5_2 != null) && (v5_2.c.get())) {
                v5_2.o = 0;
                if (!v5_2.p.get()) {
                    v5_2.f(v5_2.l);
                }
            }
            return;
        } else {
            v6_0.g("YunkeMqttClient");
            com.yunke.mqtt.manager.ReconnectManager v5_3 = new Object[0];
            mi4.a(v5_3);
            return;
        }
    }

    public final void onSuccess(org.eclipse.paho.client.mqttv3.IMqttToken p18)
    {
        Object[] v0_0 = wk4.a;
        v0_0.g("YunkeMqttClient");
        int v3_2 = new Object[0];
        mi4.d(v3_2);
        int v3_4 = this.a;
        java.util.concurrent.ScheduledFuture v4_11 = v3_4.g;
        Object[] v5_7 = v3_4.f;
        v3_4.j(com.yunke.mqtt.MqttConnectionState.c);
        Object[] v6_1 = v3_4.j;
        if (v6_1 != null) {
            com.yunke.lib_common.util.LogUtil.w("YunkePushMqttClient", "连接成功 clientId=".concat(((com.yunke.mqtt.YunkeMqttClient) v6_1.b).e()));
        }
        if (!v5_7.isEmpty()) {
            v0_0.g("YunkeMqttClient");
            v5_7.size();
            Object[] v0_2 = new Object[0];
            mi4.a(v0_2);
            Object[] v0_4 = v5_7.entrySet().iterator();
            while (v0_4.hasNext()) {
                Object[] v6_4 = ((java.util.Map$Entry) v0_4.next());
                kq1 v9_3 = ((String) v6_4.getKey());
                Object[] v6_8 = ((Number) v6_4.getValue()).intValue();
                try {
                    long v10_3;
                    long v10_1 = v3_4.d;
                } catch (Exception) {
                    wk4.a.g("YunkeMqttClient");
                    Object[] v6_16 = new Object[0];
                    mi4.c(v6_16);
                }
                if ((v10_1 == 0) || (v10_1.isConnected() != 1)) {
                    v10_3 = 0;
                } else {
                    v10_3 = 1;
                }
                if (v10_3 != 0) {
                    if (!v5_7.containsKey(v9_3)) {
                        long v10_5 = wk4.a;
                        v10_5.g("YunkeMqttClient");
                        v3_4.e();
                        com.yunke.mqtt.YunkeMqttClient$subscribe$1 v11_0 = new Object[0];
                        mi4.a(v11_0);
                        v10_5.g("YunkeMqttClient");
                        v5_7.toString();
                        com.yunke.mqtt.YunkeMqttClient$subscribe$1 v11_1 = new Object[0];
                        mi4.a(v11_1);
                        v10_5.g("YunkeMqttClient");
                        long v10_7 = Thread.currentThread().getStackTrace();
                        v10_7.getClass();
                        kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.ArraysKt.A(v10_7)), "\n", 0, 0, 0, 62);
                        long v10_9 = new Object[0];
                        mi4.a(v10_9);
                        long v10_10 = v3_4.d;
                        if (v10_10 != 0) {
                            v10_10.subscribe(v9_3, v6_8, 0, new com.yunke.mqtt.YunkeMqttClient$subscribe$1(v9_3, v3_4, v6_8));
                        }
                    } else {
                        wk4.a.g("YunkeMqttClient");
                        Object[] v6_11 = new Object[0];
                        mi4.h(v6_11);
                    }
                } else {
                    wk4.a.g("YunkeMqttClient");
                    Object[] v6_14 = new Object[0];
                    mi4.h(v6_14);
                }
            }
        }
        Object[] v0_5 = wk4.a;
        v0_5.g("YunkeMqttClient");
        java.util.Objects.toString(v5_7.keySet());
        Object[] v5_1 = new Object[0];
        mi4.a(v5_1);
        v4_11.getClass();
        v0_5.g("YunkeMqttClient");
        Object[] v1_11 = new Object[0];
        mi4.a(v1_11);
        if (v3_4.h == null) {
            v3_4.h = new com.yunke.mqtt.manager.HeartbeatManager(v3_4.a, new j65(v3_4, 0), (((long) kotlin.ranges.RangesKt.coerceIn(v4_11.e, 20, 50)) * 1000));
            Object[] v1_15 = v3_4.i;
            if (v1_15 != null) {
                v1_15.g = v3_4.j;
            }
        }
        Object[] v1_16 = v3_4.h;
        if (v1_16 != null) {
            java.util.concurrent.ScheduledFuture v4_10 = v1_16.e;
            if (!v4_10.compareAndSet(0, 1)) {
                v0_5.g("HeartbeatManager");
                Object[] v1_17 = new Object[0];
                mi4.a(v1_17);
            } else {
                v0_5.g("HeartbeatManager");
                Object[] v5_4 = new Object[0];
                mi4.a(v5_4);
                v1_16.a();
                if (v1_16.f != null) {
                    v0_5.g("HeartbeatManager");
                    Object[] v5_6 = new Object[0];
                    mi4.h(v5_6);
                    v1_16.a();
                }
                v1_16.f = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new pi(4));
                v0_5.g("HeartbeatManager");
                Object[] v5_11 = new Object[0];
                mi4.a(v5_11);
                if (v4_10.get()) {
                    java.util.concurrent.ScheduledFuture v4_1 = v1_16.g;
                    if ((v4_1 != null) && (!v4_1.isCancelled())) {
                        java.util.concurrent.ScheduledFuture v4_3 = v1_16.g;
                        v4_3.getClass();
                        if (!v4_3.isDone()) {
                            v0_5.g("HeartbeatManager");
                            Object[] v1_5 = new Object[0];
                            mi4.h(v1_5);
                            v3_4.g();
                            Object[] v1_7 = v3_4.i;
                            if (v1_7 != null) {
                                int v3_1 = v1_7.d.get();
                                v1_7.d();
                                v1_7.h();
                                if (v1_7.g != null) {
                                    ax3.z(v3_1, "重连成功 attempt=", "YunkePushMqttClient");
                                }
                                v0_5.g("ReconnectManager");
                                Object[] v0_1 = new Object[0];
                                mi4.d(v0_1);
                            }
                            return;
                        }
                    }
                    java.util.concurrent.ScheduledExecutorService v8_0 = v1_16.f;
                    if (v8_0 == null) {
                        v0_5.g("HeartbeatManager");
                        Object[] v1_1 = new Object[0];
                        mi4.b(v1_1);
                    } else {
                        if (!v8_0.isShutdown()) {
                            long v10_0 = v1_16.c;
                            v1_16.g = v8_0.scheduleWithFixedDelay(new kq1(v1_16, 0), v10_0, v10_0, java.util.concurrent.TimeUnit.MILLISECONDS);
                            v0_5.g("HeartbeatManager");
                            Object[] v1_2 = v1_16.g;
                            if (v1_2 != null) {
                                v1_2.hashCode();
                            }
                            Object[] v1_3 = new Object[0];
                            mi4.a(v1_3);
                        } else {
                            v0_5.g("HeartbeatManager");
                            Object[] v1_4 = new Object[0];
                            mi4.b(v1_4);
                        }
                    }
                } else {
                    v0_5.g("HeartbeatManager");
                    Object[] v1_6 = new Object[0];
                    mi4.h(v1_6);
                }
            }
        }
    }
}
