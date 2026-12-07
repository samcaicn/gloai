package com.yunke.material;
 class PublishIndividualMaterialActivity$b extends com.yunke.net.a {
    final synthetic com.yunke.material.PublishIndividualMaterialActivity a;

    PublishIndividualMaterialActivity$b(com.yunke.material.PublishIndividualMaterialActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        com.yunke.material.PublishIndividualMaterialActivity.P(this.a, p2.getMessage());
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.material.PublishIndividualMaterialActivity.P(this.a, p2);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.material.event.IndividualMaterialCreatedEvent(com.yunke.material.PublishIndividualMaterialActivity.N(this.a).getType()));
        com.yunke.material.PublishIndividualMaterialActivity.Q(this.a);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
