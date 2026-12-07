package com.yunke.helper.ui.newMain.material;
final class MaterialDownloadBridge$download$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic android.app.Activity a;
    final synthetic String b;
    final synthetic java.util.ArrayList c;
    final synthetic kotlin.jvm.functions.Function1 d;

    MaterialDownloadBridge$download$3(android.app.Activity p1, String p2, java.util.ArrayList p3, kotlin.jvm.functions.Function1 p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(1);
        return;
    }

    public static synthetic void a(String p0, android.app.Activity p1, java.util.ArrayList p2, kotlin.jvm.functions.Function1 p3)
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$download$3.c(p0, p1, p2, p3);
        return;
    }

    private static final void c(String p1, android.app.Activity p2, java.util.ArrayList p3, kotlin.jvm.functions.Function1 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$textContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$resources");
        if (p1.length() > 0) {
            com.blankj.utilcode.util.v.b(p1);
        }
        Boolean v1_2;
        if (p1.length() <= 0) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        com.yunke.common.util.a.b(p2, com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.d(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a, p3, v1_2));
        if (p4 != null) {
            p4.invoke(Boolean.TRUE);
        }
        return;
    }

    public final void b(java.util.ArrayList p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "<anonymous parameter 0>");
        android.app.Activity v5_1 = this.a;
        v5_1.runOnUiThread(new com.yunke.helper.ui.newMain.material.a(this.b, v5_1, this.c, this.d));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.b(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
