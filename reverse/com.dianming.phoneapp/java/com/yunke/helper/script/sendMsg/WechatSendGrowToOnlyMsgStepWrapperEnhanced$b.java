package com.yunke.helper.script.sendMsg;
final class WechatSendGrowToOnlyMsgStepWrapperEnhanced$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function5 {
    int a;
    synthetic Object b;
    synthetic int c;
    synthetic int d;
    final synthetic java.util.List e;

    WechatSendGrowToOnlyMsgStepWrapperEnhanced$b(java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(5, p2);
        return;
    }

    public final Object a(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p2, String p3, int p4, int p5, kotlin.coroutines.Continuation p6)
    {
        Object v2_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$b(this.e, p6);
        v2_1.b = p3;
        v2_1.c = p4;
        v2_1.d = p5;
        return v2_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p7, Object p8, Object p9, Object p10, Object p11)
    {
        return this.a(((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData) p7), ((String) p8), ((Number) p9).intValue(), ((Number) p10).intValue(), ((kotlin.coroutines.Continuation) p11));
    }

    public final Object invokeSuspend(Object p14)
    {
        String v2_0;
        com.yunke.helper.script.StepExecutionEngine$StepResult$Failure v0_2;
        Object v12 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.StepExecutionEngine$StepResult$Failure v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.ResultKt.throwOnFailure(p14);
            v2_0 = ((String) this.b);
            String v3_1 = this.c;
            int v4_0 = this.d;
            java.util.List v5 = this.e;
            this.b = v2_0;
            this.a = 1;
            v0_2 = com.yunke.helper.script.ai.StepAiDecisionHelper.b(com.yunke.helper.script.ai.StepAiDecisionHelper.a, "进入通讯录", v2_0, v3_1, v4_0, v5, 0, 0, 0, this, 224, 0);
            if (v0_2 == v12) {
                return v12;
            }
        } else {
            if (v0_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                com.yunke.helper.script.StepExecutionEngine$StepResult$Failure v0_6 = ((String) this.b);
                kotlin.ResultKt.throwOnFailure(p14);
                v2_0 = v0_6;
                v0_2 = p14;
            }
        }
        com.yunke.helper.script.StepExecutionEngine$StepResult$Failure v0_7 = ((com.yunke.helper.script.StepExecutionEngine$StepResult) v0_2);
        if (v0_7 == null) {
            if (!kotlin.text.StringsKt.contains$default(v2_0, "没找到通讯录", 0, 2, 0)) {
                v0_7 = new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure(v2_0);
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "默认逻辑：找不到通讯录，回到步骤3");
                return new com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo("进入主页面", "需要重新进入主页面");
            }
        }
        return v0_7;
    }
}
