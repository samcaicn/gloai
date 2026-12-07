package com.yunke.home.ui.script;
final class ScriptComposeViewModel$moveGoods$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$moveGoods$1(com.yunke.home.ui.script.ScriptComposeViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$moveGoods$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$moveGoods$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.script.ScriptComposeViewModel$moveGoods$1$1 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p8);
            long v3 = com.yunke.home.ui.script.ScriptComposeViewModel.n(this.this$0);
            String v8_1 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.script.ScriptComposeViewModel$moveGoods$1$1 v1_1 = new com.yunke.home.ui.script.ScriptComposeViewModel$moveGoods$1$1(this.this$0, v3, 0);
            this.label = 1;
            if (kotlinx.coroutines.g.e(v8_1, v1_1, this) == v0) {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                kotlin.l v7_2 = new IllegalStateException;
                v7_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_2;
            } else {
                kotlin.e.b(p8);
            }
        }
        return kotlin.l.a;
    }
}
