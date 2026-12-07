package com.yunke.home.ui.script;
final class ScriptComposeViewModel$loadSavedGoods$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$loadSavedGoods$1(com.yunke.home.ui.script.ScriptComposeViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$loadSavedGoods$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$loadSavedGoods$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Integer v1_1;
        com.yunke.home.ui.script.ScriptComposeViewModel v5_0;
        Integer v0_0 = kotlin.coroutines.intrinsics.a.e();
        Integer v1_2 = this.label;
        java.util.List v4_1 = 1;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p9);
                v5_0 = com.yunke.home.ui.script.ScriptComposeViewModel.n(this.this$0);
                androidx.lifecycle.MutableLiveData v9_5 = kotlinx.coroutines.x0.b();
                v1_1 = new com.yunke.home.ui.script.ScriptComposeViewModel$loadSavedGoods$1$ids$1(this.this$0, v5_0, 0);
                this.label = 1;
                p9 = kotlinx.coroutines.g.e(v9_5, v1_1, this);
                if (p9 != v0_0) {
                    Integer v1_3 = this.this$0;
                    v4_1 = new java.util.ArrayList();
                    v5_0 = v1_3;
                    v1_1 = ((java.util.List) p9).iterator();
                    if (!v1_1.hasNext()) {
                        java.util.List v4_3 = ((java.util.List) v4_1);
                        com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0).clear();
                        com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0).addAll(v4_3);
                        com.yunke.home.ui.script.ScriptComposeViewModel.k(this.this$0).setValue(kotlin.collections.CollectionsKt___CollectionsKt.F0(com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0)));
                        if (com.yunke.home.ui.script.ScriptComposeViewModel.c(this.this$0).isEmpty()) {
                            com.yunke.home.ui.script.ScriptComposeViewModel.l(this.this$0).setValue(d4.a.c(-1));
                            com.yunke.home.ui.script.ScriptComposeViewModel.a(this.this$0);
                        } else {
                            com.yunke.home.ui.script.ScriptComposeViewModel.l(this.this$0).setValue(d4.a.c(0));
                            kotlin.l v8_3 = this.this$0;
                            com.yunke.home.ui.script.ScriptComposeViewModel.m(v8_3, ((com.yunke.home.model.response.GoodsBean) com.yunke.home.ui.script.ScriptComposeViewModel.c(v8_3).get(0)).getId());
                        }
                        return kotlin.l.a;
                    } else {
                        long v6 = ((Number) v1_1.next()).longValue();
                        androidx.lifecycle.MutableLiveData v9_3 = com.yunke.home.ui.script.ScriptComposeViewModel.d(v5_0);
                        this.L$0 = v5_0;
                        this.L$1 = v4_1;
                        this.L$2 = v1_1;
                        this.label = 2;
                        p9 = v9_3.x(v6, this);
                        if (p9 == v0_0) {
                        }
                    }
                }
            } else {
                if (v1_2 == 1) {
                    kotlin.e.b(p9);
                } else {
                    if (v1_2 != 2) {
                        kotlin.l v8_1 = new IllegalStateException;
                        v8_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v8_1;
                    } else {
                        v1_1 = ((java.util.Iterator) this.L$2);
                        v4_1 = ((java.util.Collection) this.L$1);
                        v5_0 = ((com.yunke.home.ui.script.ScriptComposeViewModel) this.L$0);
                        kotlin.e.b(p9);
                        androidx.lifecycle.MutableLiveData v9_4 = ((com.yunke.home.model.response.GoodsBean) p9);
                        if (v9_4 == null) {
                        } else {
                            v4_1.add(v9_4);
                        }
                    }
                }
            }
        } catch (Exception) {
            v9_4 = 0;
        }
        return v0_0;
    }
}
