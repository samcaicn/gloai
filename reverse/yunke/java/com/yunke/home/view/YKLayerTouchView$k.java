package com.yunke.home.view;
public class YKLayerTouchView$k {
    public final int A;
    public android.graphics.RectF B;
    public android.graphics.RectF C;
    public android.graphics.RectF D;
    public android.graphics.RectF E;
    public android.graphics.RectF F;
    public android.graphics.RectF G;
    public int H;
    public int I;
    public float J;
    public float K;
    public float L;
    public float M;
    public final synthetic com.yunke.home.view.YKLayerTouchView N;
    public int a;
    public int b;
    public com.LanSongSDK.box.LSOCamLayer c;
    public android.graphics.Rect d;
    public android.graphics.RectF e;
    public android.graphics.Rect f;
    public android.graphics.RectF g;
    public android.graphics.RectF h;
    public android.graphics.RectF i;
    public android.graphics.RectF j;
    public android.graphics.RectF k;
    public android.graphics.RectF l;
    public android.graphics.RectF m;
    public android.graphics.Matrix n;
    public float o;
    public final android.graphics.Paint p;
    public float q;
    public android.graphics.Paint r;
    public android.graphics.Paint s;
    public android.graphics.Paint t;
    public android.graphics.RectF u;
    public float v;
    public float w;
    public final int x;
    public final int y;
    public final int z;

