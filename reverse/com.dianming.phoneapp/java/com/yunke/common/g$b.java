package com.yunke.common;
 class g$b extends com.bumptech.glide.request.target.j {
    final synthetic com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView k;
    final synthetic android.widget.ImageView l;
    final synthetic com.yunke.common.g m;

    g$b(com.yunke.common.g p1, android.widget.ImageView p2, com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView p3, android.widget.ImageView p4)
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

    protected void w(android.graphics.Bitmap p6)
    {
        if (p6 != null) {
            int v4_0;
            android.widget.ImageView v0_9 = com.luck.picture.lib.tools.MediaUtils.isLongImg(p6.getWidth(), p6.getHeight());
            android.graphics.PointF v2_0 = 8;
            if (v0_9 == null) {
                v4_0 = 8;
            } else {
                v4_0 = 0;
            }
            this.k.setVisibility(v4_0);
            if (v0_9 == null) {
                v2_0 = 0;
            }
            this.l.setVisibility(v2_0);
            if (v0_9 == null) {
                this.l.setImageBitmap(p6);
            } else {
                this.k.setQuickScaleEnabled(1);
                this.k.setZoomEnabled(1);
                this.k.setPanEnabled(1);
                this.k.setDoubleTapZoomDuration(100);
                this.k.setMinimumScaleType(2);
                this.k.setDoubleTapZoomDpi(2);
                this.k.setImage(com.luck.picture.lib.widget.longimage.ImageSource.bitmap(p6), new com.luck.picture.lib.widget.longimage.ImageViewState(0, new android.graphics.PointF(0, 0), 0));
                return;
            }
        }
        return;
    }
}
