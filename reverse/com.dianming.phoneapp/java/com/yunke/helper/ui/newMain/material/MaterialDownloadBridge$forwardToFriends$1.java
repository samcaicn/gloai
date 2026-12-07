package com.yunke.helper.ui.newMain.material;
final class MaterialDownloadBridge$forwardToFriends$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic android.content.Context a;
    final synthetic java.util.List b;

    MaterialDownloadBridge$forwardToFriends$1(android.content.Context p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public static synthetic void a(android.content.Context p0, java.util.List p1)
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$forwardToFriends$1.c(p0, p1);
        return;
    }

    private static final void c(android.content.Context p1, java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$msgs");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.e(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a, p1, p2);
        return;
    }

    public final void b(java.util.ArrayList p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "data");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a, this.a, p4);
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.c().post(new com.yunke.helper.ui.newMain.material.c(this.a, this.b));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.b(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
