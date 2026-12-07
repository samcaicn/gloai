package com.yunke.home.ui.script;
final class ScriptComposeViewModel$removeScript$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $scriptId;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$removeScript$1$1(com.yunke.home.ui.script.ScriptComposeViewModel p1, long p2, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$scriptId = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$removeScript$1$1(this.this$0, this.$scriptId, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$removeScript$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p6);
            String v6_3 = com.yunke.home.ui.script.ScriptComposeViewModel.g(this.this$0);
            long v3 = this.$scriptId;
            this.label = 1;
            if (v6_3.deleteById(v3, this) == v0) {
                return v0;
            }
        } else {
            if (v1 != 1) {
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
