package com.yunke.home.ui.remotescript.cloud;
final class ScriptCategoryManageViewModel$loadCategories$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel this$0;

    public ScriptCategoryManageViewModel$loadCategories$1(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel$loadCategories$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel$loadCategories$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        p.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        p.a v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel.b(this.this$0).setValue(com.android.lib.base.data.a.a);
                p.a v4_2 = com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel.a(this.this$0);
                this.label = 1;
                p4 = v4_2.Q(this);
                if (p4 != v0_0) {
                    p.a v4_6;
                    p.a v4_5 = kotlin.collections.CollectionsKt___CollectionsKt.y0(((Iterable) p4), new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel$loadCategories$1$a());
                    p.b v0_4 = com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel.b(this.this$0);
                    if (!v4_5.isEmpty()) {
                        v4_6 = new p.a(v4_5);
                    } else {
                        v4_6 = new p.c();
                    }
                    v0_4.setValue(v4_6);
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
        } catch (p.a v4_8) {
            p.a v1_5 = new Object[0];
            timber.log.Timber.a.t(v4_8, "load script categories failed", v1_5);
            com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel.b(this.this$0).setValue(new p.b(v4_8));
        }
        return kotlin.l.a;
    }
}
