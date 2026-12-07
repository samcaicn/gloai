package com.yunke.login;
 class PassLoginActivity$a$a extends com.yunke.net.a {
    final synthetic com.yunke.login.PassLoginActivity$a a;

    PassLoginActivity$a$a(com.yunke.login.PassLoginActivity$a p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        if (p2.getData().size() > 1) {
            com.yunke.login.PassLoginActivity.S(this.a.a, 1);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
