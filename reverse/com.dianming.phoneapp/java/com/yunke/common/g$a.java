package com.yunke.common;
 class g$a extends com.bumptech.glide.request.target.j {
    final synthetic com.luck.picture.lib.listener.OnImageCompleteCallback k;
    final synthetic com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView l;
    final synthetic android.widget.ImageView m;
    final synthetic com.yunke.common.g n;

    g$a(com.yunke.common.g p1, android.widget.ImageView p2, com.luck.picture.lib.listener.OnImageCompleteCallback p3, com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView p4, android.widget.ImageView p5)
    {
        this.n = p1;
        this.k = p3;
        this.l = p4;
        this.m = p5;
        super(p2);
        return;
    }

    public void h(android.graphics.drawable.Drawable p1)
    {
        super.h(p1);
        com.luck.picture.lib.listener.OnImageCompleteCallback v1_1 = this.k;
        if (v1_1 != null) {
            v1_1.onShowLoading();
        }
        return;
    }

    public void n(android.graphics.drawable.Drawable p1)
    {
        super.n(p1);
        com.luck.picture.lib.listener.OnImageCompleteCallback v1_1 = this.k;
        if (v1_1 != null) {
            v1_1.onHideLoading();
        }
        return;
    }

    protected bridge synthetic void u(Object p1)
    {
        this.w(((android.graphics.Bitmap) p1));
        return;
    }

    protected void w(android.graphics.Bitmap p6)
    {
        android.widget.ImageView v0_0 = this.k;
        if (v0_0 != null) {
            v0_0.onHideLoading();
        }
        if (p6 != null) {
            int v4_0;
            android.widget.ImageView v0_10 = com.luck.picture.lib.tools.MediaUtils.isLongImg(p6.getWidth(), p6.getHeight());
            android.graphics.PointF v2_0 = 8;
            if (v0_10 == null) {
                v4_0 = 8;
            } else {
                v4_0 = 0;
            }
            this.l.setVisibility(v4_0);
            if (v0_10 == null) {
                v2_0 = 0;
            }
            this.m.setVisibility(v2_0);
            if (v0_10 == null) {
                this.m.setImageBitmap(p6);
            } else {
                this.l.setQuickScaleEnabled(1);
                this.l.setZoomEnabled(1);
                this.l.setPanEnabled(1);
                this.l.setDoubleTapZoomDuration(100);
                this.l.setMinimumScaleType(2);
                this.l.setDoubleTapZoomDpi(2);
                this.l.setImage(com.luck.picture.lib.widget.longimage.ImageSource.bitmap(p6), new com.luck.picture.lib.widget.longimage.ImageViewState(0, new android.graphics.PointF(0, 0), 0));
                return;
            }
        }
        return;
    }
}
