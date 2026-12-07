package com.yunke.home.ui.script;
final class ScriptComposeViewModel$removeScript$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $goodsId;
    final synthetic long $scriptId;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$removeScript$1(com.yunke.home.ui.script.ScriptComposeViewModel p1, long p2, long p4, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$goodsId = p2;
        this.$scriptId = p4;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$removeScript$1(this.this$0, this.$goodsId, this.$scriptId, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$removeScript$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        com.yunke.home.ui.script.ScriptComposeViewModel$removeScript$1$2 v0_0 = kotlin.coroutines.intrinsics.a.e();
        long v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p8);
            androidx.lifecycle.MutableLiveData v8_10 = kotlinx.coroutines.x0.b();
            long v1_0 = new com.yunke.home.ui.script.ScriptComposeViewModel$removeScript$1$1(this.this$0, this.$scriptId, 0);
            this.label = 1;
            if (kotlinx.coroutines.g.e(v8_10, v1_0, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                java.util.List v7_1 = new IllegalStateException;
                v7_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_1;
            } else {
                kotlin.e.b(p8);
            }
        }
        androidx.lifecycle.MutableLiveData v8_4 = this.this$0.v();
        if ((v8_4 != null) && (v8_4.getId() == this.$goodsId)) {
            kotlin.collections.t.D(com.yunke.home.ui.script.ScriptComposeViewModel.b(this.this$0), new com.yunke.home.ui.script.ScriptComposeViewModel$removeScript$1$2(this.$scriptId));
            com.yunke.home.ui.script.ScriptComposeViewModel.h(this.this$0).setValue(kotlin.collections.CollectionsKt___CollectionsKt.F0(com.yunke.home.ui.script.ScriptComposeViewModel.b(this.this$0)));
        }
        return kotlin.l.a;
    }
}
