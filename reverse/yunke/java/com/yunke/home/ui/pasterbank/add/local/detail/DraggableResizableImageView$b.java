package com.yunke.home.ui.pasterbank.add.local.detail;
public final class DraggableResizableImageView$b extends com.bumptech.glide.request.target.CustomTarget {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView a;

    public DraggableResizableImageView$b(com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView p1)
    {
        this.a = p1;
        return;
    }

    public void onLoadCleared(android.graphics.drawable.Drawable p1)
    {
        return;
    }

    public void onResourceReady(android.graphics.Bitmap p1, com.bumptech.glide.request.transition.Transition p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "resource");
        com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.d(this.a, p1);
        this.a.invalidate();
        return;
    }

    public bridge synthetic void onResourceReady(Object p1, com.bumptech.glide.request.transition.Transition p2)
    {
        this.onResourceReady(((android.graphics.Bitmap) p1), p2);
        return;
    }
}
