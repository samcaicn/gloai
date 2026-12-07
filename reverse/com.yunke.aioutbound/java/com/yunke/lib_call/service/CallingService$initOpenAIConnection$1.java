package com.yunke.lib_call.service;
public final class CallingService$initOpenAIConnection$1 {
    public final synthetic com.yunke.lib_call.service.CallingService a;

    public CallingService$initOpenAIConnection$1(com.yunke.lib_call.service.CallingService p1)
    {
        this.a = p1;
        return;
    }

    public final void a(String p4)
    {
        com.yunke.lib_call.service.CallingService v3_1 = this.a;
        int v0_5 = p70.l();
        int v1_3 = new StringBuilder("收到 OpenAI 错误回调: ");
        v1_3.append(p4);
        v1_3.append("  是否正在通话：");
        v1_3.append(v0_5);
        com.yunke.lib_common.util.LogUtil.w("CallingService", v1_3.toString());
        if (p70.l()) {
            v3_1.D("OpenAI 错误，挂断电话");
            com.yunke.lib_call.service.CallingService.G(v3_1, "OpenAI 连接异常，请检查网络或配置。\n\n详细信息：".concat(p4), 0, 0, 30);
        }
        return;
    }
}