    public YKLayerTouchView$k(com.yunke.home.view.YKLayerTouchView p5, android.content.Context p6, int p7, int p8)
    {
        this.N = p5;
        this.a = 0;
        this.b = 0;
        this.o = 0;
        android.graphics.Paint v2_1 = new android.graphics.Paint();
        this.p = v2_1;
        this.r = new android.graphics.Paint();
        this.s = new android.graphics.Paint();
        this.t = new android.graphics.Paint();
        this.u = new android.graphics.RectF();
        this.J = 0;
        this.K = 0;
        this.H = p7;
        this.I = p8;
        this.x = a3.b.a(p6, 5);
        this.y = a3.b.a(p6, 4);
        this.z = 0;
        this.A = a3.b.a(p6, 23);
        v2_1.setColor(-1);
        v2_1.setStyle(android.graphics.Paint$Style.STROKE);
        v2_1.setAntiAlias(1);
        v2_1.setStrokeWidth(1082130432);
        int v0_3 = new android.graphics.Paint();
        this.r = v0_3;
        v0_3.setColor(-16711936);
        this.r.setAlpha(120);
        this.s.setColor(-1);
        this.s.setTextSize(((float) a3.b.a(p6, 11)));
        this.s.setAntiAlias(1);
        this.s.setTextAlign(android.graphics.Paint$Align.LEFT);
        this.t.setColor(-16777216);
        this.t.setAntiAlias(1);
        this.t.setAlpha(91);
        this.t.setStyle(android.graphics.Paint$Style.FILL);
        if (p5.a == null) {
            p5.a = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_layer_delete);
        }
        if (p5.b == null) {
            p5.b = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_layer_zoom);
        }
        if (p5.c == null) {
            p5.c = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_shoot_no_matting);
        }
        if (p5.d == null) {
            p5.d = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_layer_matting_on);
        }
        if (p5.e == null) {
            p5.e = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_layer_matting_off);
        }
        if (p5.f == null) {
            p5.f = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_switch_box);
        }
        if (p5.g == null) {
            p5.g = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.ic_fullscreen_white);
        }
        this.b = p5.f.getWidth();
        this.a = p5.f.getHeight();
        return;
    }

    public final void a()
    {
        android.graphics.RectF v2_1 = this.m;
        v2_1.left = (v2_1.left - 1073741824);
        v2_1.right = (v2_1.right + 1073741824);
        v2_1.top = (v2_1.top - 1073741824);
        v2_1.bottom = (v2_1.bottom + 1073741824);
        return;
    }

    public void b(android.graphics.Canvas p6)
    {
        p6.save();
        p6.rotate(this.o, this.m.centerX(), this.m.centerY());
        if (com.yunke.home.view.YKLayerTouchView.f(this.N)) {
            p6.drawRect(this.m, this.p);
            p6.save();
            android.graphics.Bitmap v0_10 = this.j;
            p6.clipRect(v0_10.left, (v0_10.top + ((float) this.x)), v0_10.right, v0_10.bottom);
            android.graphics.Rect v1_6 = this.x;
            p6.drawRoundRect(this.j, ((float) v1_6), ((float) v1_6), this.t);
            p6.restore();
            android.graphics.Bitmap v0_13 = this.m;
            p6.drawCircle(v0_13.left, v0_13.centerY(), 1090519040, com.yunke.home.view.YKLayerTouchView.e(this.N));
            p6.drawCircle(this.m.centerX(), (this.m.top - 1073741824), 1090519040, com.yunke.home.view.YKLayerTouchView.e(this.N));
            android.graphics.Bitmap v0_17 = this.m;
            p6.drawCircle(v0_17.right, v0_17.centerY(), 1090519040, com.yunke.home.view.YKLayerTouchView.e(this.N));
            p6.drawCircle(this.m.centerX(), (this.m.bottom - 1073741824), 1090519040, com.yunke.home.view.YKLayerTouchView.e(this.N));
            p6.drawBitmap(this.N.a, this.f, this.g, 0);
            p6.drawBitmap(this.N.g, this.f, this.l, 0);
            if (!com.yunke.home.view.YKLayerTouchView.a(this.N)) {
                p6.drawBitmap(this.N.e, this.f, this.u, 0);
                p6.drawText("抠绿关闭", this.v, this.w, this.s);
            } else {
                p6.drawBitmap(this.N.d, this.f, this.u, 0);
                p6.drawText("抠绿开启", this.v, this.w, this.s);
            }
            if (com.yunke.home.view.YKLayerTouchView.b(this.N)) {
                p6.drawBitmap(this.N.f, 0, this.k, 0);
            }
            p6.drawBitmap(this.N.b, this.f, this.h, 0);
        }
        p6.restore();
        return;
    }

    public void c(com.LanSongSDK.box.LSOCamLayer p10, android.view.View p11)
    {
        this.c = p10;
        float v0_29 = this.N.k(p10);
        this.d = new android.graphics.Rect(0, 0, ((int) v0_29.width), ((int) v0_29.height));
        float v1_9 = ((int) v0_29.width);
        float v2_12 = ((int) v0_29.height);
        int v3_2 = ((int) v0_29.x);
        float v5_6 = ((int) v0_29.y);
        this.e = new android.graphics.RectF(((float) v3_2), ((float) v5_6), ((float) (v3_2 + v1_9)), ((float) (v5_6 + v2_12)));
        int v3_6 = new android.graphics.Matrix();
        this.n = v3_6;
        float v5_9 = this.e;
        v3_6.postTranslate(v5_9.left, v5_9.top);
        float v0_33 = this.e;
        this.n.postScale((((float) v1_9) / ((float) ((int) v0_29.width))), (((float) v2_12) / ((float) ((int) v0_29.height))), v0_33.left, v0_33.top);
        this.q = ((float) p11.getWidth());
        com.yunke.home.view.YKLayerTouchView.H = 1;
        this.m = new android.graphics.RectF(this.e);
        this.a();
        this.f = new android.graphics.Rect(0, 0, this.N.a.getWidth(), this.N.a.getHeight());
        float v1_28 = this.m;
        float v2_24 = v1_28.left;
        float v1_29 = v1_28.top;
        this.g = new android.graphics.RectF((v2_24 - 1112014848), (v1_29 - 1112014848), (v2_24 + 1112014848), (v1_29 + 1112014848));
        float v1_31 = this.m;
        float v2_26 = v1_31.right;
        float v1_32 = v1_31.top;
        this.l = new android.graphics.RectF((v2_26 - 1112014848), (v1_32 - 1112014848), (v2_26 + 1112014848), (v1_32 + 1112014848));
        float v1_34 = this.m;
        float v2_28 = v1_34.right;
        float v1_35 = v1_34.bottom;
        this.h = new android.graphics.RectF((v2_28 - 1112014848), (v1_35 - 1112014848), (v2_28 + 1112014848), (v1_35 + 1112014848));
        float v1_2 = this.m;
        float v2_1 = v1_2.left;
        float v1_3 = v1_2.bottom;
        this.i = new android.graphics.RectF((v2_1 - 1112014848), (v1_3 - 1112014848), ((v2_1 + 1112014848) + 1077936128), ((v1_3 + 1112014848) + 1077936128));
        p11.getContext();
        float v0_7 = this.A;
        android.graphics.Matrix v11_4 = this.y;
        float v1_13 = ((((((float) v0_7) + Math.max(this.s.measureText("抠绿开启"), this.s.measureText("抠绿关闭"))) + ((float) (v11_4 * 2))) + ((float) this.z)) / 1073741824);
        float v4_1 = this.m;
        this.j = new android.graphics.RectF((this.m.centerX() - v1_13), (v4_1.top - ((float) this.x)), (v4_1.centerX() + v1_13), (this.m.top + ((float) (v0_7 + v11_4))));
        float v0_11 = this.m;
        float v0_15 = this.m;
        this.k = new android.graphics.RectF((v0_11.left + ((v0_11.width() - ((float) this.b)) / 1073741824)), (v0_15.bottom - ((float) this.a)), (v0_15.left + ((v0_15.width() + ((float) this.b)) / 1073741824)), this.m.bottom);
        this.B = new android.graphics.RectF(this.h);
        this.C = new android.graphics.RectF(this.g);
        this.D = new android.graphics.RectF(this.i);
        this.E = new android.graphics.RectF(this.j);
        this.F = new android.graphics.RectF(this.k);
        this.G = new android.graphics.RectF(this.l);
        this.h();
        float v10_1 = p10.getRotation();
        this.o = v10_1;
        this.n.postRotate(v10_1, this.e.centerX(), this.e.centerY());
        this.e();
        return;
    }

    public void d()
    {
        this.J = 0;
        return;
    }

    public final void e()
    {
        this.f(this.B, this.e.centerX(), this.e.centerY(), this.o);
        this.f(this.C, this.e.centerX(), this.e.centerY(), this.o);
        this.f(this.G, this.e.centerX(), this.e.centerY(), this.o);
        this.f(this.D, this.e.centerX(), this.e.centerY(), this.o);
        this.f(this.E, this.e.centerX(), this.e.centerY(), this.o);
        this.f(this.F, this.e.centerX(), this.e.centerY(), this.o);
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

    public final void h()
    {
        float v1_0 = this.j;
        int v2_2 = (v1_0.left + ((float) this.y));
        float v0_8 = ((float) this.A);
        float v3_3 = (v2_2 + v0_8);
        float v4_1 = ((v1_0.top + (((float) this.x) / 1073741824)) + (((v1_0.height() - v0_8) + (((float) this.y) / 1073741824)) / 1073741824));
        this.u.set(v2_2, v4_1, v3_3, (v0_8 + v4_1));
        this.v = (v3_3 + ((float) this.z));
        this.w = ((this.j.centerY() + (((float) this.x) / 1073741824)) + (this.s.getTextSize() / 1077936128));
        return;
    }

    public void i(float p6, float p7)
    {
        com.lansosdk.box.LSOLayerRender v6_4 = ((float) Math.sqrt(((double) (((p6 - this.e.centerX()) * (p6 - this.e.centerX())) + ((p7 - this.e.centerY()) * (p7 - this.e.centerY()))))));
        if (this.J == 0) {
            this.J = v6_4;
            this.K = v6_4;
            this.L = this.c.getScaleWidth();
            this.M = this.c.getScaleHeight();
        }
        android.graphics.RectF v7_8 = (v6_4 / this.K);
        float v1_2 = (this.e.width() * v7_8);
        float v2_0 = this.q;
        if (((v1_2 / v2_0) >= 1045220557) && ((v1_2 / v2_0) <= 1073322394)) {
            this.K = v6_4;
            float v1_5 = this.J;
            if (v1_5 != 0) {
                com.lansosdk.box.LSOLayerRender v6_6 = (v6_4 / v1_5);
                if ((this.c != null) && (com.yunke.home.view.YKLayerTouchView.c(this.N) != null)) {
                    this.c.setScaledValue((this.L * v6_6), (this.M * v6_6));
                    com.yunke.home.view.YKLayerTouchView.c(this.N).forceRenderOnlyWindows();
                }
            }
            this.n.postScale(v7_8, v7_8, this.e.centerX(), this.e.centerY());
            this.g(this.e, v7_8);
            this.m.set(this.e);
            this.a();
            this.k();
            this.e();
            return;
        } else {
            return;
        }
    }

    public void j(float p3, float p4)
    {
        this.n.postTranslate(p3, p4);
        this.e.offset(p3, p4);
        this.m.offset(p3, p4);
        this.g.offset(p3, p4);
        this.l.offset(p3, p4);
        this.h.offset(p3, p4);
        this.i.offset(p3, p4);
        this.j.offset(p3, p4);
        this.k.offset(p3, p4);
        this.B.offset(p3, p4);
        this.C.offset(p3, p4);
        this.D.offset(p3, p4);
        this.E.offset(p3, p4);
        this.F.offset(p3, p4);
        this.G.offset(p3, p4);
        com.LanSongSDK.box.LSOCamLayer v3_1 = this.e;
        float v4_2 = (v3_1.left + (v3_1.width() / 1073741824));
        com.LanSongSDK.box.LSOCamLayer v3_4 = this.e;
        float v1_0 = v3_4.top;
        com.LanSongSDK.box.LSOCamLayer v3_5 = v3_4.height();
        com.LanSongSDK.box.LSOCamLayer v3_7 = this.c;
        if (v3_7 != null) {
            this.N.y(v3_7, v4_2, (v1_0 + (v3_5 / 1073741824)));
        }
        this.h();
        return;
    }

    public final void k()
    {
        float v1_0 = this.m;
        this.h.offsetTo((v1_0.right - 1112014848), (v1_0.bottom - 1112014848));
        float v1_40 = this.m;
        this.g.offsetTo((v1_40.left - 1112014848), (v1_40.top - 1112014848));
        float v1_17 = this.m;
        this.l.offsetTo((v1_17.right - 1112014848), (v1_17.top - 1112014848));
        float v1_20 = this.m;
        this.i.offsetTo((v1_20.left - 1112014848), (v1_20.bottom - 1112014848));
        float v1_26 = this.A;
        android.graphics.RectF v0_10 = this.y;
        float v2_18 = (((((float) v1_26) + Math.max(this.s.measureText("抠绿开启"), this.s.measureText("抠绿关闭"))) + ((float) (v0_10 * 2))) + ((float) this.z));
        android.graphics.RectF v0_11 = ((float) (v1_26 + v0_10));
        this.j.offsetTo((this.m.centerX() - (v2_18 / 1073741824)), (this.m.top - ((float) this.x)));
        float v1_31 = this.j;
        v1_31.right = (v1_31.left + v2_18);
        v1_31.bottom = (v1_31.top + v0_11);
        float v1_32 = this.m;
        this.k.offsetTo((v1_32.left + ((v1_32.width() - ((float) this.b)) / 1073741824)), (this.m.bottom - ((float) this.a)));
        float v1_39 = this.m;
        this.B.offsetTo((v1_39.right - 1112014848), (v1_39.bottom - 1112014848));
        float v1_43 = this.m;
        this.C.offsetTo((v1_43.left - 1112014848), (v1_43.top - 1112014848));
        float v1_1 = this.m;
        this.G.offsetTo((v1_1.right - 1112014848), (v1_1.top - 1112014848));
        float v1_4 = this.m;
        this.D.offsetTo((v1_4.left - 1112014848), (v1_4.bottom - 1112014848));
        this.E.set(this.j);
        this.h();
        float v1_9 = this.m;
        this.F.offsetTo((v1_9.left + ((v1_9.width() - ((float) this.b)) / 1073741824)), (this.m.bottom - ((float) this.a)));
        return;
    }

    public void l(float p4)
    {
        if ((this.c != null) && (com.yunke.home.view.YKLayerTouchView.c(this.N) != null)) {
            com.lansosdk.box.LSOLayerRender v0_8 = this.c;
            v0_8.setRotation((v0_8.getRotation() + p4));
            com.yunke.home.view.YKLayerTouchView.c(this.N).forceRenderOnlyWindows();
        }
        this.o = (this.o + p4);
        this.n.postRotate(p4, this.e.centerX(), this.e.centerY());
        this.e();
        return;
    }

    public boolean m(float p8, float p9, float p10, float p11)
    {
        float v8_2 = this.e.centerX();
        float v9_10 = this.e.centerY();
        float v0_2 = this.B.centerX();
        float v1_0 = this.B.centerY();
        float v0_0 = (v0_2 - v8_2);
        float v1_1 = (v1_0 - v9_10);
        int v10_3 = ((p10 + v0_2) - v8_2);
        float v11_2 = ((p11 + v1_0) - v9_10);
        float v8_6 = ((float) Math.sqrt(((double) ((v0_0 * v0_0) + (v1_1 * v1_1)))));
        float v9_9 = ((float) Math.sqrt(((double) ((v10_3 * v10_3) + (v11_2 * v11_2)))));
        double v2_3 = (v9_9 / v8_6);
        com.lansosdk.box.LSOLayerRender v3_2 = (this.e.width() * v2_3);
        float v4_0 = this.q;
        if (((v3_2 / v4_0) >= 1045220557) && ((v3_2 / v4_0) <= 1073322394)) {
            if ((this.c != null) && (com.yunke.home.view.YKLayerTouchView.c(this.N) != null)) {
                com.lansosdk.box.LSOLayerRender v3_8 = this.c;
                v3_8.setScaledValue((v3_8.getScaleWidth() * v2_3), (this.c.getScaleHeight() * v2_3));
                com.yunke.home.view.YKLayerTouchView.c(this.N).forceRenderOnlyWindows();
            }
            this.n.postScale(v2_3, v2_3, this.e.centerX(), this.e.centerY());
            this.g(this.e, v2_3);
        }
        this.m.set(this.e);
        this.a();
        this.k();
        float v8_8 = ((double) (((v0_0 * v10_3) + (v1_1 * v11_2)) / (v8_6 * v9_9)));
        if ((v8_8 <= 4607182418800017408) && (v8_8 >= -4616189618054758400)) {
            float v9_2;
            float v8_10 = Math.toDegrees(Math.acos(v8_8));
            if (((v0_0 * v11_2) - (v10_3 * v1_1)) <= 0) {
                v9_2 = -1;
            } else {
                v9_2 = 1;
            }
            this.l((((float) v9_2) * ((float) v8_10)));
            return 1;
        } else {
            return 0;
        }
    }
}
