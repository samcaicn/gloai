package com.yunke.mqtt;
public final class YunkeMqttClient$createMqttCallback$1 implements org.eclipse.paho.client.mqttv3.MqttCallback {
    public final synthetic com.yunke.mqtt.YunkeMqttClient a;

    public YunkeMqttClient$createMqttCallback$1(com.yunke.mqtt.YunkeMqttClient p1)
    {
        this.a = p1;
        return;
    }

    public final void connectionLost(Throwable p6)
    {
        mi4 v0 = wk4.a;
        v0.g("YunkeMqttClient");
        String v3_2 = new Object[0];
        mi4.i(v3_2);
        com.yunke.mqtt.YunkeMqttClient v5_1 = this.a;
        v5_1.j(com.yunke.mqtt.MqttConnectionState.f);
        if (v5_1.j != null) {
            Object[] v6_1;
            if (p6 == null) {
                v6_1 = 0;
            } else {
                v6_1 = p6.getMessage();
            }
            ec4.w("连接丢失: ", v6_1, "YunkePushMqttClient");
        }
        Object[] v6_2 = v5_1.h;
        if (v6_2 != null) {
            v6_2.c();
        }
        v0.g("YunkeMqttClient");
        Object[] v6_3 = new Object[0];
        mi4.a(v6_3);
        v5_1.h();
        return;
    }

    public final void deliveryComplete(org.eclipse.paho.client.mqttv3.IMqttDeliveryToken p1)
    {
        wk4.a.g("YunkeMqttClient");
        Object[] v0_2 = new Object[0];
        mi4.a(v0_2);
        return;
    }

