package com.yunke.home.view.stickerlibrary;
public class c {
    public static volatile com.yunke.home.view.stickerlibrary.c b;
    public java.util.List a;

    public c()
    {
        this.a = new java.util.ArrayList();
        return;
    }

    public static com.yunke.home.view.stickerlibrary.c d()
    {
        if (com.yunke.home.view.stickerlibrary.c.b == null) {
            if (com.yunke.home.view.stickerlibrary.c.b == null) {
                com.yunke.home.view.stickerlibrary.c.b = new com.yunke.home.view.stickerlibrary.c();
            }
        }
        return com.yunke.home.view.stickerlibrary.c.b;
    }

    public void a(com.yunke.home.view.stickerlibrary.Sticker p1)
    {
        this.a.add(p1);
        return;
    }

    public void b()
    {
        int v1 = 0;
        while (v1 < this.a.size()) {
            ((com.yunke.home.view.stickerlibrary.Sticker) this.a.get(v1)).setFocus(0);
            v1++;
        }
        return;
    }

    public com.yunke.home.view.stickerlibrary.Sticker c(float p8, float p9)
    {
        float[] v1 = new float[2];
        float[] v0_1 = new float[2];
        v0_1[0] = p8;
        v0_1[1] = p9;
        int v9_1 = (this.a.size() - 1);
        while (v9_1 >= 0) {
            com.yunke.home.view.stickerlibrary.Sticker v3_2 = ((com.yunke.home.view.stickerlibrary.Sticker) this.a.get(v9_1));
            boolean v4_1 = new android.graphics.Matrix();
            v3_2.getMatrix().invert(v4_1);
            v4_1.mapPoints(v1, v0_1);
            if (!v3_2.getDelBitmapBound().contains(v1[0], v1[1])) {
                v9_1--;
            } else {
                return v3_2;
            }
        }
        return 0;
    }

    public java.util.List e()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1_0 = this.a;
        if ((v1_0 != 0) && (v1_0.size() != 0)) {
            int v2 = 0;
            while (v2 < this.a.size()) {
                String v3_3 = ((com.yunke.home.view.stickerlibrary.Sticker) this.a.get(v2));
                if (v3_3 == null) {
                    break;
                }
                com.yunke.home.model.SaveStickerBean v4_1 = new StringBuilder();
                v4_1.append("paster_get2--333333} ");
                v4_1.append(v3_3.getMatrix());
                float v5_2 = new Object[0];
                timber.log.Timber.d(v4_1.toString(), v5_2);
                com.yunke.home.model.SaveStickerBean v4_4 = new com.yunke.home.model.SaveStickerBean();
                v4_4.setLastScale(v3_3.getLastScale());
                v4_4.setmMatrix(v3_3.getMatrix());
                v4_4.setFocus(v3_3.isFocus());
                v4_4.setmMode(v3_3.mMode);
                v4_4.setmSrcPoints(v3_3.getmSrcPoints());
                v4_4.setmDstPoints(v3_3.getmDstPoints());
                v4_4.setmStickerBound(v3_3.getmStickerBound());
                v4_4.setmDelBound(v3_3.getmDelBound());
                v4_4.setmMidPointF(v3_3.getmMidPointF());
                v4_4.setmLastSinglePoint(v3_3.getmLastSinglePoint());
                v4_4.setmLastDistanceVector(v3_3.getmLastDistanceVector());
                v4_4.setmDistanceVector(v3_3.getmDistanceVector());
                v4_4.setmLastDistance(v3_3.getmLastDistance());
                v4_4.setmFirstPoint(v3_3.getmFirstPoint());
                v4_4.setmSecondPoint(v3_3.getmSecondPoint());
                v4_4.setOldX(v3_3.getOldX());
                v4_4.setOldY(v3_3.getOldY());
                v4_4.setUrl(v3_3.getUrl());
                v0_1.add(v4_4);
                v2++;
            }
        }
        return v0_1;
    }

    public com.yunke.home.view.stickerlibrary.Sticker f(float p8, float p9)
    {
        float[] v1 = new float[2];
        float[] v0_1 = new float[2];
        v0_1[0] = p8;
        v0_1[1] = p9;
        int v9_1 = (this.a.size() - 1);
        while (v9_1 >= 0) {
            com.yunke.home.view.stickerlibrary.Sticker v3_2 = ((com.yunke.home.view.stickerlibrary.Sticker) this.a.get(v9_1));
            boolean v4_1 = new android.graphics.Matrix();
            v3_2.getMatrix().invert(v4_1);
            v4_1.mapPoints(v1, v0_1);
            if (!v3_2.getStickerBitmapBound().contains(v1[0], v1[1])) {
                v9_1--;
            } else {
                return v3_2;
            }
        }
        return 0;
    }

    public java.util.List g()
    {
        return this.a;
    }

    public void h()
    {
        int v0 = 0;
        while (v0 < this.a.size()) {
            android.graphics.Bitmap v1_3 = ((com.yunke.home.view.stickerlibrary.Sticker) this.a.get(v0)).getBitmap();
            if ((v1_3 != null) && (v1_3.isRecycled())) {
                v1_3.recycle();
            }
            v0++;
        }
        this.a.clear();
        return;
    }

    public void i(com.yunke.home.view.stickerlibrary.Sticker p3)
    {
        android.graphics.Bitmap v0 = p3.getBitmap();
        if ((v0 != null) && (v0.isRecycled())) {
            v0.recycle();
        }
        this.a.remove(p3);
        return;
    }

    public void j(com.yunke.home.view.stickerlibrary.Sticker p5)
    {
        int v1 = 0;
        while (v1 < this.a.size()) {
            com.yunke.home.view.stickerlibrary.Sticker v2_0 = ((com.yunke.home.view.stickerlibrary.Sticker) this.a.get(v1));
            if (v2_0 != p5) {
                v2_0.setFocus(0);
            } else {
                v2_0.setFocus(1);
            }
            v1++;
        }
        return;
    }
}
