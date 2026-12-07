package com.yunke.helper.ui.home;
public final class MainActivity$showArticle$1$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.MainActivity a;

    MainActivity$showArticle$1$1(com.yunke.helper.ui.home.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        this.a.d0();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        if ((p4 == null) || (p4.getData() == null)) {
            this.a.d0();
            return;
        } else {
            com.yunke.helper.ui.home.MainActivity v0_1 = this.a;
            if ((!v0_1.getSupportFragmentManager().isStateSaved()) && (!v0_1.isFinishing())) {
                com.yunke.helper.ui.ArticleAddDialogFragment.t(((com.yunke.common.net.entity.ArticleParseEntity) p4.getData())).show(v0_1.getSupportFragmentManager(), "");
            }
            v0_1.d0();
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
