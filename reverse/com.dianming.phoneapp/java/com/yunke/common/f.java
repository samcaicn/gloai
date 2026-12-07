package com.yunke.common;
public class f extends com.bumptech.glide.load.resource.bitmap.i {
    private android.graphics.Paint c;
    private float d;

    public f(android.content.Context p1, int p2, int p3)
    {
        this.d = (android.content.res.Resources.getSystem().getDisplayMetrics().density * ((float) p2));
        android.graphics.Paint v1_0 = new android.graphics.Paint();
        this.c = v1_0;
        v1_0.setDither(1);
        this.c.setAntiAlias(1);
        this.c.setColor(p3);
        this.c.setStyle(android.graphics.Paint$Style.STROKE);
        this.c.setStrokeWidth(this.d);
        return;
    }

    private android.graphics.Bitmap d(com.bumptech.glide.load.engine.bitmap_recycle.e p7, android.graphics.Bitmap p8)
    {
        if (p8 != 0) {
            android.graphics.Paint v0_1 = ((int) (((float) Math.min(p8.getWidth(), p8.getHeight())) - (this.d / 1073741824)));
            float v8_1 = android.graphics.Bitmap.createBitmap(p8, ((p8.getWidth() - v0_1) / 2), ((p8.getHeight() - v0_1) / 2), v0_1, v0_1);
            android.graphics.Canvas v1_4 = android.graphics.Bitmap$Config.ARGB_8888;
            android.graphics.Bitmap v7_1 = p7.e(v0_1, v0_1, v1_4);
            if (v7_1 == null) {
                v7_1 = android.graphics.Bitmap.createBitmap(v0_1, v0_1, v1_4);
            }
            android.graphics.Canvas v1_6 = new android.graphics.Canvas(v7_1);
            float v3_4 = new android.graphics.Paint();
            v3_4.setShader(new android.graphics.BitmapShader(v8_1, android.graphics.Shader$TileMode.CLAMP, android.graphics.Shader$TileMode.CLAMP));
            v3_4.setAntiAlias(1);
            float v8_4 = (((float) v0_1) / 1073741824);
            v1_6.drawCircle(v8_4, v8_4, v8_4, v3_4);
            android.graphics.Paint v0_3 = this.c;
            if (v0_3 != null) {
                v1_6.drawCircle(v8_4, v8_4, (v8_4 - (this.d / 1073741824)), v0_3);
            }
            return v7_1;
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
        return this.d(p1, p2);
    }
}
