package com.yunke.home.view.layer;
public class PasterLayerTouchView$j {
    public final int A;
    public android.graphics.Paint B;
    public android.graphics.RectF C;
    public android.graphics.RectF D;
    public android.graphics.RectF E;
    public android.graphics.RectF F;
    public android.graphics.RectF G;
    public android.graphics.RectF H;
    public android.graphics.RectF I;
    public android.graphics.RectF J;
    public int K;
    public int L;
    public float M;
    public float N;
    public float O;
    public float P;
    public final synthetic com.yunke.home.view.layer.PasterLayerTouchView Q;
    public int a;
    public int b;
    public int c;
    public int d;
    public com.LanSongSDK.box.LSOCamLayer e;
    public android.graphics.Rect f;
    public android.graphics.RectF g;
    public android.graphics.Rect h;
    public android.graphics.RectF i;
    public android.graphics.RectF j;
    public android.graphics.RectF k;
    public android.graphics.RectF l;
    public android.graphics.RectF m;
    public android.graphics.RectF n;
    public android.graphics.RectF o;
    public android.graphics.RectF p;
    public android.graphics.RectF q;
    public android.graphics.Matrix r;
    public float s;
    public android.graphics.Paint t;
    public final android.graphics.Paint u;
    public float v;
    public final android.graphics.Paint w;
    public final int x;
    public final int y;
    public final int z;

