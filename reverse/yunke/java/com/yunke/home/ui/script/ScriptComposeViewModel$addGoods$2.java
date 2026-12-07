package com.yunke.home.ui.script;
final class ScriptComposeViewModel$addGoods$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.GoodsBean $goods;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$addGoods$2(com.yunke.home.ui.script.ScriptComposeViewModel p1, com.yunke.home.model.response.GoodsBean p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$goods = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$addGoods$2(this.this$0, this.$goods, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$addGoods$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        long v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p10);
            long v5 = com.yunke.home.ui.script.ScriptComposeViewModel.n(this.this$0);
            com.yunke.home.ui.script.ScriptComposeViewModel v10_1 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.script.ScriptComposeViewModel$addGoods$2$1 v3_1 = new com.yunke.home.ui.script.ScriptComposeViewModel$addGoods$2$1(this.this$0, v5, this.$goods, 0);
            this.label = 1;
            if (kotlinx.coroutines.g.e(v10_1, v3_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                kotlin.l v9_1 = new IllegalStateException;
                v9_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_1;
            } else {
                kotlin.e.b(p10);
            }
        }
        com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0).add(this.$goods);
        com.yunke.home.ui.script.ScriptComposeViewModel.k(this.this$0).setValue(kotlin.collections.CollectionsKt___CollectionsKt.F0(com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0)));
        com.yunke.home.ui.script.ScriptComposeViewModel.l(this.this$0).setValue(d4.a.c((com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0).size() - 1)));
        com.yunke.home.ui.script.ScriptComposeViewModel.m(this.this$0, this.$goods.getId());
        return kotlin.l.a;
    }
}
