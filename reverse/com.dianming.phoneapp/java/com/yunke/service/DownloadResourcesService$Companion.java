package com.yunke.service;
public final class DownloadResourcesService$Companion {

    private DownloadResourcesService$Companion()
    {
        return;
    }

    public synthetic DownloadResourcesService$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void a(android.content.Context p0)
    {
        com.yunke.service.DownloadResourcesService$Companion.c(p0);
        return;
    }

    private final void b(android.content.Context p5)
    {
        try {
            String v2_2 = new StringBuilder();
            v2_2.append("开启悬浮窗权限后，");
            v2_2.append(com.blankj.utilcode.util.h.l());
            v2_2.append("的功能按钮才能在微信的界面上显示，如果不开启将无法使用");
            v2_2.append(com.blankj.utilcode.util.h.l());
            v2_2.append("的所有功能。");
            new com.yunke.view.dialog.SelectOpenServiceDialog(p5, "请求悬浮窗权限", v2_2.toString(), "前往开启").e(new com.yunke.service.a(p5)).show();
        } catch (Exception) {
        }
        return;
    }

    private static final void c(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$context");
        if (!kotlin.jvm.internal.Intrinsics.areEqual("Meizu", android.os.Build.MANUFACTURER)) {
            String v2_0 = new StringBuilder();
            v2_0.append("package:");
            v2_0.append(p3.getPackageName());
            com.yunke.util.ActivityUtil.a.a(p3, new android.content.Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", android.net.Uri.parse(v2_0.toString())));
            return;
        } else {
            String v2_3 = new StringBuilder();
            v2_3.append("package:");
            v2_3.append(p3.getPackageName());
            com.yunke.util.ActivityUtil.a.a(p3, new android.content.Intent("android.settings.APPLICATION_DETAILS_SETTINGS", android.net.Uri.parse(v2_3.toString())));
            return;
        }
    }

    public final boolean d(android.content.Context p5, java.util.ArrayList p6, com.yunke.service.DownloadResourcesCallBack p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "callBack");
        if (!android.provider.Settings.canDrawOverlays(p5)) {
            this.b(p5);
            return 0;
        } else {
            com.yunke.service.DownloadResourcesService.a(p7);
            t2.c.d().f("fl_loading", p5.getApplicationContext());
            android.content.Intent v7_3 = new android.content.Intent(p5, com.yunke.service.DownloadResourcesService);
            v7_3.putParcelableArrayListExtra("data", p6);
            v7_3.putExtra("sort", 0);
            v7_3.putExtra("delete", 0);
            p5.startService(v7_3);
            return 1;
        }
    }

    public final void e(android.content.Context p5, java.util.ArrayList p6, com.yunke.service.DownloadResourcesCallBack p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "callBack");
        if (!com.yunke.util.f.b(p5)) {
            this.b(p5);
            return;
        } else {
            t2.c.d().f("fl_loading", p5.getApplicationContext());
            com.yunke.service.DownloadResourcesService.a(p7);
            android.content.Intent v7_2 = new android.content.Intent(p5, com.yunke.service.DownloadResourcesService);
            v7_2.putParcelableArrayListExtra("data", p6);
            p5.startService(v7_2);
            return;
        }
    }

    public final void f(android.content.Context p4, boolean p5, java.util.ArrayList p6, com.yunke.service.DownloadResourcesCallBack p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "callBack");
        if (!com.yunke.util.f.b(p4)) {
            this.b(p4);
            return;
        } else {
            com.yunke.service.DownloadResourcesService.a(p7);
            t2.c.d().f("fl_loading", p4.getApplicationContext());
            android.content.Intent v7_3 = new android.content.Intent(p4, com.yunke.service.DownloadResourcesService);
            v7_3.putParcelableArrayListExtra("data", p6);
            v7_3.putExtra("sort", p5);
            v7_3.putExtra("delete", 1);
            p4.startService(v7_3);
            return;
        }
    }

    public final void g(android.content.Context p4, boolean p5, java.util.ArrayList p6, boolean p7, com.yunke.service.DownloadResourcesCallBack p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "callBack");
        if (!android.provider.Settings.canDrawOverlays(p4)) {
            this.b(p4);
            return;
        } else {
            com.yunke.service.DownloadResourcesService.a(p8);
            t2.c.d().f("fl_loading", p4.getApplicationContext());
            android.content.Intent v8_3 = new android.content.Intent(p4, com.yunke.service.DownloadResourcesService);
            v8_3.putParcelableArrayListExtra("data", p6);
            v8_3.putExtra("sort", p5);
            v8_3.putExtra("delete", p7);
            p4.startService(v8_3);
            return;
        }
    }

    public final void h(android.content.Context p4, boolean p5, boolean p6, java.util.ArrayList p7, com.yunke.service.DownloadResourcesCallBack p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "callBack");
        if (!com.yunke.util.f.b(p4)) {
            this.b(p4);
            return;
        } else {
            t2.c.d().f("fl_loading", p4.getApplicationContext());
            com.yunke.service.DownloadResourcesService.a(p8);
            android.content.Intent v8_2 = new android.content.Intent(p4, com.yunke.service.DownloadResourcesService);
            v8_2.putParcelableArrayListExtra("data", p7);
            v8_2.putExtra("sort", p5);
            p4.startService(v8_2);
            return;
        }
    }
}
