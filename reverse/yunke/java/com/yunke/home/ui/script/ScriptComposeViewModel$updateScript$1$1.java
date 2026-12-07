package com.yunke.home.ui.script;
final class ScriptComposeViewModel$updateScript$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $newContent;
    final synthetic long $scriptId;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$updateScript$1$1(com.yunke.home.ui.script.ScriptComposeViewModel p1, long p2, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$scriptId = p2;
        this.$newContent = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$updateScript$1$1(this.this$0, this.$scriptId, this.$newContent, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$updateScript$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            String v6_3 = com.yunke.home.ui.script.ScriptComposeViewModel.g(this.this$0);
            long v3 = this.$scriptId;
            String v1_0 = this.$newContent;
            this.label = 1;
            if (v6_3.updateContent(v3, v1_0, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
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
