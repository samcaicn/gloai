package com.yunke.helper.ui.materialHome;
public final class HomeMaterialSearchActivity$downloadMaterial$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity a;

    HomeMaterialSearchActivity$downloadMaterial$1(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p0, String p1)
    {
        com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity$downloadMaterial$1.e(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p0, java.util.ArrayList p1)
    {
        com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity$downloadMaterial$1.f(p0, p1);
        return;
    }

    private static final void e(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p2 == null) {
            p2 = "下载失败";
        }
        com.yunke.common.util.a.b(p1, p2);
        return;
    }

    private static final void f(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p1, java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$data");
        com.yunke.common.util.a.b(p1, com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a.d(p2));
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity v0 = this.a;
        v0.runOnUiThread(new com.yunke.helper.ui.materialHome.q(v0, p3));
        return;
    }

    public void b(java.util.ArrayList p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity v0_1 = this.a;
        v0_1.runOnUiThread(new com.yunke.helper.ui.materialHome.r(v0_1, p3));
        return;
    }
}
