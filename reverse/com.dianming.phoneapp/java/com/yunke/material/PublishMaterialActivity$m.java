package com.yunke.material;
 class PublishMaterialActivity$m extends android.widget.BaseAdapter {
    private final android.app.Activity a;
    private final com.yunke.common.net.entity.MaterialTypeEnum b;
    java.util.ArrayList c;
    private final android.graphics.BitmapFactory$Options d;
    final synthetic com.yunke.material.PublishMaterialActivity e;

    public PublishMaterialActivity$m(com.yunke.material.PublishMaterialActivity p1, android.app.Activity p2, com.yunke.common.net.entity.MaterialTypeEnum p3)
    {
        this.e = p1;
        this.b = p3;
        this.a = p2;
        this.c = new java.util.ArrayList();
        android.graphics.BitmapFactory$Options v1_4 = new android.graphics.BitmapFactory$Options();
        this.d = v1_4;
        v1_4.inSampleSize = 4;
        v1_4.inPreferredConfig = android.graphics.Bitmap$Config.RGB_565;
        return;
    }

    static bridge synthetic android.app.Activity a(com.yunke.material.PublishMaterialActivity$m p0)
    {
        return p0.a;
    }

    static bridge synthetic com.yunke.common.net.entity.MaterialTypeEnum b(com.yunke.material.PublishMaterialActivity$m p0)
    {
        return p0.b;
    }

    public java.util.ArrayList c()
    {
        return this.c;
    }

    public void d(java.util.List p2)
    {
        this.c.clear();
        this.c.addAll(p2);
        this.notifyDataSetChanged();
        return;
    }

    public int getCount()
    {
        if (this.c.size() < 9) {
            return (this.c.size() + 1);
        } else {
            return this.c.size();
        }
    }

    public Object getItem(int p1)
    {
        return 0;
    }

    public long getItemId(int p3)
    {
        return ((long) p3);
    }

    public android.view.View getView(int p3, android.view.View p4, android.view.ViewGroup p5)
    {
        android.widget.RelativeLayout v4_3 = ((android.widget.RelativeLayout) android.view.LayoutInflater.from(p5.getContext()).inflate(com.yunke.helper.material.R$layout.item_publish_topic, 0));
        android.widget.ImageView v5_2 = ((android.widget.ImageView) v4_3.findViewById(com.yunke.helper.material.R$id.iv_src));
        com.yunke.material.PublishMaterialActivity$m$c v0_2 = ((android.widget.ImageView) v4_3.findViewById(com.yunke.helper.material.R$id.iv_delete));
        v0_2.setOnClickListener(new com.yunke.material.PublishMaterialActivity$m$a(this, p3));
        if (p3 != this.c.size()) {
            v0_2.setVisibility(0);
            v5_2.setImageBitmap(android.graphics.BitmapFactory.decodeFile(((String) this.c.get(p3)), this.d));
            v5_2.setOnClickListener(new com.yunke.material.PublishMaterialActivity$m$c(this, p3));
            return v4_3;
        } else {
            v0_2.setVisibility(8);
            v5_2.setBackgroundResource(com.yunke.helper.material.R$drawable.icon_image_add);
            v5_2.setOnClickListener(new com.yunke.material.PublishMaterialActivity$m$b(this, p3));
            return v4_3;
        }
    }
}
