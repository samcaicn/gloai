package com.yunke.helper.script.sendMsg;
final class WechatSendGrowToOnlyMsgStepWrapperEnhanced$v extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$v a;

    static WechatSendGrowToOnlyMsgStepWrapperEnhanced$v()
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$v.a = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$v();
        return;
    }

    WechatSendGrowToOnlyMsgStepWrapperEnhanced$v()
    {
        super(3);
        return;
    }

    public final void a(String p3, int p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "stepName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "reason");
        String v4_3 = com.yunke.helper.script.Script.a.n();
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("步骤失败: ");
        v0_1.append(p3);
        v0_1.append(", 原因: ");
        v0_1.append(p5);
        com.yunke.util.j.c(v4_3, v0_1.toString());
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((String) p1), ((Number) p2).intValue(), ((String) p3));
        return kotlin.Unit.INSTANCE;
    }
}
