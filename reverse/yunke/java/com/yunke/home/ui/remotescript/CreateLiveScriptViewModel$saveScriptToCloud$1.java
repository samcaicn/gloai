package com.yunke.home.ui.remotescript;
final class CreateLiveScriptViewModel$saveScriptToCloud$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $categoryId;
    final synthetic String $content;
    final synthetic Long $goodsId;
    final synthetic String $trimmedTitle;
    int label;
    final synthetic com.yunke.home.ui.remotescript.CreateLiveScriptViewModel this$0;

    public CreateLiveScriptViewModel$saveScriptToCloud$1(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p1, String p2, String p3, int p4, Long p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$trimmedTitle = p2;
        this.$content = p3;
        this.$categoryId = p4;
        this.$goodsId = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$saveScriptToCloud$1(this.this$0, this.$trimmedTitle, this.$content, this.$categoryId, this.$goodsId, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$saveScriptToCloud$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        java.util.Iterator v10;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$a v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p14);
            try {
                com.yunke.home.data.HomeRepository v4 = com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.a(this.this$0);
                String v5 = this.$trimmedTitle;
                String v6 = this.$content;
                Integer v7 = d4.a.c(this.$categoryId);
                Long v8 = this.$goodsId;
                this.label = 1;
                v10 = this;
            } catch (String v0_1) {
                v10 = this;
                com.android.lib.base.data.Resource v14_3 = v0_1;
                com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$a v1_4 = new Object[0];
                timber.log.Timber.a.t(v14_3, "save cloud script failed", v1_4);
                v10.this$0.v().setValue(com.android.lib.base.data.Resource.Companion.error(v14_3));
            }
            if (com.yunke.home.data.HomeRepository.o0(v4, v5, v6, v7, v8, 0, this, 16, 0) != v0_0) {
                androidx.lifecycle.MutableLiveData v13_5 = new kotlin.text.Regex("[。！？\\n]").split(v10.$content, 0).iterator();
                do {
                    com.android.lib.base.data.Resource v14_7;
                    String v0_4 = 0;
                    if (!v13_5.hasNext()) {
                        v14_7 = 0;
                    } else {
                        v14_7 = v13_5.next();
                    }
                    com.android.lib.base.data.Resource v14_8 = ((String) v14_7);
                    if (v14_8 != null) {
                        v0_4 = kotlin.text.StringsKt__StringsKt.T0(v14_8).toString();
                    }
                    if (v0_4 == null) {
                        v0_4 = "";
                    }
                    v10.this$0.v().setValue(com.android.lib.base.data.Resource.Companion.success(new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$a(String.valueOf(v10.$categoryId), v0_4)));
                } while(kotlin.text.StringsKt__StringsKt.W(((String) v14_7)));
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                androidx.lifecycle.MutableLiveData v13_2 = new IllegalStateException;
                v13_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v13_2;
            } else {
                try {
                    kotlin.e.b(p14);
                    v10 = this;
                } catch (String v0_2) {
                    v14_3 = v0_2;
                    v10 = this;
                }
            }
        }
        return kotlin.l.a;
    }
}
