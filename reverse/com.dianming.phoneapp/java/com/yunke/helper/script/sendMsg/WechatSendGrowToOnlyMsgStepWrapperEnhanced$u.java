package com.yunke.helper.script.sendMsg;
final class WechatSendGrowToOnlyMsgStepWrapperEnhanced$u extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$u a;

    static WechatSendGrowToOnlyMsgStepWrapperEnhanced$u()
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$u.a = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$u();
        return;
    }

    WechatSendGrowToOnlyMsgStepWrapperEnhanced$u()
    {
        super(2);
        return;
    }

    public final void a(String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "stepName");
        String v4_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("步骤完成: ");
        v0_1.append(p3);
        com.yunke.util.j.a(v4_2, v0_1.toString());
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
