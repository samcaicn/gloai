package com.yunke.home.view;
public class LiveLayerTouchView$i {
    public com.LanSongSDK.box.LSOCamLayer a;
    public android.graphics.Rect b;
    public android.graphics.RectF c;
    public android.graphics.Rect d;
    public android.graphics.RectF e;
    public android.graphics.RectF f;
    public android.graphics.RectF g;
    public android.graphics.RectF h;
    public android.graphics.RectF i;
    public android.graphics.Matrix j;
    public float k;
    public final android.graphics.Paint l;
    public float m;
    public android.graphics.Paint n;
    public android.graphics.RectF o;
    public android.graphics.RectF p;
    public android.graphics.RectF q;
    public android.graphics.RectF r;
    public int s;
    public int t;
    public float u;
    public float v;
    public float w;
    public float x;
    public final synthetic com.yunke.home.view.LiveLayerTouchView y;

    public LiveLayerTouchView$i(com.yunke.home.view.LiveLayerTouchView p2, android.content.Context p3, int p4, int p5)
    {
        this.y = p2;
        this.k = 0;
        android.graphics.Paint v3_4 = new android.graphics.Paint();
        this.l = v3_4;
        this.n = new android.graphics.Paint();
        this.u = 0;
        this.v = 0;
        this.s = p4;
        this.t = p5;
        v3_4.setColor(-1);
        v3_4.setStyle(android.graphics.Paint$Style.STROKE);
        v3_4.setAntiAlias(1);
        v3_4.setStrokeWidth(1082130432);
        v3_4.setFilterBitmap(1);
        android.graphics.Paint v3_1 = new android.graphics.Paint();
        this.n = v3_1;
        v3_1.setColor(-16711936);
        this.n.setAlpha(120);
        this.n.setAntiAlias(1);
        return;
    }

    public final void a()
    {
        android.graphics.RectF v2_1 = this.i;
        v2_1.left = (v2_1.left - 1073741824);
        v2_1.right = (v2_1.right + 1073741824);
        v2_1.top = (v2_1.top - 1073741824);
        v2_1.bottom = (v2_1.bottom + 1073741824);
        return;
    }

    public void b(android.graphics.Canvas p6)
    {
        p6.save();
        p6.rotate(this.k, this.i.centerX(), this.i.centerY());
        if (com.yunke.home.view.LiveLayerTouchView.d(this.y)) {
            p6.drawRect(this.i, this.l);
            android.graphics.Paint v0_3 = this.i;
            p6.drawCircle(v0_3.left, v0_3.centerY(), 1090519040, com.yunke.home.view.LiveLayerTouchView.c(this.y));
            p6.drawCircle(this.i.centerX(), (this.i.top - 1073741824), 1090519040, com.yunke.home.view.LiveLayerTouchView.c(this.y));
            android.graphics.Paint v0_7 = this.i;
            p6.drawCircle(v0_7.right, v0_7.centerY(), 1090519040, com.yunke.home.view.LiveLayerTouchView.c(this.y));
            p6.drawCircle(this.i.centerX(), (this.i.bottom - 1073741824), 1090519040, com.yunke.home.view.LiveLayerTouchView.c(this.y));
            android.graphics.Paint v0_12 = this.y.a;
            if ((v0_12 != null) && (!v0_12.isRecycled())) {
                android.graphics.Paint v0_15 = this.y.b;
                if ((v0_15 != null) && (!v0_15.isRecycled())) {
                    android.graphics.Paint v0_18 = this.y.c;
                    if ((v0_18 != null) && (!v0_18.isRecycled())) {
                        android.graphics.Paint v0_21 = this.y.d;
                        if ((v0_21 != null) && (!v0_21.isRecycled())) {
                            android.graphics.Paint v0_24 = new android.graphics.Paint(3);
                            v0_24.setAntiAlias(1);
                            v0_24.setFilterBitmap(1);
                            v0_24.setDither(1);
                            p6.drawBitmap(this.y.a, this.d, this.e, v0_24);
                            p6.drawBitmap(this.y.b, this.d, this.f, v0_24);
                            p6.drawBitmap(this.y.c, this.d, this.g, v0_24);
                            p6.drawBitmap(this.y.d, this.d, this.h, v0_24);
                        }
                    }
                }
            }
        }
        p6.restore();
        return;
    }

