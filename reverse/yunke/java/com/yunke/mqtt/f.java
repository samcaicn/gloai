package com.yunke.mqtt;
public final class f implements org.eclipse.paho.client.mqttv3.MqttCallbackExtended {
    public static final com.yunke.mqtt.f i;
    public org.eclipse.paho.android.service.MqttAndroidClient a;
    public kotlinx.coroutines.u1 b;
    public boolean c;
    public kotlinx.coroutines.u1 d;
    public com.yunke.mqtt.k e;
    public String f;
    public String g;
    public String h;

    static f()
    {
        com.yunke.mqtt.f.i = com.yunke.mqtt.a.a;
        return;
    }

    public f()
    {
        return;
    }

    public static final void a(com.yunke.mqtt.f p1)
    {
        try {
            if (p1.a == null) {
                p1.b();
                return;
            } else {
                return;
            }
        } catch (Throwable v0_1) {
            throw v0_1;
        }
    }

    public static void a(com.yunke.mqtt.f p2, String p3, org.eclipse.paho.client.mqttv3.MqttMessage p4)
    {
        p2.getClass();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "topic");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "mqttMessage");
        try {
            boolean v0_3 = p2.a;
        } catch (org.eclipse.paho.android.service.MqttAndroidClient v2_2) {
            Object[] v4_3 = new Object[0];
            timber.log.Timber.a.v("MqttManager").t(v2_2, "publish error", v4_3);
            return;
        }
        if ((v0_3) && (v0_3.isConnected() == 1)) {
            org.eclipse.paho.android.service.MqttAndroidClient v2_1 = p2.a;
            if (v2_1 != null) {
                v2_1.publish(p3, p4);
            }
        }
        return;
    }

    public final Object a(String p8, String p9, j4.p p10, kotlin.coroutines.c p11)
    {
        kotlin.l v7_1 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.mqtt.MqttManager$sendMessage$2(p9, this, p8, p10, 0), p11);
        if (v7_1 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v7_1;
        }
    }

    public final String a()
    {
        String v2_0;
        Object[] v0_1 = com.yunke.base.utils.j.a.d();
        String v1_2 = com.yunke.base.data.d.a;
        String v2_2 = v1_2.l();
        if (v2_2 == null) {
            v2_0 = "";
        } else {
            v2_0 = v2_2.getCompany();
            if (v2_0 == null) {
            }
        }
        String v1_1;
        String v1_0 = v1_2.l();
        if (v1_0 == null) {
            v1_1 = "";
        } else {
            v1_1 = v1_0.getUserId();
            if (v1_1 == null) {
            }
        }
        if ((v2_0.length() != 0) && (v0_1.length() != 0)) {
            String v3_1 = new StringBuilder();
            v3_1.append("LiveDirector/");
            v3_1.append(v1_1);
            this.f = v3_1.toString();
            String v3_4 = new StringBuilder();
            v3_4.append("LiveDirector/CONTROL/");
            v3_4.append(v0_1);
            this.h = v3_4.toString();
            String v5_1 = new StringBuilder;
            v5_1();
            v5_1.append("LiveDirector_");
            v5_1.append(v2_0);
            v5_1.append("_");
            v5_1.append(v0_1);
            v5_1.append("_");
            v5_1.append(v1_1);
            return v5_1.toString();
        } else {
            Object[] v0_3 = new Object[0];
            timber.log.Timber.a.k("buildClientId error", v0_3);
            return "";
        }
    }

    public final void b()
    {
        String v0 = this.a();
        if (v0.length() != 0) {
            String v7_4;
            com.yunke.mqtt.b v1_1 = com.yunke.base.YKAppContext.Companion;
            String v2_0 = v1_1.getContext().getEnvironmentProvider().a();
            org.eclipse.paho.client.mqttv3.MqttConnectOptions v3_1 = new org.eclipse.paho.client.mqttv3.MqttConnectOptions();
            v3_1.setUserName(v2_0.getMqttAccount());
            int v4_2 = v2_0.getMqttPassword().toCharArray();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "toCharArray(...)");
            v3_1.setPassword(v4_2);
            v3_1.setAutomaticReconnect(1);
            v3_1.setCleanSession(0);
            v3_1.setKeepAliveInterval(150);
            v3_1.setMaxReconnectDelay(30000);
            v3_1.setSocketFactory(com.android.sdk.net.core.https.HttpsUtils.getSslSocketFactory(0, 0, 0).sSLSocketFactory);
            String v7_3 = com.yunke.base.data.d.a.l();
            if (v7_3 == null) {
                v7_4 = "";
            } else {
                v7_4 = v7_3.getUserId();
                if (v7_4 == null) {
                }
            }
            byte[] v8_1 = new StringBuilder();
            v8_1.append("status/LiveDirector/");
            v8_1.append(v7_4);
            String v7_5 = v8_1.toString();
            byte[] v8_3 = "offline".getBytes(kotlin.text.c.b);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "getBytes(...)");
            v3_1.setWill(v7_5, v8_3, 2, 0);
            org.eclipse.paho.android.service.MqttAndroidClient v5_3 = new org.eclipse.paho.android.service.MqttAndroidClient(v1_1.getContext(), v2_0.getMqttUrl(), v0);
            v5_3.setCallback(this);
            com.yunke.mqtt.j.c.a(1);
            v5_3.connect(v3_1, 0, new com.yunke.mqtt.b(v0));
            this.a = v5_3;
            return;
        } else {
            return;
        }
    }

    public final declared_synchronized void c()
    {
        if (this.a == null) {
            int v1_3 = new Object[0];
            timber.log.Timber.a.v("MqttManager").k("mqttClient start", v1_3);
            if (com.yunke.mqtt.j.c.b != 1) {
                this.c = 1;
                this.b();
                kotlinx.coroutines.u1 v0_3 = this.d;
                if (v0_3 != null) {
                    kotlinx.coroutines.u1$a.b(v0_3, 0, 1, 0);
                }
                this.d = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.mqtt.MqttManager$listenNetworkState$1(this, 0), 3, 0);
                this.b = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.mqtt.MqttManager$listenNetworkState$2(this, 0), 3, 0);
                return;
            }
        } else {
        }
        return;
    }

    public final void connectComplete(boolean p4, String p5)
    {
        com.yunke.base.YKAppContext v0_4 = timber.log.Timber.a.v("MqttManager");
        int v1_4 = new StringBuilder();
        v1_4.append("connectComplete: ");
        v1_4.append(p4);
        v1_4.append(", ");
        v1_4.append(p5);
        int v1_2 = new Object[0];
        v0_4.k(v1_4.toString(), v1_2);
        if (this.e == null) {
            this.e = new com.yunke.mqtt.k();
        }
        com.yunke.mqtt.g.a.setValue(0);
        int v5_6 = this.e;
        if (v5_6 != 0) {
            v5_6.a(com.yunke.base.YKAppContext.Companion.getContext());
        }
        if (p4 == null) {
            com.yunke.mqtt.j.c.a(2);
            this.e();
            this.f();
            return;
        } else {
            com.yunke.mqtt.j.c.a(2);
            this.e();
            this.f();
            return;
        }
    }

    public final void connectionLost(Throwable p4)
    {
        com.yunke.mqtt.j v4_3;
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("MqttManager");
        if (p4 == null) {
            v4_3 = 0;
        } else {
            v4_3 = p4.getMessage();
        }
        int v1_3 = new StringBuilder();
        v1_3.append("connectionLost: ");
        v1_3.append(v4_3);
        Object[] v2_1 = new Object[0];
        v0_1.r(v1_3.toString(), v2_1);
        com.yunke.mqtt.j.c.a(0);
        if (this.e != null) {
            com.yunke.mqtt.k.b(com.yunke.base.YKAppContext.Companion.getContext());
        }
        return;
    }

    public final void d()
    {
        int v2_0 = new Object[0];
        timber.log.Timber.a.k("stop", v2_0);
        this.c = 0;
        try {
            int v0_4 = this.a;
        } catch (int v0_5) {
            timber.log.Timber.a.s(v0_5);
            try {
                int v0_1 = this.a;
            } catch (int v0_2) {
                timber.log.Timber.a.s(v0_2);
                this.a = 0;
                this.g = 0;
                this.f = 0;
                kotlinx.coroutines.u1 v1_2 = this.d;
                if (v1_2 != null) {
                    kotlinx.coroutines.u1$a.b(v1_2, 0, 1, 0);
                }
                kotlinx.coroutines.u1 v1_3 = this.b;
                if (v1_3 != null) {
                    kotlinx.coroutines.u1$a.b(v1_3, 0, 1, 0);
                }
                if (this.e != null) {
                    com.yunke.mqtt.k.b(com.yunke.base.YKAppContext.Companion.getContext());
                }
                return;
            }
            if (v0_1 == 0) {
            } else {
                v0_1.close();
            }
        }
        if (v0_4 == 0) {
        } else {
            v0_4.disconnect();
        }
    }

    public final void deliveryComplete(org.eclipse.paho.client.mqttv3.IMqttDeliveryToken p1)
    {
        if (p1 != null) {
            p1.getMessage();
        }
        return;
    }

    public final void e()
    {
        String v3_2 = new Object[0];
        timber.log.Timber.a.v("MqttManager").k("subscribe", v3_2);
        String v0_6 = this.g;
        if (v0_6 != null) {
            String v3_0 = this.a;
            if (v3_0 != null) {
                v3_0.unsubscribe(v0_6);
            }
        }
        String v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.subscribe(this.f, 2);
        }
        this.g = this.f;
        return;
    }

    public final void f()
    {
        Object[] v3 = new Object[0];
        timber.log.Timber.a.v("MqttManager").k("subscribeRemoteControlTopic", v3);
        try {
            timber.log.Timber$b v0_4 = this.a;
        } catch (String v5_1) {
            Object[] v1_1 = new Object[0];
            timber.log.Timber.a.v("MqttManager").t(v5_1, "subscribe", v1_1);
            return;
        }
        if (v0_4 == null) {
            return;
        } else {
            v0_4.subscribe(this.h, 0);
            return;
        }
    }

    public final void messageArrived(String p3, org.eclipse.paho.client.mqttv3.MqttMessage p4)
    {
        try {
            if ((p3 != null) && ((p4 != null) && (p4.getPayload() != null))) {
                Object[] v4_8 = p4.getPayload();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "getPayload(...)");
                String v0_0 = new String(v4_8, kotlin.text.c.b);
                try {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, this.f)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(p3, this.h)) {
                            com.yunke.mqtt.h.d(v0_0);
                        }
                    } else {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "offline")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "{}")) {
                                timber.log.Timber$b v2_8 = timber.log.Timber.a.v("MqttManager");
                                Object[] v4_5 = new StringBuilder();
                                v4_5.append("messageArrived: ");
                                v4_5.append(p3);
                                v4_5.append(", ");
                                v4_5.append(v0_0);
                                Object[] v4_7 = new Object[0];
                                v2_8.k(v4_5.toString(), v4_7);
                                com.yunke.mqtt.h.c(v0_0);
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                } catch (timber.log.Timber$b v2_10) {
                    kotlin.Result.constructor-impl(kotlin.e.a(v2_10));
                }
                kotlin.Result.constructor-impl(kotlin.l.a);
                return;
            }
        } catch (Exception) {
        }
        return;
    }
}
