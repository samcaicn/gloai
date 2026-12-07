package com.yunke.helper.ui.newMain.material;
final class MaterialDownloadBridge$shareToChat$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic android.content.Context a;
    final synthetic java.util.List b;
    final synthetic kotlin.jvm.functions.Function1 c;

    MaterialDownloadBridge$shareToChat$1(android.content.Context p1, java.util.List p2, kotlin.jvm.functions.Function1 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(1);
        return;
    }

    public static synthetic void a(java.util.List p0, kotlin.jvm.functions.Function1 p1)
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToChat$1.c(p0, p1);
        return;
    }

    private static final void c(java.util.List p4, kotlin.jvm.functions.Function1 p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$msgs");
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.o(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a, p4, 0, 2, 0);
        if (p5 != null) {
            p5.invoke(Boolean.TRUE);
        }
        return;
    }

    public final void b(java.util.ArrayList p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "data");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a, this.a, p4);
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.c().post(new com.yunke.helper.ui.newMain.material.e(this.b, this.c));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.b(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
