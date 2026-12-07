package com.yunke.mqtt;
public final class YunkeMqttClient$Companion {

    private YunkeMqttClient$Companion()
    {
        return;
    }

    public synthetic YunkeMqttClient$Companion(int p1)
    {
        return;
    }

    public final Object a(String p6, kotlin.coroutines.jvm.internal.ContinuationImpl p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.mqtt.YunkeMqttClient$Companion$assertNotBlacklisted$1)) {
            v0_2 = new com.yunke.mqtt.YunkeMqttClient$Companion$assertNotBlacklisted$1(this, p7);
        } else {
            v0_2 = ((com.yunke.mqtt.YunkeMqttClient$Companion$assertNotBlacklisted$1) p7);
            int v1_2 = ((com.yunke.mqtt.YunkeMqttClient$Companion$assertNotBlacklisted$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.mqtt.YunkeMqttClient$Companion$assertNotBlacklisted$1) p7).label = (v1_2 - -2147483648);
            }
        }
        SecurityException v5_1 = v0_2.result;
        String v7_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = v0_2.label;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            wk4.a.g("YunkeMqttClient");
            SecurityException v5_3 = new Object[0];
            mi4.d(v5_3);
            v0_2.L$0 = p6;
            v0_2.label = 1;
            com.yunke.mqtt.utils.NetworkUtils.a.getClass();
            v5_1 = com.yunke.mqtt.utils.NetworkUtils.a(p6, v0_2);
            if (v5_1 == v7_1) {
                return v7_1;
            }
        } else {
            if (v1_1 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                p6 = ((String) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        SecurityException v5_7 = ((com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse) v5_1);
        if (v5_7 != null) {
            if (v5_7.a) {
                wk4.a.g("YunkeMqttClient");
                SecurityException v5_10 = new Object[0];
                mi4.h(v5_10);
                SecurityException v5_11 = new SecurityException;
                v5_11(ee.i("客户端 ", p6, " 在黑名单中，无法创建MQTT连接"));
                throw v5_11;
            } else {
                wk4.a.g("YunkeMqttClient");
                SecurityException v5_13 = new Object[0];
                mi4.d(v5_13);
            }
        } else {
            wk4.a.g("YunkeMqttClient");
            SecurityException v5_15 = new Object[0];
            mi4.h(v5_15);
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void b()
    {
        kotlin.Unit v0_0 = com.yunke.mqtt.YunkeMqttClient.q;
        if (v0_0 != null) {
            v0_0.f();
        }
        com.yunke.mqtt.YunkeMqttClient.q = 0;
        return;
    }

    public final Object c(android.content.Context p14, String p15, String p16, String p17, String p18, String p19, int p20, kotlin.coroutines.jvm.internal.ContinuationImpl p21)
    {
        android.content.Context v3_1;
        if (!(p21 instanceof com.yunke.mqtt.YunkeMqttClient$Companion$getInstance$1)) {
            v3_1 = new com.yunke.mqtt.YunkeMqttClient$Companion$getInstance$1(this, p21);
        } else {
            v3_1 = ((com.yunke.mqtt.YunkeMqttClient$Companion$getInstance$1) p21);
            String v4_2 = ((com.yunke.mqtt.YunkeMqttClient$Companion$getInstance$1) p21).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.mqtt.YunkeMqttClient$Companion$getInstance$1) p21).label = (v4_2 - -2147483648);
            }
        }
        String v5_5;
        String v7_1;
        int v12;
        com.yunke.mqtt.YunkeMqttClient v9_1;
        String v10;
        android.content.Context v3_4;
        String v11;
        android.content.Context v2_8 = v3_1.result;
        String v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_0 = v3_1.label;
        if (v5_0 == null) {
            kotlin.ResultKt.throwOnFailure(v2_8);
            try {
                android.content.Context v2_10 = com.yunke.mqtt.YunkeMqttClient.q;
            } catch (com.yunke.mqtt.YunkeMqttClient v0_6) {
                throw v0_6;
            }
            if ((v2_10 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_10.b, p15)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v2_10.c, p16)))) {
                android.content.Context v2_12 = ec4.c(p15, "-", p16);
                v3_1.L$0 = p14;
                v3_1.L$1 = p15;
                v3_1.L$2 = p16;
                v3_1.L$3 = p17;
                v10 = p18;
                v3_1.L$4 = p18;
                v11 = p19;
                v3_1.L$5 = p19;
                v12 = p20;
                v3_1.I$0 = p20;
                v3_1.label = 1;
                if (this.a(v2_12, v3_1) != v4_1) {
                    v3_4 = p14;
                    v7_1 = p16;
                    v5_5 = p17;
                    v9_1 = p15;
                } else {
                    return v4_1;
                }
            } else {
                wk4.a.g("YunkeMqttClient");
                com.yunke.mqtt.YunkeMqttClient v0_8 = new Object[0];
                mi4.a(v0_8);
                return v2_10;
            }
        } else {
            if (v5_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                com.yunke.mqtt.YunkeMqttClient v0_10 = v3_1.I$0;
                Object[] v1_10 = ((String) v3_1.L$5);
                String v4_4 = ((String) v3_1.L$4);
                v5_5 = ((String) v3_1.L$3);
                v7_1 = ((String) v3_1.L$2);
                v9_1 = ((String) v3_1.L$1);
                v3_4 = ((android.content.Context) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v12 = v0_10;
                v11 = v1_10;
                v10 = v4_4;
            }
        }
        com.yunke.mqtt.YunkeMqttClient v0_4 = com.yunke.mqtt.YunkeMqttClient.q;
        if ((v0_4 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_4.b, v9_1)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_4.c, v7_1)))) {
            if (v0_4 != null) {
                Object[] v1_15 = wk4.a;
                v1_15.g("YunkeMqttClient");
                android.content.Context v2_0 = new Object[0];
                mi4.h(v2_0);
                v1_15.g("YunkeMqttClient");
                android.content.Context v2_2 = new Object[0];
                mi4.a(v2_2);
                v1_15.g("YunkeMqttClient");
                Object[] v1_1 = new Object[0];
                mi4.a(v1_1);
                v0_4.f();
                com.yunke.mqtt.YunkeMqttClient.q = 0;
            }
            com.yunke.mqtt.YunkeMqttClient v0_1 = wk4.a;
            v0_1.g("YunkeMqttClient");
            Object[] v1_3 = new Object[0];
            mi4.d(v1_3);
            Object[] v1_5 = kotlin.ranges.RangesKt.coerceIn(v12, 20, 50);
            if (v1_5 != v12) {
                v0_1.g("YunkeMqttClient");
                com.yunke.mqtt.YunkeMqttClient v0_2 = new Object[0];
                mi4.h(v0_2);
            }
            android.content.Context v2_6 = v3_4.getApplicationContext();
            v2_6.getClass();
            v0_4 = new com.yunke.mqtt.YunkeMqttClient(v2_6, v9_1, v7_1, v5_5, v10, v11, v1_5);
            com.yunke.mqtt.YunkeMqttClient.q = v0_4;
        } else {
            wk4.a.g("YunkeMqttClient");
            Object[] v1_7 = new Object[0];
            mi4.a(v1_7);
        }
        return v0_4;
    }
}
