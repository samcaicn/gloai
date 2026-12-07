package com.yunke.material.card;
 class MaterialWindowCard$d implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.common.net.entity.material.MaterialEntity a;
    final synthetic com.yunke.material.card.MaterialWindowCard b;

    MaterialWindowCard$d(com.yunke.material.card.MaterialWindowCard p1, com.yunke.common.net.entity.material.MaterialEntity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(String p1)
    {
        return;
    }

    public void b(java.util.ArrayList p4)
    {
        String v0_2;
        com.yunke.helper.a0.n().p().c0(0);
        int v4_3 = this.a.getType();
        if (!com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK.equals(com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(((com.yunke.common.net.entity.material.MaterialEntity) this.b.a).getType()))) {
            v0_2 = this.a.getContent();
        } else {
            v0_2 = this.a.getLinkUrl();
        }
        com.yunke.helper.task.m4.g4(v4_3, v0_2, i3.d.b(this.a.getFileUrl(), this.a.getRemark()));
        return;
    }
}
