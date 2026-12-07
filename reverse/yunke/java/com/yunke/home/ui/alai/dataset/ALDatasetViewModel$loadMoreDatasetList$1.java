package com.yunke.home.ui.alai.dataset;
final class ALDatasetViewModel$loadMoreDatasetList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $limit;
    final synthetic int $offset;
    int label;
    final synthetic com.yunke.home.ui.alai.dataset.ALDatasetViewModel this$0;

    public ALDatasetViewModel$loadMoreDatasetList$1(com.yunke.home.ui.alai.dataset.ALDatasetViewModel p1, int p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$limit = p2;
        this.$offset = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.alai.dataset.ALDatasetViewModel$loadMoreDatasetList$1(this.this$0, this.$limit, this.$offset, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.alai.dataset.ALDatasetViewModel$loadMoreDatasetList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                com.android.lib.base.data.Resource v5_8 = com.yunke.home.ui.alai.dataset.ALDatasetViewModel.a(this.this$0);
                com.android.lib.base.data.Resource$Companion v1_5 = this.$limit;
                int v3 = this.$offset;
                this.label = 1;
                p5 = v5_8.o(v1_5, v3, this);
                if (p5 != v0_0) {
                    com.android.lib.base.data.Resource v5_4;
                    com.android.lib.base.data.Resource$Companion v0_2 = com.yunke.home.ui.alai.dataset.ALDatasetViewModel.b(this.this$0);
                    if (((java.util.List) p5).isEmpty()) {
                        v5_4 = com.android.lib.base.data.Resource.Companion.noData();
                    } else {
                        v5_4 = com.android.lib.base.data.Resource.Companion.success(((java.util.List) p5));
                    }
                    v0_2.setValue(v5_4);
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
        } catch (com.android.lib.base.data.Resource v5_5) {
            com.android.lib.base.data.Resource$Companion v1_4 = new Object[0];
            timber.log.Timber.a.t(v5_5, "加载更多AL知识库列表失败", v1_4);
            com.yunke.home.ui.alai.dataset.ALDatasetViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v5_5));
        }
        return kotlin.l.a;
    }
}
