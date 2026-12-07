package com.yunke.helper.ui;
 class TakingPicturesAddActivity$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.TakingPicturesAddActivity a;

    TakingPicturesAddActivity$2(com.yunke.helper.ui.TakingPicturesAddActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p1)
    {
        super.onError(p1);
        p1.getMessage();
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p3)
    {
        p3.getMessage();
        com.yunke.helper.ui.TakingPicturesAddActivity.N(this.a, Integer.valueOf(p3.getMessage().substring(6)).intValue());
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
