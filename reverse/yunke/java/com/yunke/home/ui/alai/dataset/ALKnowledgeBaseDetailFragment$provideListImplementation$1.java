package com.yunke.home.ui.alai.dataset;
final class ALKnowledgeBaseDetailFragment$provideListImplementation$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment this$0;

    public ALKnowledgeBaseDetailFragment$provideListImplementation$1(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public static synthetic void a(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment p0, com.yunke.home.model.response.Document p1, String p2, android.content.DialogInterface p3, int p4)
    {
        com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$provideListImplementation$1.invoke$lambda$0(p0, p1, p2, p3, p4);
        return;
    }

    private static final void invoke$lambda$0(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment p0, com.yunke.home.model.response.Document p1, String p2, android.content.DialogInterface p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$doc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$datasetId");
        com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment.K(p0).d(p1, p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.model.response.Document) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.Document p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "doc");
        int v6_3 = com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment.J(this.this$0);
        if (v6_3 != 0) {
            int v6_4 = v6_3.getId();
            if (v6_4 != 0) {
                android.app.AlertDialog$Builder v0_1 = new android.app.AlertDialog$Builder(this.this$0.requireContext()).setTitle("删除文档");
                com.yunke.home.ui.alai.dataset.e v1_3 = p5.getTitle();
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("确定要删除「");
                v2_1.append(v1_3);
                v2_1.append("」吗？");
                v0_1.setMessage(v2_1.toString()).setPositiveButton("删除", new com.yunke.home.ui.alai.dataset.e(this.this$0, p5, v6_4)).setNegativeButton("取消", 0).show();
            }
        }
        return;
    }
}
