package com.yunke.lib_common.util;
public final class GlideUtil$loadImage$2 extends com.bumptech.glide.request.target.SimpleTarget {
    final synthetic android.widget.ImageView $imageView;
    final synthetic com.yunke.lib_common.util.GlideUtil$LoadBitmapListener $listener;

    public GlideUtil$loadImage$2(android.widget.ImageView p1, com.yunke.lib_common.util.GlideUtil$LoadBitmapListener p2)
    {
        this.$imageView = p1;
        this.$listener = p2;
        return;
    }

    public void onResourceReady(android.graphics.Bitmap p1, com.bumptech.glide.request.transition.Transition p2)
    {
        p1.getClass();
        p2 = this.$imageView;
        if (p2 != null) {
            p2.setImageBitmap(p1);
        }
        this.$listener.loadBitmap(p1);
        return;
    }

    public bridge synthetic void onResourceReady(Object p1, com.bumptech.glide.request.transition.Transition p2)
    {
        this.onResourceReady(((android.graphics.Bitmap) p1), p2);
        return;
    }
}
