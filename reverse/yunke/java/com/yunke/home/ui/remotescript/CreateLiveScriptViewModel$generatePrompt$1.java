package com.yunke.home.ui.remotescript;
final class CreateLiveScriptViewModel$generatePrompt$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $goodsExtra;
    final synthetic String $saleGoods;
    int label;
    final synthetic com.yunke.home.ui.remotescript.CreateLiveScriptViewModel this$0;

    public CreateLiveScriptViewModel$generatePrompt$1(String p1, String p2, com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p3, kotlin.coroutines.c p4)
    {
        this.$saleGoods = p1;
        this.$goodsExtra = p2;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generatePrompt$1(this.$saleGoods, this.$goodsExtra, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generatePrompt$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_3 = this.label;
        try {
            if (v1_3 == null) {
                kotlin.e.b(p7);
                androidx.lifecycle.MutableLiveData v7_2 = com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.b(this.this$0).k(new com.yunke.home.model.request.CreateScriptPromptRequest(this.$saleGoods, this.$goodsExtra));
                String v1_2 = kotlinx.coroutines.x0.b();
                Object[] v4_1 = new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generatePrompt$1$1(v7_2, this.this$0, 0);
                this.label = 1;
                if (kotlinx.coroutines.g.e(v1_2, v4_1, this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_3 != 1) {
                    kotlin.l v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v7_5) {
            Object[] v4_2 = new Object[0];
            timber.log.Timber.a.t(v7_5, "prompt generate failed", v4_2);
            Boolean v0_3 = com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.d(this.this$0);
            androidx.lifecycle.MutableLiveData v7_6 = v7_5.getMessage();
            if (v7_6 == null) {
                v7_6 = "生成提示词失败";
            }
            v0_3.postValue(v7_6);
            com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.f(this.this$0).postValue(d4.a.a(0));
        } catch (androidx.lifecycle.MutableLiveData v7_7) {
            com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.l(this.this$0, 0);
            throw v7_7;
        }
        com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.l(this.this$0, 0);
        return kotlin.l.a;
    }
}
