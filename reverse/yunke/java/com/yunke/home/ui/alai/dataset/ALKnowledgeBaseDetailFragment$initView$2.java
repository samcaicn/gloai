package com.yunke.home.ui.alai.dataset;
final class ALKnowledgeBaseDetailFragment$initView$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment this$0;

    public ALKnowledgeBaseDetailFragment$initView$2(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment p1)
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
        com.yunke.home.model.response.Dataset v3_2 = com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment.J(this.this$0);
        if (v3_2 != null) {
            android.content.Context v2_2 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            com.yunke.home.ui.alai.document.ALCreateDocumentActivity.Companion.start(v2_2, v3_2);
        }
        return;
    }
}
