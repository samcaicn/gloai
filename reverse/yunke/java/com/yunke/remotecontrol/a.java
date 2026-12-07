package com.yunke.remotecontrol;
public final class a {
    public static final com.yunke.remotecontrol.a a;
    public static final java.util.concurrent.atomic.AtomicLong b;
    public static kotlinx.coroutines.u1 c;
    public static boolean d;
    public static long e;
    public static long f;
    public static long g;

    static a()
    {
        com.yunke.remotecontrol.a.a = new com.yunke.remotecontrol.a();
        com.yunke.remotecontrol.a.b = new java.util.concurrent.atomic.AtomicLong(0);
        return;
    }

    public a()
    {
        return;
    }

    public static void a()
    {
        int v2_1;
        String v0_2 = (System.currentTimeMillis() - com.yunke.remotecontrol.a.g);
        int v2_3 = com.yunke.remotecontrol.a.e;
        long v7_2 = 0;
        if (v2_3 <= 1) {
            v2_1 = 0;
        } else {
            v2_1 = (v0_2 / (v2_3 - 1));
        }
        timber.log.Timber$b v4_1 = timber.log.Timber.a.v("HeartbeatManager");
        String v0_1 = (v0_2 / ((long) 1000));
        long v5_3 = com.yunke.remotecontrol.a.e;
        long v9 = com.yunke.remotecontrol.a.f;
        if (v5_3 > 0) {
            v7_2 = (((v5_3 - v9) * ((long) 100)) / v5_3);
        }
        StringBuilder v11_4 = new StringBuilder();
        v11_4.append("\n            |================ 心跳统计信息 ================\n            |监控时长: ");
        v11_4.append(v0_1);
        v11_4.append("秒\n            |总心跳数: ");
        v11_4.append(v5_3);
        v11_4.append("\n            |平均间隔: ");
        v11_4.append(v2_1);
        v11_4.append("ms\n            |超时次数: ");
        v11_4.append(v9);
        v11_4.append("\n            |心跳成功率: ");
        v11_4.append(v7_2);
        v11_4.append("%\n            |============================================\n        ");
        Object[] v1_2 = new Object[0];
        v4_1.k(kotlin.text.StringsKt__IndentKt.h(v11_4.toString(), 0, 1, 0), v1_2);
        return;
    }

    public static void c()
    {
        if (com.yunke.remotecontrol.a.d) {
            long v3_1 = System.currentTimeMillis();
            String v5_3 = com.yunke.remotecontrol.a.b.getAndSet(v3_1);
            com.yunke.remotecontrol.a.e = (com.yunke.remotecontrol.a.e + 1);
            long v3_0 = (v3_1 - v5_3);
            timber.log.Timber$b v0_1 = timber.log.Timber.a;
            String v5_0 = v0_1.v("HeartbeatManager");
            Object[] v8_1 = new StringBuilder();
            v8_1.append("收到心跳 #");
            v8_1.append(com.yunke.remotecontrol.a.e);
            v8_1.append(" - 间隔: ");
            v8_1.append(v3_0);
            v8_1.append("ms");
            Object[] v8_2 = new Object[0];
            v5_0.a(v8_1.toString(), v8_2);
            if (v3_0 > 45000) {
                timber.log.Timber$b v0_2 = v0_1.v("HeartbeatManager");
                String v2_2 = new StringBuilder();
                v2_2.append("心跳间隔较长: ");
                v2_2.append(v3_0);
                v2_2.append("ms");
                Object[] v1_1 = new Object[0];
                v0_2.r(v2_2.toString(), v1_1);
            }
            return;
        } else {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.v("HeartbeatManager").r("心跳监控未启动，忽略心跳", v1_2);
            return;
        }
    }

    public final void b(long p10)
    {
        com.yunke.remotecontrol.a.f = (com.yunke.remotecontrol.a.f + 1);
        String v0_3 = timber.log.Timber.a;
        timber.log.Timber$b v2_1 = v0_3.v("HeartbeatManager");
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("\n            |Ὢ8 心跳超时检测 Ὢ8\n            |超时时长: ");
        v7_1.append(p10);
        v7_1.append("ms\n            |设定阈值: 90000ms\n            |总心跳数: ");
        v7_1.append(com.yunke.remotecontrol.a.e);
        v7_1.append("\n            |超时次数: ");
        v7_1.append(com.yunke.remotecontrol.a.f);
        v7_1.append("\n            |正在自动停止远程控制...\n        ");
        Object[] v3_1 = new Object[0];
        v2_1.r(kotlin.text.StringsKt__IndentKt.h(v7_1.toString(), 0, 1, 0), v3_1);
        try {
            this.e();
            com.yunke.remotecontrol.c.g();
            String v0_2 = new Object[0];
            v0_3.v("HeartbeatManager").k("✅ 远程控制已因心跳超时自动停止", v0_2);
            return;
        } catch (Exception v9_2) {
            Object[] v11_2 = new Object[0];
            timber.log.Timber.a.v("HeartbeatManager").f(v9_2, "❌ 自动停止远程控制失败", v11_2);
            return;
        }
    }

    public final void d()
    {
        if (!com.yunke.remotecontrol.a.d) {
            try {
                if (!com.yunke.remotecontrol.a.d) {
                    com.yunke.remotecontrol.a.d = 1;
                    com.yunke.remotecontrol.a.g = System.currentTimeMillis();
                    com.yunke.remotecontrol.a.b.set(System.currentTimeMillis());
                    com.yunke.remotecontrol.a.e = 0;
                    com.yunke.remotecontrol.a.f = 0;
                    com.yunke.remotecontrol.a.c = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.remotecontrol.HeartbeatManager$startHeartbeatCheckTask$1(0), 3, 0);
                    Object[] v1_1 = new Object[0];
                    timber.log.Timber.a.v("HeartbeatManager").k("心跳监控已启动 - 超时时间: 90000ms", v1_1);
                    return;
                } else {
                    return;
                }
            } catch (kotlin.l v0_7) {
                throw v0_7;
            }
        } else {
            kotlin.l v0_9 = new Object[0];
            timber.log.Timber.a.v("HeartbeatManager").r("心跳监控已在运行中", v0_9);
            return;
        }
    }

    public final void e()
    {
        if (com.yunke.remotecontrol.a.d) {
            com.yunke.remotecontrol.a.d = 0;
            timber.log.Timber$b v1_2 = com.yunke.remotecontrol.a.c;
            if (v1_2 != null) {
                kotlinx.coroutines.u1$a.b(v1_2, 0, 1, 0);
            }
            com.yunke.remotecontrol.a.c = 0;
            com.yunke.remotecontrol.a.a();
            kotlin.l v0_1 = new Object[0];
            timber.log.Timber.a.v("HeartbeatManager").k("心跳监控已停止", v0_1);
            return;
        } else {
            return;
        }
    }
}
