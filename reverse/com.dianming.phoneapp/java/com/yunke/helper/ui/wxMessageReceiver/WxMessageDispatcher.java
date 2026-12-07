package com.yunke.helper.ui.wxMessageReceiver;
public final class WxMessageDispatcher {
    public static final com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher a = None;
    private static final String b = "WxMessageDispatcher";
    private static final long c = 5000;
    private static final long d = 60;
    private static final int e = 500;
    private static final long f = 3600000;
    private static final int g = 20;
    private static final int h = 1000;
    private static final int i = 3;
    private static final kotlinx.coroutines.CoroutineScope j;
    private static final java.util.concurrent.ScheduledExecutorService k;
    private static final java.util.concurrent.ScheduledExecutorService l;
    private static final com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue m;
    private static final com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageSubmitter n;
    private static final com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor o;
    private static volatile boolean p;
    public static final int q;

    static WxMessageDispatcher()
    {
        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.a = new com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher();
        kotlinx.coroutines.CoroutineScope v6 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO().plus(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0)));
        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.j = v6;
        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.k = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new com.yunke.helper.ui.wxMessageReceiver.b());
        int v0_8 = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new com.yunke.helper.ui.wxMessageReceiver.c());
        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.l = v0_8;
        java.util.concurrent.ScheduledExecutorService v7_1 = new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue("WxMessageDispatcher", 20, 1000, 500, 3600000);
        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.m = v7_1;
        com.yunke.helper.ui.wxMessageReceiver.d v8_1 = v7_1;
        java.util.concurrent.ScheduledExecutorService v7_3 = new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageSubmitter("WxMessageDispatcher");
        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.n = v7_3;
        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.o = new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor("WxMessageDispatcher", 3, 60, v6, v7_3, v8_1);
        v0_8.scheduleWithFixedDelay(new com.yunke.helper.ui.wxMessageReceiver.d(), 1, 1, java.util.concurrent.TimeUnit.HOURS);
        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.q = 8;
        return;
    }

    private WxMessageDispatcher()
    {
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.p();
        return;
    }

    public static synthetic Thread b(Runnable p0)
    {
        return com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.j(p0);
    }

    public static synthetic Thread c(Runnable p0)
    {
        return com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.k(p0);
    }

    public static synthetic void d()
    {
        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.e();
        return;
    }

    private static final void e()
    {
        try {
            String v3_1 = com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.m;
            v3_1.a(System.currentTimeMillis());
            String v1_5 = v3_1.j();
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("定时清理完成: svrid去重=");
            v2_3.append(v1_5);
            com.yunke.util.j.a("WxMessageDispatcher", v2_3.toString());
            return;
        } catch (String v1_1) {
            String v1_2 = v1_1.getMessage();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("定时清理异常: ");
            v2_1.append(v1_2);
            com.yunke.util.j.c("WxMessageDispatcher", v2_1.toString());
            return;
        }
    }

    public static final synthetic com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor f()
    {
        return com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.o;
    }

    public static final synthetic com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageQueue g()
    {
        return com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.m;
    }

    public static final synthetic void h(com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher p0)
    {
        p0.o();
        return;
    }

    public static final synthetic void i(boolean p0)
    {
        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.p = p0;
        return;
    }

    private static final Thread j(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "wx-msg-batch");
        v0_1.setDaemon(1);
        return v0_1;
    }

    private static final Thread k(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "wx-msg-cleanup");
        v0_1.setDaemon(1);
        return v0_1;
    }

    private final void l()
    {
        String v0_1 = com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.m.b();
        kotlinx.coroutines.CoroutineScope v3_1 = 0;
        if (!v0_1.isEmpty()) {
            int v1_0 = v0_1.values().iterator();
            while (v1_0.hasNext()) {
                v3_1 += ((java.util.List) v1_0.next()).size();
            }
            int v1_1 = v0_1.size();
            int v4_2 = new StringBuilder();
            v4_2.append("开始批处理: ");
            v4_2.append(v1_1);
            v4_2.append(" 个会话, 共 ");
            v4_2.append(v3_1);
            v4_2.append(" 条消息");
            com.yunke.util.j.a("WxMessageDispatcher", v4_2.toString());
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.j, 0, 0, new com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher$drainAndProcessBatch$1(v0_1, 0), 3, 0);
            return;
        } else {
            com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.p = 0;
            com.yunke.util.j.a("WxMessageDispatcher", "会话池为空，跳过处理");
            return;
        }
    }

    private final void o()
    {
        try {
            if (!com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.p) {
                com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.p = 1;
                com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.k.schedule(new com.yunke.helper.ui.wxMessageReceiver.a(), 5000, java.util.concurrent.TimeUnit.MILLISECONDS);
                com.yunke.util.j.a("WxMessageDispatcher", "批处理已调度，5000ms 后执行");
                return;
            } else {
                return;
            }
        } catch (String v0_2) {
            throw v0_2;
        }
    }

    private static final void p()
    {
        try {
            com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.a.l();
            return;
        } catch (String v0_2) {
            com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.p = 0;
            String v0_3 = v0_2.getMessage();
            String v1_3 = new StringBuilder();
            v1_3.append("批处理定时器异常: ");
            v1_3.append(v0_3);
            com.yunke.util.j.c("WxMessageDispatcher", v1_3.toString());
            return;
        }
    }

    public final boolean m(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "svrid");
        return com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.m.d(p2);
    }

    public final void n(com.yunke.helper.ui.wxMessageReceiver.WxMessage p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "msg");
        boolean v4_4 = com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.o.t(p4);
        if (v4_4) {
            String v0_5 = com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.m;
            if (v0_5.f(v4_4.z())) {
                if (v0_5.c(v4_4)) {
                    this.o();
                }
            } else {
                String v0_1 = v4_4.L();
                boolean v4_2 = v4_4.z();
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("消息已在队列中或已处理过，跳过: svrid=");
                v1_2.append(v0_1);
                v1_2.append(", effectiveId=");
                v1_2.append(v4_2);
                com.yunke.util.j.a("WxMessageDispatcher", v1_2.toString());
                return;
            }
        }
        return;
    }
}
