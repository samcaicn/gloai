package com.yunke.home.ui.newai.dataset;
final class DatesetViewModel$updateDataset$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $description;
    final synthetic String $id;
    final synthetic String $name;
    int label;
    final synthetic com.yunke.home.ui.newai.dataset.DatesetViewModel this$0;

    public DatesetViewModel$updateDataset$1(com.yunke.home.ui.newai.dataset.DatesetViewModel p1, String p2, String p3, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$id = p2;
        this.$name = p3;
        this.$description = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.newai.dataset.DatesetViewModel$updateDataset$1(this.this$0, this.$id, this.$name, this.$description, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.dataset.DatesetViewModel$updateDataset$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p6);
                com.android.lib.base.data.Resource v6_8 = com.yunke.home.ui.newai.dataset.DatesetViewModel.a(this.this$0);
                Object[] v1_4 = this.$id;
                String v3 = this.$name;
                String v4 = this.$description;
                this.label = 1;
                p6 = v6_8.s(v1_4, v3, v4, this);
                if (p6 != v0_0) {
                    com.yunke.home.ui.newai.dataset.DatesetViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((com.yunke.home.model.response.Dataset) p6)));
                    this.this$0.j();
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
        } catch (com.android.lib.base.data.Resource v6_2) {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.f(v6_2, "更新数智员工失败", v1_2);
            com.yunke.home.ui.newai.dataset.DatesetViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v6_2));
        }
        return kotlin.l.a;
    }
}
