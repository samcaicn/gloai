package com.yunke.home.ui.alai.dataset;
final class ALDatasetFragment$deleteDataset$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.Dataset $dataset;
    final synthetic int $position;
    int label;
    final synthetic com.yunke.home.ui.alai.dataset.ALDatasetFragment this$0;

    public ALDatasetFragment$deleteDataset$1(com.yunke.home.ui.alai.dataset.ALDatasetFragment p1, com.yunke.home.model.response.Dataset p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$dataset = p2;
        this.$position = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.alai.dataset.ALDatasetFragment$deleteDataset$1(this.this$0, this.$dataset, this.$position, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.alai.dataset.ALDatasetFragment$deleteDataset$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        android.content.Context v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p5);
                this.this$0.showLoadingDialog("删除中...", 1);
                com.android.lib.base.utils.l v5_2 = com.yunke.home.ui.alai.dataset.ALDatasetFragment.M(this.this$0);
                String v1_1 = this.$dataset.getId();
                this.label = 1;
                if (v5_2.c(v1_1, this) != v0_0) {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.alai.dataset.ALDatasetFragment.K(this.this$0).removeAt(this.$position);
                    if (this.this$0.isEmpty()) {
                        this.this$0.q();
                    }
                    android.content.Context v0_6 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v0_6, "删除成功");
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (com.android.lib.base.utils.l v5_11) {
            this.this$0.dismissLoadingDialog();
            String v1_4 = new Object[0];
            timber.log.Timber.a.t(v5_11, "删除失败", v1_4);
            kotlin.l v4_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "requireContext(...)");
            com.android.lib.base.utils.l v5_12 = com.android.sdk.net.NetContext.Companion.get().createMessage(v5_11);
            String v1_8 = new StringBuilder();
            v1_8.append("删除失败：");
            v1_8.append(v5_12);
            com.android.lib.base.utils.l.a.d(v4_3, v1_8.toString());
        }
        return kotlin.l.a;
    }
}
