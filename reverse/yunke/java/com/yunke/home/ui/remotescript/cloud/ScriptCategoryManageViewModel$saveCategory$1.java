package com.yunke.home.ui.remotescript.cloud;
final class ScriptCategoryManageViewModel$saveCategory$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic Integer $id;
    final synthetic int $sort;
    final synthetic String $trimmed;
    int label;
    final synthetic com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel this$0;

    public ScriptCategoryManageViewModel$saveCategory$1(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel p1, String p2, int p3, Integer p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$trimmed = p2;
        this.$sort = p3;
        this.$id = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel$saveCategory$1(this.this$0, this.$trimmed, this.$sort, this.$id, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel$saveCategory$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        p.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p6);
                com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel v6_8 = com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel.a(this.this$0);
                Object[] v1_4 = this.$trimmed;
                int v3 = this.$sort;
                Integer v4 = this.$id;
                this.label = 1;
                if (v6_8.m0(v1_4, v3, v4, this) != v0_0) {
                    com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel.c(this.this$0).setValue(new p.a(kotlin.l.a));
                    this.this$0.h();
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel v6_3) {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.t(v6_3, "save script category failed", v1_2);
            com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel.c(this.this$0).setValue(new p.b(v6_3));
        }
        return kotlin.l.a;
    }
}
