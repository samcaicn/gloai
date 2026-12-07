package com.yunke.material;
 class PublishMaterialActivity$l extends com.yunke.net.a {
    final synthetic com.yunke.common.net.request.material.PublishEventBody a;
    final synthetic com.yunke.material.PublishMaterialActivity b;

    PublishMaterialActivity$l(com.yunke.material.PublishMaterialActivity p1, com.yunke.common.net.request.material.PublishEventBody p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a(p1.getMessage());
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a(p2);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        com.yunke.common.utils.f.a();
        com.yunke.material.PublishMaterialActivity.W(this.b, this.a.imagePath(((com.yunke.common.net.entity.FileEntity) p3.getData()).getFilePath()));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
