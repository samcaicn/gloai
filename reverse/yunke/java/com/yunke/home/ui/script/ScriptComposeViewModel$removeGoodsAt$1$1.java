package com.yunke.home.ui.script;
final class ScriptComposeViewModel$removeGoodsAt$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.GoodsBean $removed;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$removeGoodsAt$1$1(com.yunke.home.ui.script.ScriptComposeViewModel p1, com.yunke.home.model.response.GoodsBean p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$removed = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$removeGoodsAt$1$1(this.this$0, this.$removed, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$removeGoodsAt$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v9;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p11);
            com.yunke.api.home.model.RoomScriptGoodsDao v4 = com.yunke.home.ui.script.ScriptComposeViewModel.e(this.this$0);
            long v5 = com.yunke.home.ui.script.ScriptComposeViewModel.n(this.this$0);
            long v7 = this.$removed.getId();
            this.label = 1;
            v9 = this;
            if (v4.delete(v5, v7, this) != v0) {
                kotlin.l v10_3 = com.yunke.home.ui.script.ScriptComposeViewModel.g(v9.this$0);
                long v3_0 = v9.$removed.getId();
                v9.label = 2;
                if (v10_3.deleteByGoodsId(v3_0, v9) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1 == 1) {
                kotlin.e.b(p11);
                v9 = this;
            } else {
                if (v1 != 2) {
                    kotlin.l v10_5 = new IllegalStateException;
                    v10_5("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_5;
                } else {
                    kotlin.e.b(p11);
                }
            }
        }
        return kotlin.l.a;
    }
}
