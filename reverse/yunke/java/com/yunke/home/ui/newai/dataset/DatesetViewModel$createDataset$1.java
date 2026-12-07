package com.yunke.home.ui.newai.dataset;
final class DatesetViewModel$createDataset$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $description;
    final synthetic String $name;
    int label;
    final synthetic com.yunke.home.ui.newai.dataset.DatesetViewModel this$0;

    public DatesetViewModel$createDataset$1(com.yunke.home.ui.newai.dataset.DatesetViewModel p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$name = p2;
        this.$description = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.newai.dataset.DatesetViewModel$createDataset$1(this.this$0, this.$name, this.$description, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.dataset.DatesetViewModel$createDataset$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                com.android.lib.base.data.Resource v5_8 = com.yunke.home.ui.newai.dataset.DatesetViewModel.a(this.this$0);
                Object[] v1_4 = this.$name;
                String v3 = this.$description;
                this.label = 1;
                p5 = v5_8.f(v1_4, v3, this);
                if (p5 != v0_0) {
                    com.yunke.home.ui.newai.dataset.DatesetViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((com.yunke.home.model.response.Dataset) p5)));
                    this.this$0.j();
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (com.android.lib.base.data.Resource v5_2) {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.f(v5_2, "创建数智员工失败", v1_2);
            com.yunke.home.ui.newai.dataset.DatesetViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v5_2));
        }
        return kotlin.l.a;
    }
}
