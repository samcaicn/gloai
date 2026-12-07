package com.yunke.home.ui.script.create;
final class ScriptGenerateViewModel$startGenerationStream$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.q {
    synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.script.create.ScriptGenerateViewModel this$0;

    public ScriptGenerateViewModel$startGenerationStream$1$1(com.yunke.home.ui.script.create.ScriptGenerateViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(3, p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((Throwable) p2), ((kotlin.coroutines.c) p3));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, Throwable p2, kotlin.coroutines.c p3)
    {
        com.yunke.home.ui.script.create.ScriptGenerateViewModel$startGenerationStream$1$1 v1_1 = new com.yunke.home.ui.script.create.ScriptGenerateViewModel$startGenerationStream$1$1(this.this$0, p3);
        v1_1.L$0 = p2;
        return v1_1.invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v4_2 = new IllegalStateException;
            v4_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_2;
        } else {
            kotlin.e.b(p5);
            int v5_7 = ((Throwable) this.L$0);
            Object[] v3 = new Object[0];
            timber.log.Timber.a.t(v5_7, "script stream failed", v3);
            Boolean v0_3 = com.yunke.home.ui.script.create.ScriptGenerateViewModel.b(this.this$0);
            int v5_1 = v5_7.getMessage();
            if (v5_1 == 0) {
                v5_1 = "生成失败";
            }
            v0_3.setValue(v5_1);
            com.yunke.home.ui.script.create.ScriptGenerateViewModel.d(this.this$0).setValue(d4.a.a(0));
            com.yunke.home.ui.script.create.ScriptGenerateViewModel.e(this.this$0, 0);
            return kotlin.l.a;
        }
    }
}
