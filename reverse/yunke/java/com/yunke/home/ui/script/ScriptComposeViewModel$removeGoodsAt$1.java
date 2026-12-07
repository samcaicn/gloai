package com.yunke.home.ui.script;
final class ScriptComposeViewModel$removeGoodsAt$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $index;
    final synthetic com.yunke.home.model.response.GoodsBean $removed;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$removeGoodsAt$1(com.yunke.home.ui.script.ScriptComposeViewModel p1, int p2, com.yunke.home.model.response.GoodsBean p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$index = p2;
        this.$removed = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$removeGoodsAt$1(this.this$0, this.$index, this.$removed, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$removeGoodsAt$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        long v0_0 = kotlin.coroutines.intrinsics.a.e();
        Integer v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            int v7_15 = kotlinx.coroutines.x0.b();
            Integer v1_0 = new com.yunke.home.ui.script.ScriptComposeViewModel$removeGoodsAt$1$1(this.this$0, this.$removed, 0);
            this.label = 1;
            if (kotlinx.coroutines.g.e(v7_15, v1_0, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                kotlin.e.b(p7);
            }
        }
        int v7_9;
        com.yunke.home.ui.script.ScriptComposeViewModel.k(this.this$0).setValue(kotlin.collections.CollectionsKt___CollectionsKt.F0(com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0)));
        if (!com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0).isEmpty()) {
            if (this.$index < com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0).size()) {
                v7_9 = this.$index;
            } else {
                v7_9 = (com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0).size() - 1);
            }
        } else {
            v7_9 = -1;
        }
        com.yunke.home.ui.script.ScriptComposeViewModel.l(this.this$0).setValue(d4.a.c(v7_9));
        int v7_14 = ((com.yunke.home.model.response.GoodsBean) kotlin.collections.CollectionsKt___CollectionsKt.e0(com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0), v7_9));
        if (v7_14 == 0) {
            com.yunke.home.ui.script.ScriptComposeViewModel.a(this.this$0);
        } else {
            com.yunke.home.ui.script.ScriptComposeViewModel.m(this.this$0, v7_14.getId());
        }
        return kotlin.l.a;
    }
}
