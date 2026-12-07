package com.yunke.lib_ble_audio.provider;
public final class BleControlProvider extends android.content.ContentProvider {
    public static final java.util.Set e;
    public static final java.util.Set f;
    public static final java.util.concurrent.atomic.AtomicLong g;
    public volatile mt a;
    public volatile long b;
    public volatile rs c;
    public final java.util.concurrent.ConcurrentHashMap d;

    static BleControlProvider()
    {
        com.yunke.lib_ble_audio.provider.BleControlProvider.e = kotlin.collections.SetsKt.setOf("touch_move");
        String v3 = "touch_down";
        String v5 = "touch_up";
        String v7 = "key_combo";
        String v9 = "key_down";
        com.yunke.lib_ble_audio.provider.BleControlProvider.f = kotlin.collections.SetsKt.setOf(new String[] {"touch_tap", "key_shortcut"}));
        com.yunke.lib_ble_audio.provider.BleControlProvider.g = new java.util.concurrent.atomic.AtomicLong(0);
        return;
    }

    public BleControlProvider()
    {
        this.d = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    public static android.os.Bundle a(pr p5)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        String v2_0 = 0;
        String v4 = "ok";
        if (!(p5 instanceof nr)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, or.b)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, or.c)) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, or.d)) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, or.a)) {
                            wq1.q();
                            return 0;
                        } else {
                            v0_1.putBoolean("ok", 0);
                            v0_1.putString("reason", "ack_timeout");
                            return v0_1;
                        }
                    } else {
                        v0_1.putBoolean("ok", 0);
                        v0_1.putString("reason", "write_failed");
                        return v0_1;
                    }
                } else {
                    v0_1.putBoolean("ok", 0);
                    v0_1.putString("reason", "not_supported");
                    return v0_1;
                }
            } else {
                v0_1.putBoolean("ok", 0);
                v0_1.putString("reason", "not_connected");
                return v0_1;
            }
        } else {
            String v5_9 = ((nr) p5).a.b;
            if (v5_9 == null) {
                v2_0 = 1;
            }
            v0_1.putBoolean("ok", v2_0);
            if (v2_0 == null) {
                v4 = "device_not_ok";
            }
            String v5_14;
            v0_1.putString("reason", v4);
            v0_1.putInt("device_result", (v5_9 & 255));
            if (v5_9 != null) {
                if (v5_9 != 1) {
                    if (v5_9 != 2) {
                        if (v5_9 != 3) {
                            if (v5_9 != 4) {
                                if (v5_9 != 5) {
                                    v5_14 = ee.i("UNKNOWN(0x", String.format("%02X", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(v5_9)}), 1)), ")");
                                } else {
                                    v5_14 = "UNKNOWN_CMD";
                                }
                            } else {
                                v5_14 = "OTA_BLOCKED";
                            }
                        } else {
                            v5_14 = "BAD_LEN";
                        }
                    } else {
                        v5_14 = "BUSY";
                    }
                } else {
                    v5_14 = "FAIL";
                }
            } else {
                v5_14 = "OK";
            }
            v0_1.putString("device_result_str", v5_14);
            return v0_1;
        }
    }

    public static android.os.Bundle c(String p3)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBoolean("ok", 0);
        v0_1.putString("reason", p3);
        return v0_1;
    }

    public static android.os.Bundle d(rs p1)
    {
        if ((p1.M) || (!p1.Q())) {
            return com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_connected");
        } else {
            return com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_authenticated");
        }
    }

    public static android.os.Bundle e(rs p11, android.os.Bundle p12)
    {
        if ((p12 != null) && ((p12.containsKey("modifier")) && ((p12.containsKey("keycode")) && (p12.containsKey("hold_ms"))))) {
            if (p11.Q()) {
                if (p11.S()) {
                    byte v5 = ((byte) p12.getInt("modifier"));
                    byte v6 = ((byte) p12.getInt("keycode"));
                    int v7 = p12.getInt("hold_ms");
                    long v8 = p12.getLong("ack_timeout_ms", 500);
                    if (v8 > 0) {
                        return com.yunke.lib_ble_audio.provider.BleControlProvider.a(((pr) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new pt(p11, v5, v6, v7, v8, 0), 1, 0)));
                    } else {
                        boolean v2_1 = 0;
                        if (rs.n(p11, "keyCombo", 0, 10)) {
                            v2_1 = p11.I0(nt.b(v5, v6, v7), 0);
                            android.os.Bundle v11_9 = qq0.m("keyCombo: mod=0x", String.format("%02X", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(v5)}), 1)), " kc=0x", String.format("%02X", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(v6)}), 1)), " hold=");
                            v11_9.append(v7);
                            v11_9.append("ms → ");
                            v11_9.append(v2_1);
                            com.yunke.lib_common.util.LogUtil.i("BleAudioManager", v11_9.toString());
                        }
                        return com.yunke.lib_ble_audio.provider.BleControlProvider.f(v2_1);
                    }
                } else {
                    return com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_supported");
                }
            } else {
                return com.yunke.lib_ble_audio.provider.BleControlProvider.d(p11);
            }
        } else {
            return com.yunke.lib_ble_audio.provider.BleControlProvider.c("bad_arg");
        }
    }

    public static android.os.Bundle f(boolean p2)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        String v1 = "ok";
        v0_1.putBoolean("ok", p2);
        if (p2 == null) {
            v1 = "write_failed";
        }
        v0_1.putString("reason", v1);
        return v0_1;
    }

    public static String g(android.os.Bundle p9, String p10)
    {
        if ((p9 != null) && (!p9.isEmpty())) {
            switch (p10.hashCode()) {
                case -1660506194:
                    if (p10.equals("key_combo")) {
                        String v10_12 = Integer.toString(p9.getInt("modifier"), kotlin.text.CharsKt.checkRadix(16));
                        v10_12.getClass();
                        String v0_10 = Integer.toString(p9.getInt("keycode"), kotlin.text.CharsKt.checkRadix(16));
                        v0_10.getClass();
                        String v9_8 = p9.getInt("hold_ms", -1);
                        String v10_14 = qq0.m("mod=0x", v10_12, ",key=0x", v0_10, ",hold=");
                        v10_14.append(v9_8);
                        return v10_14.toString();
                    } else {
                    }
                case -1597526622:
                    if (p10.equals("touch_down")) {
                        String v10_8 = p9.getFloat("px");
                        String v0_5 = p9.getFloat("py");
                        String v9_6 = p9.getInt("hold_ms", -1);
                        float v2_1 = new StringBuilder("px=");
                        v2_1.append(v10_8);
                        v2_1.append(",py=");
                        v2_1.append(v0_5);
                        v2_1.append(",hold=");
                        v2_1.append(v9_6);
                        return v2_1.toString();
                    } else {
                    }
                case -1597258543:
                    if (p10.equals("touch_move")) {
                        v10_8 = p9.getFloat("px");
                        v0_5 = p9.getFloat("py");
                        v9_6 = p9.getInt("hold_ms", -1);
                        v2_1 = new StringBuilder("px=");
                        v2_1.append(v10_8);
                        v2_1.append(",py=");
                        v2_1.append(v0_5);
                        v2_1.append(",hold=");
                        v2_1.append(v9_6);
                        return v2_1.toString();
                    } else {
                    }
                case -1552239171:
                    if (p10.equals("volume_set")) {
                        return ee.f(p9.getInt("level", -1), "level=");
                    } else {
                    }
                case -815118909:
                    if (p10.equals("key_tap")) {
                        String v10_1 = Integer.toString(p9.getInt("modifier"), kotlin.text.CharsKt.checkRadix(16));
                        v10_1.getClass();
                        String v9_2 = Integer.toString(p9.getInt("keycode"), kotlin.text.CharsKt.checkRadix(16));
                        v9_2.getClass();
                        return qq0.h("mod=0x", v10_1, ",key=0x", v9_2);
                    } else {
                    }
                case -534228686:
                    if (p10.equals("key_type_text")) {
                        String v9_18 = p9.getString("text");
                        if (v9_18 == null) {
                            v9_18 = "";
                        }
                        return ee.f(v9_18.length(), "textLen=");
                    } else {
                    }
                case 364123811:
                    if (p10.equals("touch_tap")) {
                        v10_8 = p9.getFloat("px");
                        v0_5 = p9.getFloat("py");
                        v9_6 = p9.getInt("hold_ms", -1);
                        v2_1 = new StringBuilder("px=");
                        v2_1.append(v10_8);
                        v2_1.append(",py=");
                        v2_1.append(v0_5);
                        v2_1.append(",hold=");
                        v2_1.append(v9_6);
                        return v2_1.toString();
                    } else {
                    }
                case 500654722:
                    if (p10.equals("key_down")) {
                        v10_1 = Integer.toString(p9.getInt("modifier"), kotlin.text.CharsKt.checkRadix(16));
                        v10_1.getClass();
                        v9_2 = Integer.toString(p9.getInt("keycode"), kotlin.text.CharsKt.checkRadix(16));
                        v9_2.getClass();
                        return qq0.h("mod=0x", v10_1, ",key=0x", v9_2);
                    } else {
                    }
                case 1563175462:
                    if (p10.equals("key_shortcut")) {
                        String v9_16 = Integer.toString(p9.getInt("shortcut_id"), kotlin.text.CharsKt.checkRadix(16));
                        v9_16.getClass();
                        return "shortcut=0x".concat(v9_16);
                    } else {
                    }
                case 2030360122:
                    if (p10.equals("touch_swipe")) {
                        String v10_19 = p9.getFloat("px1");
                        String v0_14 = p9.getFloat("py1");
                        float v1_1 = p9.getFloat("px2");
                        float v2_3 = p9.getFloat("py2");
                        String v9_13 = p9.getInt("duration_ms", -1);
                        StringBuilder v3_3 = new StringBuilder("p1=(");
                        v3_3.append(v10_19);
                        v3_3.append(",");
                        v3_3.append(v0_14);
                        v3_3.append("),p2=(");
                        v3_3.append(v1_1);
                        v3_3.append(",");
                        v3_3.append(v2_3);
                        v3_3.append("),dur=");
                        v3_3.append(v9_13);
                        return v3_3.toString();
                    } else {
                    }
                default:
            }
            String v9_10 = p9.keySet();
            if (!v9_10.isEmpty()) {
                String v10_17 = new StringBuilder("keys=");
                v10_17.append(v9_10);
                return v10_17.toString();
            }
        }
        return "{}";
    }

    public final void b(String p19, String p20, boolean p21)
    {
        long v3_4 = ec4.c(p19, "#", p20);
        long v4_1 = (System.currentTimeMillis() / 1000);
        String v6_1 = this.d;
        int v7_0 = v6_1.get(v3_4);
        if (v7_0 == 0) {
            v7_0 = new long[3];
            long v3_0 = v6_1.putIfAbsent(v3_4, v7_0);
            if (v3_0 != 0) {
                v7_0 = v3_0;
            }
        }
        int v7_2 = ((long[]) v7_0);
        int v8_0 = v7_2[0];
        if (v8_0 != v4_1) {
            int v18_1;
            long v16;
            if (v8_0 == 0) {
                v18_1 = 0;
                v16 = v4_1;
            } else {
                int v8_1 = v7_2[1];
                if (v8_1 <= 0) {
                } else {
                    int v14 = v7_2[2];
                    v18_1 = 0;
                    v16 = v4_1;
                    long v3_3 = (v8_1 - v14);
                    StringBuilder v5_1 = new StringBuilder("[call<agg] from=");
                    v5_1.append(p19);
                    v5_1.append(" method=");
                    v5_1.append(p20);
                    v5_1.append(" in 1s count=");
                    v5_1.append(v8_1);
                    v5_1.append(" ok=");
                    v5_1.append(v14);
                    v5_1.append(" fail=");
                    v5_1.append(v3_3);
                    com.yunke.lib_common.util.LogUtil.i("BleControlProvider", v5_1.toString());
                }
            }
            v7_2[v18_1] = v16;
            v7_2[1] = 0;
            v7_2[2] = 0;
        }
        v7_2[1] = (v7_2[1] + 1);
        if (p21) {
            v7_2[2] = (v7_2[2] + 1);
        }
        return;
    }

    public final android.os.Bundle call(String p56, String p57, android.os.Bundle p58)
    {
        android.os.Bundle v8_22;
        p56.getClass();
        String v0_154 = this.getContext();
        if (v0_154 != null) {
            try {
                String v0_0 = v0_154.getApplicationContext();
                v0_0.getClass();
                String v0_60 = kotlin.Result.constructor-impl(pq.o.l(v0_0));
            } catch (String v0_82) {
                v0_60 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_82));
            }
            if (kotlin.Result.isFailure-impl(v0_60)) {
                v0_60 = 0;
            }
            String v0_145 = ((pq) v0_60);
            if (v0_145 == null) {
                v8_22 = 0;
            } else {
                String v0_146 = v0_145.a;
                if (v0_146 == null) {
                } else {
                    if (this.c != v0_146) {
                        v0_146.a2 = new j0(this, 11);
                        this.c = v0_146;
                    }
                    v8_22 = v0_146;
                }
            }
        }
        if (v8_22 != null) {
            try {
                String v0_151 = kotlin.Result.constructor-impl(this.getCallingPackage());
            } catch (String v0_152) {
                v0_151 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_152));
            }
            if (kotlin.Result.isFailure-impl(v0_151)) {
                v0_151 = 0;
            }
            String v0_155 = ((String) v0_151);
            if (v0_155 == null) {
                v0_155 = "unknown";
            }
            int v11_30;
            int v5_48 = System.nanoTime();
            boolean v17 = com.yunke.lib_ble_audio.provider.BleControlProvider.e.contains(p56);
            String v18_1 = com.yunke.lib_ble_audio.provider.BleControlProvider.f.contains(p56);
            if (v18_1 == null) {
                v11_30 = 0;
            } else {
                v11_30 = com.yunke.lib_ble_audio.provider.BleControlProvider.g.incrementAndGet();
            }
            long v19_3;
            String v23;
            boolean v21;
            if (v17) {
                v21 = v5_48;
                v23 = v11_30;
                v19_3 = 0;
            } else {
                v19_3 = 0;
                java.util.UUID v9_39 = ((lr) v8_22.c.getValue()).getClass().getSimpleName();
                int v10_43 = v8_22.Q();
                v21 = v5_48;
                int v5_63 = v8_22.M;
                String v6_50 = com.yunke.lib_ble_audio.provider.BleControlProvider.g(p58, p56);
                v23 = v11_30;
                String v1_191 = qq0.m("[call>] from=", v0_155, " method=", p56, " state=");
                qq0.y(v1_191, v9_39, " connected=", v10_43, " authenticated=");
                v1_191.append(v5_63);
                v1_191.append(" extras=");
                v1_191.append(v6_50);
                com.yunke.lib_common.util.LogUtil.i("BleControlProvider", v1_191.toString());
            }
            int v16_0;
            int v27_1;
            int v12_2;
            int v5_10 = 500;
            if (v18_1 == null) {
                v27_1 = v8_22;
                v16_0 = "BleControlProvider";
                v12_2 = v23;
            } else {
                int v11_2 = com.yunke.lib_ble_audio.provider.BleControlProvider.g(p58, p56);
                if (p58 != null) {
                    v5_10 = p58.getLong("ack_timeout_ms", 500);
                }
                v16_0 = "BleControlProvider";
                String v15_3 = v8_22.M;
                v27_1 = v8_22;
                boolean v29 = v8_22.Q();
                v12_2 = v23;
                android.os.Bundle v8_4 = s12.n(v12_2, "[CALL>] req=", " from=", v0_155);
                qq0.x(v8_4, " method=", p56, " extras=", v11_2);
                ec4.s(v8_4, " ackTimeoutMs=", v5_10, " connected=");
                v8_4.append(v29);
                v8_4.append(" authenticated=");
                v8_4.append(v15_3);
                com.yunke.lib_common.util.LogUtil.i("BleHidTrace", v8_4.toString());
            }
            String v0_157;
            int v5_13;
            String v4_16;
            int v5_15;
            int v3_5;
            int v3_6;
            String v15_0;
            String v15_2;
            String v13_0;
            int v5_2;
            String v51;
            String v1_80;
            java.util.UUID v9_1;
            String v6_7;
            com.yunke.lib_ble_audio.provider.BleControlProvider v2_1;
            String v6_8;
            String v0_149;
            int v27_0;
            String v0_5;
            String v6_30;
            String v53;
            String v1_13;
            int v27_3;
            String v1_140;
            int v27_4;
            String v4_12;
            String v54;
            String v0_156;
            String v32 = v0_155;
            int v34 = "device_result_str";
            String v35 = "type_timeout_chunks";
            String v36 = v12_2;
            java.util.UUID v38 = "type_write_failed_at";
            int v39 = "type_ok_chunks";
            android.os.Bundle v44 = "key_type_text";
            String v47 = "type_total_chunks";
            String v48 = "reason";
            switch (p56.hashCode()) {
                case -2128282144:
                    v15_2 = "ok";
                    android.os.Bundle v8_18 = v27_1;
                    v51 = v36;
                    v53 = " from=";
                    v54 = "BleHidTrace";
                    v5_2 = p56;
                    v27_0 = v16_0;
                    v2_1 = this;
                    if (p56.equals("volume_up")) {
                        if (v8_18.Q()) {
                            v8_18.s0(80);
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v8_18);
                        }
                    } else {
                        v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("unknown_method");
                    }
                    break;
                case -2085549866:
                    v15_2 = "ok";
                    v27_0 = v16_0;
                    v51 = v36;
                    v53 = " from=";
                    v54 = "BleHidTrace";
                    v5_2 = p56;
                    if (p56.equals("state_usb")) {
                        int v11_20;
                        v2_1 = this;
                        String v0_130 = this.a;
                        int v3_15 = new android.os.Bundle();
                        v3_15.putBoolean("ok", 1);
                        if ((v0_130 == null) || (v0_130.a != 0)) {
                            v11_20 = 0;
                        } else {
                            v11_20 = 1;
                        }
                        int v11_21;
                        v3_15.putBoolean("connected", v11_20);
                        if ((v0_130 == null) || (v0_130.b != 1)) {
                            v11_21 = 0;
                        } else {
                            v11_21 = 1;
                        }
                        int v11_23;
                        v3_15.putBoolean("mic_active", v11_21);
                        if ((v0_130 == null) || (v0_130.c != 1)) {
                            v11_23 = 0;
                        } else {
                            v11_23 = 1;
                        }
                        String v4_36;
                        v3_15.putBoolean("spk_active", v11_23);
                        if (v0_130 == null) {
                            v4_36 = 0;
                        } else {
                            v4_36 = v0_130.a();
                        }
                        v3_15.putString("state_string", v4_36);
                        v3_15.putLong("last_update", this.b);
                        v0_5 = v3_15;
                    } else {
                        v2_1 = this;
                    }
                    break;
                case -1660506194:
                    v15_2 = "ok";
                    v51 = v36;
                    v53 = " from=";
                    v54 = "BleHidTrace";
                    v5_2 = p56;
                    v27_0 = v16_0;
                    if (p56.equals("key_combo")) {
                        v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.e(v27_1, p58);
                        v2_1 = this;
                    } else {
                    }
                    break;
                case -1597526622:
                    v15_2 = "ok";
                    int v3_11 = v27_1;
                    v51 = v36;
                    v53 = " from=";
                    v54 = "BleHidTrace";
                    v27_0 = v16_0;
                    v5_2 = p56;
                    if (p56.equals("touch_down")) {
                        if ((p58 != null) && ((p58.containsKey("px")) && (p58.containsKey("py")))) {
                            if (v3_11.Q()) {
                                if (v3_11.V()) {
                                    java.util.UUID v9_18 = p58.getFloat("px");
                                    String v4_29 = p58.getFloat("py");
                                    int v11_19 = p58.getLong("ack_timeout_ms", 500);
                                    if (v11_19 > 0) {
                                        v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.a(((pr) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new vt(v3_11, v9_18, v4_29, v11_19, 0), 1, 0)));
                                    } else {
                                        int v3_12;
                                        if (rs.o(v3_11, "touchDown")) {
                                            String v1_67 = v3_11.g0(v9_18, v4_29);
                                            String v6_20 = ((Number) v1_67.component1()).intValue();
                                            String v1_70 = ((Number) v1_67.component2()).intValue();
                                            v3_12 = rs.J0(v3_11, nt.h(-64, v6_20, v1_70));
                                            String v7_41 = new StringBuilder("touchDown: px=(");
                                            v7_41.append(v9_18);
                                            v7_41.append(", ");
                                            v7_41.append(v4_29);
                                            v7_41.append(") → logical=(");
                                            ax3.B(v7_41, v6_20, ", ", v1_70, "), result=");
                                            v7_41.append(v3_12);
                                            com.yunke.lib_common.util.LogUtil.i("BleAudioManager", v7_41.toString());
                                        } else {
                                            v3_12 = 0;
                                        }
                                        v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(v3_12);
                                    }
                                } else {
                                    v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_supported");
                                }
                            } else {
                                v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v3_11);
                            }
                        } else {
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("bad_arg");
                        }
                    } else {
                    }
                    break;
                case -1597258543:
                    v15_2 = "ok";
                    String v6_12 = v16_0;
                    int v11_17 = v27_1;
                    v51 = v36;
                    v53 = " from=";
                    v54 = "BleHidTrace";
                    if (p56.equals("touch_move")) {
                        if ((p58 != null) && ((p58.containsKey("px")) && (p58.containsKey("py")))) {
                            if (v11_17.Q()) {
                                if (v11_17.V()) {
                                    int v12_13 = p58.getFloat("px");
                                    String v7_32 = p58.getFloat("py");
                                    v34 = "device_result_str";
                                    v27_0 = v6_12;
                                    int v5_24 = v19_3;
                                    long v19_0 = p58.getLong("ack_timeout_ms", v5_24);
                                    if (v19_0 > v5_24) {
                                        v44 = "key_type_text";
                                        v48 = "reason";
                                        v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.a(((pr) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new wt(v11_17, v12_13, v7_32, v19_0, 0), 1, 0)));
                                        v2_1 = this;
                                        v5_2 = p56;
                                    } else {
                                        int v3_10;
                                        if (rs.n(v11_17, "touchMove", 0, 4)) {
                                            String v1_59 = v11_17.g0(v12_13, v7_32);
                                            int v5_28 = ((Number) v1_59.component1()).intValue();
                                            String v1_62 = ((Number) v1_59.component2()).intValue();
                                            String v6_15 = rs.J0(v11_17, nt.h(-63, v5_28, v1_62));
                                            v11_17.l2 = (v11_17.l2 + 1);
                                            v44 = "key_type_text";
                                            v48 = "reason";
                                            long v57_0 = System.currentTimeMillis();
                                            int v3_9 = (v57_0 - v11_17.m2);
                                            if (v3_9 > 1000) {
                                                com.yunke.lib_ble_audio.provider.BleControlProvider v2_4 = v11_17.l2;
                                                int v10_18 = new StringBuilder("touchMove: ");
                                                v10_18.append(v2_4);
                                                v10_18.append(" frames in last ");
                                                v10_18.append(v3_9);
                                                v10_18.append("ms (last px=(");
                                                v10_18.append(v12_13);
                                                v10_18.append(", ");
                                                v10_18.append(v7_32);
                                                v10_18.append(")→(");
                                                v10_18.append(v5_28);
                                                v10_18.append(", ");
                                                v10_18.append(v1_62);
                                                v10_18.append("), result=");
                                                v10_18.append(v6_15);
                                                v10_18.append(")");
                                                com.yunke.lib_common.util.LogUtil.i("BleAudioManager", v10_18.toString());
                                                v11_17.l2 = 0;
                                                v11_17.m2 = v57_0;
                                            }
                                            v3_10 = v6_15;
                                        } else {
                                            v44 = "key_type_text";
                                            v48 = "reason";
                                            v3_10 = 0;
                                        }
                                        v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(v3_10);
                                    }
                                } else {
                                    v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_supported");
                                }
                            } else {
                                v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v11_17);
                            }
                            v44 = "key_type_text";
                            v48 = "reason";
                            v34 = "device_result_str";
                            v27_0 = v6_12;
                            v5_2 = p56;
                        } else {
                            v44 = "key_type_text";
                            v48 = "reason";
                            v34 = "device_result_str";
                            v27_0 = v6_12;
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("bad_arg");
                        }
                    } else {
                        v44 = "key_type_text";
                        v48 = "reason";
                        v34 = "device_result_str";
                        v27_0 = v6_12;
                        v5_2 = p56;
                    }
                    break;
                case -1552239171:
                    v15_2 = "ok";
                    int v11_16 = v27_1;
                    v5_15 = "device_result_str";
                    v6_8 = "type_timeout_chunks";
                    v51 = v36;
                    v4_16 = "type_write_failed_at";
                    v3_6 = "type_ok_chunks";
                    if (p56.equals("volume_set")) {
                        if ((p58 != null) && (p58.containsKey("level"))) {
                            if (v11_16.Q()) {
                                v11_16.t0(82, ((byte) kotlin.ranges.RangesKt.coerceIn(p58.getInt("level"), 0, 100)));
                                v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                                v39 = v3_6;
                                v38 = v4_16;
                                v34 = v5_15;
                                v35 = v6_8;
                                v27_0 = v16_0;
                                v53 = " from=";
                                v54 = "BleHidTrace";
                            } else {
                                v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v11_16);
                            }
                        } else {
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("bad_arg");
                        }
                    } else {
                        v39 = v3_6;
                        v38 = v4_16;
                        v34 = v5_15;
                        v35 = v6_8;
                        v27_0 = v16_0;
                        v53 = " from=";
                        v54 = "BleHidTrace";
                    }
                    break;
                case -1331147335:
                    v15_2 = "ok";
                    int v11_15 = v27_1;
                    v5_15 = "device_result_str";
                    v6_8 = "type_timeout_chunks";
                    v51 = v36;
                    v4_16 = "type_write_failed_at";
                    v3_6 = "type_ok_chunks";
                    if (p56.equals("key_is_supported")) {
                        String v0_108;
                        String v1_50 = v11_15.Q;
                        android.os.Bundle v8_13 = new android.os.Bundle();
                        v8_13.putBoolean("ok", 1);
                        v8_13.putBoolean("supported", v11_15.S());
                        if (v1_50 == null) {
                            v0_108 = 0;
                        } else {
                            v0_108 = v1_50.c;
                        }
                        v8_13.putString("firmware", v0_108);
                        v39 = "type_ok_chunks";
                        v38 = "type_write_failed_at";
                        v34 = "device_result_str";
                        v35 = "type_timeout_chunks";
                        v0_5 = v8_13;
                    } else {
                    }
                    break;
                case -1313468873:
                    v15_2 = "ok";
                    int v11_13 = v27_1;
                    v5_15 = "device_result_str";
                    v6_8 = "type_timeout_chunks";
                    v51 = v36;
                    v4_16 = "type_write_failed_at";
                    v3_6 = "type_ok_chunks";
                    if (p56.equals("usb_disconnect")) {
                        if (v11_13.Q()) {
                            com.yunke.lib_common.util.LogUtil.i("BleAudioManager", "usbDisconnect: Sending USB_DISCONNECT command");
                            v11_13.s0(-122);
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v11_13);
                        }
                    } else {
                    }
                    break;
                case -1134672773:
                    v15_2 = "ok";
                    int v11_12 = v27_1;
                    v5_15 = "device_result_str";
                    v6_8 = "type_timeout_chunks";
                    v51 = v36;
                    v4_16 = "type_write_failed_at";
                    v3_6 = "type_ok_chunks";
                    if (p56.equals("key_up")) {
                        if (v11_12.Q()) {
                            if (v11_12.S()) {
                                String v0_91;
                                if (p58 == null) {
                                    v0_91 = 500;
                                } else {
                                    v0_91 = p58.getLong("ack_timeout_ms", 500);
                                }
                                if (v0_91 > v19_3) {
                                    v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.a(((pr) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new ut(v11_12, v0_91, 0), 1, 0)));
                                } else {
                                    String v0_99;
                                    if (rs.n(v11_12, "keyUp", 0, 10)) {
                                        String v0_98 = new byte[1];
                                        v0_98[0] = -44;
                                        v0_99 = rs.J0(v11_12, v0_98);
                                        String v1_46 = new StringBuilder("keyUp: result=");
                                        v1_46.append(v0_99);
                                        com.yunke.lib_common.util.LogUtil.i("BleAudioManager", v1_46.toString());
                                    } else {
                                        v0_99 = 0;
                                    }
                                    v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(v0_99);
                                }
                            } else {
                                v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_supported");
                            }
                        } else {
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v11_12);
                        }
                    } else {
                    }
                    break;
                case -1046413824:
                    v15_2 = "ok";
                    int v11_11 = v27_1;
                    v5_15 = "device_result_str";
                    v6_8 = "type_timeout_chunks";
                    v51 = v36;
                    v4_16 = "type_write_failed_at";
                    v3_6 = "type_ok_chunks";
                    if (p56.equals("call_hold")) {
                        if (v11_11.Q()) {
                            v11_11.s0(99);
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v11_11);
                        }
                    } else {
                    }
                    break;
                case -1046258854:
                    v15_2 = "ok";
                    int v11_10 = v27_1;
                    v5_15 = "device_result_str";
                    v6_8 = "type_timeout_chunks";
                    v51 = v36;
                    v4_16 = "type_write_failed_at";
                    v3_6 = "type_ok_chunks";
                    if (p56.equals("call_mute")) {
                        if (v11_10.Q()) {
                            v11_10.s0(100);
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v11_10);
                        }
                    } else {
                    }
                    break;
                case -875211097:
                    v15_2 = "ok";
                    int v11_9 = v27_1;
                    v5_15 = "device_result_str";
                    v6_8 = "type_timeout_chunks";
                    v51 = v36;
                    v4_16 = "type_write_failed_at";
                    v3_6 = "type_ok_chunks";
                    if (p56.equals("volume_down")) {
                        if (v11_9.Q()) {
                            v11_9.s0(81);
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v11_9);
                        }
                    } else {
                    }
                    break;
                case -874937314:
                    v15_2 = "ok";
                    int v11_8 = v27_1;
                    v5_15 = "device_result_str";
                    v6_8 = "type_timeout_chunks";
                    v51 = v36;
                    v4_16 = "type_write_failed_at";
                    v3_6 = "type_ok_chunks";
                    if (p56.equals("volume_mute")) {
                        if (v11_8.Q()) {
                            v11_8.s0(83);
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v11_8);
                        }
                    } else {
                    }
                    break;
                case -819538021:
                    v15_2 = "ok";
                    int v11_7 = v27_1;
                    v5_15 = "device_result_str";
                    v6_8 = "type_timeout_chunks";
                    v51 = v36;
                    v4_16 = "type_write_failed_at";
                    v3_6 = "type_ok_chunks";
                    if (p56.equals("touch_up")) {
                        if (v11_7.Q()) {
                            if (v11_7.V()) {
                                String v0_59;
                                if (p58 == null) {
                                    v0_59 = 500;
                                } else {
                                    v0_59 = p58.getLong("ack_timeout_ms", 500);
                                }
                                if (v0_59 > v19_3) {
                                    v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.a(((pr) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new zt(v11_7, v0_59, 0), 1, 0)));
                                } else {
                                    String v0_68;
                                    if (rs.o(v11_7, "touchUp")) {
                                        String v0_67 = new byte[1];
                                        v0_67[0] = -62;
                                        v0_68 = rs.J0(v11_7, v0_67);
                                        String v1_42 = new StringBuilder("touchUp: result=");
                                        v1_42.append(v0_68);
                                        com.yunke.lib_common.util.LogUtil.i("BleAudioManager", v1_42.toString());
                                    } else {
                                        v0_68 = 0;
                                    }
                                    v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(v0_68);
                                }
                            } else {
                                v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_supported");
                            }
                        } else {
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v11_7);
                        }
                    } else {
                    }
                    break;
                case -815118909:
                    String v7_14 = v27_1;
                    v5_15 = "device_result_str";
                    v6_8 = "type_timeout_chunks";
                    v51 = v36;
                    v3_6 = "type_ok_chunks";
                    if (p56.equals("key_tap")) {
                        if ((p58 != null) && ((p58.containsKey("modifier")) && (p58.containsKey("keycode")))) {
                            if (v7_14.Q()) {
                                if (v7_14.S()) {
                                    java.util.UUID v9_12 = ((byte) p58.getInt("modifier"));
                                    String v0_45 = ((byte) p58.getInt("keycode"));
                                    int v11_4 = p58.getLong("ack_timeout_ms", 500);
                                    if (v11_4 > v19_3) {
                                        v15_2 = "ok";
                                        v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.a(((pr) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new st(v7_14, v9_12, v0_45, v11_4, 0), 1, 0)));
                                        v39 = "type_ok_chunks";
                                    } else {
                                        String v1_39;
                                        if (rs.n(v7_14, "keyTap", 0, 10)) {
                                            String v1_38 = new byte[3];
                                            v1_38[0] = -48;
                                            v1_38[1] = v9_12;
                                            v1_38[2] = v0_45;
                                            v1_39 = rs.J0(v7_14, v1_38);
                                            String v0_53 = qq0.m("keyTap: mod=0x", String.format("%02X", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(v9_12)}), 1)), " kc=0x", String.format("%02X", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(v0_45)}), 1)), " → ");
                                            v0_53.append(v1_39);
                                            com.yunke.lib_common.util.LogUtil.i("BleAudioManager", v0_53.toString());
                                        } else {
                                            v1_39 = 0;
                                        }
                                        v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(v1_39);
                                    }
                                } else {
                                    v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_supported");
                                }
                            } else {
                                v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_14);
                            }
                            v39 = "type_ok_chunks";
                            v34 = "device_result_str";
                            v35 = "type_timeout_chunks";
                            v15_2 = "ok";
                        } else {
                            v15_2 = "ok";
                            v4_16 = "type_write_failed_at";
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("bad_arg");
                        }
                    } else {
                        v39 = "type_ok_chunks";
                        v34 = "device_result_str";
                        v35 = "type_timeout_chunks";
                        v15_2 = "ok";
                    }
                    break;
                case -803980468:
                    v13_0 = "ok";
                    String v7_10 = v27_1;
                    v5_13 = "device_result_str";
                    v6_7 = "type_timeout_chunks";
                    v9_1 = "type_write_failed_at";
                    v3_5 = "type_ok_chunks";
                    v15_0 = "reason";
                    if (p56.equals("state_connection")) {
                        String v0_31;
                        String v0_28 = ((lr) v7_10.c.getValue());
                        if (!(v0_28 instanceof hr)) {
                            if (!(v0_28 instanceof kr)) {
                                if (!(v0_28 instanceof gr)) {
                                    if (!(v0_28 instanceof fr)) {
                                        if (!(v0_28 instanceof jr)) {
                                            if (!(v0_28 instanceof ir)) {
                                                wq1.q();
                                                return 0;
                                            } else {
                                                v0_31 = kotlin.TuplesKt.to("Error", ((ir) v0_28).a);
                                            }
                                        } else {
                                            v0_31 = kotlin.TuplesKt.to("Reconnecting", 0);
                                        }
                                    } else {
                                        v0_31 = kotlin.TuplesKt.to("Connected", ((fr) v0_28).a);
                                    }
                                } else {
                                    v0_31 = kotlin.TuplesKt.to("Connecting", ((gr) v0_28).a);
                                }
                            } else {
                                v0_31 = kotlin.TuplesKt.to("Scanning", 0);
                            }
                        } else {
                            v0_31 = kotlin.TuplesKt.to("Disconnected", 0);
                        }
                        String v1_31 = ((String) v0_31.component1());
                        String v0_41 = ((String) v0_31.component2());
                        v4_12 = new android.os.Bundle();
                        v4_12.putBoolean("ok", 1);
                        v4_12.putBoolean("connected", v7_10.Q());
                        v4_12.putBoolean("authenticated", v7_10.M);
                        v4_12.putString("state", v1_31);
                        v4_12.putString("device_name", v0_41);
                        v39 = v3_5;
                        v0_5 = v4_12;
                        v34 = v5_13;
                        v35 = v6_7;
                        v38 = v9_1;
                        v48 = v15_0;
                        v27_0 = v16_0;
                        v51 = v36;
                        v53 = " from=";
                        v54 = "BleHidTrace";
                        v5_2 = p56;
                        v15_2 = v13_0;
                    } else {
                        v39 = v3_5;
                        v34 = v5_13;
                        v35 = v6_7;
                        v38 = v9_1;
                        v48 = v15_0;
                        v27_0 = v16_0;
                        v51 = v36;
                        v53 = " from=";
                        v54 = "BleHidTrace";
                        v5_2 = p56;
                        v15_2 = v13_0;
                    }
                case -782435137:
                    v13_0 = "ok";
                    String v7_9 = v27_1;
                    v5_13 = "device_result_str";
                    v6_7 = "type_timeout_chunks";
                    v9_1 = "type_write_failed_at";
                    v3_5 = "type_ok_chunks";
                    v15_0 = "reason";
                    if (p56.equals("call_answer")) {
                        if (v7_9.Q()) {
                            v7_9.s0(96);
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                            v39 = v3_5;
                        } else {
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_9);
                        }
                    } else {
                    }
                    break;
                case -659851047:
                    v13_0 = "ok";
                    String v7_7 = v27_1;
                    v5_13 = "device_result_str";
                    v6_7 = "type_timeout_chunks";
                    v9_1 = "type_write_failed_at";
                    v3_5 = "type_ok_chunks";
                    v15_0 = "reason";
                    if (p56.equals("touch_is_supported")) {
                        String v0_19;
                        String v1_17 = v7_7.Q;
                        v4_12 = new android.os.Bundle();
                        v4_12.putBoolean("ok", 1);
                        v4_12.putBoolean("supported", v7_7.V());
                        if (v1_17 == null) {
                            v0_19 = 0;
                        } else {
                            v0_19 = v1_17.c;
                        }
                        v4_12.putString("firmware", v0_19);
                    } else {
                    }
                    break;
                case -594200690:
                    v13_0 = "ok";
                    String v7_6 = v27_1;
                    v5_13 = "device_result_str";
                    v6_7 = "type_timeout_chunks";
                    v9_1 = "type_write_failed_at";
                    v3_5 = "type_ok_chunks";
                    v15_0 = "reason";
                    if (p56.equals("call_hangup")) {
                        if (v7_6.Q()) {
                            v7_6.s0(97);
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_6);
                        }
                    } else {
                    }
                    break;
                case -534228686:
                    v13_0 = "ok";
                    String v7_83 = v27_1;
                    v0_157 = "key_type_text";
                    if (p56.equals("key_type_text")) {
                        java.util.UUID v9_40;
                        if (p58 == null) {
                            v9_40 = 0;
                        } else {
                            v9_40 = p58.getString("text");
                        }
                        if ((v9_40 != null) && (v9_40.length() != 0)) {
                            if (v7_83.Q()) {
                                if (v7_83.S()) {
                                    int v10_44;
                                    if (p58 == null) {
                                        v10_44 = 500;
                                    } else {
                                        v10_44 = p58.getLong("ack_timeout_ms", 500);
                                    }
                                    if (v10_44 > v19_3) {
                                        String v7_3 = ((qr) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new tt(v7_83, v9_40, v10_44, 0), 1, 0));
                                        android.os.Bundle v8_2 = new android.os.Bundle();
                                        int v10_0 = v7_3.d;
                                        int v11_0 = v7_3.c;
                                        int v12_1 = v7_3.e;
                                        if (!v7_3.f) {
                                            String v0_2;
                                            v9_1 = "type_write_failed_at";
                                            v15_0 = "reason";
                                            int v5_0 = v7_3.a;
                                            v44 = "key_type_text";
                                            if ((v5_0 <= 0) || ((v7_3.b != v5_0) || (v12_1 >= 0))) {
                                                v0_2 = 0;
                                            } else {
                                                v0_2 = 1;
                                            }
                                            int v5_1;
                                            if (v0_2 == null) {
                                                v5_1 = "write_failed";
                                                if (v12_1 < 0) {
                                                    if (v11_0 == 0) {
                                                        if (v10_0 > 0) {
                                                            v5_1 = "ack_timeout";
                                                        }
                                                    } else {
                                                        v5_1 = "device_not_ok";
                                                    }
                                                }
                                            } else {
                                                v5_1 = "ok";
                                            }
                                            v8_2.putBoolean("ok", v0_2);
                                            v8_2.putString("reason", v5_1);
                                            v8_2.putInt("type_total_chunks", v7_3.a);
                                            v8_2.putInt("type_ok_chunks", v7_3.b);
                                            v8_2.putInt("type_timeout_chunks", v10_0);
                                            v8_2.putInt("type_write_failed_at", v12_1);
                                            if (v11_0 == 0) {
                                                v47 = "type_total_chunks";
                                                v5_2 = p56;
                                                v39 = "type_ok_chunks";
                                                v35 = "type_timeout_chunks";
                                                v0_5 = v8_2;
                                                v38 = "type_write_failed_at";
                                                v48 = "reason";
                                            } else {
                                                String v0_11;
                                                String v0_6 = v11_0.b;
                                                v8_2.putInt("device_result", (v0_6 & 255));
                                                if (v0_6 != null) {
                                                    if (v0_6 != 1) {
                                                        if (v0_6 != 2) {
                                                            if (v0_6 != 3) {
                                                                if (v0_6 != 4) {
                                                                    if (v0_6 != 5) {
                                                                        v0_11 = ee.i("UNKNOWN(0x", String.format("%02X", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(v0_6)}), 1)), ")");
                                                                    } else {
                                                                        v0_11 = "UNKNOWN_CMD";
                                                                    }
                                                                } else {
                                                                    v0_11 = "OTA_BLOCKED";
                                                                }
                                                            } else {
                                                                v0_11 = "BAD_LEN";
                                                            }
                                                        } else {
                                                            v0_11 = "BUSY";
                                                        }
                                                    } else {
                                                        v0_11 = "FAIL";
                                                    }
                                                } else {
                                                    v0_11 = "OK";
                                                }
                                                v8_2.putString("device_result_str", v0_11);
                                                v47 = "type_total_chunks";
                                                v39 = "type_ok_chunks";
                                                v34 = "device_result_str";
                                                v35 = "type_timeout_chunks";
                                                v0_5 = v8_2;
                                            }
                                        } else {
                                            v8_2.putBoolean("ok", 0);
                                            v8_2.putString("reason", "bad_arg");
                                            v8_2.putInt("type_total_chunks", 0);
                                            v8_2.putInt("type_ok_chunks", 0);
                                            v8_2.putInt("type_timeout_chunks", 0);
                                            v8_2.putInt("type_write_failed_at", -1);
                                            v44 = "key_type_text";
                                            v5_2 = p56;
                                            v0_5 = v8_2;
                                        }
                                        v27_0 = v16_0;
                                        v51 = v36;
                                        v53 = " from=";
                                        v54 = "BleHidTrace";
                                        v2_1 = this;
                                        v15_2 = "ok";
                                    } else {
                                        int v11_1;
                                        if (rs.n(v7_83, "keyTypeText", 0, 10)) {
                                            String v1_8 = nt.i(v9_40);
                                            if (v1_8.length != 0) {
                                                int v3_3 = kotlin.ranges.RangesKt.coerceAtLeast((v7_83.J0 - 5), 18);
                                                String v4_6 = 0;
                                                while (v4_6 < v1_8.length) {
                                                    String v6_4 = kotlin.ranges.RangesKt.coerceAtMost((v4_6 + v3_3), v1_8.length);
                                                    if (rs.J0(v7_83, nt.c(kotlin.collections.ArraysKt.copyOfRange(v1_8, v4_6, v6_4)))) {
                                                        v4_6 = v6_4;
                                                    } else {
                                                        v11_1 = 0;
                                                    }
                                                    String v1_10 = ee.o("keyTypeText: bytes=", v1_8.length, v3_3, " chunkSize=", " allOk=");
                                                    v1_10.append(v11_1);
                                                    com.yunke.lib_common.util.LogUtil.i("BleAudioManager", v1_10.toString());
                                                }
                                                v11_1 = 1;
                                            } else {
                                                ee.y(v9_40.length(), "keyTypeText: filtered empty (raw len=", ")", "BleAudioManager");
                                                v11_1 = 0;
                                            }
                                        }
                                        v1_13 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(v11_1);
                                        v44 = v0_157;
                                        v0_5 = v1_13;
                                        v5_2 = p56;
                                        v15_2 = v13_0;
                                        v27_0 = v16_0;
                                        v51 = v36;
                                        v53 = " from=";
                                        v54 = "BleHidTrace";
                                    }
                                } else {
                                    v1_13 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_supported");
                                }
                            } else {
                                v1_13 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_83);
                            }
                        } else {
                            v44 = "key_type_text";
                            v5_13 = "device_result_str";
                            v6_7 = "type_timeout_chunks";
                            v9_1 = "type_write_failed_at";
                            v3_5 = "type_ok_chunks";
                            v15_0 = "reason";
                            v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("bad_arg");
                        }
                    } else {
                        v44 = v0_157;
                        v5_2 = p56;
                        v15_2 = v13_0;
                        v27_0 = v16_0;
                        v51 = v36;
                        v53 = " from=";
                        v54 = "BleHidTrace";
                    }
                    break;
                case -304511708:
                    v13_0 = "ok";
                    String v7_82 = v27_1;
                    v0_157 = "key_type_text";
                    if (p56.equals("call_redial")) {
                        if (v7_82.Q()) {
                            v7_82.s0(101);
                            v1_13 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_13 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_82);
                        }
                    } else {
                    }
                    break;
                case -304336736:
                    v13_0 = "ok";
                    String v7_81 = v27_1;
                    v0_157 = "key_type_text";
                    if (p56.equals("call_reject")) {
                        if (v7_81.Q()) {
                            v7_81.s0(98);
                            v1_13 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_13 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_81);
                        }
                    } else {
                    }
                    break;
                case -118079036:
                    v0_156 = "key_type_text";
                    v27_4 = "ok";
                    if (p56.equals("state_device")) {
                        String v4_51;
                        String v1_179 = v27_1.Q;
                        int v3_40 = new android.os.Bundle();
                        v13_0 = "ok";
                        v3_40.putBoolean("ok", 1);
                        if (v1_179 == null) {
                            v4_51 = 0;
                        } else {
                            v4_51 = v1_179.b;
                        }
                        String v4_52;
                        v3_40.putString("sn", v4_51);
                        if (v1_179 == null) {
                            v4_52 = 0;
                        } else {
                            v4_52 = v1_179.c;
                        }
                        int v11_32;
                        v3_40.putString("firmware", v4_52);
                        if ((v1_179 == null) || (v1_179.e() != 1)) {
                            v11_32 = 0;
                        } else {
                            v11_32 = 1;
                        }
                        int v11_33;
                        v3_40.putBoolean("supports_touch_hid", v11_32);
                        if ((v1_179 == null) || (v1_179.d() != 1)) {
                            v11_33 = 0;
                        } else {
                            v11_33 = 1;
                        }
                        v3_40.putBoolean("supports_keyboard_hid", v11_33);
                        v44 = "key_type_text";
                        v5_2 = p56;
                        v0_5 = v3_40;
                    } else {
                        v44 = v0_156;
                        v5_2 = p56;
                        v15_2 = v27_4;
                        v51 = v36;
                        v53 = " from=";
                        v54 = "BleHidTrace";
                        v2_1 = this;
                        v27_0 = v16_0;
                    }
                    break;
                case -7711562:
                    String v7_79 = v27_1;
                    v0_156 = "key_type_text";
                    v27_4 = "ok";
                    if (p56.equals("media_eject")) {
                        if (v7_79.Q()) {
                            v7_79.s0(72);
                            v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                            v44 = v0_156;
                            v0_5 = v1_140;
                            v5_2 = p56;
                            v15_2 = v27_4;
                            v51 = v36;
                            v53 = " from=";
                            v54 = "BleHidTrace";
                            v2_1 = this;
                            v27_0 = v16_0;
                        } else {
                            v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_79);
                        }
                    } else {
                    }
                    break;
                case 2194907:
                    String v7_78 = v27_1;
                    v0_156 = "key_type_text";
                    v27_4 = "ok";
                    if (p56.equals("media_pause")) {
                        if (v7_78.Q()) {
                            v7_78.s0(66);
                            v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_78);
                        }
                    } else {
                    }
                    break;
                case 125077886:
                    String v7_77 = v27_1;
                    v0_156 = "key_type_text";
                    v27_4 = "ok";
                    if (p56.equals("media_random")) {
                        if (v7_77.Q()) {
                            v7_77.s0(73);
                            v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_77);
                        }
                    } else {
                    }
                    break;
                case 128832086:
                    String v7_76 = v27_1;
                    v0_156 = "key_type_text";
                    v27_4 = "ok";
                    if (p56.equals("media_repeat")) {
                        if (v7_76.Q()) {
                            v7_76.s0(74);
                            v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_76);
                        }
                    } else {
                    }
                    break;
                case 129044854:
                    String v7_75 = v27_1;
                    v0_156 = "key_type_text";
                    v27_4 = "ok";
                    if (p56.equals("media_rewind")) {
                        if (v7_75.Q()) {
                            v7_75.s0(71);
                            v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_75);
                        }
                    } else {
                    }
                    break;
                case 364123811:
                    String v4_48 = v27_1;
                    v0_156 = "key_type_text";
                    v27_4 = "ok";
                    if (p56.equals("touch_tap")) {
                        if ((p58 != null) && ((p58.containsKey("px")) && (p58.containsKey("py")))) {
                            if (v4_48.Q()) {
                                if (v4_48.V()) {
                                    java.util.UUID v9_33 = p58.getFloat("px");
                                    int v10_41 = p58.getFloat("py");
                                    int v11_31 = p58.getInt("hold_ms", -1);
                                    int v12_19 = p58.getLong("ack_timeout_ms", 500);
                                    if (v12_19 > v19_3) {
                                        v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.a(((pr) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new yt(v4_48, v9_33, v10_41, v11_31, v12_19, 0), 1, 0)));
                                    } else {
                                        String v4_50;
                                        if (rs.o(v4_48, "touchTap")) {
                                            String v1_152 = rs.N(v11_31, v9_33, v10_41);
                                            int v3_35 = ((Number) v1_152.component1()).floatValue();
                                            int v5_54 = ((Number) v1_152.component2()).floatValue();
                                            String v1_155 = ((Number) v1_152.component3()).intValue();
                                            String v6_45 = v4_48.g0(v3_35, v5_54);
                                            String v7_74 = ((Number) v6_45.component1()).intValue();
                                            String v6_48 = ((Number) v6_45.component2()).intValue();
                                            v4_50 = rs.J0(v4_48, nt.g(v7_74, v6_48, v1_155));
                                            int v12_22 = new StringBuilder("touchTap: target=(");
                                            v12_22.append(v9_33);
                                            v12_22.append(",");
                                            v12_22.append(v10_41);
                                            v12_22.append(") actual=(");
                                            v12_22.append(v3_35);
                                            v12_22.append(",");
                                            v12_22.append(v5_54);
                                            v12_22.append(")→logical=(");
                                            ax3.B(v12_22, v7_74, ",", v6_48, ") hold=");
                                            ax3.B(v12_22, v1_155, "ms (req=", v11_31, ") result=");
                                            v12_22.append(v4_50);
                                            com.yunke.lib_common.util.LogUtil.i("BleAudioManager", v12_22.toString());
                                        } else {
                                            v4_50 = 0;
                                        }
                                        v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(v4_50);
                                    }
                                } else {
                                    v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_supported");
                                }
                            } else {
                                v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v4_48);
                            }
                        } else {
                            v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("bad_arg");
                        }
                    } else {
                    }
                    break;
                case 500654722:
                    String v7_62 = v27_1;
                    v0_156 = "key_type_text";
                    v27_4 = "ok";
                    int v5_47 = 1;
                    if (p56.equals("key_down")) {
                        if ((p58 != null) && ((p58.containsKey("modifier")) && (p58.containsKey("keycode")))) {
                            if (v7_62.Q()) {
                                if (v7_62.S()) {
                                    java.util.UUID v9_32 = ((byte) p58.getInt("modifier"));
                                    int v10_40 = ((byte) p58.getInt("keycode"));
                                    int v11_29 = p58.getLong("ack_timeout_ms", 500);
                                    if (v11_29 > v19_3) {
                                        v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.a(((pr) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new qt(v7_62, v9_32, v10_40, v11_29, 0), 1, 0)));
                                    } else {
                                        String v1_145;
                                        if (rs.n(v7_62, "keyDown", 0, 10)) {
                                            String v1_144 = new byte[3];
                                            v1_144[0] = -45;
                                            v1_144[1] = v9_32;
                                            v1_144[2] = v10_40;
                                            v1_145 = rs.J0(v7_62, v1_144);
                                            int v3_31 = qq0.m("keyDown: mod=0x", String.format("%02X", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(v9_32)}), v5_47)), " kc=0x", String.format("%02X", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(v10_40)}), v5_47)), " → ");
                                            v3_31.append(v1_145);
                                            com.yunke.lib_common.util.LogUtil.i("BleAudioManager", v3_31.toString());
                                        } else {
                                            v1_145 = 0;
                                        }
                                        v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(v1_145);
                                    }
                                } else {
                                    v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_supported");
                                }
                            } else {
                                v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_62);
                            }
                        } else {
                            v1_140 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("bad_arg");
                        }
                    } else {
                    }
                    break;
                case 659319115:
                    v6_30 = v16_0;
                    String v7_61 = v27_1;
                    v0_149 = "key_type_text";
                    v27_3 = "ok";
                    if (p56.equals("media_fast_fwd")) {
                        if (v7_61.Q()) {
                            v7_61.s0(70);
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                            v44 = v0_149;
                            v0_5 = v1_80;
                            v5_2 = p56;
                            v15_2 = v27_3;
                            v51 = v36;
                            v53 = " from=";
                            v54 = "BleHidTrace";
                            v2_1 = this;
                            v27_0 = v6_30;
                        } else {
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_61);
                        }
                    } else {
                        v44 = v0_149;
                        v5_2 = p56;
                        v15_2 = v27_3;
                        v51 = v36;
                        v53 = " from=";
                        v54 = "BleHidTrace";
                        v2_1 = this;
                        v27_0 = v6_30;
                    }
                    break;
                case 718515302:
                    v6_30 = v16_0;
                    String v7_60 = v27_1;
                    v0_149 = "key_type_text";
                    v27_3 = "ok";
                    if (p56.equals("media_play_pause")) {
                        if (v7_60.Q()) {
                            v7_60.s0(64);
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_60);
                        }
                    } else {
                    }
                    break;
                case 1358569775:
                    v6_30 = v16_0;
                    String v7_59 = v27_1;
                    v0_149 = "key_type_text";
                    v27_3 = "ok";
                    if (p56.equals("usb_connect")) {
                        if (v7_59.Q()) {
                            com.yunke.lib_common.util.LogUtil.i("BleAudioManager", "usbConnect: Sending USB_CONNECT command");
                            v7_59.s0(-121);
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_59);
                        }
                    } else {
                    }
                    break;
                case 1444679245:
                    v6_30 = v16_0;
                    String v7_58 = v27_1;
                    v0_149 = "key_type_text";
                    v27_3 = "ok";
                    if (p56.equals("usb_query")) {
                        if (v7_58.Q()) {
                            com.yunke.lib_common.util.LogUtil.i("BleAudioManager", "usbQueryStatus: Sending USB_STATUS command");
                            v7_58.s0(-119);
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_58);
                        }
                    } else {
                    }
                    break;
                case 1563175462:
                    v6_30 = v16_0;
                    String v7_55 = v27_1;
                    v0_149 = "key_type_text";
                    v27_3 = "ok";
                    if (p56.equals("key_shortcut")) {
                        if ((p58 != null) && (p58.containsKey("shortcut_id"))) {
                            if (v7_55.Q()) {
                                if (v7_55.S()) {
                                    java.util.UUID v9_25 = ((byte) p58.getInt("shortcut_id"));
                                    int v10_37 = p58.getLong("ack_timeout_ms", 500);
                                    if (v10_37 > v19_3) {
                                        v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.a(((pr) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new rt(v7_55, v9_25, v10_37, 0), 1, 0)));
                                    } else {
                                        String v1_117;
                                        if (rs.n(v7_55, "keyShortcut", 0, 10)) {
                                            String v1_116 = new byte[2];
                                            v1_116[0] = -43;
                                            v1_116[1] = v9_25;
                                            v1_117 = rs.J0(v7_55, v1_116);
                                            int v3_24 = String.format("%02X", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(v9_25)}), 1));
                                            String v4_46 = new StringBuilder("keyShortcut: id=0x");
                                            v4_46.append(v3_24);
                                            v4_46.append(" → ");
                                            v4_46.append(v1_117);
                                            com.yunke.lib_common.util.LogUtil.i("BleAudioManager", v4_46.toString());
                                        } else {
                                            v1_117 = 0;
                                        }
                                        v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(v1_117);
                                    }
                                } else {
                                    v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_supported");
                                }
                            } else {
                                v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_55);
                            }
                        } else {
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("bad_arg");
                        }
                    } else {
                    }
                    break;
                case 1915778671:
                    v6_30 = v16_0;
                    String v7_54 = v27_1;
                    v0_149 = "key_type_text";
                    v27_3 = "ok";
                    if (p56.equals("usb_toggle")) {
                        if (v7_54.Q()) {
                            com.yunke.lib_common.util.LogUtil.i("BleAudioManager", "usbToggle: Sending USB_TOGGLE command");
                            v7_54.s0(-120);
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_54);
                        }
                    } else {
                    }
                    break;
                case 1939677806:
                    v6_30 = v16_0;
                    String v7_53 = v27_1;
                    v0_149 = "key_type_text";
                    v27_3 = "ok";
                    if (p56.equals("media_next")) {
                        if (v7_53.Q()) {
                            v7_53.s0(68);
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_53);
                        }
                    } else {
                    }
                    break;
                case 1939743407:
                    v6_30 = v16_0;
                    String v7_52 = v27_1;
                    v0_149 = "key_type_text";
                    v27_3 = "ok";
                    if (p56.equals("media_play")) {
                        if (v7_52.Q()) {
                            v7_52.s0(65);
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_52);
                        }
                    } else {
                    }
                    break;
                case 1939749294:
                    v6_30 = v16_0;
                    String v7_51 = v27_1;
                    v0_149 = "key_type_text";
                    v27_3 = "ok";
                    if (p56.equals("media_prev")) {
                        if (v7_51.Q()) {
                            v7_51.s0(69);
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_51);
                        }
                    } else {
                    }
                    break;
                case 1939840893:
                    v6_30 = v16_0;
                    String v7_50 = v27_1;
                    v0_149 = "key_type_text";
                    v27_3 = "ok";
                    if (p56.equals("media_stop")) {
                        if (v7_50.Q()) {
                            v7_50.s0(67);
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(1);
                        } else {
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v7_50);
                        }
                    } else {
                    }
                    break;
                case 2030360122:
                    if (p56.equals("touch_swipe")) {
                        if ((p58 != null) && ((p58.containsKey("px1")) && ((p58.containsKey("py1")) && ((p58.containsKey("px2")) && (p58.containsKey("py2")))))) {
                            if (v27_1.Q()) {
                                if (v27_1.V()) {
                                    String v4_38 = p58.getFloat("px1");
                                    String v6_26 = p58.getFloat("py1");
                                    int v11_27 = p58.getFloat("px2");
                                    int v12_17 = p58.getFloat("py2");
                                    String v13_14 = p58.getInt("duration_ms", 300);
                                    int v14_8 = p58.getLong("ack_timeout_ms", 500);
                                    if (v14_8 > v19_3) {
                                        v27_3 = "ok";
                                        v6_30 = v16_0;
                                        v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.a(((pr) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new xt(v27_1, v4_38, v6_26, v11_27, v12_17, v13_14, v14_8, 0), 1, 0)));
                                    } else {
                                        int v3_19;
                                        int v3_18 = v27_1;
                                        if (rs.o(v3_18, "touchSwipe")) {
                                            String v1_83 = v3_18.g0(v4_38, v6_26);
                                            String v7_49 = ((Number) v1_83.component1()).intValue();
                                            String v1_86 = ((Number) v1_83.component2()).intValue();
                                            int v10_29 = v3_18.g0(v11_27, v12_17);
                                            int v14_11 = ((Number) v10_29.component1()).intValue();
                                            int v10_32 = ((Number) v10_29.component2()).intValue();
                                            v3_19 = rs.J0(v3_18, nt.f(v7_49, v1_86, v14_11, v10_32, v13_14));
                                            v27_4 = "ok";
                                            String v15_10 = new StringBuilder("touchSwipe: px=(");
                                            v15_10.append(v4_38);
                                            v15_10.append(", ");
                                            v15_10.append(v6_26);
                                            v15_10.append(")→(");
                                            v15_10.append(v11_27);
                                            v15_10.append(", ");
                                            v15_10.append(v12_17);
                                            v15_10.append("), logical=(");
                                            ax3.B(v15_10, v7_49, ", ", v1_86, ")→(");
                                            ax3.B(v15_10, v14_11, ", ", v10_32, "), durationMs=");
                                            v15_10.append(v13_14);
                                            v15_10.append(", result=");
                                            v15_10.append(v3_19);
                                            com.yunke.lib_common.util.LogUtil.i("BleAudioManager", v15_10.toString());
                                        } else {
                                            v27_4 = "ok";
                                            v3_19 = 0;
                                        }
                                        v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.f(v3_19);
                                    }
                                } else {
                                    v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_supported");
                                }
                            } else {
                                v0_5 = com.yunke.lib_ble_audio.provider.BleControlProvider.d(v27_1);
                            }
                            v15_2 = "ok";
                            v27_0 = v16_0;
                            v51 = v36;
                        } else {
                            v27_3 = "ok";
                            v6_30 = v16_0;
                            v0_149 = "key_type_text";
                            v1_80 = com.yunke.lib_ble_audio.provider.BleControlProvider.c("bad_arg");
                        }
                    } else {
                        v15_2 = "ok";
                        v27_0 = v16_0;
                        v51 = v36;
                    }
                    break;
                default:
            }
            int v12_16;
            int v11_26;
            String v1_72 = v0_5.getBoolean(v15_2);
            int v3_16 = v0_5.getString(v48);
            String v6_24 = ((System.nanoTime() - v21) / 1000000);
            if (!v17) {
                v11_26 = v32;
                v12_16 = " method=";
                com.yunke.lib_ble_audio.provider.BleControlProvider v2_10 = qq0.m("[call<] from=", v11_26, " method=", v5_2, " ok=");
                v2_10.append(v1_72);
                v2_10.append(" reason=");
                v2_10.append(v3_16);
                v2_10.append(" cost=");
                v2_10.append(v6_24);
                v2_10.append("ms");
                com.yunke.lib_common.util.LogUtil.i(v27_0, v2_10.toString());
            } else {
                v11_26 = v32;
                v2_1.b(v11_26, v5_2, v1_72);
                v12_16 = " method=";
            }
            String v18_0;
            if (v18_1 == null) {
                v18_0 = v0_5;
            } else {
                com.yunke.lib_ble_audio.provider.BleControlProvider v2_13 = v0_5.getString(v34);
                if (v2_13 == null) {
                    v2_13 = "-";
                }
                long v57_1;
                String v0_138;
                int v16_3;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_2, v44)) {
                    v18_0 = v0_5;
                    v57_1 = "ms";
                    v16_3 = v6_24;
                    v0_138 = "";
                } else {
                    String v13_12 = v0_5.getInt(v47, 0);
                    String v15_7 = v0_5.getInt(v39, 0);
                    v57_1 = "ms";
                    String v4_40 = v0_5.getInt(v35, 0);
                    v16_3 = v6_24;
                    String v6_27 = v0_5.getInt(v38, -1);
                    v18_0 = v0_5;
                    String v0_140 = ee.o(" chunks=", v13_12, v15_7, " okChunks=", " timeoutChunks=");
                    v0_140.append(v4_40);
                    v0_140.append(" writeFailedAt=");
                    v0_140.append(v6_27);
                    v0_138 = v0_140.toString();
                }
                String v4_43 = s12.n(v51, "[CALL<] req=", v53, v11_26);
                v4_43.append(v12_16);
                v4_43.append(v5_2);
                v4_43.append(" ok=");
                v4_43.append(v1_72);
                qq0.x(v4_43, " reason=", v3_16, " device=", v2_13);
                ec4.s(v4_43, " cost=", v16_3, v57_1);
                v4_43.append(v0_138);
                com.yunke.lib_common.util.LogUtil.i(v54, v4_43.toString());
            }
            return v18_0;
        } else {
            return com.yunke.lib_ble_audio.provider.BleControlProvider.c("not_connected");
        }
    }

    public final int delete(android.net.Uri p1, String p2, String[] p3)
    {
        p1.getClass();
        return 0;
    }

    public final String getType(android.net.Uri p1)
    {
        p1.getClass();
        return 0;
    }

    public final android.net.Uri insert(android.net.Uri p1, android.content.ContentValues p2)
    {
        p1.getClass();
        return 0;
    }

    public final boolean onCreate()
    {
        int v2_0 = android.os.Process.myPid();
        String v0_1 = new StringBuilder("BleControlProvider ready, pid=");
        v0_1.append(v2_0);
        com.yunke.lib_common.util.LogUtil.i("BleControlProvider", v0_1.toString());
        return 1;
    }

    public final android.database.Cursor query(android.net.Uri p1, String[] p2, String p3, String[] p4, String p5)
    {
        p1.getClass();
        return 0;
    }

    public final int update(android.net.Uri p1, android.content.ContentValues p2, String p3, String[] p4)
    {
        p1.getClass();
        return 0;
    }
}
