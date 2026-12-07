package com.yunke.helper.assistreply;
final class AssistReplyManager$i$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.assistreply.model.PanelForm b;

    AssistReplyManager$i$a(com.yunke.helper.assistreply.model.PanelForm p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.assistreply.AssistReplyManager$i$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistReplyManager$i$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p10);
            com.yunke.helper.assistreply.AssistReplyManager.n().setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) com.yunke.helper.assistreply.AssistReplyManager.n().getValue()), 0, 0, this.b, 0, 0, 27, 0));
            com.yunke.helper.assistreply.AssistTrack.a.b(com.yunke.helper.assistreply.AssistReplyManager.i(), this.b.name());
            return kotlin.Unit.INSTANCE;
        }
    }
}
