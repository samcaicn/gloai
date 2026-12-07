package com.yunke.material.card;
 class MaterialWindowCard$b implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.common.net.entity.material.MaterialEntity a;
    final synthetic com.yunke.material.card.MaterialWindowCard b;

    MaterialWindowCard$b(com.yunke.material.card.MaterialWindowCard p1, com.yunke.common.net.entity.material.MaterialEntity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(String p1)
    {
        return;
    }

    public void b(java.util.ArrayList p3)
    {
        String v0_2;
        int v3_1 = this.a.getType();
        if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.material.MaterialEntity) this.b.a).getType()))) {
            v0_2 = this.a.getContent();
        } else {
            v0_2 = this.a.getLinkUrl();
        }
        com.yunke.helper.task.m4.f4(v3_1, v0_2);
        return;
    }
}
