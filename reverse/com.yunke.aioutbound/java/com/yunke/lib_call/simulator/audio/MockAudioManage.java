package com.yunke.lib_call.simulator.audio;
public final class MockAudioManage implements pr1 {
    public th a;
    public final java.util.concurrent.atomic.AtomicBoolean b;
    public final java.util.concurrent.atomic.AtomicBoolean c;
    public final t84 d;
    public final y84 e;
    public java.util.concurrent.ExecutorService f;
    public final java.util.concurrent.LinkedBlockingQueue g;
    public final java.util.concurrent.atomic.AtomicBoolean h;
    public final java.util.concurrent.atomic.AtomicBoolean i;
    public volatile long j;

    public MockAudioManage()
    {
        this.b = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.c = new java.util.concurrent.atomic.AtomicBoolean(1);
        java.util.concurrent.atomic.AtomicBoolean v0_1 = new t84();
        v0_1.c = 1065353216;
        this.d = v0_1;
        this.e = new y84();
        this.g = new java.util.concurrent.LinkedBlockingQueue(256);
        this.h = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.i = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public static void e(com.yunke.lib_call.simulator.audio.MockAudioManage p10, byte[] p11)
    {
        java.util.concurrent.atomic.AtomicBoolean v0 = p10.h;
        java.util.concurrent.atomic.AtomicBoolean v1 = p10.c;
        java.util.concurrent.atomic.AtomicBoolean v2 = p10.b;
        if ((v2.get()) && (p11.length != 0)) {
            int v3_2 = 0;
            v1.set(0);
            try {
                Thread v11_1;
                if (p11.length != 0) {
                    int v5_2 = new java.util.ArrayList();
                    int v7_0 = 0;
                    while (v7_0 < p11.length) {
                        int v8_2 = (p11.length - v7_0);
                        if (v8_2 < 640) {
                            boolean v9_0 = new byte[640];
                            System.arraycopy(p11, v7_0, v9_0, 0, v8_2);
                            v5_2.add(v9_0);
                            break;
                        } else {
                            int v8_3 = (v7_0 + 640);
                            v5_2.add(kotlin.collections.ArraysKt.copyOfRange(p11, v7_0, v8_3));
                            v7_0 = v8_3;
                        }
                    }
                    v11_1 = v5_2;
                } else {
                    v11_1 = kotlin.collections.CollectionsKt.emptyList();
                }
            } catch (boolean v10_6) {
                if (v2.get()) {
                    if (!v0.get()) {
                        v1.set(1);
                    }
                }
                throw v10_6;
            }
            Thread v11_2 = v11_1.iterator();
            while ((v11_2.hasNext()) && (v2.get())) {
                if (!Thread.currentThread().isInterrupted()) {
                    p10.d(((byte[]) v11_2.next()));
                    Thread.sleep(20);
                } else {
                    break;
                }
            }
            Thread v11_4 = new byte[640];
            int v5_7 = kotlin.ranges.RangesKt.coerceAtLeast(60, 1);
            while (v3_2 < v5_7) {
                if (v2.get()) {
                    if (!Thread.currentThread().isInterrupted()) {
                        p10.d(v11_4);
                        Thread.sleep(20);
                        v3_2++;
                    } else {
                    }
                }
                if ((!v2.get()) || (v0.get())) {
                    return;
                }
                v1.set(1);
            }
            if ((!v2.get()) || (v0.get())) {
                return;
            }
        }
        return;
    }

    public final void a(android.content.Context p1, th p2)
    {
        p2.getClass();
        p1.getApplicationContext();
        this.a = p2;
        com.yunke.lib_common.util.LogUtil.w("MockAudioManage", "init MockAudioManage");
        return;
    }

    public final void b(boolean p5)
    {
        String v0_0 = (p5 ^ 1);
        this.i.set(v0_0);
        StringBuilder v2_4 = new StringBuilder("paused(): isOpenAI=");
        v2_4.append(p5);
        v2_4.append(", aiDownlinkPaused=");
        ec4.v(v2_4, v0_0, "MockAudioManage");
        if (p5 != null) {
            String v0_1 = this.d.a;
            try {
                if ((v0_1 != null) && (v0_1.getPlayState() != 3)) {
                    v0_1.play();
                }
            } catch (String v0_2) {
                String v0_3 = v0_2.getMessage();
                StringBuilder v2_2 = new StringBuilder("resumePlay error: ");
                v2_2.append(v0_3);
                com.yunke.lib_common.util.LogUtil.w("SimulatorLocalPlayer", v2_2.toString());
            }
        } else {
            try {
                hy.d(0);
                Object v4_4 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (Object v4_5) {
                v4_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_5));
            }
            kotlin.Result.box-impl(v4_4);
        }
        return;
    }

