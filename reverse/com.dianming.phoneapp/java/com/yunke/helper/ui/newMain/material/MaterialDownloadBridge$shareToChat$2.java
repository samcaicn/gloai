package com.yunke.helper.ui.newMain.material;
final class MaterialDownloadBridge$shareToChat$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic android.content.Context a;
    final synthetic kotlin.jvm.functions.Function1 b;

    MaterialDownloadBridge$shareToChat$2(android.content.Context p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public static synthetic void a(android.content.Context p0, String p1, kotlin.jvm.functions.Function1 p2)
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToChat$2.b(p0, p1, p2);
        return;
    }

    private static final void b(android.content.Context p1, String p2, kotlin.jvm.functions.Function1 p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$context");
        if (p2 == null) {
            p2 = "分享素材下载失败";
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

    public final void invoke(String p5)
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.c().post(new com.yunke.helper.ui.newMain.material.f(this.a, p5, this.b));
        return;
    }
}
