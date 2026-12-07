package com.yunke.helper.ui.newMain.material;
final class MaterialDownloadBridge$download$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic android.app.Activity a;
    final synthetic kotlin.jvm.functions.Function1 b;

    MaterialDownloadBridge$download$4(android.app.Activity p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public static synthetic void a(android.app.Activity p0, String p1, kotlin.jvm.functions.Function1 p2)
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$download$4.b(p0, p1, p2);
        return;
    }

    private static final void b(android.app.Activity p1, String p2, kotlin.jvm.functions.Function1 p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$activity");
        if (p2 == null) {
            p2 = "下载失败，请稍后重试";
        }
        com.yunke.common.util.a.b(p1, p2);
        if (p3 != null) {
            p3.invoke(Boolean.FALSE);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p4)
    {
        android.app.Activity v0 = this.a;
        v0.runOnUiThread(new com.yunke.helper.ui.newMain.material.b(v0, p4, this.b));
        return;
    }
}
