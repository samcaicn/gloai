package com.yunke.home.ui.script.create;
final class ScriptGenerateViewModel$startGenerationStream$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $model;
    final synthetic String $prompt;
    int label;
    final synthetic com.yunke.home.ui.script.create.ScriptGenerateViewModel this$0;

    public ScriptGenerateViewModel$startGenerationStream$1(String p1, com.yunke.home.ui.script.create.ScriptGenerateViewModel p2, String p3, kotlin.coroutines.c p4)
    {
        this.$prompt = p1;
        this.this$0 = p2;
        this.$model = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.script.create.ScriptGenerateViewModel$startGenerationStream$1(this.$prompt, this.this$0, this.$model, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.create.ScriptGenerateViewModel$startGenerationStream$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.script.create.ScriptGenerateViewModel$startGenerationStream$1$a v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p6);
            String v6_3 = kotlinx.coroutines.flow.e.f(com.yunke.home.ui.script.create.ScriptGenerateViewModel.a(this.this$0).d(kotlin.collections.n.e(new com.yunke.home.model.request.BusinessChatMessage(this.$prompt, "user")), 0, this.$model), new com.yunke.home.ui.script.create.ScriptGenerateViewModel$startGenerationStream$1$1(this.this$0, 0));
            com.yunke.home.ui.script.create.ScriptGenerateViewModel$startGenerationStream$1$a v1_6 = new com.yunke.home.ui.script.create.ScriptGenerateViewModel$startGenerationStream$1$a(this.this$0);
            this.label = 1;
            if (v6_3.collect(v1_6, this) == v0) {
                return v0;
            }
        } else {
            if (v1_3 != 1) {
                kotlin.l v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        return kotlin.l.a;
    }
}
