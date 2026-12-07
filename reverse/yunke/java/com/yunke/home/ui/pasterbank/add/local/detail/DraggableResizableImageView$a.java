package com.yunke.home.ui.pasterbank.add.local.detail;
public final class DraggableResizableImageView$a extends android.view.ScaleGestureDetector$SimpleOnScaleGestureListener {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView a;

    public DraggableResizableImageView$a(com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView p1)
    {
        this.a = p1;
        return;
    }

    public boolean onScale(android.view.ScaleGestureDetector p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "detector");
        float v0_3 = this.a;
        com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.e(v0_3, (com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.c(v0_3) * p4.getScaleFactor()));
        com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView v4_9 = this.a;
        com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.e(v4_9, kotlin.ranges.a.k(com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.c(v4_9), 1056964608, 1084227584));
        com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView v4_4 = (com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.b(this.a).width() * com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.c(this.a));
        float v0_9 = (com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.b(this.a).height() * com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.c(this.a));
        com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.b(this.a).right = (com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.b(this.a).left + v4_4);
        com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.b(this.a).bottom = (com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.b(this.a).top + v0_9);
        com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView.a(this.a);
        this.a.invalidate();
        return 1;
    }
}
