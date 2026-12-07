package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$o0$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic boolean b;
    final synthetic com.yunke.common.net.AutoMaticFriendVerificationModel c;
    final synthetic boolean d;
    final synthetic java.util.ArrayList e;

    AiTaskAutoUtil$o0$a(boolean p1, com.yunke.common.net.AutoMaticFriendVerificationModel p2, boolean p3, java.util.ArrayList p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.autoTask.AiTaskAutoUtil$o0$a(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiTaskAutoUtil$o0$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            if (!this.b) {
                com.yunke.util.j.c("AutoTaskQueueService", "素材下载失败，仍然执行好友验证任务");
                com.yunke.helper.ui.task.TaskDataUtils.a.J(this.c, this.d, this.e);
            } else {
                com.yunke.util.j.c("AutoTaskQueueService", "素材下载成功，开始执行好友验证任务");
                com.yunke.helper.ui.task.TaskDataUtils.a.J(this.c, this.d, this.e);
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
