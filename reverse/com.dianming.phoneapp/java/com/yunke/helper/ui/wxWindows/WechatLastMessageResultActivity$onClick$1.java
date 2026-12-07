package com.yunke.helper.ui.wxWindows;
public final class WechatLastMessageResultActivity$onClick$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity a;

    WechatLastMessageResultActivity$onClick$1(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        com.yunke.common.util.a.b(this.a, "下载失败");
        return;
    }

    public void b(java.util.ArrayList p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "data");
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$onClick$1$success$1(this.a, 0), "辅助回复");
        this.a.finish();
        return;
    }
}
