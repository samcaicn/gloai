package com.yunke.lib_call.manage;
public final class BTAudioManage implements pr1 {
    public wq a;
    public th b;
    public com.yunke.lib_call.service.CallingService c;
    public final j0 d;
    public final f e;
    public final h2 f;
    public int g;
    public long h;

    public BTAudioManage()
    {
        this.d = new j0(this, 6);
        this.e = new f(this, 4);
        this.f = new h2(this, 14);
        return;
    }

    public final void a(android.content.Context p3, th p4)
    {
        p4.getClass();
        this.c = ((com.yunke.lib_call.service.CallingService) p3);
        this.b = p4;
        try {
            String v3_2 = wq.u.m(p3);
            v3_2.c();
            v3_2.c.add(this.d);
            v3_2.d.add(this.e);
            v3_2.e.add(this.f);
            this.a = v3_2;
            com.yunke.lib_common.util.LogUtil.i("BTAudioManage", "蓝牙音频助手初始化完成");
            return;
        } catch (String v2_2) {
            ec4.n("蓝牙音频助手初始化失败: ", v2_2.getMessage(), "BTAudioManage");
            return;
        }
    }

    public final void b(boolean p4)
    {
        int v0_2 = new StringBuilder("paused(): isOpenAI=");
        v0_2.append(p4);
        v0_2.append(", 切人工时暂停音频发送");
        com.yunke.lib_common.util.LogUtil.w("BTAudioManage", v0_2.toString());
        java.util.concurrent.ConcurrentLinkedQueue v3_1 = this.a;
        if (v3_1 != null) {
            int v0_1 = (p4 ^ 1);
            ec4.p("setAudioSendPaused: ", "BleAudioHelper", v0_1);
            v3_1.g = v0_1;
            if (!p4) {
                v3_1.h.clear();
            }
        }
        return;
    }

    public final void release()
    {
        String v0_0 = this.a;
        if (v0_0 != null) {
            v0_0.c.remove(this.d);
            v0_0.d.remove(this.e);
            v0_0.e.remove(this.f);
            try {
                v0_0.k();
            } catch (String v0_1) {
                ec4.w("stopStream on release error: ", v0_1.getMessage(), "BTAudioManage");
            }
        }
        this.a = 0;
        return;
    }

    public final void sendAudioData(byte[] p18)
    {
        try {
            boolean v7_17;
            String v8_1;
            long v5_3 = p70.j.getType();
            String v6 = tm2.F(v5_3);
            long v5_1 = i61.j(v5_3);
        } catch (java.util.concurrent.ExecutorService v0_2) {
            com.yunke.lib_common.util.LogUtil.eThrottled$default("BTAudioManage", "btSendAudioFail", ee.h("sendAudioData failed: ", v0_2.getMessage()), 0, 8, 0);
            return;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v6, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) {
            v7_17 = r91.a.a(p18);
            v8_1 = "24k→16k";
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode())) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v6, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode())) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v6, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v6, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) {
                        }
                    } else {
                        if (v5_1 == 0) {
                        }
                    }
                } else {
                }
                v8_1 = "16k直通";
                v7_17 = p18;
            } else {
            }
        }
        StringBuilder v16;
        this.g = (this.g + 1);
        long v9_2 = System.currentTimeMillis();
        if ((v9_2 - this.h) <= 5000) {
            v16 = v7_17;
        } else {
            int v11_4 = (p18.length / 2);
            int v12_1 = (v7_17.length / 2);
            int v14 = p18.length;
            int v15 = v7_17.length;
            StringBuilder v1_3 = this.g;
            v16 = v7_17;
            boolean v7_20 = new StringBuilder("sendAudioData: 原始=");
            v7_20.append(v14);
            v7_20.append("字节(");
            v7_20.append(v11_4);
            v7_20.append("样本), 输出=");
            v7_20.append(v15);
            v7_20.append("字节(");
            v7_20.append(v12_1);
            v7_20.append("样本), 重采样=");
            v7_20.append(v8_1);
            v7_20.append(", 48k=false, scriptType=");
            v7_20.append(v6);
            v7_20.append(", isSC2=");
            v7_20.append(v5_1);
            v7_20.append(", 累计=");
            v7_20.append(v1_3);
            v7_20.append(" 次");
            com.yunke.lib_common.util.LogUtil.i("BTAudioManage", v7_20.toString());
            this.g = 0;
            this.h = v9_2;
        }
        java.util.concurrent.ExecutorService v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.a(v16);
        }
        j35.f(p18);
        return;
    }

    public final void start()
    {
        com.yunke.lib_common.util.LogUtil.w("BTAudioManage", "start(): 开始启动蓝牙音频模式");
        String v0_4 = this.a;
        if (v0_4 != null) {
            String v0_2;
            String v0_9 = v0_4.b;
            String v2_0 = 0;
            if ((v0_9 == null) || (v0_9.a.Q() != 1)) {
                v0_2 = 0;
            } else {
                v0_2 = 1;
            }
            String v4_0 = this.a;
            v4_0.getClass();
            String v4_1 = v4_0.b;
            if ((v4_1 != null) && (v4_1.a.M == 1)) {
                v2_0 = 1;
            }
            ec4.q("start(): 蓝牙连接状态 isConnected=", v0_2, ", isAuthenticated=", v2_0, "BTAudioManage");
            if ((v0_2 != null) && (v2_0 != null)) {
                String v0_3 = this.a;
                if (v0_3 != null) {
                    v0_3.g(1);
                }
                if (this.a != null) {
                    com.yunke.lib_common.util.LogUtil.i("BleAudioHelper", "BLE recording started (handled by WriteAudioFileManage)");
                }
                String v6_1 = this.a;
                if (v6_1 != null) {
                    v6_1.i();
                }
                com.yunke.lib_common.util.LogUtil.w("BTAudioManage", "start(): 蓝牙音频模式已启动");
                return;
            } else {
                com.yunke.lib_common.util.LogUtil.w("BTAudioManage", "start(): 云客AI声卡未连接或未认证，转人工处理");
                String v6_3 = this.b;
                if (v6_3 != null) {
                    v6_3.b("外呼宝未连接，已转人工");
                }
                return;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("BTAudioManage", "start(): 蓝牙音频助手未初始化！");
            return;
        }
    }

    public final void stop()
    {
        com.yunke.lib_common.util.LogUtil.w("BTAudioManage", "stop(): 通话结束，停止 TX（协议流保持，不发静音/环境音）");
        wq v2_1 = this.a;
        if (v2_1 != null) {
            v2_1.g(0);
        }
        return;
    }
}
