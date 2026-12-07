package com.yunke.helper.assistreply;
final class AssistReplyManager$b0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.assistreply.model.PanelForm c;

    AssistReplyManager$b0(com.yunke.helper.assistreply.model.PanelForm p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.assistreply.AssistReplyManager$b0 v0_1 = new com.yunke.helper.assistreply.AssistReplyManager$b0(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistReplyManager$b0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        com.yunke.helper.accessibility.chatdetect.ChatPageProbe v13_9;
        android.content.Context v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        int v3 = 1;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(p13);
                com.yunke.helper.assistreply.AssistReplyManager.n().setValue(com.yunke.helper.assistreply.model.AssistUiState.g(((com.yunke.helper.assistreply.model.AssistUiState) com.yunke.helper.assistreply.AssistReplyManager.n().getValue()), 0, 0, this.c, 0, 0, 27, 0));
                if (this.c == com.yunke.helper.assistreply.model.PanelForm.a) {
                    com.yunke.helper.assistreply.AssistReplyManager.G(1);
                    com.yunke.helper.accessibility.chatdetect.ChatPageProbe v13_4 = com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a();
                    this.a = 1;
                    p13 = v13_4.W(this);
                    if (p13 != v0_0) {
                        v13_9 = kotlin.Result.constructor-impl(((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) p13));
                        String v1_5 = 0;
                        if (kotlin.Result.isFailure-impl(v13_9)) {
                            v13_9 = 0;
                        }
                        com.yunke.helper.accessibility.chatdetect.ChatPageProbe v13_11 = ((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) v13_9);
                        if (v13_11 != null) {
                            v1_5 = v13_11.i();
                        }
                        if (v1_5 != null) {
                            v3 = 0;
                        }
                        com.yunke.helper.assistreply.AssistReplyManager.F(v3);
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p13);
                }
            }
        } catch (android.content.Context v0_2) {
            v13_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_2));
        }
        if (this.c == com.yunke.helper.assistreply.model.PanelForm.b) {
            com.yunke.helper.assistreply.AssistReplyManager.G(0);
            com.yunke.helper.assistreply.AssistReplyManager.F(0);
        }
        com.yunke.helper.accessibility.chatdetect.ChatPageProbe v13_14 = this.c;
        android.content.Context v0_6 = new StringBuilder();
        v0_6.append("AssistReply [PANEL] form=");
        v0_6.append(v13_14);
        com.yunke.util.j.d(v0_6.toString());
        if (this.c != com.yunke.helper.assistreply.model.PanelForm.a) {
            com.yunke.helper.assistreply.AssistTrack.a.b(com.yunke.helper.assistreply.AssistReplyManager.i(), this.c.name());
        }
        return kotlin.Unit.INSTANCE;
    }
}
