package com.yunke.material;
 class PublishMaterialActivity$a implements com.hjq.permissions.e {
    final synthetic com.yunke.material.PublishMaterialActivity a;

    PublishMaterialActivity$a(com.yunke.material.PublishMaterialActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        super.a(p14, p15);
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(this.a, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.material.PublishMaterialActivity$a$a(this, p14))).P();
        return;
    }

    public void b(java.util.List p1, boolean p2)
    {
        com.yunke.material.PublishMaterialActivity.Y(this.a);
        return;
    }
}