    public PasterLayerTouchView$j(com.yunke.home.view.layer.PasterLayerTouchView p5, android.content.Context p6, int p7, int p8)
    {
        this.Q = p5;
        this.a = 0;
        this.b = 0;
        this.c = 14;
        this.d = 14;
        this.s = 0;
        this.t = new android.graphics.Paint();
        int v1_3 = new android.graphics.Paint();
        this.u = v1_3;
        android.graphics.Paint v2_1 = new android.graphics.Paint();
        this.w = v2_1;
        this.B = new android.graphics.Paint();
        this.M = 0;
        this.N = 0;
        this.K = p7;
        this.L = p8;
        this.x = a3.b.a(p6, 34);
        this.y = a3.b.a(p6, 127);
        this.z = a3.b.a(p6, 5);
        this.A = a3.b.a(p6, 5);
        v1_3.setColor(-65536);
        v1_3.setStyle(android.graphics.Paint$Style.STROKE);
        v1_3.setAntiAlias(1);
        v1_3.setStrokeWidth(1082130432);
        int v0_4 = new android.graphics.Paint();
        this.t = v0_4;
        v0_4.setColor(-65536);
        this.t.setAlpha(120);
        int v7_26 = new android.graphics.Paint();
        this.B = v7_26;
        v7_26.setColor(-16711936);
        this.B.setAlpha(120);
        v2_1.setColor(-16777216);
        v2_1.setAlpha(153);
        v2_1.setAntiAlias(1);
        if (p5.a == null) {
            p5.a = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_layer_remove);
        }
        if (p5.b == null) {
            p5.b = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_layer_zoom);
        }
        if (p5.c == null) {
            p5.c = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_shoot_no_matting);
        }
        if (p5.d == null) {
            p5.d = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_shoot_matting);
        }
        if (p5.e == null) {
            p5.e = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_switch_box);
        }
        if (p5.f == null) {
            p5.f = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_layer_rotation_left);
        }
        if (p5.g == null) {
            p5.g = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_layer_rotation_right);
        }
        if (p5.h == null) {
            p5.h = android.graphics.BitmapFactory.decodeResource(p6.getResources(), com.yunke.lansong.R$drawable.icon_layer_rotation_bottom);
        }
        this.b = p5.e.getWidth();
        this.a = p5.e.getHeight();
        this.c = p5.f.getWidth();
        this.d = a3.b.a(p6, 15);
        return;
    }

    public final void a()
    {
        android.graphics.RectF v2_1 = this.q;
        v2_1.left = (v2_1.left - 1073741824);
        v2_1.right = (v2_1.right + 1073741824);
        v2_1.top = (v2_1.top - 1073741824);
        v2_1.bottom = (v2_1.bottom + 1073741824);
        return;
    }

    public void b(android.graphics.Canvas p6)
    {
        p6.save();
        p6.rotate(this.s, this.q.centerX(), this.q.centerY());
        if (com.yunke.home.view.layer.PasterLayerTouchView.h(this.Q)) {
            p6.drawRect(this.q, this.u);
            android.graphics.Bitmap v0_14 = this.q;
            p6.drawCircle(v0_14.left, v0_14.centerY(), 1090519040, com.yunke.home.view.layer.PasterLayerTouchView.g(this.Q));
            p6.drawCircle(this.q.centerX(), (this.q.top - 1073741824), 1090519040, com.yunke.home.view.layer.PasterLayerTouchView.g(this.Q));
            android.graphics.Bitmap v0_18 = this.q;
            p6.drawCircle(v0_18.right, v0_18.centerY(), 1090519040, com.yunke.home.view.layer.PasterLayerTouchView.g(this.Q));
            p6.drawCircle(this.q.centerX(), (this.q.bottom - 1073741824), 1090519040, com.yunke.home.view.layer.PasterLayerTouchView.g(this.Q));
            if (com.yunke.home.view.layer.PasterLayerTouchView.c(this.Q)) {
                android.graphics.Rect v2_10 = this.A;
                p6.drawRoundRect(this.m, ((float) v2_10), ((float) v2_10), this.w);
                p6.drawBitmap(this.Q.f, 0, this.n, 0);
                p6.drawBitmap(this.Q.h, 0, this.p, 0);
                p6.drawBitmap(this.Q.g, 0, this.o, 0);
            }
            p6.drawBitmap(this.Q.a, this.h, this.i, 0);
            if (com.yunke.home.view.layer.PasterLayerTouchView.d(this.Q)) {
                p6.drawBitmap(this.Q.e, 0, this.l, 0);
            }
            p6.drawBitmap(this.Q.b, this.h, this.j, 0);
            if ((com.yunke.home.view.layer.PasterLayerTouchView.b(this.Q)) && ((com.yunke.home.view.layer.PasterLayerTouchView.a(this.Q) != null) && (com.yunke.home.view.layer.PasterLayerTouchView.a(this.Q).getLayerType() != 3))) {
                if (com.yunke.home.view.layer.PasterLayerTouchView.a(this.Q).getGreenMattingType() == com.LanSongSDK.box.LSOGreenMattingType.NONE) {
                    p6.drawBitmap(this.Q.c, this.h, this.k, 0);
                } else {
                    p6.drawBitmap(this.Q.d, this.h, this.k, 0);
                }
            }
        }
        p6.restore();
        return;
    }

    public void c(com.LanSongSDK.box.LSOCamLayer p10, android.view.View p11)
    {
        this.e = p10;
        float v0_41 = this.Q.m(p10);
        this.f = new android.graphics.Rect(0, 0, ((int) v0_41.width), ((int) v0_41.height));
        float v1_6 = ((int) v0_41.width);
        float v2_4 = ((int) v0_41.height);
        float v3_10 = ((int) v0_41.x);
        int v5_6 = ((int) v0_41.y);
        this.g = new android.graphics.RectF(((float) v3_10), ((float) v5_6), ((float) (v3_10 + v1_6)), ((float) (v5_6 + v2_4)));
        float v3_28 = new android.graphics.Matrix();
        this.r = v3_28;
        int v5_9 = this.g;
        v3_28.postTranslate(v5_9.left, v5_9.top);
        float v0_45 = this.g;
        this.r.postScale((((float) v1_6) / ((float) ((int) v0_41.width))), (((float) v2_4) / ((float) ((int) v0_41.height))), v0_45.left, v0_45.top);
        this.v = ((float) p11.getWidth());
        com.yunke.home.view.layer.PasterLayerTouchView.z = 1;
        this.q = new android.graphics.RectF(this.g);
        this.a();
        this.h = new android.graphics.Rect(0, 0, this.Q.a.getWidth(), this.Q.a.getHeight());
        float v0_51 = this.q;
        float v1_20 = v0_51.left;
        float v0_52 = v0_51.top;
        this.i = new android.graphics.RectF((v1_20 - 1106247680), (v0_52 - 1106247680), (v1_20 + 1106247680), (v0_52 + 1106247680));
        float v0_54 = this.q;
        float v1_22 = v0_54.right;
        float v0_55 = v0_54.bottom;
        this.j = new android.graphics.RectF((v1_22 - 1106247680), (v0_55 - 1106247680), (v1_22 + 1106247680), (v0_55 + 1106247680));
        float v0_57 = this.q;
        float v1_24 = v0_57.left;
        float v0_58 = v0_57.bottom;
        this.k = new android.graphics.RectF((v1_24 - 1106247680), (v0_58 - 1106247680), ((v1_24 + 1106247680) + 1077936128), ((v0_58 + 1106247680) + 1077936128));
        float v0_3 = this.q;
        float v0_7 = this.q;
        this.l = new android.graphics.RectF((v0_3.left + ((v0_3.width() - ((float) this.b)) / 1073741824)), (v0_7.bottom - ((float) this.a)), (v0_7.left + ((v0_7.width() + ((float) this.b)) / 1073741824)), this.q.bottom);
        float v0_13 = this.q;
        float v1_7 = v0_13.right;
        float v0_14 = v0_13.top;
        this.m = new android.graphics.RectF((v1_7 - ((float) this.x)), v0_14, v1_7, (((float) this.y) + v0_14));
        float v0_15 = this.m;
        float v0_19 = this.m;
        int v5_3 = this.c;
        this.n = new android.graphics.RectF((v0_15.left + ((v0_15.width() - ((float) this.c)) / 1073741824)), (v0_19.top + ((float) this.d)), (v0_19.left + ((v0_19.width() + ((float) v5_3)) / 1073741824)), ((this.m.top + ((float) this.d)) + ((float) v5_3)));
        float v0_27 = this.n;
        float v2_8 = v0_27.bottom;
        float v3_11 = this.d;
        this.p = new android.graphics.RectF(v0_27.left, ((((float) v3_11) * 1070386381) + v2_8), v0_27.right, ((v2_8 + (((float) v3_11) * 1070386381)) + ((float) this.Q.h.getHeight())));
        float v0_29 = this.n;
        float v2_12 = this.p.bottom;
        float v3_18 = this.d;
        this.o = new android.graphics.RectF(v0_29.left, ((((float) v3_18) * 1070386381) + v2_12), v0_29.right, ((v2_12 + (((float) v3_18) * 1070386381)) + ((float) this.Q.g.getHeight())));
        this.C = new android.graphics.RectF(this.j);
        this.D = new android.graphics.RectF(this.i);
        this.E = new android.graphics.RectF(this.k);
        this.F = new android.graphics.RectF(this.l);
        this.G = new android.graphics.RectF(this.m);
        this.H = new android.graphics.RectF(this.n);
        this.I = new android.graphics.RectF(this.p);
        this.J = new android.graphics.RectF(this.o);
        float v10_1 = p10.getRotation();
        this.s = v10_1;
        this.r.postRotate(v10_1, this.g.centerX(), this.g.centerY());
        this.e();
        return;
    }

    public void d()
    {
        this.M = 0;
        return;
    }

    public final void e()
    {
        this.f(this.C, this.g.centerX(), this.g.centerY(), this.s);
        this.f(this.D, this.g.centerX(), this.g.centerY(), this.s);
        this.f(this.E, this.g.centerX(), this.g.centerY(), this.s);
        this.f(this.F, this.g.centerX(), this.g.centerY(), this.s);
        this.f(this.G, this.g.centerX(), this.g.centerY(), this.s);
        this.f(this.H, this.g.centerX(), this.g.centerY(), this.s);
        this.f(this.I, this.g.centerX(), this.g.centerY(), this.s);
        this.f(this.J, this.g.centerX(), this.g.centerY(), this.s);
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
        com.lansosdk.box.LSOLayerRender v6_4 = ((float) Math.sqrt(((double) (((p6 - this.g.centerX()) * (p6 - this.g.centerX())) + ((p7 - this.g.centerY()) * (p7 - this.g.centerY()))))));
        if (this.M == 0) {
            this.M = v6_4;
            this.N = v6_4;
            this.O = this.e.getScaleWidth();
            this.P = this.e.getScaleHeight();
        }
        android.graphics.RectF v7_8 = (v6_4 / this.N);
        float v1_2 = (this.g.width() * v7_8);
        float v2_0 = this.v;
        if (((v1_2 / v2_0) >= 1045220557) && ((v1_2 / v2_0) <= 1073322394)) {
            this.N = v6_4;
            float v1_5 = this.M;
            if (v1_5 != 0) {
                com.lansosdk.box.LSOLayerRender v6_6 = (v6_4 / v1_5);
                if ((this.e != null) && (com.yunke.home.view.layer.PasterLayerTouchView.e(this.Q) != null)) {
                    this.e.setScaledValue((this.O * v6_6), (this.P * v6_6));
                    com.yunke.home.view.layer.PasterLayerTouchView.e(this.Q).forceRenderOnlyWindows();
                }
            }
            this.r.postScale(v7_8, v7_8, this.g.centerX(), this.g.centerY());
            this.g(this.g, v7_8);
            this.q.set(this.g);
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
        this.r.postTranslate(p3, p4);
        this.g.offset(p3, p4);
        this.q.offset(p3, p4);
        this.i.offset(p3, p4);
        this.j.offset(p3, p4);
        this.k.offset(p3, p4);
        this.l.offset(p3, p4);
        this.m.offset(p3, p4);
        this.n.offset(p3, p4);
        this.p.offset(p3, p4);
        this.o.offset(p3, p4);
        this.C.offset(p3, p4);
        this.D.offset(p3, p4);
        this.E.offset(p3, p4);
        this.F.offset(p3, p4);
        this.G.offset(p3, p4);
        this.H.offset(p3, p4);
        this.I.offset(p3, p4);
        this.J.offset(p3, p4);
        com.LanSongSDK.box.LSOCamLayer v3_1 = this.g;
        float v4_2 = (v3_1.left + (v3_1.width() / 1073741824));
        com.LanSongSDK.box.LSOCamLayer v3_4 = this.g;
        float v1_0 = v3_4.top;
        com.LanSongSDK.box.LSOCamLayer v3_5 = v3_4.height();
        com.LanSongSDK.box.LSOCamLayer v3_7 = this.e;
        if (v3_7 != null) {
            this.Q.y(v3_7, v4_2, (v1_0 + (v3_5 / 1073741824)));
        }
        return;
    }

    public final void j()
    {
        float v1_0 = this.q;
        this.j.offsetTo((v1_0.right - 1106247680), (v1_0.bottom - 1106247680));
        float v1_55 = this.q;
        this.i.offsetTo((v1_55.left - 1106247680), (v1_55.top - 1106247680));
        float v1_26 = this.q;
        this.k.offsetTo((v1_26.left - 1106247680), (v1_26.bottom - 1106247680));
        float v1_29 = this.q;
        this.l.offsetTo((v1_29.left + ((v1_29.width() - ((float) this.b)) / 1073741824)), (this.q.bottom - ((float) this.a)));
        float v1_36 = this.q;
        this.m.offsetTo((v1_36.right - ((float) this.x)), v1_36.top);
        float v1_38 = this.m;
        this.n.offsetTo((v1_38.left + ((v1_38.width() - ((float) this.c)) / 1073741824)), (this.m.top + ((float) this.d)));
        float v1_47 = this.n;
        this.p.offsetTo(v1_47.left, (v1_47.bottom + (((float) this.d) * 1070386381)));
        this.o.offsetTo(this.n.left, (this.p.bottom + (((float) this.d) * 1070386381)));
        float v1_52 = this.q;
        this.C.offsetTo((v1_52.right - 1106247680), (v1_52.bottom - 1106247680));
        float v1_56 = this.q;
        this.D.offsetTo((v1_56.left - 1106247680), (v1_56.top - 1106247680));
        float v1_59 = this.q;
        this.E.offsetTo((v1_59.left - 1106247680), (v1_59.bottom - 1106247680));
        float v1_3 = this.q;
        this.F.offsetTo((v1_3.left + ((v1_3.width() - ((float) this.b)) / 1073741824)), (this.q.bottom - ((float) this.a)));
        float v1_11 = this.q;
        this.G.offsetTo((v1_11.right - ((float) this.x)), v1_11.top);
        float v1_13 = this.m;
        this.H.offsetTo((v1_13.left + ((v1_13.width() - ((float) this.c)) / 1073741824)), (this.m.top + ((float) this.d)));
        float v1_21 = this.n;
        this.I.offsetTo(v1_21.left, (v1_21.bottom + (((float) this.d) * 1070386381)));
        this.J.offsetTo(this.n.left, (this.p.bottom + (((float) this.d) * 1070386381)));
        return;
    }

    public void k(float p4)
    {
        if ((this.e != null) && (com.yunke.home.view.layer.PasterLayerTouchView.e(this.Q) != null)) {
            com.lansosdk.box.LSOLayerRender v0_8 = this.e;
            v0_8.setRotation((v0_8.getRotation() + p4));
            com.yunke.home.view.layer.PasterLayerTouchView.e(this.Q).forceRenderOnlyWindows();
        }
        this.s = (this.s + p4);
        this.r.postRotate(p4, this.g.centerX(), this.g.centerY());
        this.e();
        return;
    }

    public boolean l(float p8, float p9, float p10, float p11)
    {
        float v8_2 = this.g.centerX();
        float v9_10 = this.g.centerY();
        float v0_2 = this.C.centerX();
        float v1_0 = this.C.centerY();
        float v0_0 = (v0_2 - v8_2);
        float v1_1 = (v1_0 - v9_10);
        int v10_3 = ((p10 + v0_2) - v8_2);
        float v11_2 = ((p11 + v1_0) - v9_10);
        float v8_6 = ((float) Math.sqrt(((double) ((v0_0 * v0_0) + (v1_1 * v1_1)))));
        float v9_9 = ((float) Math.sqrt(((double) ((v10_3 * v10_3) + (v11_2 * v11_2)))));
        double v2_3 = (v9_9 / v8_6);
        com.lansosdk.box.LSOLayerRender v3_2 = (this.g.width() * v2_3);
        float v4_0 = this.v;
        if (((v3_2 / v4_0) >= 1045220557) && ((v3_2 / v4_0) <= 1073322394)) {
            if ((this.e != null) && (com.yunke.home.view.layer.PasterLayerTouchView.e(this.Q) != null)) {
                com.lansosdk.box.LSOLayerRender v3_8 = this.e;
                v3_8.setScaledValue((v3_8.getScaleWidth() * v2_3), (this.e.getScaleHeight() * v2_3));
                com.yunke.home.view.layer.PasterLayerTouchView.e(this.Q).forceRenderOnlyWindows();
            }
            this.r.postScale(v2_3, v2_3, this.g.centerX(), this.g.centerY());
            this.g(this.g, v2_3);
        }
        this.q.set(this.g);
        this.a();
        this.j();
        float v8_8 = ((double) (((v0_0 * v10_3) + (v1_1 * v11_2)) / (v8_6 * v9_9)));
        if ((v8_8 <= 4607182418800017408) && (v8_8 >= -4616189618054758400)) {
            float v9_2;
            float v8_10 = Math.toDegrees(Math.acos(v8_8));
            if (((v0_0 * v11_2) - (v10_3 * v1_1)) <= 0) {
                v9_2 = -1;
            } else {
                v9_2 = 1;
            }
            this.k((((float) v9_2) * ((float) v8_10)));
            return 1;
        } else {
            return 0;
        }
    }
}
