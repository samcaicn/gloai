package com.yunke.helper.ui;
 class ArticleAddDialogFragment$4 implements com.zhy.view.flowlayout.TagFlowLayout$c {
    final synthetic com.yunke.helper.ui.ArticleAddDialogFragment a;

    ArticleAddDialogFragment$4(com.yunke.helper.ui.ArticleAddDialogFragment p1)
    {
        this.a = p1;
        return;
    }

    public boolean a(android.view.View p1, int p2, com.zhy.view.flowlayout.FlowLayout p3)
    {
        com.yunke.helper.ui.ArticleAddDialogFragment.o(this.a).tvAdd.setEnabled(((com.zhy.view.flowlayout.TagView) p1).isChecked());
        return 0;
    }
}
