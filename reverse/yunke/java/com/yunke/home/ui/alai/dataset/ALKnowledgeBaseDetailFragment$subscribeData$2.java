package com.yunke.home.ui.alai.dataset;
final class ALKnowledgeBaseDetailFragment$subscribeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment this$0;

    public ALKnowledgeBaseDetailFragment$subscribeData$2(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p3)
    {
        if (!(p3 instanceof p.a)) {
            if ((p3 instanceof p.b)) {
                android.content.Context v2_3 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
                String v3_3 = ((p.b) p3).a().getMessage();
                if (v3_3 == null) {
                    v3_3 = "删除失败";
                }
                com.android.lib.base.utils.l.a.d(v2_3, v3_3);
            }
            return;
        } else {
            com.android.lib.base.utils.l v0_2 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v0_2, "删除成功");
            this.this$0.C();
            return;
        }
    }
}
