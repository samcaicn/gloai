package com.yunke.rpa.windows;
public final class a1 {
    public static final kotlin.c a;

    static a1()
    {
        com.yunke.rpa.windows.a1.a = kotlin.d.b(kotlin.LazyThreadSafetyMode.SYNCHRONIZED, com.yunke.rpa.windows.WindowConsoleLogUtils$Companion$instance$2.INSTANCE);
        return;
    }

    public a1()
    {
        return;
    }

    public static void a(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "msg");
        com.yunke.base.YKAppContext v0_2 = com.yunke.base.YKAppContext.Companion.getContext();
        android.content.Intent v1_1 = new android.content.Intent("window.console.log.update");
        v1_1.putExtra("log", new com.yunke.rpa.windows.TaskExecuteLogModel(1, p9, 0, 4, 0));
        v0_2.sendBroadcast(v1_1);
        return;
    }
}
