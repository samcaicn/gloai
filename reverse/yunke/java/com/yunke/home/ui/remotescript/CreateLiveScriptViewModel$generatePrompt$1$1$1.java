package com.yunke.home.ui.remotescript;
final class CreateLiveScriptViewModel$generatePrompt$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.q {
    synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.remotescript.CreateLiveScriptViewModel this$0;

    public CreateLiveScriptViewModel$generatePrompt$1$1$1(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p1, kotlin.coroutines.c p2)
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
        com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generatePrompt$1$1$1 v1_1 = new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generatePrompt$1$1$1(this.this$0, p3);
        v1_1.L$0 = p2;
        return v1_1.invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v4_4 = new IllegalStateException;
            v4_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_4;
        } else {
            kotlin.e.b(p5);
            Boolean v5_5 = ((Throwable) this.L$0);
            Object[] v3 = new Object[0];
            timber.log.Timber.a.t(v5_5, "prompt stream failed", v3);
            androidx.lifecycle.MutableLiveData v0_3 = com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.d(this.this$0);
            Boolean v5_1 = v5_5.getMessage();
            if (v5_1 == null) {
                v5_1 = "生成提示词失败";
            }
            v0_3.postValue(v5_1);
            com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.f(this.this$0).postValue(d4.a.a(0));
            return kotlin.l.a;
        }
    }
}
