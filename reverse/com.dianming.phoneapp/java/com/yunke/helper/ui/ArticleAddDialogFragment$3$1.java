package com.yunke.helper.ui;
 class ArticleAddDialogFragment$3$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.ArticleAddDialogFragment$3 a;

    ArticleAddDialogFragment$3$1(com.yunke.helper.ui.ArticleAddDialogFragment$3 p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.util.f.a("文章解析失败。");
        com.yunke.common.utils.f.a();
        this.a.a.dismiss();
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p3)
    {
        com.yunke.common.utils.f.a();
        com.yunke.helper.ui.ArticleAddDialogFragment v3_3 = new android.content.Intent(this.a.a.requireActivity(), com.yunke.helper.ui.web.ProbeWebActivity);
        v3_3.putExtra("type", 3);
        this.a.a.startActivity(v3_3);
        this.a.a.dismiss();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
