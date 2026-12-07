package com.yunke.common;
 class g$c extends com.bumptech.glide.request.target.c {
    final synthetic android.content.Context k;
    final synthetic android.widget.ImageView l;
    final synthetic com.yunke.common.g m;

    g$c(com.yunke.common.g p1, android.widget.ImageView p2, android.content.Context p3, android.widget.ImageView p4)
    {
        this.m = p1;
        this.k = p3;
        this.l = p4;
        super(p2);
        return;
    }

    protected bridge synthetic void u(Object p1)
    {
        this.w(((android.graphics.Bitmap) p1));
        return;
    }

    protected void w(android.graphics.Bitmap p2)
    {
        androidx.core.graphics.drawable.RoundedBitmapDrawable v2_1 = androidx.core.graphics.drawable.RoundedBitmapDrawableFactory.create(this.k.getResources(), p2);
        v2_1.setCornerRadius(1090519040);
        this.l.setImageDrawable(v2_1);
        return;
    }
}
