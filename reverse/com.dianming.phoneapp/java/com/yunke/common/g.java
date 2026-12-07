package com.yunke.common;
public class g implements com.luck.picture.lib.engine.ImageEngine {
    private static com.yunke.common.g a;

    private g()
    {
        return;
    }

    public static com.yunke.common.g a()
    {
        if (com.yunke.common.g.a == null) {
            if (com.yunke.common.g.a == null) {
                com.yunke.common.g.a = new com.yunke.common.g();
            }
        }
        return com.yunke.common.g.a;
    }

    public void loadAsGifImage(android.content.Context p1, String p2, android.widget.ImageView p3)
    {
        com.bumptech.glide.b.F(p1).x().y1(p2).p1(p3);
        return;
    }

    public void loadFolderImage(android.content.Context p3, String p4, android.widget.ImageView p5)
    {
        ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p3).u().y1(p4).w0(180, 180)).i()).H0(1056964608)).V0(new com.bumptech.glide.request.i().x0(com.yunke.enterprise.R$drawable.picture_image_placeholder)).m1(new com.yunke.common.g$c(this, p5, p3, p5));
        return;
    }

    public void loadGridImage(android.content.Context p2, String p3, android.widget.ImageView p4)
    {
        ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p2).O(p3).w0(200, 200)).i()).V0(new com.bumptech.glide.request.i().x0(com.yunke.enterprise.R$drawable.picture_image_placeholder)).p1(p4);
        return;
    }

    public void loadImage(android.content.Context p1, String p2, android.widget.ImageView p3)
    {
        com.bumptech.glide.b.F(p1).O(p2).p1(p3);
        return;
    }

    public void loadImage(android.content.Context p1, String p2, android.widget.ImageView p3, com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView p4)
    {
        com.bumptech.glide.b.F(p1).u().y1(p2).m1(new com.yunke.common.g$b(this, p3, p4, p3));
        return;
    }

    public void loadImage(android.content.Context p7, String p8, android.widget.ImageView p9, com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView p10, com.luck.picture.lib.listener.OnImageCompleteCallback p11)
    {
        com.bumptech.glide.b.F(p7).u().y1(p8).m1(new com.yunke.common.g$a(this, p9, p11, p10, p9));
        return;
    }
}
