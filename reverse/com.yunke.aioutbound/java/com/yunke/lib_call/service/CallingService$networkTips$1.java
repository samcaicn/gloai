package com.yunke.lib_call.service;
public final class CallingService$networkTips$1 implements com.yunke.lib_call.window.MessageWindow$OnMessageListener {
    public final synthetic com.yunke.lib_call.service.CallingService a;

    public CallingService$networkTips$1(com.yunke.lib_call.service.CallingService p1)
    {
        this.a = p1;
        return;
    }

    public final void onConfirm()
    {
        com.yunke.lib_common.util.LogUtil.w("CallingService", "网络异常，手动挂断");
        com.yunke.lib_call.service.CallingService v3_1 = this.a;
        v3_1.N = 1;
        v3_1.O = 0;
        vm.r(1);
        v3_1.D("网络异常，手动挂断");
        p70.k = s60.b;
        p70.n = System.currentTimeMillis();
        p70.c();
        v3_1.G0 = 0;
        return;
    }

    public final void onReset()
    {
        com.yunke.lib_common.util.LogUtil.w("CallingService", "网络异常，手动切人工");
        com.yunke.lib_call.service.CallingService v2_1 = this.a;
        j70.c(v2_1);
        v2_1.G0 = 0;
        return;
    }
}
