package com.yunke.home.ui.newai.dataset;
final class KnowledgeBaseDetailFragment$initView$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment this$0;

    public KnowledgeBaseDetailFragment$initView$3(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        com.yunke.home.model.response.Dataset v3_2 = com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment.L(this.this$0);
        if (v3_2 != null) {
            android.content.Context v2_2 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            com.yunke.home.ui.newai.document.CreateDocumentActivity.Companion.start(v2_2, v3_2);
        }
        return;
    }
}
