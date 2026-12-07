package com.yunke.helper.ui.mine;
 class AboutUsActivity$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.AboutUsActivity a;

    AboutUsActivity$1(com.yunke.helper.ui.mine.AboutUsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.UpdateAppEntity p2)
    {
        super.onError(p2);
        com.yunke.common.utils.t.b(this.a, p2.getMessage());
        return;
    }

    public void b(com.yunke.common.net.entity.UpdateAppEntity p3)
    {
        com.yunke.common.utils.b0.s("CACHE_APP_UPDATE", new com.google.gson.Gson().toJson(p3));
        com.yunke.helper.ui.mine.AboutUsActivity.L(this.a, p3);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.UpdateAppEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.UpdateAppEntity) p1));
        return;
    }
}
