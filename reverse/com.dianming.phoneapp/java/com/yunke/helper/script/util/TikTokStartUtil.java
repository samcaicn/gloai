package com.yunke.helper.script.util;
public final class TikTokStartUtil {
    public static final com.yunke.helper.script.util.TikTokStartUtil a;
    public static final int b;

    static TikTokStartUtil()
    {
        com.yunke.helper.script.util.TikTokStartUtil.a = new com.yunke.helper.script.util.TikTokStartUtil();
        return;
    }

    private TikTokStartUtil()
    {
        return;
    }

    public static synthetic void b(com.yunke.helper.script.util.TikTokStartUtil p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        p0.a(p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.script.util.TikTokStartUtil p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        p0.c(p1);
        return;
    }

    public static synthetic void f(com.yunke.helper.script.util.TikTokStartUtil p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        p0.e(p1);
        return;
    }

    public final void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keyWord");
        com.yunke.helper.script.util.TikTokStartUtil.d(this, 0, 1, 0);
        return;
    }

    public final void c(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "keyWord");
        try {
            int v0_5 = new StringBuilder();
            v0_5.append("snssdk1128://search?keyword=");
            v0_5.append(p4);
            int v0_1 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(v0_5.toString()));
            android.app.Application v1_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
            com.yunke.util.ActivityUtil.a.a(v1_1, v0_1);
            return;
        } catch (Exception) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "再次启动");
            com.yunke.helper.script.util.TikTokStartUtil.f(this, 0, 1, 0);
            return;
        }
    }

    public final void e(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "keyWord");
        try {
            android.content.Intent v0_3 = new StringBuilder();
            v0_3.append("snssdk1128://search?keyword=");
            v0_3.append(p4);
            android.content.Intent v0_1 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(v0_3.toString()));
            v0_1.setPackage("com.ss.android.ugc.aweme");
            v0_1.addFlags(268435456);
            android.app.Application v1_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
            com.yunke.util.ActivityUtil.a.a(v1_1, v0_1);
        } catch (Exception) {
        }
        return;
    }

    public final void g(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        android.content.Intent v0_3 = new StringBuilder();
        v0_3.append("snssdk1128://user/profile/S");
        v0_3.append(p4);
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(v0_3.toString()));
        android.app.Application v1_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
        com.yunke.util.ActivityUtil.a.a(v1_1, v0_1);
        return;
    }
}
