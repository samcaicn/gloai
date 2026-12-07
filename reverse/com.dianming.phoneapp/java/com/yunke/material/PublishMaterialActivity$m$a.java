package com.yunke.material;
 class PublishMaterialActivity$m$a implements android.view.View$OnClickListener {
    final synthetic int a;
    final synthetic com.yunke.material.PublishMaterialActivity$m b;

    PublishMaterialActivity$m$a(com.yunke.material.PublishMaterialActivity$m p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p2)
    {
        this.b.c.remove(this.a);
        this.b.e.G.remove(this.a);
        this.b.notifyDataSetChanged();
        return;
    }
}
