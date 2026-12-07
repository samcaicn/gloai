package com.yunke.home.ui.script.create;
final class CreateScriptFragment$scriptGenerateLauncher$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $content;
    final synthetic com.yunke.home.model.response.GoodsBean $goods;
    int label;

    public CreateScriptFragment$scriptGenerateLauncher$1$1$1(com.yunke.home.model.response.GoodsBean p1, String p2, kotlin.coroutines.c p3)
    {
        this.$goods = p1;
        this.$content = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.script.create.CreateScriptFragment$scriptGenerateLauncher$1$1$1(this.$goods, this.$content, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.create.CreateScriptFragment$scriptGenerateLauncher$1$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p17)
    {
        String v1_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.home.model.ScriptDao v2_1 = this.label;
        if (v2_1 == null) {
            kotlin.e.b(p17);
            com.yunke.api.home.model.ScriptDao v2_0 = com.yunke.api.home.model.ScriptDatabase.Companion.getInstance().scriptDao();
            com.yunke.api.home.model.ScriptEntity v4_1 = new com.yunke.api.home.model.ScriptEntity(0, this.$goods.getId(), 0, this.$content, 0, 17, 0);
            this.label = 1;
            IllegalStateException v0_1 = v2_0.insert(v4_1, this);
            if (v0_1 != v1_0) {
                return v0_1;
            } else {
                return v1_0;
            }
        } else {
            if (v2_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p17);
                return p17;
            }
        }
    }
}
