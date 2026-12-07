package com.yunke.lib_call.service;
public final class CallingService$startDouBaoRecording$1 {
    public final synthetic com.yunke.lib_call.service.CallingService a;

    public CallingService$startDouBaoRecording$1(com.yunke.lib_call.service.CallingService p1)
    {
        this.a = p1;
        return;
    }

    public final void a(String p5)
    {
        com.yunke.lib_call.service.CallingService v4_1 = this.a;
        String v0_7 = p70.l();
        int v1_5 = new StringBuilder("收到豆豆错误回调: ");
        v1_5.append(p5);
        v1_5.append("  是否正在通话：");
        v1_5.append(v0_7);
        com.yunke.lib_common.util.LogUtil.w("CallingService", v1_5.toString());
        if (p70.l()) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p5, l71.t())) && (!kotlin.text.StringsKt.o(p5, "prompt too long"))) {
                String v0_6 = 0;
            } else {
                v0_6 = 1;
            }
            String v0_8;
            if (v0_6 == null) {
                v0_8 = "豆豆错误，挂断电话";
            } else {
                v0_8 = "提示词超过模型长度限制，挂断电话";
            }
            v4_1.D(v0_8);
            int v1_2 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
            v1_2.getClass();
            if (!com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v1_2)) {
                com.yunke.lib_call.service.CallingService.G(v4_1, "网络断开，请检查网络", 0, 0, 30);
            } else {
                if (!kotlin.text.StringsKt.q(p5, "model type SC2.0")) {
                    if (!kotlin.text.StringsKt.q(p5, "model type SC")) {
                        com.yunke.lib_call.service.CallingService.G(v4_1, kotlin.text.StringsKt.P("AI大模型异常。\n\n详细信息：".concat(p5), "豆包", ""), 0, 0, 30);
                        return;
                    } else {
                        com.yunke.lib_call.service.CallingService.G(v4_1, "当前音色模型是2.0,请切换成1.0或重新录制克隆音色", 0, 0, 30);
                        return;
                    }
                } else {
                    com.yunke.lib_call.service.CallingService.G(v4_1, "当前音色模型是1.0,请切换成2.0或重新录制克隆音色", 0, 0, 30);
                    return;
                }
            }
        }
        return;
    }
}
