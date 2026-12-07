package com.yunke.material;
 class PublishMaterialActivity$m$c implements android.view.View$OnClickListener {
    final synthetic int a;
    final synthetic com.yunke.material.PublishMaterialActivity$m b;

    PublishMaterialActivity$m$c(com.yunke.material.PublishMaterialActivity$m p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p3)
    {
        android.content.Intent v3_1 = new android.content.Intent(this.b.e, com.yunke.material.LookPhotoActivity);
        v3_1.putExtra("extra_look_photo", this.b.c);
        v3_1.putExtra("extra_current_position", this.a);
        this.b.e.startActivityForResult(v3_1, 0);
        return;
    }
}
