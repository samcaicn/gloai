package com.yunke.helper.assistreply;
final class AssistOverlayCoordinator$g extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest b;

    AssistOverlayCoordinator$g(com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.assistreply.AssistOverlayCoordinator$g(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistOverlayCoordinator$g) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        long v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(500, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        com.yunke.helper.assistreply.AssistOverlayCoordinator v5_5 = ((com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest) com.yunke.helper.assistreply.AssistOverlayCoordinator.i().getValue());
        if ((v5_5 != null) && (v5_5.c() == this.b.c())) {
            com.yunke.helper.assistreply.AssistOverlayCoordinator v5_9 = this.b.d();
            long v0_4 = new StringBuilder();
            v0_4.append("AssistReply [OVERLAY] 退出门超时强制完成（组合树未回话）kind=");
            v0_4.append(v5_9);
            com.yunke.util.j.d(v0_4.toString());
            com.yunke.helper.assistreply.AssistOverlayCoordinator.a.r(this.b.c());
        }
        return kotlin.Unit.INSTANCE;
    }
}
