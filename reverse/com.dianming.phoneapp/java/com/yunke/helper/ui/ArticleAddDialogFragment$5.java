package com.yunke.helper.ui;
 class ArticleAddDialogFragment$5 extends com.zhy.view.flowlayout.b {
    final synthetic com.yunke.helper.ui.ArticleAddDialogFragment d;

    ArticleAddDialogFragment$5(com.yunke.helper.ui.ArticleAddDialogFragment p1, java.util.List p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public bridge synthetic android.view.View d(com.zhy.view.flowlayout.FlowLayout p1, int p2, Object p3)
    {
        return this.k(p1, p2, ((com.yunke.common.net.entity.NameIdEntity) p3));
    }

    public android.view.View k(com.zhy.view.flowlayout.FlowLayout p2, int p3, com.yunke.common.net.entity.NameIdEntity p4)
    {
        android.view.View v2_3 = android.view.LayoutInflater.from(this.d.requireContext()).inflate(2131559555, 0);
        ((android.widget.CheckedTextView) v2_3.findViewById(2131365446)).setText(p4.getName());
        return v2_3;
    }
}
