package com.yunke.common.util;
public final class GlideUtils$loadBitmap$1 extends com.bumptech.glide.request.target.e {
    final synthetic kotlin.jvm.functions.Function1 d;

    GlideUtils$loadBitmap$1(kotlin.jvm.functions.Function1 p1)
    {
        this.d = p1;
        return;
    }

    public void a(android.graphics.Bitmap p1, com.bumptech.glide.request.transition.f p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "resource");
        this.d.invoke(p1);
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
