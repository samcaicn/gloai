package com.yunke.home.ui.script;
final class ScriptComposeViewModel$addGoods$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.GoodsBean $goods;
    final synthetic long $key;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$addGoods$2$1(com.yunke.home.ui.script.ScriptComposeViewModel p1, long p2, com.yunke.home.model.response.GoodsBean p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$key = p2;
        this.$goods = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$addGoods$2$1(this.this$0, this.$key, this.$goods, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$addGoods$2$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        java.util.List v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p10);
            String v10_3 = com.yunke.home.ui.script.ScriptComposeViewModel.e(this.this$0);
            com.yunke.api.home.model.RoomScriptGoodsEntity v3_0 = new com.yunke.api.home.model.RoomScriptGoodsEntity(this.$key, this.$goods.getId(), com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0).size());
            this.label = 1;
            if (v10_3.insert(v3_0, this) == v0) {
                return v0;
            }
        } else {
            if (v1_3 != 1) {
                kotlin.l v9_2 = new IllegalStateException;
                v9_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_2;
            } else {
                kotlin.e.b(p10);
            }
        }
        return kotlin.l.a;
    }
}
