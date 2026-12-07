package com.yunke.material;
 class PublishMaterialActivity$f extends com.yunke.net.a {
    final synthetic com.yunke.material.PublishMaterialActivity a;

    PublishMaterialActivity$f(com.yunke.material.PublishMaterialActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        com.yunke.material.PublishMaterialActivity.X(this.a, p2.getData());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
