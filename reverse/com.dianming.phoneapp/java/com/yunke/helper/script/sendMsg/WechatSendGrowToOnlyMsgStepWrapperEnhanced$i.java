package com.yunke.helper.script.sendMsg;
final class WechatSendGrowToOnlyMsgStepWrapperEnhanced$i extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    synthetic Object b;

    WechatSendGrowToOnlyMsgStepWrapperEnhanced$i(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final Object a(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$i) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$i v0_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$i(p3);
        v0_1.b = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            IllegalStateException v4_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData) this.b);
            this.a = 1;
            IllegalStateException v4_1 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced.l(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced.a, v4_5, this);
            if (v4_1 != v0_0) {
                return v4_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
                return p4;
            }
        }
    }
}
