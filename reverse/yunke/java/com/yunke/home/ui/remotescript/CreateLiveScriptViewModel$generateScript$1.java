package com.yunke.home.ui.remotescript;
final class CreateLiveScriptViewModel$generateScript$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $anchorFeature;
    final synthetic String $audience;
    final synthetic int $num;
    final synthetic String $prompt;
    final synthetic String $rewriteProportion;
    final synthetic String $style;
    int label;
    final synthetic com.yunke.home.ui.remotescript.CreateLiveScriptViewModel this$0;

    public CreateLiveScriptViewModel$generateScript$1(int p1, String p2, String p3, String p4, String p5, String p6, com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p7, kotlin.coroutines.c p8)
    {
        this.$num = p1;
        this.$prompt = p2;
        this.$style = p3;
        this.$rewriteProportion = p4;
        this.$anchorFeature = p5;
        this.$audience = p6;
        this.this$0 = p7;
        super(2, p8);
        return;
    }

    public final kotlin.coroutines.c create(Object p10, kotlin.coroutines.c p11)
    {
        return new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generateScript$1(this.$num, this.$prompt, this.$style, this.$rewriteProportion, this.$anchorFeature, this.$audience, this.this$0, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generateScript$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p12);
                androidx.lifecycle.MutableLiveData v12_3 = com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.b(this.this$0).m(new com.yunke.home.model.request.CreateScriptRequest(this.$num, this.$prompt, this.$style, this.$rewriteProportion, this.$anchorFeature, this.$audience));
                String v1_1 = kotlinx.coroutines.x0.b();
                Object[] v4_2 = new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generateScript$1$1(v12_3, this.this$0, 0);
                this.label = 1;
                if (kotlinx.coroutines.g.e(v1_1, v4_2, this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v11_1 = new IllegalStateException;
                    v11_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v11_1;
                } else {
                    kotlin.e.b(p12);
                }
            }
        } catch (Boolean v0_1) {
            androidx.lifecycle.MutableLiveData v12_6 = v0_1;
            Object[] v4_3 = new Object[0];
            timber.log.Timber.a.t(v12_6, "script generate failed", v4_3);
            Boolean v0_4 = com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.h(this.this$0);
            androidx.lifecycle.MutableLiveData v12_7 = v12_6.getMessage();
            if (v12_7 == null) {
                v12_7 = "生成剧本失败";
            }
            v0_4.postValue(v12_7);
            com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.j(this.this$0).postValue(d4.a.a(0));
        } catch (Boolean v0_5) {
            androidx.lifecycle.MutableLiveData v12_8 = v0_5;
            com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.l(this.this$0, 0);
            throw v12_8;
        }
        com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.l(this.this$0, 0);
        return kotlin.l.a;
    }
}
