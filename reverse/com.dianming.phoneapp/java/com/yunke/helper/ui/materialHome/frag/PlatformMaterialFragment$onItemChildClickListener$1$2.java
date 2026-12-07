package com.yunke.helper.ui.materialHome.frag;
public final class PlatformMaterialFragment$onItemChildClickListener$1$2 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment a;

    PlatformMaterialFragment$onItemChildClickListener$1$2(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p0, String p1)
    {
        com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$onItemChildClickListener$1$2.e(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p0, java.util.ArrayList p1)
    {
        com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$onItemChildClickListener$1$2.f(p0, p1);
        return;
    }

    private static final void e(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.content.Context v1_1 = p1.requireContext();
        if (p2 == null) {
            p2 = "下载失败";
        }
        com.yunke.common.util.a.b(v1_1, p2);
        return;
    }

    private static final void f(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p1, java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$data");
        com.yunke.common.util.a.b(p1.requireContext(), com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a.d(p2));
        return;
    }

    public void a(String p4)
    {
        this.a.requireActivity().runOnUiThread(new com.yunke.helper.ui.materialHome.frag.q(this.a, p4));
        return;
    }

    public void b(java.util.ArrayList p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "data");
        com.yunke.util.LogUtils.a.c("---下载成功");
        this.a.requireActivity().runOnUiThread(new com.yunke.helper.ui.materialHome.frag.p(this.a, p4));
        return;
    }
}
