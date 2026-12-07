package com.yunke.helper.assistreply;
final class AssistReplyManager$f extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic boolean b;
    final synthetic com.yunke.helper.assistreply.timeline.Suggestion c;
    final synthetic String d;
    final synthetic String e;

    AssistReplyManager$f(boolean p1, com.yunke.helper.assistreply.timeline.Suggestion p2, String p3, String p4, kotlin.coroutines.Continuation p5)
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
        return new com.yunke.helper.assistreply.AssistReplyManager$f(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistReplyManager$f) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            int v4_1;
            kotlin.ResultKt.throwOnFailure(p11);
            kotlin.Unit v11_8 = com.yunke.helper.assistreply.AssistTrack.a;
            boolean v0_1 = com.yunke.helper.assistreply.AssistReplyManager.i();
            int v1_0 = this.b;
            StringBuilder v2_0 = System.currentTimeMillis();
            int v4_0 = this.c;
            if (v4_0 == 0) {
                v4_1 = System.currentTimeMillis();
            } else {
                v4_1 = v4_0.r();
            }
            v11_8.f(v0_1, v1_0, (v2_0 - v4_1));
            if (this.b) {
                com.yunke.helper.assistreply.model.PanelForm v5 = com.yunke.helper.assistreply.model.PanelForm.b;
                com.yunke.helper.assistreply.AssistReplyManager.n().setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) com.yunke.helper.assistreply.AssistReplyManager.n().getValue()), 0, 0, v5, 0, 0, 27, 0));
                boolean v0_6 = new StringBuilder();
                v0_6.append("AssistReply [PANEL] form=");
                v0_6.append(v5);
                v0_6.append("（最新卡复制后收起）");
                com.yunke.util.j.d(v0_6.toString());
                v11_8.b(com.yunke.helper.assistreply.AssistReplyManager.i(), "HEADER_ONLY");
            }
            kotlin.Unit v11_3 = this.d;
            boolean v0_9 = this.b;
            int v1_8 = this.e.length();
            StringBuilder v2_5 = new StringBuilder();
            v2_5.append("AssistReply [COPY] id=");
            v2_5.append(v11_3);
            v2_5.append(" latest=");
            v2_5.append(v0_9);
            v2_5.append(" len=");
            v2_5.append(v1_8);
            com.yunke.util.j.d(v2_5.toString());
            return kotlin.Unit.INSTANCE;
        }
    }
}
