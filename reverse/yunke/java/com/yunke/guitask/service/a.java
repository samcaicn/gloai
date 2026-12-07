package com.yunke.guitask.service;
public final class a {
    public static final com.yunke.guitask.service.a a;

    static a()
    {
        com.yunke.guitask.service.a.a = new com.yunke.guitask.service.a();
        return;
    }

    private a()
    {
        return;
    }

    public final android.content.Intent a(android.content.Context p2, j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "configure");
        android.content.Intent v0_3 = new android.content.Intent(p2, this.b());
        p3.invoke(v0_3);
        return v0_3;
    }

    public final Class b()
    {
        return com.yunke.guitask.service.NewGuiTaskService;
    }

    public final void c(android.content.Context p2, j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "configure");
        p2.startForegroundService(this.a(p2, p3));
        return;
    }
}
