package com.yunke.home.view.stickerlibrary;
public abstract class BaseSticker {
    public static final int MODE_MULTIPLE = 2;
    public static final int MODE_NONE = 0;
    public static final int MODE_SINGLE = 1;
    private static final int PADDING = 20;
    private boolean isFocus;
    private float lastScale;
    private android.graphics.Bitmap mDelBitmap;
    private android.graphics.RectF mDelBound;
    private float[] mDstPoints;
    public android.graphics.Matrix mMatrix;
    private android.graphics.PointF mMidPointF;
    protected int mMode;
    private float[] mSrcPoints;
    private android.graphics.Bitmap mStickerBitmap;
    private android.graphics.RectF mStickerBound;
    private float oldX;
    private float oldY;

    public BaseSticker(android.content.Context p11, android.graphics.Bitmap p12)
    {
        this.mStickerBitmap = p12;
        this.mMatrix = new android.graphics.Matrix();
        this.mMidPointF = new android.graphics.PointF();
        int v0_0 = ((float) p12.getWidth());
        float v1_1 = ((float) p12.getWidth());
        float v2_1 = ((float) p12.getHeight());
        float v3_1 = ((float) p12.getHeight());
        float v4_2 = ((float) (p12.getWidth() / 2));
        float v6_2 = ((float) (p12.getHeight() / 2));
        float[] v7_1 = new float[10];
        v7_1[0] = 0;
        v7_1[1] = 0;
        v7_1[2] = v0_0;
        v7_1[3] = 0;
        v7_1[4] = v1_1;
        v7_1[5] = v2_1;
        v7_1[6] = 0;
        v7_1[7] = v3_1;
        v7_1[8] = v4_2;
        v7_1[9] = v6_2;
        this.mSrcPoints = v7_1;
        this.mDstPoints = ((float[]) v7_1.clone());
        this.mStickerBound = new android.graphics.RectF(0, 0, ((float) p12.getWidth()), ((float) p12.getHeight()));
        this.mDelBitmap = android.graphics.BitmapFactory.decodeResource(p11.getResources(), com.yunke.home.R$drawable.icon_delete);
        this.mDelBound = new android.graphics.RectF(((float) (-20 - (this.mDelBitmap.getWidth() / 2))), ((float) (-20 - (this.mDelBitmap.getHeight() / 2))), ((float) ((this.mDelBitmap.getWidth() / 2) + 20)), ((float) ((this.mDelBitmap.getHeight() / 2) + 20)));
        int v11_2 = ((android.view.WindowManager) p11.getSystemService("window"));
        float v12_2 = new android.util.DisplayMetrics();
        v11_2.getDefaultDisplay().getMetrics(v12_2);
        this.translate(((float) ((v12_2.widthPixels / 2) - (this.mStickerBitmap.getWidth() / 2))), ((float) ((v12_2.heightPixels / 2) - (this.mStickerBitmap.getHeight() / 2))));
        this.scale(1061997773, 1061997773);
        return;
    }

