package com.yunke.helper.ui.newMain.material;
final class MaterialDownloadBridge$shareToMoments$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;

    MaterialDownloadBridge$shareToMoments$1(String p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(String p0)
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToMoments$1.c(p0);
        return;
    }

    private static final void c(String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "$text");
        com.yunke.helper.task.m4.f2(0, p12, "", "", 0, "", 1, 0, 0, 1, 0);
        return;
    }

    public final void b(java.util.ArrayList p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 0>");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.c().post(new com.yunke.helper.ui.newMain.material.g(this.a));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.b(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
