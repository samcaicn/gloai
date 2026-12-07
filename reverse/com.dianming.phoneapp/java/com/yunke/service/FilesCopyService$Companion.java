package com.yunke.service;
public final class FilesCopyService$Companion {

    private FilesCopyService$Companion()
    {
        return;
    }

    public synthetic FilesCopyService$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void a(android.content.Context p0)
    {
        com.yunke.service.FilesCopyService$Companion.c(p0);
        return;
    }

    private final void b(android.content.Context p5)
    {
        com.yunke.service.b v1_2 = new StringBuilder();
        v1_2.append("开启悬浮窗权限后，");
        v1_2.append(com.blankj.utilcode.util.h.l());
        v1_2.append("的功能按钮才能在微信的界面上显示，如果不开启将无法使用");
        v1_2.append(com.blankj.utilcode.util.h.l());
        v1_2.append("的所有功能。");
        new com.yunke.view.dialog.SelectOpenServiceDialog(p5, "请求悬浮窗权限", v1_2.toString(), "前往开启").e(new com.yunke.service.b(p5)).show();
        return;
    }

    private static final void c(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$context");
        if (!kotlin.jvm.internal.Intrinsics.areEqual("Meizu", android.os.Build.MANUFACTURER)) {
            String v2_0 = new StringBuilder();
            v2_0.append("package:");
            v2_0.append(p3.getPackageName());
            p3.startActivity(new android.content.Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", android.net.Uri.parse(v2_0.toString())));
            return;
        } else {
            String v2_3 = new StringBuilder();
            v2_3.append("package:");
            v2_3.append(p3.getPackageName());
            p3.startActivity(new android.content.Intent("android.settings.APPLICATION_DETAILS_SETTINGS", android.net.Uri.parse(v2_3.toString())));
            return;
        }
    }

    public final void d(android.content.Context p4, java.util.ArrayList p5, com.yunke.service.FilesCopyCallBack p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "callBack");
        if (!com.yunke.util.f.b(p4)) {
            this.b(p4);
            return;
        } else {
            com.yunke.service.FilesCopyService.a(p6);
            t2.c.d().f("fl_loading", p4.getApplicationContext());
            android.content.Intent v6_3 = new android.content.Intent(p4, com.yunke.service.FilesCopyService);
            v6_3.putStringArrayListExtra("data", p5);
            v6_3.putExtra("saveToDocuments", 0);
            p4.startService(v6_3);
            return;
        }
    }

    public final void e(android.content.Context p4, java.util.ArrayList p5, com.yunke.service.FilesCopyCallBack p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "callBack");
        com.yunke.service.FilesCopyService.a(p6);
        t2.c.d().f("fl_loading", p4.getApplicationContext());
        android.content.Intent v6_2 = new android.content.Intent(p4, com.yunke.service.FilesCopyService);
        v6_2.putStringArrayListExtra("data", p5);
        v6_2.putExtra("saveToDocuments", 1);
        p4.startService(v6_2);
        return;
    }
}
