package com.yunke.material;
 class PublishMaterialActivity$k extends com.yunke.net.a {
    final synthetic com.yunke.material.PublishMaterialActivity a;

    PublishMaterialActivity$k(com.yunke.material.PublishMaterialActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        com.yunke.material.PublishMaterialActivity.U(this.a, p2.getMessage());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p1)
    {
        com.yunke.material.PublishMaterialActivity.V(this.a);
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.material.PublishMaterialActivity.U(this.a, p2);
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
