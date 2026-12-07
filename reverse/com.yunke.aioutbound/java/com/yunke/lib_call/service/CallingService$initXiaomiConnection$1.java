package com.yunke.lib_call.service;
public final class CallingService$initXiaomiConnection$1 {
    public final synthetic com.yunke.lib_call.service.CallingService a;

    public CallingService$initXiaomiConnection$1(com.yunke.lib_call.service.CallingService p1)
    {
        this.a = p1;
        return;
    }

    public final void a(String p4)
    {
        com.yunke.lib_call.service.CallingService v3_1 = this.a;
        p4.getClass();
        int v0_5 = p70.l();
        int v1_3 = new StringBuilder("收到小蜜错误回调: ");
        v1_3.append(p4);
        v1_3.append("  是否正在通话：");
        v1_3.append(v0_5);
        com.yunke.lib_common.util.LogUtil.w("CallingService", v1_3.toString());
        if (p70.l()) {
            v3_1.D("小蜜错误  直接挂断");
            com.yunke.lib_call.service.CallingService.G(v3_1, "小蜜语音配置异常，请联系管理员或稍后重试。\n\n详细信息：".concat(p4), 0, 0, 30);
        }
        return;
    }
}
