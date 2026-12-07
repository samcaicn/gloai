package com.yunke.helper.assistreply;
final class AssistReplyManager$q extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    AssistReplyManager$q(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.assistreply.AssistReplyManager$q(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistReplyManager$q) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        int v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(p5);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(300000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        kotlin.Unit v5_4;
        kotlin.Unit v5_3 = com.yunke.helper.assistreply.AssistReplyManager.l();
        if (v5_3 == null) {
            v5_4 = 0;
        } else {
            v5_4 = v5_3.p();
        }
        if (v5_4 == com.yunke.helper.assistreply.session.AssistSessionState.i) {
            com.yunke.helper.assistreply.AssistReplyManager.f0(com.yunke.helper.assistreply.AssistReplyManager.a, "挂起超时", 0, 2, 0);
        }
        return kotlin.Unit.INSTANCE;
    }
}
