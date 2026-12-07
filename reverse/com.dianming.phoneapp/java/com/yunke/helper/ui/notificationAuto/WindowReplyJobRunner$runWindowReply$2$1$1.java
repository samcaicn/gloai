package com.yunke.helper.ui.notificationAuto;
final class WindowReplyJobRunner$runWindowReply$2$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;

    WindowReplyJobRunner$runWindowReply$2$1$1(kotlin.coroutines.Continuation p2)
    {
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner$runWindowReply$2$1$1(p2);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner$runWindowReply$2$1$1) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p4);
            this.a = 1;
            IllegalStateException v4_4 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.a.u(this);
            if (v4_4 != v0_0) {
                return v4_4;
            } else {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
                return p4;
            }
        }
    }
}
