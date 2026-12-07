package com.yunke.material;
 class h0$c extends com.yunke.net.a {
    final synthetic com.yunke.material.h0 a;

    h0$c(com.yunke.material.h0 p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        com.yunke.common.utils.f.a();
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.common.utils.f.a();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        com.yunke.common.utils.f.a();
        com.yunke.material.h0.c(this.a, ((com.yunke.common.net.entity.PublishLabelGroupEntity) p2.getData()));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
