package com.yunke.helper.utils;
public final class WindowConsoleLogUtils {
    public static final com.yunke.helper.utils.WindowConsoleLogUtils$Companion b;
    public static final int c;
    private static final kotlin.Lazy d;
    private final kotlin.Lazy a;

    static WindowConsoleLogUtils()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b = new com.yunke.helper.utils.WindowConsoleLogUtils$Companion(0);
        com.yunke.helper.utils.WindowConsoleLogUtils.c = 8;
        com.yunke.helper.utils.WindowConsoleLogUtils.d = kotlin.LazyKt.lazy(kotlin.LazyThreadSafetyMode.SYNCHRONIZED, com.yunke.helper.utils.WindowConsoleLogUtils$a.a);
        return;
    }

    private WindowConsoleLogUtils()
    {
        this.a = kotlin.LazyKt.lazy(com.yunke.helper.utils.WindowConsoleLogUtils$b.a);
        return;
    }

    public synthetic WindowConsoleLogUtils(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic kotlin.Lazy a()
    {
        return com.yunke.helper.utils.WindowConsoleLogUtils.d;
    }

    public static final com.yunke.helper.utils.WindowConsoleLogUtils b()
    {
        return com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
    }

    private final androidx.localbroadcastmanager.content.LocalBroadcastManager c()
    {
        return ((androidx.localbroadcastmanager.content.LocalBroadcastManager) this.a.getValue());
    }

    private final void m(int p9, String p10)
    {
        try {
            String v0_2 = new android.content.Intent("window.console.log.update");
            v0_2.putExtra("log", new com.yunke.repository.model.TaskExecuteLogModel(p9, p10, 0, 4, 0));
            this.c().sendBroadcast(v0_2);
            return;
        } catch (String v0_1) {
            String v9_3 = v0_1.getMessage();
            String v10_2 = new StringBuilder();
            v10_2.append("发送日志广播失败: ");
            v10_2.append(v9_3);
            com.yunke.util.j.c("WindowConsoleLogUtils", v10_2.toString());
            return;
        }
    }

    private final void n(int p4, String p5, int p6)
    {
        try {
            android.content.Intent v0_1 = new android.content.Intent("window.console.log.update");
            v0_1.putExtra("log", new com.yunke.repository.model.TaskExecuteLogModel(p4, p5, p6));
            this.c().sendBroadcast(v0_1);
            return;
        } catch (String v4_1) {
            String v4_2 = v4_1.getMessage();
            String v5_2 = new StringBuilder();
            v5_2.append("发送日志广播失败: ");
            v5_2.append(v4_2);
            com.yunke.util.j.c("WindowConsoleLogUtils", v5_2.toString());
            return;
        }
    }

    private final void o(String p3, int p4)
    {
        String v0_1 = new android.content.Intent("window.console.gpt.chatting");
        if (!android.text.TextUtils.isEmpty(p3)) {
            if (p4 != 100) {
                v0_1.putExtra("name", p3);
            } else {
                v0_1.putExtra("wxid", p3);
            }
        }
        if (p4 != null) {
            v0_1.putExtra("progress", p4);
        }
        this.c().sendBroadcast(v0_1);
        return;
    }

    public final void d(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        String v1_2 = new android.content.Intent("window.console.gpt.chatting");
        if (!android.text.TextUtils.isEmpty(p4)) {
            v1_2.putExtra("id", p4);
        }
        this.c().sendBroadcast(v1_2);
        return;
    }

    public final void e(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        this.o(p2, p3);
        return;
    }

    public final void f(String p2)
    {
        if (p2 == null) {
            p2 = "";
        }
        com.yunke.util.j.c("执行Log", p2);
        this.m(1, p2);
        return;
    }

    public final void g(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        this.m(4, p2);
        return;
    }

    public final void h(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        this.m(2, p2);
        return;
    }

    public final void i(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        this.n(6, p2, p3);
        return;
    }

    public final void j(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        this.m(5, p2);
        return;
    }

    public final void k(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        this.m(0, p2);
        return;
    }

    public final void l(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        this.m(3, p2);
        return;
    }
}
