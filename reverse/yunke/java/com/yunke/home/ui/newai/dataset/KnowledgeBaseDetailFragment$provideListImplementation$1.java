package com.yunke.home.ui.newai.dataset;
final class KnowledgeBaseDetailFragment$provideListImplementation$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment this$0;

    public KnowledgeBaseDetailFragment$provideListImplementation$1(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment p1)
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

    public final void invoke(com.yunke.home.model.response.Document p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "doc");
        android.content.Context v1_2 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        com.yunke.home.ui.newai.document.DocumentDetailActivity.Companion.start(v1_2, p2);
        return;
    }
}
