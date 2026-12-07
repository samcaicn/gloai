package com.yunke.live.business.command;
public final class LogcatEventsCommandHandler {
    public static final com.yunke.live.business.command.LogcatEventsCommandHandler a;

    static LogcatEventsCommandHandler()
    {
        com.yunke.live.business.command.LogcatEventsCommandHandler.a = new com.yunke.live.business.command.LogcatEventsCommandHandler();
        return;
    }

    private LogcatEventsCommandHandler()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.live.business.command.LogcatEventsCommandHandler p0, kotlin.coroutines.c p1)
    {
        return p0.d(p1);
    }

    public static final synthetic void b(com.yunke.live.business.command.LogcatEventsCommandHandler p0, java.io.File p1)
    {
        p0.e(p1);
        return;
    }

    public static final synthetic String c(com.yunke.live.business.command.LogcatEventsCommandHandler p0, String p1)
    {
        return p0.g(p1);
    }

    public final Object d(kotlin.coroutines.c p3)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.live.business.command.LogcatEventsCommandHandler$collectAndUpload$2(0), p3);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final void e(java.io.File p5)
    {
        Throwable v4_0 = new ProcessBuilder;
        v4_0(new String[] {"/system/bin/logcat", "-b", "events", "-d"}));
        v4_0.redirectErrorStream(1);
        Throwable v4_1 = v4_0.start();
        long v0_1 = v4_1.getInputStream();
        try {
            java.io.FileOutputStream v1_1 = new java.io.FileOutputStream(p5);
            try {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                kotlin.io.a.b(v0_1, v1_1, 0, 2, 0);
            } catch (Throwable v4_2) {
                try {
                    throw v4_2;
                } catch (Throwable v5_2) {
                    kotlin.io.b.a(v1_1, v4_2);
                    throw v5_2;
                }
            }
            kotlin.io.b.a(v1_1, 0);
            kotlin.io.b.a(v0_1, 0);
            v0_1 = 60;
            if (!v4_1.waitFor(60, java.util.concurrent.TimeUnit.SECONDS)) {
                v4_1.destroyForcibly();
            }
            return;
        } catch (Throwable v4_3) {
            try {
                throw v4_3;
            } catch (Throwable v5_5) {
                kotlin.io.b.a(v0_1, v4_3);
                throw v5_5;
            }
        }
    }

    public final void f()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.live.business.command.LogcatEventsCommandHandler$onRemoteCommand$1(0), 3, 0);
        return;
    }

    public final String g(String p8)
    {
        if (!kotlin.text.StringsKt__StringsKt.J(p8, 39, 0, 2, 0)) {
            String v7_5 = new StringBuilder;
            v7_5();
            v7_5.append("\'");
            v7_5.append(p8);
            v7_5.append("\'");
            return v7_5.toString();
        } else {
            String v7_2 = kotlin.text.t.B(p8, "\'", "\'\\\'\'", 0, 4, 0);
            StringBuilder v8_2 = new StringBuilder();
            v8_2.append("\'");
            v8_2.append(v7_2);
            v8_2.append("\'");
            return v8_2.toString();
        }
    }
}
