package com.yunke.helper.script.sendMsg;
final class WechatSendGrowToOnlyMsgStepWrapperEnhanced$o extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    WechatSendGrowToOnlyMsgStepWrapperEnhanced$o(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final Object a(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$o) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$o(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(p4);
            com.yunke.rpa.api.By.a.U();
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
