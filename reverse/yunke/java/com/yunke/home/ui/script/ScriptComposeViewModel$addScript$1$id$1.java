package com.yunke.home.ui.script;
final class ScriptComposeViewModel$addScript$1$id$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $content;
    final synthetic long $goodsId;
    final synthetic long $rid;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$addScript$1$id$1(com.yunke.home.ui.script.ScriptComposeViewModel p1, long p2, long p4, String p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$goodsId = p2;
        this.$rid = p4;
        this.$content = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$addScript$1$id$1(this.this$0, this.$goodsId, this.$rid, this.$content, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$addScript$1$id$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p17)
    {
        String v1_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.home.model.ScriptDao v2_0 = this.label;
        if (v2_0 == null) {
            kotlin.e.b(p17);
            com.yunke.api.home.model.ScriptDao v2_2 = com.yunke.home.ui.script.ScriptComposeViewModel.g(this.this$0);
            com.yunke.api.home.model.ScriptEntity v4_1 = new com.yunke.api.home.model.ScriptEntity(0, this.$goodsId, this.$rid, this.$content, 0, 17, 0);
            this.label = 1;
            IllegalStateException v0_1 = v2_2.insert(v4_1, this);
            if (v0_1 != v1_0) {
                return v0_1;
            } else {
                return v1_0;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p17);
                return p17;
            }
        }
    }
}
