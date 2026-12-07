package com.yunke.helper.utils;
public final class AppUtils {
    public static final com.yunke.helper.utils.AppUtils a;
    public static final int b;

    static AppUtils()
    {
        com.yunke.helper.utils.AppUtils.a = new com.yunke.helper.utils.AppUtils();
        return;
    }

    private AppUtils()
    {
        return;
    }

    private final android.content.pm.PackageInfo f(android.content.Context p3)
    {
        try {
            return p3.getPackageManager().getPackageInfo("com.ss.android.ugc.aweme", 0);
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }

    private final android.content.pm.PackageInfo g(android.content.Context p2, String p3)
    {
        try {
            return p2.getPackageManager().getPackageInfo(p3, 0);
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }

    public final void A()
    {
        this.n("com.xingin.xhs");
        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
        return;
    }

    public final Object B(kotlin.coroutines.Continuation p4)
    {
        this.n("com.xingin.xhs");
        kotlin.Unit v4_2 = com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.y("小红书", 0, p4);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final void C()
    {
        this.n("com.ss.android.ugc.aweme");
        return;
    }

    public final void a()
    {
        return;
    }

    public final void b()
    {
        return;
    }

    public final String c(String p3)
    {
        String v0_3 = com.yunke.rpa.b.e().c().getPackageManager();
        try {
            kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
            int v3_4 = v0_3.getApplicationInfo(p3, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "packageManager.getApplic…ionInfo(packageName!!, 0)");
            int v3_1 = v0_3.getApplicationLabel(v3_4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "packageManager.getApplic…ionLabel(applicationInfo)");
            return v3_1.toString();
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }

    public final String d(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        String v2_2 = this.g(p2, "com.smile.gifmaker");
        if (v2_2 != null) {
            String v2_3 = v2_2.versionName;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "packageInfo.versionName");
            return v2_3;
        } else {
            return "";
        }
    }

    public final String e(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        String v2_2 = this.g(p2, "com.zhiliaoapp.musically");
        if (v2_2 != null) {
            String v2_3 = v2_2.versionName;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "packageInfo.versionName");
            return v2_3;
        } else {
            return "";
        }
    }

    public final String h(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "appName");
        android.content.pm.PackageManager v0_3 = com.yunke.rpa.b.e().c().getPackageManager();
        java.util.Iterator v1_0 = v0_3.getInstalledApplications(128);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "packageManager.getInstal…ageManager.GET_META_DATA)");
        java.util.Iterator v1_1 = v1_0.iterator();
        while (v1_1.hasNext()) {
            android.content.pm.ApplicationInfo v2_3 = ((android.content.pm.ApplicationInfo) v1_1.next());
            if (kotlin.jvm.internal.Intrinsics.areEqual(v0_3.getApplicationLabel(v2_3).toString(), p5)) {
                return v2_3.packageName;
            }
        }
        return 0;
    }

    public final String i(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        String v2_1 = this.f(p2);
        if (v2_1 != null) {
            String v2_2 = v2_1.versionName;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "packageInfo.versionName");
            return v2_2;
        } else {
            return "";
        }
    }

    public final String j(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        try {
            String v3_1 = this.g(p3, "com.tencent.mm");
        } catch (Exception) {
            return "";
        }
        if (v3_1 != null) {
            String v3_2 = v3_1.versionName;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "packageInfo.versionName");
            return v3_2;
        } else {
            return "";
        }
    }

    public final String k(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        try {
            String v3_1 = this.g(p3, "com.tencent.wework");
        } catch (Exception) {
            return "";
        }
        if (v3_1 != null) {
            String v3_2 = v3_1.versionName;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "packageInfo.versionName");
            return v3_2;
        } else {
            return "";
        }
    }

    public final String l(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        String v2_2 = this.g(p2, "com.xingin.xhs");
        if (v2_2 != null) {
            String v2_3 = v2_2.versionName;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "packageInfo.versionName");
            return v2_3;
        } else {
            return "";
        }
    }

    public final boolean m(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "appName");
        boolean v2_1 = this.h(p2);
        if (v2_1) {
            return this.n(v2_1);
        } else {
            return 0;
        }
    }

    public final boolean n(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "packageName");
        try {
            android.content.Context v1_5 = com.yunke.rpa.b.e().c().getPackageManager();
        } catch (Exception) {
            return 0;
        }
        if (p4.length() != 0) {
            int v4_1 = v1_5.getLaunchIntentForPackage(p4);
            if (v4_1 != 0) {
                v4_1.addFlags(268435456);
                com.yunke.rpa.b.e().c().startActivity(v4_1);
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean o(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "packageName");
        try {
            android.content.Intent v0_2 = new android.content.Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            v0_2.addCategory("android.intent.category.DEFAULT");
            v0_2.addFlags(268435456);
            StringBuilder v1_0 = new StringBuilder();
            v1_0.append("package:");
            v1_0.append(p4);
            v0_2.setData(android.net.Uri.parse(v1_0.toString()));
            com.yunke.rpa.b.e().c().startActivity(v0_2);
            return 1;
        } catch (android.content.ActivityNotFoundException) {
            return 0;
        }
    }

    public final void p()
    {
        this.n("tv.danmaku.bili");
        return;
    }

    public final boolean q(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "url");
        if ((kotlin.text.StringsKt.startsWith$default(p5, "http://", 0, 2, 0)) || ((kotlin.text.StringsKt.startsWith$default(p5, "https://", 0, 2, 0)) || (kotlin.text.StringsKt.startsWith$default(p5, "bilibili://", 0, 2, 0)))) {
            try {
                boolean v0_6 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(p5));
                v0_6.setPackage("tv.danmaku.bili");
                v0_6.addFlags(268435456);
                com.yunke.rpa.b.e().c().startActivity(v0_6);
                return 1;
            } catch (Exception) {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void r()
    {
        this.n("com.dianping.v1");
        return;
    }

    public final void s()
    {
        this.n("com.smile.gifmaker");
        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("快手", 0);
        return;
    }

    public final void t()
    {
        this.n("com.zhiliaoapp.musically");
        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("TikTok", 0);
        return;
    }

    public final void u()
    {
        this.n("com.ss.android.ugc.aweme");
        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", 0);
        return;
    }

    public final void v()
    {
        this.n("com.ss.android.ugc.aweme");
        if (!com.yunke.util.TaskAutoManager.a.k()) {
            com.yunke.rpa.api.By.a.P0(1000);
            int v0_1 = 0;
            while ((v0_1 < 10) && (com.yunke.helper.script.util.WechatScriptUtil.a.Y())) {
                com.yunke.rpa.api.By.a.P0(2000);
                v0_1++;
            }
            com.yunke.rpa.api.By.a.P0(1000);
        }
        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", 0);
        return;
    }

    public final Object w(kotlin.coroutines.Continuation p4)
    {
        this.n("com.ss.android.ugc.aweme");
        kotlin.Unit v4_2 = com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.y("抖音", 0, p4);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final void x()
    {
        this.n("com.tencent.wework");
        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("企业微信", 0);
        return;
    }

    public final Object y(kotlin.coroutines.Continuation p4)
    {
        this.n("com.tencent.wework");
        kotlin.Unit v4_2 = com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.y("企业微信", 0, p4);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final void z(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        com.yunke.helper.util.g.S(p3);
        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("微信", 0);
        return;
    }
}
