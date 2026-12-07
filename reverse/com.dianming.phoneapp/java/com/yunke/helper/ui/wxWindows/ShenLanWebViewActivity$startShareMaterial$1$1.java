package com.yunke.helper.ui.wxWindows;
public final class ShenLanWebViewActivity$startShareMaterial$1$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.helper.script.wechat.WechatShareScript$ShareType a;
    final synthetic boolean b;
    final synthetic com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity c;

    ShenLanWebViewActivity$startShareMaterial$1$1(com.yunke.helper.script.wechat.WechatShareScript$ShareType p1, boolean p2, com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p2)
    {
        com.yunke.common.util.a.b(this.c, "下载失败");
        return;
    }

    public void b(java.util.ArrayList p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "data");
        com.yunke.helper.script.wechat.WechatShareScript$ShareType v1 = this.a;
        com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity v4_4 = ((com.yunke.common.net.entity.DownloadModel) kotlin.collections.CollectionsKt.first(p4)).getFilePath();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "data.first().filePath");
        com.yunke.helper.script.wechat.WechatShareScript.a.h(v1, v4_4, this.b);
        this.c.finish();
        return;
    }
}
