package com.yunke.guitask.window;
public final class AIWindowLogUtils {
    public static final com.yunke.guitask.window.AIWindowLogUtils$Companion Companion;
    public static final kotlin.c a;

    static AIWindowLogUtils()
    {
        com.yunke.guitask.window.AIWindowLogUtils.Companion = new com.yunke.guitask.window.AIWindowLogUtils$Companion(0);
        com.yunke.guitask.window.AIWindowLogUtils.a = kotlin.d.b(kotlin.LazyThreadSafetyMode.SYNCHRONIZED, com.yunke.guitask.window.AIWindowLogUtils$Companion$instance$2.INSTANCE);
        return;
    }

    private AIWindowLogUtils()
    {
        return;
    }

    public synthetic AIWindowLogUtils(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic kotlin.c a()
    {
        return com.yunke.guitask.window.AIWindowLogUtils.a;
    }

    public final void b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        this.e(2, p2);
        return;
    }

    public final void c(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        this.e(6, p2);
        return;
    }

    public final void d(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        this.e(3, p2);
        return;
    }

    public final void e(int p9, String p10)
    {
        String v8_0 = com.yunke.base.YKAppContext.Companion;
        com.yunke.base.YKAppContext v0 = v8_0.getContext();
        android.content.Intent v1_1 = new android.content.Intent("window.console.ai.update");
        v1_1.setPackage(v8_0.getContext().getPackageName());
        v1_1.putExtra("log", new com.yunke.guitask.window.TaskExecuteLogModel(p9, p10, 0, 4, 0));
        v0.sendBroadcast(v1_1);
        return;
    }
}
