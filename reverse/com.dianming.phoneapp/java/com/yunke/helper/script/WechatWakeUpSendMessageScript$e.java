package com.yunke.helper.script;
final class WechatWakeUpSendMessageScript$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    WechatWakeUpSendMessageScript$e(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.script.WechatWakeUpSendMessageScript$e(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.WechatWakeUpSendMessageScript$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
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
            kotlin.Unit v3_2 = com.yunke.repository.db.AppDB.Companion.get(v0_4).getPendingTasksDao();
            String v0_2 = com.yunke.login.l0.C().userId;
            if (v0_2 == null) {
                v0_2 = "";
            }
            v3_2.pendingTasksDeleteTask(v0_2, com.yunke.helper.script.WechatWakeUpSendMessageScript.a());
            return kotlin.Unit.INSTANCE;
        }
    }
}
