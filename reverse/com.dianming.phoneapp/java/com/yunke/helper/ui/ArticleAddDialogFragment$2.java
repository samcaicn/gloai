package com.yunke.helper.ui;
 class ArticleAddDialogFragment$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.ArticleAddDialogFragment a;

    ArticleAddDialogFragment$2(com.yunke.helper.ui.ArticleAddDialogFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        if ((p2 != null) && (p2.getData() != null)) {
            java.util.List v2_1 = p2.getData();
            if (com.yunke.helper.ui.ArticleAddDialogFragment.p(this.a).size() > 0) {
                com.yunke.helper.ui.ArticleAddDialogFragment.p(this.a).clear();
            }
            com.yunke.helper.ui.ArticleAddDialogFragment.r(this.a, v2_1);
            com.yunke.helper.ui.ArticleAddDialogFragment.s(this.a, v2_1);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
