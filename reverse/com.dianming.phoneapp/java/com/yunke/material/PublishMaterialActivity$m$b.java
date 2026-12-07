package com.yunke.material;
 class PublishMaterialActivity$m$b implements android.view.View$OnClickListener {
    final synthetic int a;
    final synthetic com.yunke.material.PublishMaterialActivity$m b;

    PublishMaterialActivity$m$b(com.yunke.material.PublishMaterialActivity$m p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.hjq.permissions.g0.a0(this.b.e).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.material.PublishMaterialActivity$m$b$a(this));
        return;
    }
}
