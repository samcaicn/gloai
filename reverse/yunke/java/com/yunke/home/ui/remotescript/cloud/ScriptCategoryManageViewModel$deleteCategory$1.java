package com.yunke.home.ui.remotescript.cloud;
final class ScriptCategoryManageViewModel$deleteCategory$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $id;
    int label;
    final synthetic com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel this$0;

    public ScriptCategoryManageViewModel$deleteCategory$1(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$id = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel$deleteCategory$1(this.this$0, this.$id, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel$deleteCategory$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        p.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel v4_8 = com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel.a(this.this$0);
                Object[] v1_4 = this.$id;
                this.label = 1;
                if (v4_8.o(v1_4, this) != v0_0) {
                    com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel.c(this.this$0).setValue(new p.a(kotlin.l.a));
                    this.this$0.h();
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v3_1 = new IllegalStateException;
                    v3_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v3_1;
                } else {
                    kotlin.e.b(p4);
                }
            }
        } catch (com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel v4_3) {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.t(v4_3, "delete script category failed", v1_2);
            com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel.c(this.this$0).setValue(new p.b(v4_3));
        }
        return kotlin.l.a;
    }
}
