package com.yunke.home.ui.remotescript;
final class LiveScriptListViewModel$importTxt$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $content;
    final synthetic String $roomId;
    int label;
    final synthetic com.yunke.home.ui.remotescript.LiveScriptListViewModel this$0;

    public LiveScriptListViewModel$importTxt$1$1(com.yunke.home.ui.remotescript.LiveScriptListViewModel p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$roomId = p2;
        this.$content = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.remotescript.LiveScriptListViewModel$importTxt$1$1(this.this$0, this.$roomId, this.$content, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.LiveScriptListViewModel$importTxt$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.l v6_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p7);
            String v7_4 = com.yunke.home.ui.remotescript.LiveScriptListViewModel.a(this.this$0);
            String v1_1 = this.$roomId;
            String v3 = this.$content;
            Long v4_1 = d4.a.d(0);
            this.label = 1;
            v6_1 = v7_4.q(v1_1, v3, v4_1, this);
            if (v6_1 == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
                v6_1 = ((kotlin.Result) p7).unbox-impl();
            }
        }
        kotlin.e.b(v6_1);
        return kotlin.l.a;
    }
}
