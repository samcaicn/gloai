package com.yunke.helper.script.sendMsg;
final class WechatSendGrowToOnlyMsgStepWrapperEnhanced$t extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$t a;

    static WechatSendGrowToOnlyMsgStepWrapperEnhanced$t()
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$t.a = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$t();
        return;
    }

    WechatSendGrowToOnlyMsgStepWrapperEnhanced$t()
    {
        super(2);
        return;
    }

    public final void a(String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "stepName");
        com.yunke.helper.utils.WindowConsoleLogUtils v0_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        int v5_1 = (p5 + 1);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行: ");
        v1_1.append(p4);
        v1_1.append(" (步骤");
        v1_1.append(v5_1);
        v1_1.append(")");
        v0_2.j(v1_1.toString());
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
