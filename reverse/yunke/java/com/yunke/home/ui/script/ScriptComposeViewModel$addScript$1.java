package com.yunke.home.ui.script;
final class ScriptComposeViewModel$addScript$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $content;
    final synthetic long $goodsId;
    long J$0;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$addScript$1(com.yunke.home.ui.script.ScriptComposeViewModel p1, long p2, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$goodsId = p2;
        this.$content = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$addScript$1(this.this$0, this.$goodsId, this.$content, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$addScript$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        long v5_1;
        com.yunke.home.model.ScriptItem v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p12);
            String v7_2 = com.yunke.home.ui.script.ScriptComposeViewModel.n(this.this$0);
            androidx.lifecycle.MutableLiveData v12_1 = kotlinx.coroutines.x0.b();
            long v3_1 = new com.yunke.home.ui.script.ScriptComposeViewModel$addScript$1$id$1(this.this$0, this.$goodsId, v7_2, this.$content, 0);
            this.J$0 = v7_2;
            this.label = 1;
            p12 = kotlinx.coroutines.g.e(v12_1, v3_1, this);
            if (p12 != v0_0) {
                v5_1 = v7_2;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                java.util.List v11_1 = new IllegalStateException;
                v11_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_1;
            } else {
                com.yunke.home.model.ScriptItem v0_1 = this.J$0;
                kotlin.e.b(p12);
                v5_1 = v0_1;
            }
        }
        int v1_1 = ((Number) p12).longValue();
        androidx.lifecycle.MutableLiveData v12_5 = this.this$0.v();
        if ((v12_5 != null) && (v12_5.getId() == this.$goodsId)) {
            com.yunke.home.ui.script.ScriptComposeViewModel.b(this.this$0).add(0, new com.yunke.home.model.ScriptItem(v1_1, this.$goodsId, v5_1, this.$content));
            com.yunke.home.ui.script.ScriptComposeViewModel.h(this.this$0).setValue(kotlin.collections.CollectionsKt___CollectionsKt.F0(com.yunke.home.ui.script.ScriptComposeViewModel.b(this.this$0)));
        }
        return kotlin.l.a;
    }
}