    public final void d(byte[] p6)
    {
        p6.getClass();
        if (this.b.get()) {
            if (p6.length != 0) {
                byte[] v0_1;
                if ((2 & 2) == 0) {
                    v0_1 = 0;
                } else {
                    v0_1 = 640;
                }
                if (v0_1 <= null) {
                    dw2.g("frameBytes 必须为正");
                } else {
                    String v6_1;
                    if (p6.length != 0) {
                        java.util.ArrayList v2_2 = new java.util.ArrayList();
                        int v3_0 = 0;
                        while (v3_0 < p6.length) {
                            int v4_2 = (p6.length - v3_0);
                            if (v4_2 < v0_1) {
                                byte[] v0_2 = new byte[v0_1];
                                System.arraycopy(p6, v3_0, v0_2, 0, v4_2);
                                v2_2.add(v0_2);
                                break;
                            } else {
                                int v4_3 = (v3_0 + v0_1);
                                v2_2.add(kotlin.collections.ArraysKt.copyOfRange(p6, v3_0, v4_3));
                                v3_0 = v4_3;
                            }
                        }
                        v6_1 = v2_2;
                    } else {
                        v6_1 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    String v6_2 = v6_1.iterator();
                    while (v6_2.hasNext()) {
                        if (!this.g.offer(((byte[]) v6_2.next()))) {
                            com.yunke.lib_common.util.LogUtil.w("MockAudioManage", "uplink queue full, drop frame");
                            return;
                        }
                    }
                }
            } else {
                return;
            }
        }
        return;
    }

    public final byte[] f(String p6)
    {
        p6.getClass();
        String v5_1 = this.e;
        v5_1.getClass();
        IllegalStateException v6_6 = kotlin.text.StringsKt.trim(p6).toString();
        if (v6_6.length() == 0) {
            dw2.g("合成文本为空");
            return 0;
        } else {
            try {
                String v5_4 = v5_1.c(v6_6);
            } catch (String v5_7) {
                throw v5_7;
            }
            if (v5_4.length < 3200) {
                String v5_5 = v5_4.length;
                StringBuilder v0_1 = new StringBuilder("TTS PCM 过短 bytes=");
                v0_1.append(v5_5);
                throw new IllegalStateException(v0_1.toString());
            } else {
                int v3_1 = v5_4.length;
                IllegalStateException v6_3 = v6_6.length();
                StringBuilder v4_2 = new StringBuilder("TTS 合成成功 bytes=");
                v4_2.append(v3_1);
                v4_2.append(" textLen=");
                v4_2.append(v6_3);
                com.yunke.lib_common.util.LogUtil.w("SimulatorVolcTts", v4_2.toString());
                return v5_4;
            }
        }
    }

    public final void release()
    {
        this.stop();
        this.d.a();
        this.e.getClass();
        com.yunke.lib_common.util.LogUtil.w("SimulatorVolcTts", "release");
        this.a = 0;
        this.j = 0;
        com.yunke.lib_common.util.LogUtil.w("MockAudioManage", "release");
        return;
    }

    public final void sendAudioData(byte[] p5)
    {
        String v0_4 = this.b.get();
        boolean vtmp2 = this.i.get();
        if ((v0_4 != null) && ((!vtmp2) && (p5.length != 0))) {
            try {
                j35.f(p5);
            } catch (String v0_1) {
                ec4.w("write record right failed: ", v0_1.getMessage(), "MockAudioManage");
            }
            t84 v4_1 = this.d;
            if (p5.length != 0) {
                try {
                    String v1_2 = v4_1.a;
                } catch (String v5_2) {
                    String v5_3 = v5_2.getMessage();
                    StringBuilder v2_4 = new StringBuilder("play error: ");
                    v2_4.append(v5_3);
                    com.yunke.lib_common.util.LogUtil.w("SimulatorLocalPlayer", v2_4.toString());
                }
                if (v1_2 != null) {
                    String v5_1 = af2.f(p5, v4_1.c);
                    v1_2.write(v5_1, 0, v5_1.length);
                } else {
                    com.yunke.lib_common.util.LogUtil.w("SimulatorLocalPlayer", "play skipped: track 未 init，请先 ensureInit(正确采样率)");
                }
            }
        }
        return;
    }

    public final void start()
    {
        if (this.b.compareAndSet(0, 1)) {
            this.i.set(0);
            int v2_1 = p70.j.getType();
            t84 v3_0 = tm2.F(v2_1);
            int v2_3 = i61.p(v2_1);
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())))) {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode()))) {
                    v2_3 = 16000;
                }
            } else {
                v2_3 = 24000;
            }
            this.c.set(1);
            StringBuilder v6_5 = new StringBuilder("start localPlayer sampleRate=");
            v6_5.append(v2_3);
            v6_5.append(" workModel=");
            s12.y(v6_5, v3_0, " idleSilence=true micUplink=false", "MockAudioManage");
            t84 v3_2 = this.d;
            if (v2_3 > 0) {
                int v7_4 = v3_2.a;
                if ((v7_4 == 0) || (v3_2.b != v2_3)) {
                    if (v7_4 != 0) {
                        android.media.AudioTrack$Builder v8_2 = v3_2.b;
                        android.media.AudioFormat$Builder v9_5 = new StringBuilder("ensureInit 重建 AudioTrack ");
                        v9_5.append(v8_2);
                        v9_5.append(" -> ");
                        v9_5.append(v2_3);
                        v9_5.append(" voiceComm=false -> false");
                        com.yunke.lib_common.util.LogUtil.w("SimulatorLocalPlayer", v9_5.toString());
                        v3_2.a();
                    }
                    String v0_6 = new android.media.AudioTrack$Builder().setAudioAttributes(new android.media.AudioAttributes$Builder().setUsage(1).setContentType(1).build()).setAudioFormat(new android.media.AudioFormat$Builder().setEncoding(2).setSampleRate(v2_3).setChannelMask(4).build()).setBufferSizeInBytes(kotlin.ranges.RangesKt.coerceAtLeast(android.media.AudioTrack.getMinBufferSize(v2_3, 4, 2), ((v2_3 / 5) * 2))).setTransferMode(1).build();
                    v3_2.a = v0_6;
                    v3_2.b = v2_3;
                    v3_2.c = 1065353216;
                    if (v0_6 != null) {
                        v0_6.setVolume(1065353216);
                    }
                    String v0_7 = v3_2.a;
                    if (v0_7 != null) {
                        v0_7.play();
                    }
                    float v4_1 = v3_2.c;
                    StringBuilder v6_3 = new StringBuilder("ensureInit ok sampleRate=");
                    v6_3.append(v2_3);
                    v6_3.append(" voiceComm=false gain=");
                    v6_3.append(v4_1);
                    com.yunke.lib_common.util.LogUtil.w("SimulatorLocalPlayer", v6_3.toString());
                }
            } else {
                String v1_3 = new StringBuilder("ensureInit 忽略非法 sampleRate=");
                v1_3.append(v2_3);
                com.yunke.lib_common.util.LogUtil.w("SimulatorLocalPlayer", v1_3.toString());
            }
            String v0_12 = java.util.concurrent.Executors.newSingleThreadExecutor(new pi(8));
            this.f = v0_12;
            if (v0_12 != null) {
                v0_12.execute(new pe1(this, 16));
            }
        }
        return;
    }

    public final void stop()
    {
        com.yunke.lib_common.util.LogUtil.w("MockAudioManage", "stop");
        this.b.set(0);
        this.c.set(0);
        this.i.set(0);
        this.h.set(0);
        this.g.clear();
        try {
            String v0_3 = this.f;
        } catch (Exception) {
            this.f = 0;
            this.e.getClass();
            com.yunke.lib_common.util.LogUtil.w("SimulatorVolcTts", "release");
            return;
        }
        if (v0_3 == null) {
            this.f = 0;
            this.e.getClass();
            com.yunke.lib_common.util.LogUtil.w("SimulatorVolcTts", "release");
            return;
        } else {
            v0_3.shutdownNow();
            this.f = 0;
            this.e.getClass();
            com.yunke.lib_common.util.LogUtil.w("SimulatorVolcTts", "release");
            return;
        }
    }
}