    public void c(com.LanSongSDK.box.LSOCamLayer p10, android.view.View p11)
    {
        this.a = p10;
        float v0_11 = this.y.j(p10);
        this.b = new android.graphics.Rect(0, 0, ((int) v0_11.width), ((int) v0_11.height));
        float v1_5 = ((int) v0_11.width);
        int v2_1 = ((int) v0_11.height);
        float v3_2 = ((int) v0_11.x);
        float v5_1 = ((int) v0_11.y);
        this.c = new android.graphics.RectF(((float) v3_2), ((float) v5_1), ((float) (v3_2 + v1_5)), ((float) (v5_1 + v2_1)));
        float v3_6 = new android.graphics.Matrix();
        this.j = v3_6;
        float v5_4 = this.c;
        v3_6.postTranslate(v5_4.left, v5_4.top);
        float v0_15 = this.c;
        this.j.postScale((((float) v1_5) / ((float) ((int) v0_11.width))), (((float) v2_1) / ((float) ((int) v0_11.height))), v0_15.left, v0_15.top);
        this.m = ((float) p11.getWidth());
        com.yunke.home.view.LiveLayerTouchView.u = 1;
        this.i = new android.graphics.RectF(this.c);
        this.a();
        this.d = new android.graphics.Rect(0, 0, this.y.a.getWidth(), this.y.a.getHeight());
        float v0_21 = this.i;
        float v1_14 = v0_21.left;
        float v0_22 = v0_21.top;
        this.e = new android.graphics.RectF((v1_14 - 1112014848), (v0_22 - 1112014848), (v1_14 + 1112014848), (v0_22 + 1112014848));
        float v0_24 = this.i;
        float v1_16 = v0_24.right;
        float v0_25 = v0_24.top;
        this.f = new android.graphics.RectF((v1_16 - 1112014848), (v0_25 - 1112014848), (v1_16 + 1112014848), (v0_25 + 1112014848));
        float v0_27 = this.i;
        float v1_18 = v0_27.left;
        float v0_28 = v0_27.bottom;
        this.g = new android.graphics.RectF((v1_18 - 1112014848), (v0_28 - 1112014848), (v1_18 + 1112014848), (v0_28 + 1112014848));
        float v0_2 = this.i;
        float v1_2 = v0_2.right;
        float v0_3 = v0_2.bottom;
        this.h = new android.graphics.RectF((v1_2 - 1112014848), (v0_3 - 1112014848), (v1_2 + 1112014848), (v0_3 + 1112014848));
        this.p = new android.graphics.RectF(this.e);
        this.o = new android.graphics.RectF(this.f);
        this.q = new android.graphics.RectF(this.g);
        this.r = new android.graphics.RectF(this.h);
        float v10_1 = p10.getRotation();
        this.k = v10_1;
        this.j.postRotate(v10_1, this.c.centerX(), this.c.centerY());
        this.e();
        return;
    }

    public void d()
    {
        this.u = 0;
        return;
    }

    public final void e()
    {
        this.f(this.p, this.c.centerX(), this.c.centerY(), this.k);
        this.f(this.o, this.c.centerX(), this.c.centerY(), this.k);
        this.f(this.q, this.c.centerX(), this.c.centerY(), this.k);
        this.f(this.r, this.c.centerX(), this.c.centerY(), this.k);
        return;
    }

    public void f(android.graphics.RectF p6, float p7, float p8, float p9)
    {
        this = p6.centerX();
        float v0 = p6.centerY();
        float v9_1 = ((float) Math.sin(Math.toRadians(((double) p9))));
        float v1_2 = ((float) Math.cos(Math.toRadians(((double) p9))));
        float v2_0 = (this - p7);
        float v3_1 = (v0 - p8);
        p6.offset((((p7 + (v2_0 * v1_2)) - (v3_1 * v9_1)) - this), (((p8 + (v3_1 * v1_2)) + (v2_0 * v9_1)) - v0));
        return;
    }

