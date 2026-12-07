package com.yunke.helper.script.sendMsg;
final class WechatSendGrowToOnlyMsgStepWrapperEnhanced$g extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function5 {
    int a;
    synthetic Object b;
    synthetic int c;
    synthetic int d;

    WechatSendGrowToOnlyMsgStepWrapperEnhanced$g(kotlin.coroutines.Continuation p2)
    {
        super(5, p2);
        return;
    }

    public final Object a(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p1, String p2, int p3, int p4, kotlin.coroutines.Continuation p5)
    {
        Object v1_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$g(p5);
        v1_1.b = p2;
        v1_1.c = p3;
        v1_1.d = p4;
        return v1_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p7, Object p8, Object p9, Object p10, Object p11)
    {
        return this.a(((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData) p7), ((String) p8), ((Number) p9).intValue(), ((Number) p10).intValue(), ((kotlin.coroutines.Continuation) p11));
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p7);
            com.yunke.helper.script.StepExecutionEngine$StepResult$Success v7_9 = ((String) this.b);
            com.yunke.helper.script.StepExecutionEngine$StepResult$Failure v0_1 = this.c;
            String v1_0 = this.d;
            if (!kotlin.text.StringsKt.contains$default(v7_9, "没找到", 0, 2, 0)) {
                return new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure(v7_9);
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "AI决策：找不到设置，跳过此步骤");
                com.yunke.helper.script.StepExecutionEngine$StepResult$Failure v0_4 = (v0_1 + 1);
                if (v0_4 >= v1_0) {
                    return com.yunke.helper.script.StepExecutionEngine$StepResult$Success.b;
                } else {
                    return new com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex(v0_4, "跳过设置步骤");
                }
            }
        }
    }
}
