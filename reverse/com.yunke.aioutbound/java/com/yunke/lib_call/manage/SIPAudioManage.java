package com.yunke.lib_call.manage;
public final class SIPAudioManage implements pr1 {
    public q52 a;
    public byte[] b;
    public final java.util.concurrent.ConcurrentLinkedDeque c;
    public int d;
    public long e;
    public final Object f;
    public Thread g;
    public final java.util.concurrent.atomic.AtomicBoolean h;
    public boolean i;
    public int j;
    public long k;
    public long l;
    public int m;
    public long n;

    public SIPAudioManage()
    {
        this.c = new java.util.concurrent.ConcurrentLinkedDeque();
        this.f = new Object();
        this.h = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public final void a(android.content.Context p3, th p4)
    {
        p4.getClass();
        String v3_2 = q52.I.j(p3);
        this.a = v3_2;
        v3_2.s();
        String v3_3 = this.a;
        if (v3_3 != null) {
            v3_3.w = new o9(1, this, p4);
        }
        com.yunke.lib_common.util.LogUtil.i("SIPAudioManage", "init 完成");
        return;
    }

    public final void b(boolean p4)
    {
        this.d();
        String v0_0 = this.a;
        if (p4 == null) {
            if (v0_0 != null) {
                String v3_5 = v0_0.d;
                if (v3_5 != null) {
                    try {
                        org.linphone.core.tools.audio.PcmAudioHelper.enableUplinkPcm(v3_5, 0);
                        v0_0.o();
                        com.yunke.lib_common.util.LogUtil.w("LinphoneManager", "★ SIP上行已切换为麦克风模式");
                    } catch (String v3_2) {
                        ec4.n("switchToMicUplink 失败: ", v3_2.getMessage(), "LinphoneManager");
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("LinphoneManager", "switchToMicUplink: 无活跃通话，跳过");
                }
            }
        } else {
            if (v0_0 != null) {
                String v4_2 = v0_0.d;
                if (v4_2 != null) {
                    try {
                        org.linphone.core.tools.audio.PcmAudioHelper.enableUplinkPcm(v4_2, 1);
                        com.yunke.lib_common.util.LogUtil.w("LinphoneManager", "★ SIP上行已切换为 PCM 注入模式");
                    } catch (String v4_4) {
                        ec4.n("switchToPcmInjectionUplink 失败: ", v4_4.getMessage(), "LinphoneManager");
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("LinphoneManager", "switchToPcmInjectionUplink: 无活跃通话，跳过");
                }
            }
            this.i = 0;
        }
        return;
    }

    public final void d()
    {
        try {
            this.c.clear();
            this.d = 0;
            this.e = 0;
            return;
        } catch (Throwable v3_1) {
            throw v3_1;
        }
    }

    public final void e(byte[] p7)
    {
        if (p7.length != 0) {
            this.c.addLast(p7);
            this.e = (this.e + ((long) p7.length));
            while ((this.e > 160000) && (this.c.size() > 1)) {
                String v7_6 = ((byte[]) this.c.pollFirst());
                if (v7_6 != null) {
                    String v7_8 = (v7_6.length - this.d);
                    long v1_5 = (this.e - ((long) kotlin.ranges.RangesKt.coerceAtLeast(v7_8, 0)));
                    this.e = v1_5;
                    this.d = 0;
                    StringBuilder v4_3 = new StringBuilder();
                    v4_3.append("pacing队列堆积过高，丢弃最老 ");
                    v4_3.append(v7_8);
                    v4_3.append("B，剩 ");
                    v4_3.append(v1_5);
                    v4_3.append("B");
                    com.yunke.lib_common.util.LogUtil.w("SIP-PCM", v4_3.toString());
                } else {
                    break;
                }
            }
            return;
        } else {
            return;
        }
    }

    public final byte[] f(byte[] p18)
    {
        int v2_1 = (p18.length / 2);
        int v3_2 = ((int) (((double) v2_1) * 4609434218613702656));
        int v4 = (v3_2 * 2);
        byte[] v7 = this.b;
        if ((v7 == null) || (v7.length < v4)) {
            v7 = new byte[v4];
            this.b = v7;
        }
        java.nio.ByteBuffer v1_1 = java.nio.ByteOrder.LITTLE_ENDIAN;
        byte[] v0_2 = java.nio.ByteBuffer.wrap(p18).order(v1_1);
        java.nio.ByteBuffer v1_2 = java.nio.ByteBuffer.wrap(v7).order(v1_1);
        int v8_2 = 0;
        while (v8_2 < v3_2) {
            short v9_1 = (((double) v8_2) / 4609434218613702656);
            double v11_0 = ((int) v9_1);
            short v9_2 = (v9_1 - ((double) v11_0));
            v1_2.putShort((v8_2 * 2), ((short) ((int) ((((double) v0_2.getShort((Math.min((v11_0 + 1), (v2_1 - 1)) * 2))) * v9_2) + ((4607182418800017408 - v9_2) * ((double) v0_2.getShort((v11_0 * 2))))))));
            v8_2++;
        }
        if (v7.length != v4) {
            return java.util.Arrays.copyOf(v7, v4);
        } else {
            return v7;
        }
    }

    public final void release()
    {
        com.yunke.lib_common.util.LogUtil.i("SIPAudioManage", "release");
        if (this.h.compareAndSet(1, 0)) {
            q52 v0_1 = this.g;
            if (v0_1 != null) {
                v0_1.interrupt();
            }
            this.g = 0;
        }
        this.d();
        q52 v0_2 = this.a;
        if (v0_2 != null) {
            v0_2.w = 0;
        }
        this.a = 0;
        return;
    }

    public final void sendAudioData(byte[] p15)
    {
        try {
            if (!this.i) {
                Boolean v7_1;
                this.i = 1;
                int v5_2 = p15.length;
                long v6_0 = (p15.length / 32);
                Boolean v7_0 = this.a;
                if (v7_0 == null) {
                    v7_1 = 0;
                } else {
                    Boolean v7_3;
                    if (v7_0.d == null) {
                        v7_3 = 0;
                    } else {
                        v7_3 = 1;
                    }
                    v7_1 = Boolean.valueOf(v7_3);
                }
                long v8_1 = new StringBuilder("上行首写: ");
                v8_1.append(v5_2);
                v8_1.append("B(");
                v8_1.append(v6_0);
                v8_1.append("ms), hasCall=");
                v8_1.append(v7_1);
                com.yunke.lib_common.util.LogUtil.w("SIP-PCM", v8_1.toString());
            }
        } catch (String v0_2) {
            com.yunke.lib_common.util.LogUtil.eThrottled$default("SIP-PCM", "sipUplinkWriteFail", ee.h("上行写入异常: ", v0_2.getMessage()), 0, 8, 0);
            return;
        }
        this.e(p15);
        this.j = (this.j + 1);
        this.k = (this.k + ((long) p15.length));
        int v1_11 = System.currentTimeMillis();
        if ((v1_11 - this.l) > 30000) {
            int v4_8;
            int v4_6 = this.a;
            try {
                if (v4_6 == 0) {
                    v4_8 = 0;
                } else {
                    int v4_7 = v4_6.d;
                    if (v4_7 != 0) {
                        v4_8 = org.linphone.core.tools.audio.PcmAudioHelper.getUplinkPcmBufferLevel(v4_7);
                    }
                }
            } catch (Exception) {
            }
            long v6_4 = (this.e / 32);
            long v10_0;
            int v5_1 = this.j;
            if (v5_1 <= 0) {
                v10_0 = 0;
            } else {
                v10_0 = (this.k / ((long) v5_1));
            }
            StringBuilder v13_1 = new StringBuilder("上行统计: writes=");
            v13_1.append(v5_1);
            v13_1.append(", avgSize=");
            v13_1.append(v10_0);
            v13_1.append("B, sdkBuffer=");
            v13_1.append(v4_8);
            v13_1.append("ms, pacingQueue=");
            v13_1.append(v6_4);
            v13_1.append("ms");
            com.yunke.lib_common.util.LogUtil.i("SIP-PCM", v13_1.toString());
            this.j = 0;
            this.k = 0;
            this.l = v1_11;
        }
        String v0_11 = p70.j.getType();
        int v1_12 = tm2.F(v0_11);
        if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_12, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_12, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode()))) {
            p15 = this.f(p15);
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_12, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode())) {
                if (i61.p(v0_11) == 24000) {
                }
            } else {
            }
        }
        j35.f(p15);
        return;
    }

    public final void start()
    {
        Thread v0_6;
        Thread v0_0 = this.a;
        if (v0_0 == null) {
            v0_6 = 0;
        } else {
            v0_6 = v0_0.m;
        }
        int v2_3 = new StringBuilder("start: SIP注册=");
        v2_3.append(v0_6);
        com.yunke.lib_common.util.LogUtil.i("SIPAudioManage", v2_3.toString());
        if (v0_6 == null) {
            com.yunke.lib_common.util.LogUtil.w("SIPAudioManage", "start: SIP未注册，等待注册...");
        }
        if (this.h.compareAndSet(0, 1)) {
            Thread v0_5 = new Thread(new pe1(this, 26), "SIPAudio-Pacing");
            v0_5.setDaemon(1);
            v0_5.setPriority(6);
            this.g = v0_5;
            v0_5.start();
            return;
        } else {
            return;
        }
    }

    public final void stop()
    {
        com.yunke.lib_common.util.LogUtil.i("SIPAudioManage", "stop");
        if (this.h.compareAndSet(1, 0)) {
            int v0_4 = this.g;
            if (v0_4 != 0) {
                v0_4.interrupt();
            }
            this.g = 0;
        }
        this.d();
        return;
    }
}