    public final void messageArrived(String p13, org.eclipse.paho.client.mqttv3.MqttMessage p14)
    {
        String v12_2 = this.a;
        if ((p13 != 0) && (p14 != null)) {
            int v2_21 = wk4.a;
            v2_21.g("YunkeMqttClient");
            String v4_11 = new Object[0];
            mi4.a(v4_11);
            v2_21.g("YunkeMqttClient");
            p14.getId();
            p14.getQos();
            p14.isRetained();
            p14.isDuplicate();
            String v4_2 = new Object[0];
            mi4.a(v4_2);
            String v4_3 = p14.getPayload();
            v4_3.getClass();
            long v5_4 = new String(v4_3, kotlin.text.Charsets.UTF_8);
            String v4_5 = p14.getQos();
            long v6_5 = new StringBuilder();
            v6_5.append(p13);
            v6_5.append(":");
            v6_5.append(v5_4);
            v6_5.append(":");
            v6_5.append(v4_5);
            java.util.concurrent.ExecutorService v0_25 = v6_5.toString();
            long v6_6 = System.currentTimeMillis();
            String v4_8 = ((Long) v12_2.m.get(v0_25));
            if ((v4_8 == null) || ((v6_6 - v4_8.longValue()) >= v12_2.n)) {
                v12_2.m.put(v0_25, Long.valueOf(v6_6));
                java.util.concurrent.ExecutorService v0_28 = v12_2.m.entrySet().iterator();
                while (v0_28.hasNext()) {
                    if ((v6_6 - ((Number) ((java.util.Map$Entry) v0_28.next()).getValue()).longValue()) > v12_2.n) {
                        v0_28.remove();
                    }
                }
                wk4.a.g("YunkeMqttClient");
                java.util.concurrent.ExecutorService v0_30 = new Object[0];
                mi4.a(v0_30);
                ln v1_16 = v12_2.e();
                com.yunke.mqtt.utils.NetworkUtils.a.getClass();
                com.yunke.mqtt.utils.NetworkUtils.b.execute(new ms2(0, v5_4, v1_16));
                if (v12_2.k != null) {
                    try {
                        String v12_7 = p14.getPayload();
                        v12_7.getClass();
                        String v12_8 = kotlin.Result.constructor-impl(new String(v12_7, kotlin.text.Charsets.UTF_8));
                    } catch (String v12_9) {
                        v12_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v12_9));
                    }
                    java.util.concurrent.ExecutorService v0_35 = p14.toString();
                    if (kotlin.Result.isFailure-impl(v12_8)) {
                        v12_8 = v0_35;
                    }
                    String v12_11 = ((String) v12_8);
                    qq0.s("onMessageReceived=", p13, ", ", v12_11, "YunkePushMqttClient");
                    String v14_1 = p14.getQos();
                    java.util.concurrent.ExecutorService v0_2 = new StringBuilder();
                    v0_2.append(p13);
                    v0_2.append(":");
                    v0_2.append(v12_11);
                    v0_2.append(":");
                    v0_2.append(v14_1);
                    String v14_2 = v0_2.toString();
                    java.util.concurrent.ExecutorService v0_3 = System.currentTimeMillis();
                    int v2_0 = y65.d;
                    StringBuilder v3_1 = ((Long) v2_0.get(v14_2));
                    if ((v3_1 == null) || ((v0_3 - v3_1.longValue()) >= 1000)) {
                        v2_0.put(v14_2, Long.valueOf(v0_3));
                        String v14_4 = v2_0.entrySet().iterator();
                        while (v14_4.hasNext()) {
                            int v2_6 = v14_4.next();
                            v2_6.getClass();
                            int v2_8 = ((java.util.Map$Entry) v2_6).getValue();
                            v2_8.getClass();
                            if ((v0_3 - ((Number) v2_8).longValue()) > 1000) {
                                v14_4.remove();
                            }
                        }
                        String v14_5 = xx4.a(v12_11);
                        java.util.concurrent.ExecutorService v0_4 = System.currentTimeMillis();
                        v14_5.getClass();
                        try {
                            java.util.concurrent.ExecutorService v0_9;
                            StringBuilder v3_4 = u65.c.keySet();
                            v3_4.getClass();
                            String v4_1 = u65.d;
                            v4_1.getClass();
                            long v5_0 = v14_5.b;
                        } catch (String v12_1) {
                            throw v12_1;
                        }
                        if ((v5_0 == 0) || ((v0_4 - v5_0.longValue()) <= 86400000)) {
                            java.util.concurrent.ExecutorService v0_7 = v14_5.a;
                            if (v0_7 != null) {
                                if (v0_7.length() != 0) {
                                    if ((v3_4.contains(v0_7)) || (v4_1.contains(v0_7))) {
                                        v0_9 = v65.b;
                                        if (v0_9 == v65.a) {
                                            ln v1_5 = v14_5.a;
                                            if (v1_5 != null) {
                                                if (v1_5.length() != 0) {
                                                    v4_1.add(v1_5);
                                                } else {
                                                }
                                            }
                                        }
                                        String v14_6;
                                        java.util.concurrent.ExecutorService v0_10 = v0_9.ordinal();
                                        if (v0_10 == null) {
                                            v14_6 = kotlin.TuplesKt.to(Boolean.TRUE, v14_5);
                                        } else {
                                            if (v0_10 == 1) {
                                                ec4.w("已执行/处理中 msgId 已跳过 msgId=", v14_5.a, "YunkePushMqttClient");
                                                v14_6 = kotlin.TuplesKt.to(Boolean.FALSE, v14_5);
                                            } else {
                                                if (v0_10 != 2) {
                                                    wq1.q();
                                                    return;
                                                } else {
                                                    ln v1_9 = v14_5.a;
                                                    int v2_3 = v14_5.b;
                                                    StringBuilder v3_7 = new StringBuilder("指令已过期已跳过 msgId=");
                                                    v3_7.append(v1_9);
                                                    v3_7.append(" timestampMs=");
                                                    v3_7.append(v2_3);
                                                    com.yunke.lib_common.util.LogUtil.w("YunkePushMqttClient", v3_7.toString());
                                                    java.util.concurrent.ExecutorService v0_15 = v14_5.a;
                                                    if ((v0_15 != null) && (v0_15.length() != 0)) {
                                                        u65.c(((java.util.Collection) kotlin.collections.CollectionsKt.listOf(v0_15)));
                                                    }
                                                    v14_6 = kotlin.TuplesKt.to(Boolean.FALSE, v14_5);
                                                }
                                            }
                                        }
                                        java.util.concurrent.ExecutorService v0_21 = ((Boolean) v14_6.component1()).booleanValue();
                                        String v14_7 = v14_6.component2();
                                        if (v0_21 != null) {
                                            String v14_9 = ((s65) v14_7).a;
                                            qq0.s("收到推送 topic=", p13, " payload=", v12_11, "YunkeMqttSessionManager");
                                            if ((!kotlin.text.StringsKt.isBlank(v12_11)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v12_11, "offline"))) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_11, "checkMqttStatus")) {
                                                    if (v14_9 == null) {
                                                        v14_9 = xx4.a(v12_11).a;
                                                    }
                                                    n65.b.execute(new ln(v12_11, n65.h.get(), 7, v14_9));
                                                } else {
                                                    com.yunke.lib_common.util.LogUtil.w("YunkeMqttSessionManager", "checkMqttStatus，忽略");
                                                }
                                            }
                                        }
                                        return;
                                    }
                                } else {
                                }
                            }
                            v0_9 = v65.a;
                        } else {
                            v0_9 = v65.c;
                        }
                    } else {
                        ec4.t(ec4.g((v0_3 - v3_1.longValue()), "重复消息已跳过 topic=", p13, " interval="), "ms", "YunkePushMqttClient");
                    }
                }
            } else {
                v2_21.g("YunkeMqttClient");
                String v12_5 = new Object[0];
                mi4.h(v12_5);
                return;
            }
        }
        return;
    }
}
