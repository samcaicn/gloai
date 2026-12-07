package com.yunke.helper.newScript.wechat;
final class WakeUpSendMessageScript$i extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.newScript.wechat.WakeUpSendMessageScript b;

    WakeUpSendMessageScript$i(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$i(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$i) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p3);
            String v0_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v0_4).getPendingTasksDao().pendingTasksDeleteTask(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript.V(this.b), com.yunke.helper.newScript.wechat.WakeUpSendMessageScript.U(this.b));
            return kotlin.Unit.INSTANCE;
        }
    }
}
