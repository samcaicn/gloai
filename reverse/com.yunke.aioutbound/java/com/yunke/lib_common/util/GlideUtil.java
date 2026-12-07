package com.yunke.lib_common.util;
public final class GlideUtil {
    public static final com.yunke.lib_common.util.GlideUtil INSTANCE;
    private static com.bumptech.glide.request.RequestOptions hOptions;
    private static com.bumptech.glide.request.RequestOptions options;

    static GlideUtil()
    {
        com.yunke.lib_common.util.GlideUtil.INSTANCE = new com.yunke.lib_common.util.GlideUtil();
        com.bumptech.glide.load.engine.DiskCacheStrategy v1_1 = com.bumptech.glide.load.engine.DiskCacheStrategy.ALL;
        com.bumptech.glide.request.RequestOptions v0_6 = ((com.bumptech.glide.request.RequestOptions) ((com.bumptech.glide.request.RequestOptions) ((com.bumptech.glide.request.RequestOptions) new com.bumptech.glide.request.RequestOptions().centerCrop()).error(com.yunke.lib_common.R$mipmap.ic_cover_default)).placeholder(com.yunke.lib_common.R$mipmap.ic_cover_default)).diskCacheStrategy(v1_1);
        v0_6.getClass();
        com.yunke.lib_common.util.GlideUtil.options = ((com.bumptech.glide.request.RequestOptions) v0_6);
        com.bumptech.glide.request.RequestOptions v0_20 = ((com.bumptech.glide.request.RequestOptions) ((com.bumptech.glide.request.RequestOptions) ((com.bumptech.glide.request.RequestOptions) ((com.bumptech.glide.request.RequestOptions) new com.bumptech.glide.request.RequestOptions().centerCrop()).error(com.yunke.lib_common.R$mipmap.ic_default_head)).placeholder(com.yunke.lib_common.R$mipmap.ic_default_head)).transform(new com.bumptech.glide.load.resource.bitmap.CircleCrop())).diskCacheStrategy(v1_1);
        v0_20.getClass();
        com.yunke.lib_common.util.GlideUtil.hOptions = ((com.bumptech.glide.request.RequestOptions) v0_20);
        return;
    }

    private GlideUtil()
    {
        return;
    }

    private final void loadImage(android.content.Context p1, String p2, android.widget.ImageView p3, com.bumptech.glide.request.RequestOptions p4)
    {
        if (p3 != null) {
            com.bumptech.glide.RequestBuilder v0_1 = com.bumptech.glide.Glide.with(p1);
            if ((p2 == 0) || (p2.length() == 0)) {
                p2 = 0;
            }
            v0_1.load(p2).apply(p4).into(p3);
        }
        return;
    }

    public final void loadCircleImage(android.content.Context p2, String p3, android.widget.ImageView p4)
    {
        p2.getClass();
        this.loadImage(p2, p3, p4, com.yunke.lib_common.util.GlideUtil.hOptions);
        return;
    }

    public final void loadImage(android.content.Context p2, String p3, int p4, android.widget.ImageView p5)
    {
        p2.getClass();
        com.bumptech.glide.request.RequestOptions v4_2 = ((com.bumptech.glide.request.RequestOptions) ((com.bumptech.glide.request.RequestOptions) com.yunke.lib_common.util.GlideUtil.options.clone()).error(p4)).placeholder(p4);
        v4_2.getClass();
        this.loadImage(p2, p3, p5, ((com.bumptech.glide.request.RequestOptions) v4_2));
        return;
    }

    public final void loadImage(android.content.Context p2, String p3, android.widget.ImageView p4)
    {
        p2.getClass();
        this.loadImage(p2, p3, p4, com.yunke.lib_common.util.GlideUtil.options);
        return;
    }

    public final void loadImage(android.content.Context p1, String p2, android.widget.ImageView p3, com.yunke.lib_common.util.GlideUtil$LoadBitmapListener p4)
    {
        p1.getClass();
        p4.getClass();
        com.bumptech.glide.Glide.with(p1).asBitmap().load(p2).apply(com.yunke.lib_common.util.GlideUtil.options).into(new com.yunke.lib_common.util.GlideUtil$loadImage$2(p3, p4));
        return;
    }

    public final void loadImageRound(android.content.Context p3, String p4, android.widget.ImageView p5)
    {
        p3.getClass();
        this.loadImageRound(p3, p4, p5, com.yunke.lib_common.BaseApplication.getContext().getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_2));
        return;
    }

    public final void loadImageRound(android.content.Context p7, String p8, android.widget.ImageView p9, int p10)
    {
        p7.getClass();
        this.loadImageRound(p7, p8, p9, com.yunke.lib_common.R$mipmap.ic_cover_default, p10);
        return;
    }

    public final void loadImageRound(android.content.Context p5, String p6, android.widget.ImageView p7, int p8, int p9)
    {
        p5.getClass();
        if (p9 <= null) {
            p9 = 2;
        }
        com.bumptech.glide.load.resource.bitmap.CenterCrop v2_1 = new com.bumptech.glide.load.resource.bitmap.CenterCrop();
        com.bumptech.glide.load.resource.bitmap.RoundedCorners v3_0 = new com.bumptech.glide.load.resource.bitmap.RoundedCorners(com.yunke.lib_common.util.DisplayUtil.dip2px(p5, ((float) p9)));
        com.bumptech.glide.load.engine.DiskCacheStrategy v9_2 = new com.bumptech.glide.load.Transformation[2];
        v9_2[0] = v2_1;
        v9_2[1] = v3_0;
        com.bumptech.glide.request.RequestOptions v8_3 = ((com.bumptech.glide.request.RequestOptions) ((com.bumptech.glide.request.RequestOptions) com.bumptech.glide.request.RequestOptions.bitmapTransform(new com.bumptech.glide.load.MultiTransformation(v9_2)).placeholder(p8)).error(p8)).diskCacheStrategy(com.bumptech.glide.load.engine.DiskCacheStrategy.ALL);
        v8_3.getClass();
        this.loadImage(p5, p6, p7, ((com.bumptech.glide.request.RequestOptions) v8_3));
        return;
    }

    public final void setImageStatus(android.widget.ImageView p1, boolean p2)
    {
        this = new android.graphics.ColorMatrix;
        this();
        if (p2 == null) {
            this.setSaturation(0);
        } else {
            this.setSaturation(1065353216);
        }
        android.graphics.ColorMatrixColorFilter v2_4 = new android.graphics.ColorMatrixColorFilter(this);
        if (p1 != null) {
            p1.setColorFilter(v2_4);
        }
        return;
    }
}
