package com.yunke.service;
public final class MarketingMaterialDownloadService$Companion {

    private MarketingMaterialDownloadService$Companion()
    {
        return;
    }

    public synthetic MarketingMaterialDownloadService$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void a(android.content.Context p0)
    {
        com.yunke.service.MarketingMaterialDownloadService$Companion.c(p0);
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
            new com.yunke.view.dialog.SelectOpenServiceDialog(p5, "请求悬浮窗权限", v2_2.toString(), "前往开启").e(new com.yunke.service.c(p5)).show();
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

    public final void d(android.content.Context p5, String p6, java.util.ArrayList p7, com.yunke.service.DownloadResourcesCallBack p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "dirName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "callBack");
        if (!android.provider.Settings.canDrawOverlays(p5)) {
            this.b(p5);
            return;
        } else {
            com.yunke.service.MarketingMaterialDownloadService.a(p8);
            t2.c.d().f("fl_loading", p5.getApplicationContext());
            android.content.Intent v8_3 = new android.content.Intent(p5, com.yunke.service.MarketingMaterialDownloadService);
            v8_3.putParcelableArrayListExtra("data", p7);
            v8_3.putExtra("dirName", p6);
            p5.startService(v8_3);
            return;
        }
    }
}
