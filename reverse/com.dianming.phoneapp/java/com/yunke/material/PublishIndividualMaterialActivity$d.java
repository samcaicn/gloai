package com.yunke.material;
 class PublishIndividualMaterialActivity$d implements com.hjq.permissions.e {
    final synthetic com.yunke.material.PublishIndividualMaterialActivity a;

    PublishIndividualMaterialActivity$d(com.yunke.material.PublishIndividualMaterialActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        super.a(p14, p15);
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(this.a, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.material.PublishIndividualMaterialActivity$d$a(this, p14))).P();
        return;
    }

    public void b(java.util.List p1, boolean p2)
    {
        com.yunke.material.PublishIndividualMaterialActivity.S(this.a);
        return;
    }
}
