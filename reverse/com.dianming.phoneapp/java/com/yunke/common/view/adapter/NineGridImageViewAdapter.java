package com.yunke.common.view.adapter;
public abstract class NineGridImageViewAdapter {

    public NineGridImageViewAdapter()
    {
        return;
    }

    public final android.widget.ImageView a(android.content.Context p2)
    {
        com.yunke.common.view.MaterialGridImageView v0_1 = new com.yunke.common.view.MaterialGridImageView(p2);
        v0_1.setScaleType(android.widget.ImageView$ScaleType.CENTER_CROP);
        return v0_1;
    }

    public abstract void b(android.content.Context p0, android.widget.ImageView p1, Object p2);

    public abstract void c(android.content.Context p0, int p1, java.util.List p2);
}
