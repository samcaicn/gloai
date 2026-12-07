package com.yunke.helper.script.wechat;
final class WechatWindowSearchSendMessageScript$getFriendInfo$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    int c;
    final synthetic String d;
    final synthetic int e;

    WechatWindowSearchSendMessageScript$getFriendInfo$2(String p1, int p2, kotlin.coroutines.Continuation p3)
    {
        this.d = p1;
        this.e = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$getFriendInfo$2(this.d, this.e, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$getFriendInfo$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_0 = this.c;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            IllegalStateException v6_7 = this.d;
            Object v1_7 = this.e;
            this.a = v6_7;
            this.b = v1_7;
            this.c = 1;
            kotlinx.coroutines.CancellableContinuationImpl v3_1 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(this), 1);
            v3_1.initCancellability();
            IllegalStateException v6_3 = com.yunke.common.net.d.with().g1(new com.yunke.common.net.request.ContactInfoBody().setCustomerWechatNickName(v6_7).isDuo(v1_7));
            v6_3.enqueue(new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$getFriendInfo$2$1$1(v3_1));
            v3_1.invokeOnCancellation(new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$getFriendInfo$2$a(v6_3));
            IllegalStateException v6_4 = v3_1.getResult();
            if (v6_4 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (v6_4 != v0_0) {
                return v6_4;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
                return p6;
            }
        }
    }
}
