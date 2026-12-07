package com.yunke.login;
 class BIndCompanyActivity$a extends com.yunke.net.a {
    final synthetic com.yunke.login.BIndCompanyActivity a;

    BIndCompanyActivity$a(com.yunke.login.BIndCompanyActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p1)
    {
        super.onError(p1);
        com.yunke.common.utils.t.e(p1.getMessage());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p1)
    {
        com.yunke.common.utils.t.e("取消审核成功");
        this.a.finish();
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
