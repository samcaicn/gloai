package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$o0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.common.net.AutoMaticFriendVerificationModel b;
    final synthetic boolean c;
    final synthetic android.content.Context d;

    AiTaskAutoUtil$o0(com.yunke.common.net.AutoMaticFriendVerificationModel p1, boolean p2, android.content.Context p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.autoTask.AiTaskAutoUtil$o0(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiTaskAutoUtil$o0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        kotlinx.coroutines.CoroutineScope v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = this.a;
        try {
            if (v1_0 == 0) {
                kotlin.ResultKt.throwOnFailure(p13);
                int v1_5 = this.b;
                this.a = 1;
                p13 = com.yunke.helper.autoTask.AiTaskAutoUtil.b(com.yunke.helper.autoTask.AiTaskAutoUtil.a, v1_5, this);
                if (p13 != v0_0) {
                    kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$o0$a(((Boolean) ((kotlin.Pair) p13).component1()).booleanValue(), this.b, this.c, ((java.util.ArrayList) ((kotlin.Pair) p13).component2()), 0), 3, 0);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p13);
                }
            }
        } catch (kotlinx.coroutines.CoroutineScope v0_2) {
            kotlin.Unit v13_4 = v0_2.getMessage();
            kotlinx.coroutines.CoroutineScope v0_4 = new StringBuilder();
            v0_4.append("协程处理异常: ");
            v0_4.append(v13_4);
            com.yunke.util.j.c("AutoTaskQueueService", v0_4.toString());
            com.yunke.helper.autoTask.NotifyFriendRequestSession.a.o();
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$o0$b(this.d, 0), 3, 0);
        }
        return kotlin.Unit.INSTANCE;
    }
}
