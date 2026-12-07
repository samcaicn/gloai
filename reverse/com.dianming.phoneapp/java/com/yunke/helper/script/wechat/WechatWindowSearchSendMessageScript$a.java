package com.yunke.helper.script.wechat;
final class WechatWindowSearchSendMessageScript$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic int b;

    WechatWindowSearchSendMessageScript$a(int p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p5);
            int v1_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
            IllegalStateException v5_2 = com.yunke.repository.db.AppDB.Companion.get(v1_2).getNotificationMessagePendingReplyDao();
            int v1_0 = this.b;
            this.a = 1;
            IllegalStateException v5_3 = v5_2.deleteById(v1_0, this);
            if (v5_3 != v0_0) {
                return v5_3;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
                return p5;
            }
        }
    }
}