    public BaseSticker(android.content.Context p12, android.graphics.Bitmap p13, int p14)
    {
        int v12_6;
        this.mStickerBitmap = p13;
        this.mMatrix = new android.graphics.Matrix();
        this.mMidPointF = new android.graphics.PointF();
        float v0_0 = ((float) p13.getWidth());
        float v1_1 = ((float) p13.getWidth());
        float v2_4 = ((float) p13.getHeight());
        float v3_10 = ((float) p13.getHeight());
        int v5 = 2;
        float v4_11 = ((float) (p13.getWidth() / 2));
        int v6_3 = ((float) (p13.getHeight() / 2));
        float v7_1 = new float[10];
        v7_1[0] = 0;
        v7_1[1] = 0;
        v7_1[2] = v0_0;
        v7_1[3] = 0;
        v7_1[4] = v1_1;
        v7_1[5] = v2_4;
        v7_1[6] = 0;
        v7_1[7] = v3_10;
        v7_1[8] = v4_11;
        v7_1[9] = v6_3;
        this.mSrcPoints = v7_1;
        this.mDstPoints = ((float[]) v7_1.clone());
        this.mStickerBound = new android.graphics.RectF(0, 0, ((float) p13.getWidth()), ((float) p13.getHeight()));
        this.mDelBitmap = android.graphics.BitmapFactory.decodeResource(p12.getResources(), com.yunke.home.R$drawable.icon_delete);
        this.mDelBound = new android.graphics.RectF(((float) (-20 - (this.mDelBitmap.getWidth() / 2))), ((float) (-20 - (this.mDelBitmap.getHeight() / 2))), ((float) ((this.mDelBitmap.getWidth() / 2) + 20)), ((float) ((this.mDelBitmap.getHeight() / 2) + 20)));
        int v12_2 = ((android.view.WindowManager) p12.getSystemService("window"));
        float v2_1 = new android.util.DisplayMetrics();
        v12_2.getDefaultDisplay().getMetrics(v2_1);
        int v12_5 = (v2_1.widthPixels / 3);
        float v3_1 = (v2_1.heightPixels / 3);
        if ((p13.getWidth() <= v12_5) && (p13.getHeight() <= v3_1)) {
            v12_6 = 1056964608;
        } else {
            v12_6 = Math.min((((float) v12_5) / ((float) p13.getWidth())), (((float) v3_1) / ((float) p13.getHeight())));
        }
        float v0_1;
        float v13_6;
        float v3_6 = (((float) p13.getWidth()) * v12_6);
        float v13_3 = (((float) p13.getHeight()) * v12_6);
        if ((p14 < 0) || (p14 > 2)) {
            if (p14 < 5) {
                v5 = 0;
            }
            v0_1 = ((v13_3 / 1073741824) + (((float) v5) * (v13_3 + 1101004800)));
            v13_6 = ((((float) (p14 % 3)) * (1101004800 + v3_6)) + (v3_6 / 1073741824));
        } else {
            v0_1 = (((float) (v2_1.heightPixels / 2)) - (v13_3 / 1073741824));
            v13_6 = ((((float) p14) * (1101004800 + v3_6)) + (v3_6 / 1073741824));
        }
        this.translate(v13_6, v0_1);
        this.scale(v12_6, v12_6);
        return;
    }

    private float calculateRotation(float[] p3, float[] p4)
    {
        return ((float) Math.toDegrees(Math.atan2(((double) (p4[3] - p3[3])), ((double) (p4[2] - p3[2])))));
    }

    private float calculateScale(float[] p10, float[] p11)
    {
        int v9_0 = 2139095039;
        float v0_0 = 1;
        float v4_3 = 2139095039;
        float v6_1 = 2139095039;
        float v3_1 = 1;
        float v5_1 = 1;
        int v2_1 = 0;
        while (v2_1 < p10.length) {
            v4_3 = Math.min(v4_3, p10[v2_1]);
            v3_1 = Math.max(v3_1, p10[v2_1]);
            float v7_2 = (v2_1 + 1);
            v6_1 = Math.min(v6_1, p10[v7_2]);
            v5_1 = Math.max(v5_1, p10[v7_2]);
            v2_1 += 2;
        }
        float v3_0 = (v3_1 - v4_3);
        float v5_0 = (v5_1 - v6_1);
        float v10_1 = 2139095039;
        int v2_0 = 0;
        float v1_0 = 1;
        while (v2_0 < p11.length) {
            v9_0 = Math.min(v9_0, p11[v2_0]);
            v0_0 = Math.max(v0_0, p11[v2_0]);
            float v4_4 = (v2_0 + 1);
            v10_1 = Math.min(v10_1, p11[v4_4]);
            v1_0 = Math.max(v1_0, p11[v4_4]);
            v2_0 += 2;
        }
        return ((((v0_0 - v9_0) / v3_0) + ((v1_0 - v10_1) / v5_0)) / 1073741824);
    }

    private void updatePoints()
    {
        this.mMatrix.mapPoints(this.mDstPoints, this.mSrcPoints);
        float v3_1 = this.mDstPoints;
        this.mMidPointF.set(v3_1[8], v3_1[9]);
        return;
    }

    public android.graphics.Bitmap getBitmap()
    {
        return this.mStickerBitmap;
    }

    public android.graphics.RectF getDelBitmapBound()
    {
        return this.mDelBound;
    }

    public float getLastScale()
    {
        return this.lastScale;
    }

    public android.graphics.Matrix getMatrix()
    {
        return this.mMatrix;
    }

    public float getOldX()
    {
        return this.oldX;
    }

    public float getOldY()
    {
        return this.oldY;
    }

