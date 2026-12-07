package com.yunke.home.ui.remotescript.detail;
final class LiveScriptDetailViewModel$loadScriptDetail$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $roomId;
    final synthetic int $scriptId;
    int label;
    final synthetic com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel this$0;

    public LiveScriptDetailViewModel$loadScriptDetail$1(com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel p1, String p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$roomId = p2;
        this.$scriptId = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel$loadScriptDetail$1(this.this$0, this.$roomId, this.$scriptId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel$loadScriptDetail$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        p.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        p.a v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p8);
                com.yunke.home.model.response.LiveScriptResponse v8_4 = kotlinx.coroutines.x0.b();
                p.a v1_0 = new com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel$loadScriptDetail$1$result$1(this.this$0, this.$roomId, this.$scriptId, 0);
                this.label = 1;
                p8 = kotlinx.coroutines.g.e(v8_4, v1_0, this);
                if (p8 != v0_0) {
                    com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel.c(this.this$0).setValue(new p.a(((com.yunke.home.model.response.LiveScriptResponse) p8)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v7_1 = new IllegalStateException;
                    v7_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_1;
                } else {
                    kotlin.e.b(p8);
                }
            }
        } catch (com.yunke.home.model.response.LiveScriptResponse v8_2) {
            com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel.c(this.this$0).setValue(new p.b(v8_2));
        }
        return kotlin.l.a;
    }
}
