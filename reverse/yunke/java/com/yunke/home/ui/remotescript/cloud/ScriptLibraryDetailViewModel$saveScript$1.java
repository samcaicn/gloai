package com.yunke.home.ui.remotescript.cloud;
final class ScriptLibraryDetailViewModel$saveScript$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.ScriptLibrary $script;
    final synthetic String $trimmed;
    final synthetic String $trimmedTitle;
    int label;
    final synthetic com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel this$0;

    public ScriptLibraryDetailViewModel$saveScript$1(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel p1, String p2, String p3, com.yunke.home.model.response.ScriptLibrary p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$trimmedTitle = p2;
        this.$trimmed = p3;
        this.$script = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel$saveScript$1(this.this$0, this.$trimmedTitle, this.$trimmed, this.$script, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel$saveScript$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        androidx.lifecycle.MutableLiveData v9;
        Exception v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p11);
            try {
                com.yunke.home.data.HomeRepository v3 = com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel.a(this.this$0);
                String v4 = this.$trimmedTitle;
                String v5 = this.$trimmed;
                Integer v6 = this.$script.getCategoryId();
                Long v7 = this.$script.getGoodsId();
                Long v8_1 = d4.a.d(this.$script.getId());
                this.label = 1;
                v9 = this;
                try {
                    if (v3.n0(v4, v5, v6, v7, v8_1, this) != v0_0) {
                        com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel.c(v9.this$0).setValue(new p.a(kotlin.l.a));
                    } else {
                        return v0_0;
                    }
                } catch (Exception v0_1) {
                    p.b v11_4 = v0_1;
                    Exception v0_4 = new Object[0];
                    timber.log.Timber.a.t(v11_4, "save script library failed", v0_4);
                    com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel.c(v9.this$0).setValue(new p.b(v11_4));
                }
            } catch (Exception v0_1) {
                v9 = this;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v10_2 = new IllegalStateException;
                v10_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_2;
            } else {
                try {
                    kotlin.e.b(p11);
                    v9 = this;
                } catch (Exception v0_2) {
                    v11_4 = v0_2;
                    v9 = this;
                }
            }
        }
        return kotlin.l.a;
    }
}
