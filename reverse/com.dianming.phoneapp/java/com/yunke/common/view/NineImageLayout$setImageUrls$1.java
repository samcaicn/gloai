package com.yunke.common.view;
public final class NineImageLayout$setImageUrls$1 extends com.bumptech.glide.request.target.e {
    final synthetic android.widget.ImageView d;

    NineImageLayout$setImageUrls$1(android.widget.ImageView p1)
    {
        this.d = p1;
        return;
    }

    public void a(android.graphics.Bitmap p1, com.bumptech.glide.request.transition.f p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "resource");
        p1.getWidth();
        p1.getHeight();
        this.d.setImageBitmap(p1);
        return;
    }

    public void j(android.graphics.drawable.Drawable p1)
    {
        return;
    }

    public bridge synthetic void k(Object p1, com.bumptech.glide.request.transition.f p2)
    {
        this.a(((android.graphics.Bitmap) p1), p2);
        return;
    }
}