    public void g(android.graphics.RectF p3, float p4)
    {
        float v2_0 = p3.width();
        float v0 = p3.height();
        float v1_2 = (((p4 * v2_0) - v2_0) / 1073741824);
        float v4_1 = (((p4 * v0) - v0) / 1073741824);
        p3.left = (p3.left - v1_2);
        p3.top = (p3.top - v4_1);
        p3.right = (p3.right + v1_2);
        p3.bottom = (p3.bottom + v4_1);
        return;
    }

    public void h(float p6, float p7)
    {
        com.lansosdk.box.LSOLayerRender v6_4 = ((float) Math.sqrt(((double) (((p6 - this.c.centerX()) * (p6 - this.c.centerX())) + ((p7 - this.c.centerY()) * (p7 - this.c.centerY()))))));
        if (this.u == 0) {
            this.u = v6_4;
            this.v = v6_4;
            this.w = this.a.getScaleWidth();
            this.x = this.a.getScaleHeight();
        }
        android.graphics.RectF v7_8 = (v6_4 / this.v);
        float v1_2 = (this.c.width() * v7_8);
        float v2_0 = this.m;
        if (((v1_2 / v2_0) >= 1036831949) && ((v1_2 / v2_0) <= 1073322394)) {
            this.v = v6_4;
            float v1_5 = this.u;
            if (v1_5 != 0) {
                com.lansosdk.box.LSOLayerRender v6_6 = (v6_4 / v1_5);
                if ((this.a != null) && (com.yunke.home.view.LiveLayerTouchView.a(this.y) != null)) {
                    this.a.setScaledValue((this.w * v6_6), (this.x * v6_6));
                    com.yunke.home.view.LiveLayerTouchView.a(this.y).forceRenderOnlyWindows();
                }
            }
            this.j.postScale(v7_8, v7_8, this.c.centerX(), this.c.centerY());
            this.g(this.c, v7_8);
            this.i.set(this.c);
            this.a();
            this.j();
            this.e();
            return;
        } else {
            return;
        }
    }

    public void i(float p3, float p4)
    {
        this.j.postTranslate(p3, p4);
        this.c.offset(p3, p4);
        this.i.offset(p3, p4);
        this.e.offset(p3, p4);
        this.f.offset(p3, p4);
        this.g.offset(p3, p4);
        this.h.offset(p3, p4);
        this.p.offset(p3, p4);
        this.o.offset(p3, p4);
        this.q.offset(p3, p4);
        this.r.offset(p3, p4);
        com.LanSongSDK.box.LSOCamLayer v3_1 = this.c;
        float v4_2 = (v3_1.left + (v3_1.width() / 1073741824));
        com.LanSongSDK.box.LSOCamLayer v3_4 = this.c;
        float v1_0 = v3_4.top;
        com.LanSongSDK.box.LSOCamLayer v3_5 = v3_4.height();
        com.LanSongSDK.box.LSOCamLayer v3_7 = this.a;
        if (v3_7 != null) {
            this.y.v(v3_7, v4_2, (v1_0 + (v3_5 / 1073741824)));
        }
        return;
    }

    public final void j()
    {
        float v1_0 = this.i;
        this.e.offsetTo((v1_0.left - 1112014848), (v1_0.top - 1112014848));
        float v1_22 = this.i;
        this.f.offsetTo((v1_22.right - 1112014848), (v1_22.top - 1112014848));
        float v1_3 = this.i;
        this.g.offsetTo((v1_3.left - 1112014848), (v1_3.bottom - 1112014848));
        float v1_6 = this.i;
        this.h.offsetTo((v1_6.right - 1112014848), (v1_6.bottom - 1112014848));
        float v1_9 = this.i;
        this.p.offsetTo((v1_9.left - 1112014848), (v1_9.top - 1112014848));
        float v1_12 = this.i;
        this.o.offsetTo((v1_12.right - 1112014848), (v1_12.top - 1112014848));
        float v1_15 = this.i;
        this.q.offsetTo((v1_15.left - 1112014848), (v1_15.bottom - 1112014848));
        float v4_1 = this.i;
        this.r.offsetTo((v4_1.right - 1112014848), (v4_1.bottom - 1112014848));
        return;
    }

