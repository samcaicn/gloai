package com.yunke.home.ui.remotescript.detail;
final class LiveScriptDetailViewModel$loadScriptDetail$1$result$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $roomId;
    final synthetic int $scriptId;
    int label;
    final synthetic com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel this$0;

    public LiveScriptDetailViewModel$loadScriptDetail$1$result$1(com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel p1, String p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$roomId = p2;
        this.$scriptId = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel$loadScriptDetail$1$result$1(this.this$0, this.$roomId, this.$scriptId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel$loadScriptDetail$1$result$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            String v5_3 = com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel.a(this.this$0);
            String v1_1 = this.$roomId;
            int v3 = this.$scriptId;
            this.label = 1;
            IllegalStateException v4_1 = v5_3.l(v1_1, v3, this);
            if (v4_1 != v0) {
                return v4_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                IllegalStateException v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
                return p5;
            }
        }
    }
}
