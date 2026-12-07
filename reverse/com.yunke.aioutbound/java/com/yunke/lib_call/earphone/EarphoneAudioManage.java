package com.yunke.lib_call.earphone;
public final class EarphoneAudioManage implements pr1 {
    public th a;
    public de1 b;
    public final ta1 c;
    public long d;
    public long e;
    public long f;
    public final com.yunke.lib_call.earphone.EarphoneAudioManage$sessionCallback$1 g;

    public EarphoneAudioManage()
    {
        this.c = new ta1();
        this.g = new com.yunke.lib_call.earphone.EarphoneAudioManage$sessionCallback$1(this);
        return;
    }

    public static boolean d()
    {
        int v0_1 = p70.j.getType();
        i61 v1_1 = tm2.F(v0_1);
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_1, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_1, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode())) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_1, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_1, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) || (i61.j(v0_1)))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void a(android.content.Context p5, th p6)
    {
        p6.getClass();
        this.a = p6;
        if ((jg4.s == null) && (!jg4.t)) {
            int v6_1;
            int v6_8 = p5.getSystemService("bluetooth");
            if (!(v6_8 instanceof android.bluetooth.BluetoothManager)) {
                v6_1 = 0;
            } else {
                v6_1 = ((android.bluetooth.BluetoothManager) v6_8);
            }
            if (v6_1 != 0) {
                int v6_2 = v6_1.getAdapter();
                if (v6_2 != 0) {
                    jg4.t = 1;
                    try {
                        int v6_4 = v6_2.getProfileProxy(p5.getApplicationContext(), new gc1(), 1);
                    } catch (SecurityException) {
                        v6_4 = 0;
                    }
                    if (v6_4 == 0) {
                        jg4.t = 0;
                    }
                }
            }
        }
        this.b = new de1(((com.yunke.lib_call.service.CallingService) p5), this.g, new i2(p5.getApplicationContext(), 4));
        com.yunke.lib_common.util.LogUtil.w("EarphoneAudioManage", "init");
        return;
    }

    public final void b(boolean p10)
    {
        ec4.p("paused isOpenAI=", "EarphoneAudioManage", p10);
        de1 v9_1 = this.b;
        if (p10 == null) {
            if (v9_1 != null) {
                kotlinx.coroutines.Job v10_2 = ((ud1) v9_1.h.getValue());
                if (v10_2 != ud1.a) {
                    kotlinx.coroutines.CoroutineScope v2_1 = ud1.d;
                    if (v10_2 != v2_1) {
                        kotlinx.coroutines.Job v10_3 = v9_1.j;
                        if (v10_3 != null) {
                            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v10_3, 0, 1, 0);
                        }
                        kotlinx.coroutines.Job v10_6 = v9_1.e.g.b();
                        v9_1.m = System.currentTimeMillis();
                        StringBuilder v0_2 = new StringBuilder("转人工，停录并关闭注入会话（丢弃待发 AI ");
                        v0_2.append(v10_6);
                        v0_2.append("ms）");
                        v9_1.f(v2_1, v0_2.toString());
                        v9_1.j = kotlinx.coroutines.BuildersKt.launch$default(v9_1.g, 0, 0, new be1(v9_1, v2_1, 0), 3, 0);
                        v9_1.g();
                    }
                }
            }
        } else {
            if ((v9_1 != null) && (v9_1.h.getValue() == ud1.d)) {
                v9_1.l = 0;
                v9_1.f(ud1.e, "切回 AI，重启录音与注入会话");
                kotlinx.coroutines.Job v10_14 = v9_1.j;
                if (v10_14 != null) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v10_14, 0, 1, 0);
                }
                v9_1.j = kotlinx.coroutines.BuildersKt.launch$default(v9_1.g, 0, 0, new xd1(v9_1, 0), 3, 0);
                return;
            }
        }
        return;
    }

    public final void c()
    {
        int v3_2;
        int v3_1 = this.b;
        if (v3_1 == 0) {
            v3_2 = 0;
        } else {
            v3_2 = v3_1.e.g.b();
        }
        if (v3_2 > 0) {
            ee.y(v3_2, "打断：丢弃待发 AI 音频 ", "ms", "EarphoneAudioManage");
        }
        return;
    }

    public final void release()
    {
        kotlinx.coroutines.CoroutineScope v0_0 = this.b;
        if (v0_0 != null) {
            v0_0.d();
            kotlinx.coroutines.CoroutineScopeKt.cancel$default(v0_0.g, 0, 1, 0);
        }
        this.b = 0;
        this.a = 0;
        return;
    }

    public final void sendAudioData(byte[] p20)
    {
        String v2_3 = this.b;
        if (v2_3 != null) {
            kotlin.Unit v3_20 = ((ud1) v2_3.h.getValue()).ordinal();
            long v5_0 = 2;
            int v7_0 = 5000;
            if ((v3_20 == 1) || ((v3_20 == 2) || (v3_20 == 4))) {
                short[] v10_0;
                long v16;
                StringBuilder v18_0;
                if (!com.yunke.lib_call.earphone.EarphoneAudioManage.d()) {
                    v18_0 = 2;
                    v16 = 5000;
                    v10_0 = new short[(p20.length / 2)];
                    java.nio.ByteBuffer.wrap(p20).order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(v10_0);
                } else {
                    kotlin.Unit v3_16 = this.c;
                    short[] v10_2 = (p20.length / 2);
                    if (v10_2 != null) {
                        short[] v11 = new short[v10_2];
                        java.nio.ByteBuffer.wrap(p20).order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(v11);
                        java.util.ArrayList v12_4 = new java.util.ArrayList((((v10_2 * 2) / 3) + 2));
                        while(true) {
                            double v13_4 = v3_16.a;
                            int v15 = (v10_2 - 1);
                            v16 = v7_0;
                            if (v13_4 >= ((double) v15)) {
                                break;
                            }
                            int v4_7;
                            int v7_7 = ((int) Math.floor(v13_4));
                            StringBuilder v18_1 = v5_0;
                            if (v7_7 >= 0) {
                                v4_7 = v11[v7_7];
                            } else {
                                v4_7 = v3_16.b;
                            }
                            v12_4.add(Short.valueOf(((short) ((int) ((((double) (v11[(v7_7 + 1)] - v4_7)) * (v3_16.a - ((double) v7_7))) + ((double) v4_7))))));
                            v3_16.a = (v3_16.a + 4609434218613702656);
                            v7_0 = v16;
                            v5_0 = v18_1;
                            int v9 = 0;
                        }
                        v18_0 = v5_0;
                        v3_16.a = (v13_4 - ((double) v10_2));
                        v3_16.b = v11[v15];
                        v10_0 = kotlin.collections.CollectionsKt.D(v12_4);
                    } else {
                        v10_0 = new short[0];
                        v18_0 = 2;
                        v16 = 5000;
                    }
                }
                v10_0.getClass();
                kotlin.Unit v3_3 = ((ud1) v2_3.h.getValue()).ordinal();
                if ((v3_3 == 1) || ((v3_3 == v18_0) || (v3_3 == 4))) {
                    kotlin.Unit v3_4 = v2_3.e;
                    v3_4.getClass();
                    kotlin.Unit v3_5 = v3_4.g;
                    v3_5.getClass();
                    if ((v10_0.length != 0) && (v3_5.o)) {
                        if (!v3_5.k) {
                            long v5_4;
                            long v5_3 = v3_5.j;
                            if (v5_3 < 255) {
                                v5_4 = (v5_3 + 1);
                            } else {
                                v5_4 = 1;
                            }
                            v3_5.j = v5_4;
                            v3_5.k = 1;
                            long v5_5 = new short[0];
                            v3_5.l = v5_5;
                        }
                        long v5_6 = v3_5.l;
                        if (v5_6.length != 0) {
                            v10_0 = kotlin.collections.ArraysKt.plus(v5_6, v10_0);
                        } else {
                        }
                        long v5_10;
                        long v5_9 = ((v10_0.length / 320) * 320);
                        v3_5.c(v10_0, v5_9);
                        if (v5_9 >= v10_0.length) {
                            v5_10 = new short[0];
                        } else {
                            v5_10 = kotlin.collections.ArraysKt.copyOfRange(v10_0, v5_9, v10_0.length);
                        }
                        v3_5.l = v5_10;
                        v3_5.m = System.nanoTime();
                    }
                }
                j35.f(p20);
                this.e = (this.e + ((long) p20.length));
                kotlin.Unit v3_8 = System.currentTimeMillis();
                if ((v3_8 - this.d) > v16) {
                    long v5_15 = this.e;
                    int v7_3 = com.yunke.lib_call.earphone.EarphoneAudioManage.d();
                    String v2_1 = v2_3.i.getValue();
                    int v8_3 = new StringBuilder("AI 音频入队 近5s ");
                    v8_3.append(v5_15);
                    v8_3.append("B 24k=");
                    v8_3.append(v7_3);
                    v8_3.append(" phase=");
                    v8_3.append(v2_1);
                    com.yunke.lib_common.util.LogUtil.i("EarphoneAudioManage", v8_3.toString());
                    this.e = 0;
                    this.d = v3_8;
                }
            } else {
                kotlin.Unit v3_10 = System.currentTimeMillis();
                if ((v3_10 - this.f) > 5000) {
                    String v2_5 = v2_3.i.getValue();
                    long v5_21 = new StringBuilder("会话不在 AI 阶段（");
                    v5_21.append(v2_5);
                    v5_21.append("），丢弃 AI 音频");
                    com.yunke.lib_common.util.LogUtil.w("EarphoneAudioManage", v5_21.toString());
                    this.f = v3_10;
                    return;
                }
            }
        }
        return;
    }

    public final void start()
    {
        kotlinx.coroutines.Job v0_0 = this.c;
        v0_0.a = 0;
        v0_0.b = 0;
        String v10_1 = this.b;
        if (v10_1 != null) {
            if ((v10_1.h.getValue() == ud1.a) || (v10_1.h.getValue() == ud1.f)) {
                v10_1.l = 0;
                v10_1.e.l = v10_1.o;
                v10_1.d.d.b = v10_1.n;
                v10_1.e.n();
                kotlinx.coroutines.Job v0_9 = v10_1.d.f.b("AI 会话建立");
                v10_1.f(ud1.b, "通话接通，建立注入会话");
                String v1_6 = v10_1.j;
                if (v1_6 != null) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v1_6, 0, 1, 0);
                }
                v10_1.j = kotlinx.coroutines.BuildersKt.launch$default(v10_1.g, 0, 0, new vd1(v0_9, v10_1, 0), 3, 0);
            } else {
                String v10_3 = v10_1.h.getValue();
                kotlinx.coroutines.Job v0_12 = new StringBuilder("arm 忽略：phase=");
                v0_12.append(v10_3);
                com.yunke.lib_common.util.LogUtil.w("EarphoneSession", v0_12.toString());
                return;
            }
        }
        return;
    }

    public final void stop()
    {
        de1 v0_1 = this.b;
        if (v0_1 != null) {
            v0_1.d();
        }
        return;
    }
}
