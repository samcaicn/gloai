package com.yunke.versioncontrol.utils;
public class GlideEngine implements com.luck.picture.lib.engine.ImageEngine {

    private GlideEngine()
    {
        return;
    }

    public synthetic GlideEngine(com.yunke.versioncontrol.utils.GlideEngine$1 p1)
    {
        return;
    }

    public static com.yunke.versioncontrol.utils.GlideEngine createGlideEngine()
    {
        return com.yunke.versioncontrol.utils.GlideEngine$InstanceHolder.instance;
    }

    public void loadAlbumCover(android.content.Context p4, String p5, android.widget.ImageView p6)
    {
        if (com.luck.picture.lib.utils.ActivityCompatHelper.assertValidRequest(p4)) {
            com.bumptech.glide.RequestBuilder v4_4 = ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(p4).asBitmap().load(p5).override(180, 180)).sizeMultiplier(1056964608));
            int v5_3 = new com.bumptech.glide.load.resource.bitmap.CenterCrop();
            com.bumptech.glide.load.resource.bitmap.RoundedCorners v0_2 = new com.bumptech.glide.load.resource.bitmap.RoundedCorners(8);
            com.bumptech.glide.load.Transformation[] v1_2 = new com.bumptech.glide.load.Transformation[2];
            v1_2[0] = v5_3;
            v1_2[1] = v0_2;
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) v4_4.transform(v1_2)).placeholder(2131558414)).into(p6);
            return;
        } else {
            return;
        }
    }

    public void loadGridImage(android.content.Context p2, String p3, android.widget.ImageView p4)
    {
        if (com.luck.picture.lib.utils.ActivityCompatHelper.assertValidRequest(p2)) {
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(p2).load(p3).override(200, 200)).centerCrop()).placeholder(2131558414)).into(p4);
            return;
        } else {
            return;
        }
    }

    public void loadImage(android.content.Context p2, android.widget.ImageView p3, String p4, int p5, int p6)
    {
        if (com.luck.picture.lib.utils.ActivityCompatHelper.assertValidRequest(p2)) {
            ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(p2).load(p4).override(p5, p6)).into(p3);
            return;
        } else {
            return;
        }
    }

    public void loadImage(android.content.Context p2, String p3, android.widget.ImageView p4)
    {
        if (com.luck.picture.lib.utils.ActivityCompatHelper.assertValidRequest(p2)) {
            com.bumptech.glide.Glide.with(p2).load(p3).into(p4);
            return;
        } else {
            return;
        }
    }

    public void pauseRequests(android.content.Context p2)
    {
        if (com.luck.picture.lib.utils.ActivityCompatHelper.assertValidRequest(p2)) {
            com.bumptech.glide.Glide.with(p2).pauseRequests();
            return;
        } else {
            return;
        }
    }

    public void resumeRequests(android.content.Context p2)
    {
        if (com.luck.picture.lib.utils.ActivityCompatHelper.assertValidRequest(p2)) {
            com.bumptech.glide.Glide.with(p2).resumeRequests();
            return;
        } else {
            return;
        }
    }
}
