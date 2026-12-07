package com.yunke.helper.ui;
 class PushCardActivity$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.PushCardActivity a;

    PushCardActivity$1(com.yunke.helper.ui.PushCardActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p1)
    {
        super.onError(p1);
        p1.getMessage();
        com.yunke.common.utils.f.a();
        this.a.finish();
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p1)
    {
        com.yunke.common.utils.f.a();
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
