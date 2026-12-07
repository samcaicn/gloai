package com.yunke.helper.script.sendMsg;
final class WechatSendGrowToOnlyMsgStepWrapperEnhanced$z extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData b;

    WechatSendGrowToOnlyMsgStepWrapperEnhanced$z(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$z(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$z) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p7);
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                long v1_2 = this.b.i();
                this.a = 2;
                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("微信", v1_2, this) != v0_0) {
                    this.a = 3;
                    if (kotlinx.coroutines.DelayKt.delay(3000, this) == v0_0) {
                        return v0_0;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p7);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(p7);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p7);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
