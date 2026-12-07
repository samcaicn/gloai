package com.yunke.helper.ui.notificationAuto;
final class WindowReplyJobRunner$runWindowReply$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    WindowReplyJobRunner$runWindowReply$2$1(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner$runWindowReply$2$1(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner$runWindowReply$2$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p3);
            com.yunke.helper.autoTask.AiTaskAutoUtil.a.q();
            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner$runWindowReply$2$1$1(0), "悬浮窗发消息");
            return kotlin.Unit.INSTANCE;
        }
    }
}
