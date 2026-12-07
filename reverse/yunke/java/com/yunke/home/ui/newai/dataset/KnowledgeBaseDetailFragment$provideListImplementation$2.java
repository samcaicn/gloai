package com.yunke.home.ui.newai.dataset;
final class KnowledgeBaseDetailFragment$provideListImplementation$2 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment this$0;

    public KnowledgeBaseDetailFragment$provideListImplementation$2(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.model.response.Document) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.Document p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "doc");
        com.yunke.home.ui.newai.dataset.DocumentOptionBottomSheetFragment.Companion.newInstance(p1).show(this.this$0.getChildFragmentManager(), com.yunke.home.ui.newai.dataset.DocumentOptionBottomSheetFragment.getSimpleName());
        return;
    }
}