    public android.graphics.RectF getStickerBitmapBound()
    {
        return this.mStickerBound;
    }

    public android.graphics.RectF getmDelBound()
    {
        return this.mDelBound;
    }

    public float[] getmDstPoints()
    {
        return this.mDstPoints;
    }

    public android.graphics.PointF getmMidPointF()
    {
        return this.mMidPointF;
    }

    public float[] getmSrcPoints()
    {
        return this.mSrcPoints;
    }

    public android.graphics.RectF getmStickerBound()
    {
        return this.mStickerBound;
    }

    public boolean isFocus()
    {
        return this.isFocus;
    }

    public void onDraw(android.graphics.Canvas p14, android.graphics.Paint p15)
    {
        p14.drawBitmap(this.mStickerBitmap, this.mMatrix, p15);
        android.graphics.Bitmap v2_10 = new StringBuilder();
        v2_10.append("paster_get2--111111} ");
        v2_10.append(this.mMatrix);
        float v3_0 = new Object[0];
        timber.log.Timber.d(v2_10.toString(), v3_0);
        if (this.isFocus) {
            android.graphics.Bitmap v2_3 = this.mDstPoints;
            int v8 = 1101004800;
            p14.drawLine((v2_3[0] - 1101004800), (v2_3[1] - 1101004800), (v2_3[2] + 1101004800), (v2_3[3] - 1101004800), p15);
            android.graphics.Canvas v1_2 = this.mDstPoints;
            p14.drawLine((v1_2[2] + v8), (v1_2[3] - v8), (v1_2[4] + 1101004800), (v1_2[5] + 1101004800), p15);
            android.graphics.Canvas v1_5 = this.mDstPoints;
            p14.drawLine((v1_5[4] + v8), (v1_5[5] + v8), (v1_5[6] - 1101004800), (v1_5[7] + 1101004800), p15);
            android.graphics.Canvas v1_8 = this.mDstPoints;
            p14.drawLine((v1_8[6] - v8), (v1_8[7] + v8), (v1_8[0] - 1101004800), (v1_8[1] - 1101004800), p15);
            android.graphics.Bitmap v2_15 = this.mDelBitmap;
            p14.drawBitmap(v2_15, ((this.mDstPoints[0] - ((float) (v2_15.getWidth() / 2))) - 1101004800), ((this.mDstPoints[1] - ((float) (this.mDelBitmap.getHeight() / 2))) - 1101004800), p15);
        }
        return;
    }

    public abstract synthetic void onTouch(android.view.MotionEvent p0);

    public void restoreFromSave(com.yunke.home.model.SaveStickerBean p3)
    {
        if (p3 != null) {
            com.yunke.home.view.stickerlibrary.b.a();
            this.mMidPointF = com.yunke.home.view.stickerlibrary.a.a(p3.getmMidPointF());
            this.mDelBound = new android.graphics.RectF(p3.getmDelBound());
            this.mSrcPoints = p3.getmSrcPoints();
            this.mDstPoints = p3.getmDstPoints();
            this.mStickerBound = new android.graphics.RectF(p3.getmStickerBound());
            this.updatePoints();
        }
        return;
    }

    public void rotate(float p4)
    {
        float v1_0 = this.mMidPointF;
        this.mMatrix.postRotate(p4, v1_0.x, v1_0.y);
        this.updatePoints();
        return;
    }

    public void scale(float p4, float p5)
    {
        this.lastScale = p4;
        float v1_0 = this.mMidPointF;
        this.mMatrix.postScale(p4, p5, v1_0.x, v1_0.y);
        this.updatePoints();
        return;
    }

    public void setFocus(boolean p1)
    {
        this.isFocus = p1;
        return;
    }

    public void setOldX(float p1)
    {
        this.oldX = p1;
        return;
    }

    public void setOldY(float p1)
    {
        this.oldY = p1;
        return;
    }

    public void setmDelBitmap(android.graphics.Bitmap p1)
    {
        this.mDelBitmap = p1;
        return;
    }

    public void setmStickerBitmap(android.graphics.Bitmap p1)
    {
        this.mStickerBitmap = p1;
        return;
    }

    public void translate(float p2, float p3)
    {
        this.oldX = p2;
        this.oldY = p3;
        this.mMatrix.postTranslate(p2, p3);
        this.updatePoints();
        return;
    }
}
