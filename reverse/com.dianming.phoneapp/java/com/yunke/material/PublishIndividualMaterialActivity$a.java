package com.yunke.material;
 class PublishIndividualMaterialActivity$a extends com.yunke.net.a {
    final synthetic com.yunke.material.PublishIndividualMaterialActivity a;

    PublishIndividualMaterialActivity$a(com.yunke.material.PublishIndividualMaterialActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        com.yunke.material.PublishIndividualMaterialActivity.O(this.a, p2.getData());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
