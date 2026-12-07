package com.yunke.lib_call.tutu;
public final class TutuAudioManage implements pr1 {
    public th a;
    public gp4 b;
    public ep4 c;
    public boolean d;
    public long e;
    public int f;
    public byte[] g;

    public TutuAudioManage()
    {
        return;
    }

    public static int d()
    {
        int v0_1 = p70.j.getType();
        String v1 = tm2.F(v0_1);
        int v0_7 = i61.j(v0_1);
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode()))) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode()))) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(v1, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) {
                    return 24000;
                }
            } else {
                if (v0_7 == 0) {
                    return 24000;
                }
            }
            return 16000;
        }
        return 24000;
    }

    public final void a(android.content.Context p1, th p2)
    {
        p2.getClass();
        this.a = p2;
        com.yunke.lib_common.util.LogUtil.i("TutuAudioManage", "初始化完成");
        return;
    }

    public final void b(boolean p1)
    {
        return;
    }

    public final byte[] e(int p18, byte[] p19)
    {
        if (p18 != 48000) {
            double v3_2 = (4676829883349860352 / ((double) p18));
            int v1_2 = (p19.length / 2);
            int v5_2 = ((int) (((double) v1_2) * v3_2));
            int v6 = (v5_2 * 2);
            byte[] v7 = this.g;
            if ((v7 == null) || (v7.length < v6)) {
                v7 = new byte[v6];
                this.g = v7;
            }
            java.nio.ByteBuffer v2_1 = java.nio.ByteOrder.LITTLE_ENDIAN;
            byte[] v0_2 = java.nio.ByteBuffer.wrap(p19).order(v2_1);
            java.nio.ByteBuffer v2_2 = java.nio.ByteBuffer.wrap(v7).order(v2_1);
            int v8_2 = 0;
            while (v8_2 < v5_2) {
                short v9_1 = (((double) v8_2) / v3_2);
                int v11_0 = ((int) v9_1);
                short v9_2 = (v9_1 - ((double) v11_0));
                v2_2.putShort((v8_2 * 2), ((short) kotlin.ranges.RangesKt.coerceIn(((int) ((((double) v0_2.getShort((Math.min((v11_0 + 1), (v1_2 - 1)) * 2))) * v9_2) + ((4607182418800017408 - v9_2) * ((double) v0_2.getShort((v11_0 * 2)))))), -32768, 32767)));
                v8_2++;
            }
            if (v7.length != v6) {
                return java.util.Arrays.copyOf(v7, v6);
            } else {
                return v7;
            }
        } else {
            return p19;
        }
    }

    public final void release()
    {
        this.stop();
        this.b = 0;
        this.a = 0;
        com.yunke.lib_common.util.LogUtil.i("TutuAudioManage", "已释放");
        return;
    }

    public final void sendAudioData(byte[] p12)
    {
        if (this.d) {
            String v1_3 = this.c;
            if ((v1_3 != null) && (v1_3.e.get())) {
                String v2_5 = v1_3.a;
                if ((v2_5 != null) && (v2_5.isConnected() == 1)) {
                    try {
                        String v2_1 = com.yunke.lib_call.tutu.TutuAudioManage.d();
                        int v4_0 = this.e(v2_1, p12);
                        v1_3.b(v4_0);
                        j35.f(p12);
                        this.f = (this.f + 1);
                        int v5_0 = System.currentTimeMillis();
                    } catch (String v0_1) {
                        com.yunke.lib_common.util.LogUtil.eThrottled$default("TutuAudioManage", "tutuSendAudioFail", ee.h("sendAudioData 异常: ", v0_1.getMessage()), 0, 8, 0);
                    }
                    if ((v5_0 - this.e) > 5000) {
                        int v3_2 = this.f;
                        int v12_2 = p12.length;
                        int v4_1 = v4_0.length;
                        StringBuilder v7_3 = new StringBuilder("上行发送 累计=");
                        v7_3.append(v3_2);
                        v7_3.append(" 次, 原始=");
                        v7_3.append(v12_2);
                        v7_3.append("字节@");
                        v7_3.append(v2_1);
                        v7_3.append("Hz → 48kHz=");
                        v7_3.append(v4_1);
                        v7_3.append("字节");
                        com.yunke.lib_common.util.LogUtil.i("TutuAudioManage", v7_3.toString());
                        this.f = 0;
                        this.e = v5_0;
                        return;
                    }
                }
            }
        }
        return;
    }

    public final void start()
    {
        if (!this.d) {
            String v1_5 = this.b;
            if ((v1_5 != null) && (v1_5.d.get())) {
                String v3_1 = new org.json.JSONObject();
                v3_1.put("type", "open_audio_channel");
                v3_1.put("mode", "telephony");
                String v1_2 = v1_5.d(v3_1, 10000);
                StringBuilder v4_3 = 0;
                if ((v1_2 == null) || (!v1_2.optBoolean("success", 0))) {
                    int v6_3 = new StringBuilder("开启音频通道失败: ");
                    v6_3.append(v1_2);
                    com.yunke.lib_common.util.LogUtil.e("TutuConnectionMgr", v6_3.toString());
                } else {
                    String v1_4 = v1_2.optInt("audioPort", -1);
                    int v6_6 = new StringBuilder("音频通道已开启, audioPort=");
                    v6_6.append(v1_4);
                    v6_6.append(", mode=telephony");
                    com.yunke.lib_common.util.LogUtil.i("TutuConnectionMgr", v6_6.toString());
                    if (v1_4 > null) {
                        v4_3 = Integer.valueOf(v1_4);
                    }
                }
                if (v4_3 != null) {
                    String v1_7 = new ep4();
                    dp4 v5_5 = v1_7.e;
                    int v6_8 = v4_3.intValue();
                    try {
                        int v8_1 = new StringBuilder("连接音频端口 127.0.0.1:");
                        v8_1.append(v6_8);
                        com.yunke.lib_common.util.LogUtil.i("TutuAudioTransport", v8_1.toString());
                        eb3 v7_7 = new java.net.Socket();
                        v7_7.connect(new java.net.InetSocketAddress("127.0.0.1", v6_8), 10000);
                        v7_7.setTcpNoDelay(1);
                        v1_7.a = v7_7;
                        v1_7.b = v7_7.getInputStream();
                        v1_7.c = v7_7.getOutputStream();
                        v5_5.set(1);
                        com.yunke.lib_common.util.LogUtil.i("TutuAudioTransport", "音频端口连接成功");
                        this.c = v1_7;
                        eb3 v7_11 = new eb3(this, 28);
                    } catch (String v3_6) {
                        String v3_7 = v3_6.getMessage();
                        StringBuilder v4_5 = new StringBuilder("音频端口连接失败: ");
                        v4_5.append(v3_7);
                        com.yunke.lib_common.util.LogUtil.e("TutuAudioTransport", v4_5.toString());
                        v1_7.a();
                        com.yunke.lib_common.util.LogUtil.e("TutuAudioManage", "音频端口连接失败");
                        String v10_1 = this.a;
                        if (v10_1 != null) {
                            v10_1.b("图图智控音频连接失败，已转人工");
                        }
                    }
                    if (v5_5.get()) {
                        String v0_4 = new Thread(new dp4(0, v1_7, v7_11), "TutuDownlink");
                        v1_7.d = v0_4;
                        v0_4.setDaemon(1);
                        String v0_5 = v1_7.d;
                        if (v0_5 != null) {
                            v0_5.start();
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.e("TutuAudioTransport", "音频未连接，无法启动下行");
                    }
                    this.d = 1;
                    String v10_2 = new StringBuilder;
                    v10_2("音频通道已启动，audioPort=");
                    v10_2.append(v4_3);
                    com.yunke.lib_common.util.LogUtil.i("TutuAudioManage", v10_2.toString());
                    return;
                } else {
                    com.yunke.lib_common.util.LogUtil.e("TutuAudioManage", "开启音频通道失败");
                    String v10_4 = this.a;
                    if (v10_4 != null) {
                        v10_4.b("图图智控音频通道开启失败，已转人工");
                        return;
                    }
                }
            } else {
                com.yunke.lib_common.util.LogUtil.e("TutuAudioManage", "命令连接不可用，无法启动音频");
                String v10_5 = this.a;
                if (v10_5 != null) {
                    v10_5.b("图图智控未连接，已转人工");
                }
            }
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("TutuAudioManage", "已启动，跳过");
            return;
        }
    }

    public final void stop()
    {
        if (this.d) {
            com.yunke.lib_common.util.LogUtil.i("TutuAudioManage", "停止音频通道");
            this.d = 0;
            String v0_7 = this.c;
            if (v0_7 != null) {
                v0_7.a();
            }
            this.c = 0;
            String v3_1 = this.b;
            if (v3_1 != null) {
                String v0_3 = new org.json.JSONObject();
                v0_3.put("type", "close_audio_channel");
                v3_1.d(v0_3, 3000);
                com.yunke.lib_common.util.LogUtil.i("TutuConnectionMgr", "音频通道已关闭");
            }
        }
        return;
    }
}
