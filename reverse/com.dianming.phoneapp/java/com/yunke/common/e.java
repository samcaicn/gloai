package com.yunke.common;
public class e extends com.bumptech.glide.load.resource.bitmap.i {

    public e()
    {
        return;
    }

    private static android.graphics.Bitmap d(com.bumptech.glide.load.engine.bitmap_recycle.e p5, android.graphics.Bitmap p6)
    {
        if (p6 != 0) {
            int v0_2 = Math.min(p6.getWidth(), p6.getHeight());
            float v6_1 = android.graphics.Bitmap.createBitmap(p6, ((p6.getWidth() - v0_2) / 2), ((p6.getHeight() - v0_2) / 2), v0_2, v0_2);
            android.graphics.Canvas v1_1 = android.graphics.Bitmap$Config.ARGB_8888;
            android.graphics.Bitmap v5_1 = p5.e(v0_2, v0_2, v1_1);
            if (v5_1 == null) {
                v5_1 = android.graphics.Bitmap.createBitmap(v0_2, v0_2, v1_1);
            }
            android.graphics.Canvas v1_3 = new android.graphics.Canvas(v5_1);
            android.graphics.Paint v2_4 = new android.graphics.Paint();
            v2_4.setShader(new android.graphics.BitmapShader(v6_1, android.graphics.Shader$TileMode.CLAMP, android.graphics.Shader$TileMode.CLAMP));
            v2_4.setAntiAlias(1);
            v1_3.drawCircle((((float) v0_2) / 1073741824), (((float) v0_2) / 1073741824), (((float) v0_2) / 1073741824), v2_4);
            return v5_1;
        } else {
            return 0;
        }
    }

    public void b(java.security.MessageDigest p1)
    {
        return;
    }

    protected android.graphics.Bitmap c(com.bumptech.glide.load.engine.bitmap_recycle.e p1, android.graphics.Bitmap p2, int p3, int p4)
    {
        return com.yunke.common.e.d(p1, p2);
    }
}
