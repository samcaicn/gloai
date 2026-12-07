package com.yunke.home.ui.alai.dataset;
final class ALCreateDatasetViewModel$createDataset$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $description;
    final synthetic String $name;
    int label;
    final synthetic com.yunke.home.ui.alai.dataset.ALCreateDatasetViewModel this$0;

    public ALCreateDatasetViewModel$createDataset$1(com.yunke.home.ui.alai.dataset.ALCreateDatasetViewModel p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$name = p2;
        this.$description = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.alai.dataset.ALCreateDatasetViewModel$createDataset$1(this.this$0, this.$name, this.$description, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.alai.dataset.ALCreateDatasetViewModel$createDataset$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                com.android.lib.base.data.Resource v5_8 = com.yunke.home.ui.alai.dataset.ALCreateDatasetViewModel.a(this.this$0);
                Object[] v1_4 = this.$name;
                String v3 = this.$description;
                this.label = 1;
                if (v5_8.h(v1_4, v3, this) != v0_0) {
                    this.this$0.c().setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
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
        } catch (com.android.lib.base.data.Resource v5_3) {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.f(v5_3, "创建AL知识库失败", v1_2);
            this.this$0.c().setValue(com.android.lib.base.data.Resource.Companion.error(v5_3));
        }
        return kotlin.l.a;
    }
}
