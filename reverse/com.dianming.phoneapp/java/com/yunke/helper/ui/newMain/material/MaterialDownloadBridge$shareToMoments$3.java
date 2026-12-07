package com.yunke.helper.ui.newMain.material;
final class MaterialDownloadBridge$shareToMoments$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;
    final synthetic java.util.List b;

    MaterialDownloadBridge$shareToMoments$3(String p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public static synthetic void a(String p0, java.util.List p1)
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToMoments$3.c(p0, p1);
        return;
    }

    private static final void c(String p11, java.util.List p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "$imageUrls");
        com.yunke.helper.task.m4.c2(0, p11, p12.size(), 0, "", 1, 0, 0, 1, 0);
        return;
    }

    public final void b(java.util.ArrayList p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 0>");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.c().post(new com.yunke.helper.ui.newMain.material.i(this.a, this.b));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.b(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
