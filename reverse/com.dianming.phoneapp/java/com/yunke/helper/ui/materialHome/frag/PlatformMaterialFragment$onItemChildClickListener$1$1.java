package com.yunke.helper.ui.materialHome.frag;
public final class PlatformMaterialFragment$onItemChildClickListener$1$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment a;
    final synthetic com.yunke.common.net.entity.MaterialPageListEntity b;

    PlatformMaterialFragment$onItemChildClickListener$1$1(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p1, com.yunke.common.net.entity.MaterialPageListEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p2)
    {
        com.yunke.common.util.a.b(this.a.requireContext(), "下载失败");
        return;
    }

    public void b(java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        com.yunke.util.LogUtils.a.c("---下载成功");
        this.a.H(this.b);
        return;
    }
}
