package com.yunke.helper.ui;
 class ArticleAddDialogFragment$3 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.ArticleAddDialogFragment a;

    ArticleAddDialogFragment$3(com.yunke.helper.ui.ArticleAddDialogFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p4)
    {
        com.yunke.common.utils.f.c(this.a.requireActivity());
        retrofit2.Call v4_3 = new com.yunke.common.net.entity.NameIdEntity();
        com.yunke.helper.ui.ArticleAddDialogFragment$3$1 v0_1 = com.yunke.helper.ui.ArticleAddDialogFragment.o(this.a).glLable2.getSelectedList().iterator();
        while (v0_1.hasNext()) {
            v4_3 = ((com.yunke.common.net.entity.NameIdEntity) com.yunke.helper.ui.ArticleAddDialogFragment.p(this.a).get(((Integer) v0_1.next()).intValue()));
        }
        com.yunke.common.net.d.witchNewWxz().P0(new com.yunke.common.net.request.probe.EditArticleBody().setId("").setCover(com.yunke.helper.ui.ArticleAddDialogFragment.q(this.a).getCover()).setNewUrl(com.yunke.helper.ui.ArticleAddDialogFragment.q(this.a).getNewUrl()).setOriginUrl(com.yunke.helper.ui.ArticleAddDialogFragment.q(this.a).getOriginUrl()).setTitle(com.yunke.helper.ui.ArticleAddDialogFragment.q(this.a).getTitle()).setLabelId(v4_3.getId())).enqueue(new com.yunke.helper.ui.ArticleAddDialogFragment$3$1(this));
        return;
    }
}
