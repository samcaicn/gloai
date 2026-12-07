package com.yunke.helper.ui.newMain.material;
final class MaterialDownloadBridge$forwardToFriends$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic android.content.Context a;

    MaterialDownloadBridge$forwardToFriends$2(android.content.Context p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(android.content.Context p0, String p1)
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$forwardToFriends$2.b(p0, p1);
        return;
    }

    private static final void b(android.content.Context p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$context");
        if (p2 == null) {
            p2 = "转发素材下载失败";
        }
        com.yunke.common.util.a.b(p1, p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p4)
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.c().post(new com.yunke.helper.ui.newMain.material.d(this.a, p4));
        return;
    }
}
