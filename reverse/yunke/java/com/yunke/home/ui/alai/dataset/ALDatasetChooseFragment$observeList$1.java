package com.yunke.home.ui.alai.dataset;
final class ALDatasetChooseFragment$observeList$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment this$0;

    public ALDatasetChooseFragment$observeList$1(com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p6)
    {
        if (!(p6 instanceof com.android.lib.base.data.a)) {
            com.yunke.home.ui.newai.adapter.DatasetChooseAdapter v1 = 0;
            if (!(p6 instanceof p.a)) {
                if (!(p6 instanceof p.b)) {
                    java.util.List v5_1 = com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment.A(this.this$0);
                    if (v5_1 != null) {
                        v1 = v5_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    }
                    v1.b(kotlin.collections.o.j());
                } else {
                    android.content.Context v3_1 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
                    int v6_3 = ((p.b) p6).a().getMessage();
                    if (v6_3 == 0) {
                        v6_3 = "获取知识库列表失败";
                    }
                    com.yunke.base.utils.s.a.a(v3_1, v6_3);
                    int v6_5 = com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment.A(this.this$0);
                    if (v6_5 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        v6_5 = 0;
                    }
                    if (v6_5.getItemCount() == 0) {
                        java.util.List v5_4 = com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment.A(this.this$0);
                        if (v5_4 != null) {
                            v1 = v5_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        }
                        v1.b(kotlin.collections.o.j());
                    }
                    return;
                }
            } else {
                java.util.List v5_7 = com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment.A(this.this$0);
                if (v5_7 != null) {
                    v1 = v5_7;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                java.util.List v5_9 = ((java.util.List) ((p.a) p6).c());
                if (v5_9 == null) {
                    v5_9 = kotlin.collections.o.j();
                }
                v1.b(v5_9);
                return;
            }
        }
        return;
    }
}