    public void k(float p4)
    {
        if ((this.a != null) && (com.yunke.home.view.LiveLayerTouchView.a(this.y) != null)) {
            com.lansosdk.box.LSOLayerRender v0_8 = this.a;
            v0_8.setRotation((v0_8.getRotation() + p4));
            com.yunke.home.view.LiveLayerTouchView.a(this.y).forceRenderOnlyWindows();
        }
        this.k = (this.k + p4);
        this.j.postRotate(p4, this.c.centerX(), this.c.centerY());
        this.e();
        return;
    }

    public void l(float p5, float p6, float p7, float p8)
    {
        android.graphics.RectF v5_2 = this.c.centerX();
        float v6_5 = this.c.centerY();
        float v0_4 = this.o.centerX();
        float v1_0 = this.o.centerY();
        float v0_0 = (v0_4 - v5_2);
        float v1_1 = (v1_0 - v6_5);
        android.graphics.RectF v7_2 = ((p7 + v0_4) - v5_2);
        float v8_2 = ((p8 + v1_0) - v6_5);
        android.graphics.RectF v5_8 = ((double) (((v0_0 * v7_2) + (v1_1 * v8_2)) / (((float) Math.sqrt(((double) ((v0_0 * v0_0) + (v1_1 * v1_1))))) * ((float) Math.sqrt(((double) ((v7_2 * v7_2) + (v8_2 * v8_2))))))));
        if ((v5_8 <= 4607182418800017408) && (v5_8 >= -4616189618054758400)) {
            float v6_8;
            android.graphics.RectF v5_10 = Math.toDegrees(Math.acos(v5_8));
            if (((v0_0 * v8_2) - (v7_2 * v1_1)) <= 0) {
                v6_8 = -1;
            } else {
                v6_8 = 1;
            }
            float v6_10 = (((float) v6_8) * ((float) v5_10));
            this.i.set(this.c);
            this.a();
            this.j();
            this.k(v6_10);
        }
        return;
    }

    public void m(float p3, float p4, float p5, float p6)
    {
        com.lansosdk.box.LSOLayerRender v3_1 = this.c.centerX();
        android.graphics.RectF v4_5 = this.c.centerY();
        int v0_5 = this.r.centerX();
        float v1_0 = this.r.centerY();
        android.graphics.RectF v4_4 = (((float) Math.sqrt(((double) ((((p5 + v0_5) - v3_1) * ((p5 + v0_5) - v3_1)) + (((p6 + v1_0) - v4_5) * ((p6 + v1_0) - v4_5)))))) / ((float) Math.sqrt(((double) (((v0_5 - v3_1) * (v0_5 - v3_1)) + ((v1_0 - v4_5) * (v1_0 - v4_5)))))));
        com.lansosdk.box.LSOLayerRender v3_7 = (this.c.width() * v4_4);
        float v5_5 = this.m;
        if (((v3_7 / v5_5) >= 1036831949) && ((v3_7 / v5_5) <= 1073322394)) {
            if ((this.a != null) && (com.yunke.home.view.LiveLayerTouchView.a(this.y) != null)) {
                com.lansosdk.box.LSOLayerRender v3_13 = this.a;
                v3_13.setScaledValue((v3_13.getScaleWidth() * v4_4), (this.a.getScaleHeight() * v4_4));
                com.yunke.home.view.LiveLayerTouchView.a(this.y).forceRenderOnlyWindows();
            }
            this.j.postScale(v4_4, v4_4, this.c.centerX(), this.c.centerY());
            this.g(this.c, v4_4);
        }
        this.i.set(this.c);
        this.a();
        this.j();
        this.e();
        return;
    }
}
