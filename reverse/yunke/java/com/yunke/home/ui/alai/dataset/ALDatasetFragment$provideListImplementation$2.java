package com.yunke.home.ui.alai.dataset;
final class ALDatasetFragment$provideListImplementation$2 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.alai.dataset.ALDatasetFragment this$0;

    public ALDatasetFragment$provideListImplementation$2(com.yunke.home.ui.alai.dataset.ALDatasetFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.model.response.Dataset) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.Dataset p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "dataset");
        com.yunke.home.ui.newai.dataset.KnowledgeBaseOptionBottomSheetFragment.Companion.newInstance(p2, p3).show(this.this$0.getChildFragmentManager(), com.yunke.home.ui.newai.dataset.KnowledgeBaseOptionBottomSheetFragment.getSimpleName());
        return;
    }
}
