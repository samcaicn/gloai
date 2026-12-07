package com.yunke.material.card;
 class MaterialWindowCard$a implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.common.net.entity.material.MaterialEntity a;
    final synthetic com.yunke.material.card.MaterialWindowCard b;

    MaterialWindowCard$a(com.yunke.material.card.MaterialWindowCard p1, com.yunke.common.net.entity.material.MaterialEntity p2)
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
        com.yunke.helper.task.m4.E4(this.a.getImagePath(), this.a.getTitle(), this.a.getRemark(), this.a.getLinkUrl());
        return;
    }
}
