package com.yunke.material.frag;
public final class MarketingMaterialFragment$downloadMaterialMedia$1 implements com.yunke.service.DownloadResourcesCallBack {

    MarketingMaterialFragment$downloadMaterialMedia$1()
    {
        return;
    }

    public void a(String p1)
    {
        if (p1 == null) {
            p1 = "下载失败，请稍后重试";
        }
        com.yunke.helper.util.f.a(p1);
        return;
    }

    public void b(java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        com.yunke.helper.util.f.a("下载完成，已同步到公共目录：营销素材");
        return;
    }
}
