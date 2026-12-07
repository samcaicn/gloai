package com.yunke.helper.script.util;
public final class WechatScriptUtil$downMoneyMaterial$2$2 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic kotlinx.coroutines.CompletableDeferred a;

    WechatScriptUtil$downMoneyMaterial$2$2(kotlinx.coroutines.CompletableDeferred p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p4)
    {
        Boolean v0_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("下载失败：");
        v1_1.append(p4);
        v0_2.f(v1_1.toString());
        this.a.complete(Boolean.FALSE);
        return;
    }

    public void b(java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("下载成功");
        this.a.complete(Boolean.TRUE);
        return;
    }
}
