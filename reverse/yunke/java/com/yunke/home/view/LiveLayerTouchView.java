package com.yunke.home.view;
public class LiveLayerTouchView extends android.view.View {
    public static boolean u = True;
    public static boolean v = True;
    public android.graphics.Bitmap a;
    public android.graphics.Bitmap b;
    public android.graphics.Bitmap c;
    public android.graphics.Bitmap d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public com.yunke.home.view.LiveLayerTouchView$i i;
    public float j;
    public float k;
    public final android.graphics.Paint l;
    public final android.graphics.Paint m;
    public final android.util.SparseArray n;
    public final android.graphics.Point o;
    public com.yunke.home.view.i p;
    public com.lansosdk.box.LSOLayerRender q;
    public com.LanSongSDK.box.LSOCamLayer r;
    public com.yunke.home.view.LiveLayerTouchView$j s;
    public boolean t;

    static LiveLayerTouchView()
    {
        return;
    }

    public LiveLayerTouchView(android.content.Context p3)
    {
        super(p3);
        super.e = 0;
        super.f = 0;
        super.l = new android.graphics.Paint();
        super.m = new android.graphics.Paint();
        super.n = new android.util.SparseArray();
        super.o = new android.graphics.Point(0, 0);
        super.p = 0;
        super.s = 0;
        super.t = 1;
        super.k(p3);
        return;
    }

    public LiveLayerTouchView(android.content.Context p2, android.util.AttributeSet p3)
    {
        super(p2, p3);
        super.e = 0;
        super.f = 0;
        super.l = new android.graphics.Paint();
        super.m = new android.graphics.Paint();
        super.n = new android.util.SparseArray();
        super.o = new android.graphics.Point(0, 0);
        super.p = 0;
        super.s = 0;
        super.t = 1;
        super.k(p2);
        return;
    }

    public LiveLayerTouchView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.e = 0;
        super.f = 0;
        super.l = new android.graphics.Paint();
        super.m = new android.graphics.Paint();
        super.n = new android.util.SparseArray();
        super.o = new android.graphics.Point(0, 0);
        super.p = 0;
        super.s = 0;
        super.t = 1;
        super.k(p1);
        return;
    }

    public static bridge synthetic com.lansosdk.box.LSOLayerRender a(com.yunke.home.view.LiveLayerTouchView p0)
    {
        return p0.q;
    }

    public static bridge synthetic com.yunke.home.view.LiveLayerTouchView$j b(com.yunke.home.view.LiveLayerTouchView p0)
    {
        return p0.s;
    }

    public static bridge synthetic android.graphics.Paint c(com.yunke.home.view.LiveLayerTouchView p0)
    {
        return p0.m;
    }

    public static bridge synthetic boolean d(com.yunke.home.view.LiveLayerTouchView p0)
    {
        return p0.t;
    }

    public static void m(android.graphics.Point p5, float p6, float p7, float p8)
    {
        float v8_1 = ((float) Math.sin(Math.toRadians(((double) p8))));
        float v0_1 = ((float) Math.cos(Math.toRadians(((double) p8))));
        int v1 = p5.x;
        float v3_0 = p5.y;
        p5.set(((int) ((((((float) v1) - p6) * v0_1) + p6) - ((((float) v3_0) - p7) * v8_1))), ((int) ((p7 + ((((float) v3_0) - p7) * v0_1)) + ((((float) v1) - p6) * v8_1))));
        return;
    }

    public void e()
    {
        this.n.clear();
        this.invalidate();
        return;
    }

    public boolean f(android.graphics.RectF p4, float p5, float p6)
    {
        int v3_0 = p4.left;
        float v0_0 = p4.right;
        if (v3_0 < v0_0) {
            float v1_2 = p4.top;
            float v4_2 = p4.bottom;
            if ((v1_2 < v4_2) && ((p5 >= (v3_0 - 1092616192)) && ((p5 < (v0_0 + 1092616192)) && ((p6 >= (v1_2 - 1092616192)) && (p6 < (v4_2 + 1092616192)))))) {
                return 1;
            }
        }
        return 0;
    }

    public final boolean g(com.yunke.home.view.LiveLayerTouchView$i p3, float p4, float p5)
    {
        if ((p3 != null) && (p3.i != null)) {
            this.o.set(((int) p4), ((int) p5));
            com.yunke.home.view.LiveLayerTouchView.m(this.o, p3.i.centerX(), p3.i.centerY(), (- p3.k));
            boolean v2_1 = this.o;
            return p3.i.contains(((float) v2_1.x), ((float) v2_1.y));
        } else {
            return 0;
        }
    }

    public final void h(android.content.Context p3)
    {
        if ((!this.f) && (!this.e)) {
            if (this.a == null) {
                this.a = android.graphics.BitmapFactory.decodeResource(p3.getResources(), com.yunke.lansong.R$drawable.icon_layer_remove);
            }
            if (this.b == null) {
                this.b = android.graphics.BitmapFactory.decodeResource(p3.getResources(), com.yunke.lansong.R$drawable.icon_layer_zoom);
            }
            if (this.c == null) {
                this.c = android.graphics.BitmapFactory.decodeResource(p3.getResources(), com.yunke.lansong.R$drawable.icon_live_layer_edit);
            }
            if (this.d == null) {
                this.d = android.graphics.BitmapFactory.decodeResource(p3.getResources(), com.yunke.lansong.R$drawable.icon_layer_rotation);
            }
            this.e = 1;
        }
        return;
    }

    public com.LanSongSDK.box.LSOPoint i(com.LanSongSDK.box.LSOCamLayer p4)
    {
        if (p4 != 0) {
            com.LanSongSDK.box.LSOPoint v3_5 = new com.LanSongSDK.box.LSOPoint;
            v3_5((((p4.getPositionX() * ((float) this.getWidth())) * 1065353216) / ((float) p4.getCompWidth())), (((p4.getPositionY() * ((float) this.getHeight())) * 1065353216) / ((float) p4.getCompHeight())));
            return v3_5;
        } else {
            com.LanSongSDK.box.LSOPoint v3_6 = new com.LanSongSDK.box.LSOPoint;
            v3_6(0, 0);
            return v3_6;
        }
    }

    public com.LanSongSDK.box.LSORect j(com.LanSongSDK.box.LSOCamLayer p7)
    {
        if (p7 != 0) {
            float v0_0 = p7.getPositionX();
            float v1_2 = p7.getPositionY();
            float v2_1 = p7.getScaleWidth();
            float v3_1 = p7.getScaleHeight();
            float v4_2 = (((float) this.getWidth()) / ((float) p7.getCompWidth()));
            com.LanSongSDK.box.LSORect v6_3 = (((float) this.getHeight()) / ((float) p7.getCompHeight()));
            com.LanSongSDK.box.LSORect v6_4 = new com.LanSongSDK.box.LSORect;
            v6_4(((v0_0 - (v2_1 / 1073741824)) * v4_2), ((v1_2 - (v3_1 / 1073741824)) * v6_3), (v2_1 * v4_2), (v3_1 * v6_3));
            return v6_4;
        } else {
            com.LanSongSDK.box.LSORect v6_5 = new com.LanSongSDK.box.LSORect;
            v6_5(0, 0, 0, 0);
            return v6_5;
        }
    }

    public final void k(android.content.Context p4)
    {
        this.h = 0;
        this.l.setColor(-1);
        this.l.setAlpha(100);
        this.l.setAntiAlias(1);
        com.yunke.home.view.LiveLayerTouchView.v = 0;
        this.m.setColor(-1);
        this.m.setAntiAlias(1);
        return;
    }

    public void l(int p3, int p4)
    {
        if (this.q != null) {
            android.view.ViewGroup$LayoutParams v0_1 = this.getLayoutParams();
            if ((v0_1.height != p4) || (v0_1.width != p3)) {
                v0_1.height = p4;
                v0_1.width = p3;
                this.setLayoutParams(v0_1);
            }
        }
        return;
    }

    public final void n(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.s != null) {
            this.post(new com.yunke.home.view.LiveLayerTouchView$d(this, p2));
        }
        return;
    }

    public final void o(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.s != null) {
            this.post(new com.yunke.home.view.LiveLayerTouchView$c(this, p2));
        }
        return;
    }

    public void onDraw(android.graphics.Canvas p4)
    {
        super.onDraw(p4);
        if (!this.f) {
            this.h(this.getContext());
            int v0_3 = this.n.size();
            int v1 = 0;
            while (v1 < v0_3) {
                com.yunke.home.view.LiveLayerTouchView$i v2_2 = ((com.yunke.home.view.LiveLayerTouchView$i) this.n.valueAt(v1));
                if (v2_2 != null) {
                    v2_2.b(p4);
                }
                v1++;
            }
        }
        return;
    }

    public void onSizeChanged(int p1, int p2, int p3, int p4)
    {
        super.onSizeChanged(p1, p2, p3, p4);
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p18)
    {
        int v1_12 = super.onTouchEvent(p18);
        int v2_3 = 0;
        if (p18 != null) {
            int v3_19 = this.q;
            if (v3_19 == 0) {
                return 0;
            } else {
                v3_19.setPreviewTempSize(this.getWidth(), this.getHeight());
                if (this.t) {
                    int v3_4 = p18.getAction();
                    com.lansosdk.box.LSOLayerRender v4_1 = p18.getX();
                    float v5_1 = p18.getY();
                    int v3_8 = (v3_4 & 255);
                    if (v3_8 == 0) {
                        int v12_0;
                        float v16;
                        if (this.n.size() != 0) {
                            int v3_18 = this.n.size();
                            int v13 = 0;
                            int v14 = 0;
                            while (v13 < v3_18) {
                                int v15_1 = this.n.keyAt(v13);
                                int v12_4 = ((com.yunke.home.view.LiveLayerTouchView$i) this.n.get(v15_1));
                                if (v12_4 != 0) {
                                    v16 = v2_3;
                                    if (!v12_4.p.contains(v4_1, v5_1)) {
                                        if (!v12_4.o.contains(v4_1, v5_1)) {
                                            if (!v12_4.q.contains(v4_1, v5_1)) {
                                                if (!this.f(v12_4.r, v4_1, v5_1)) {
                                                    if (!this.g(v12_4, v4_1, v5_1)) {
                                                        this.q();
                                                        v14 = 1;
                                                        v13++;
                                                        v2_3 = v16;
                                                    } else {
                                                        this.i = v12_4;
                                                        com.yunke.home.view.LiveLayerTouchView.u = 1;
                                                        this.h = 1;
                                                        this.j = v4_1;
                                                        this.k = v5_1;
                                                        this.invalidate();
                                                    }
                                                } else {
                                                    this.i = v12_4;
                                                    com.yunke.home.view.LiveLayerTouchView.u = 1;
                                                    this.h = 5;
                                                    this.j = v4_1;
                                                    this.k = v5_1;
                                                }
                                            } else {
                                                this.i = v12_4;
                                                com.yunke.home.view.LiveLayerTouchView.u = 1;
                                                this.h = 6;
                                                this.o(v12_4.a);
                                                this.invalidate();
                                            }
                                        } else {
                                            this.i = v12_4;
                                            com.yunke.home.view.LiveLayerTouchView.u = 1;
                                            this.h = 3;
                                            this.j = v4_1;
                                            this.k = v5_1;
                                        }
                                        v1_12 = 1;
                                        v12_0 = -1;
                                        int v2_0 = this.p;
                                        if ((v2_0 != 0) && (this.r != null)) {
                                            int v2_1 = v2_0.a(v4_1, v5_1);
                                            if ((v2_1 != 0) && (v2_1 != this.r)) {
                                                int v2_2 = this.h;
                                                if ((v2_2 != 2) && ((v2_2 != 3) && ((v2_2 != 6) && (v2_2 != 5)))) {
                                                    this.e();
                                                    this.q();
                                                    return v16;
                                                }
                                            }
                                        }
                                        if (v14 != 0) {
                                            this.e();
                                        }
                                        if ((v1_12 == 0) && ((this.i != null) && (this.h == 0))) {
                                            com.yunke.home.view.LiveLayerTouchView.u = v16;
                                            this.i = 0;
                                            this.invalidate();
                                        }
                                        if ((v12_0 > 0) && (this.h == 2)) {
                                            this.n.remove(v12_0);
                                            this.h = v16;
                                            this.invalidate();
                                        }
                                        return v1_12;
                                    } else {
                                        this.h = 2;
                                        this.n(v12_4.a);
                                        this.invalidate();
                                        v12_0 = v15_1;
                                    }
                                } else {
                                    v16 = v2_3;
                                }
                            }
                            v16 = v2_3;
                        } else {
                            int v3_16 = this.p;
                            if (v3_16 == 0) {
                            } else {
                                int v3_2 = v3_16.a(v4_1, v5_1);
                                if (v3_2 != 0) {
                                    this.w(this.q, v3_2);
                                    this.t(v3_2);
                                }
                                v16 = 0;
                                v12_0 = -1;
                            }
                        }
                    } else {
                        if (v3_8 != 1) {
                            if (v3_8 == 2) {
                                int v1_0 = this.h;
                                if (v1_0 != 1) {
                                    if (v1_0 != 3) {
                                        if (v1_0 != 5) {
                                            if (v1_0 == 4) {
                                                int v1_1 = this.i;
                                                if (v1_1 != 0) {
                                                    v1_1.h(v4_1, v5_1);
                                                    this.s(this.i.a);
                                                    this.invalidate();
                                                }
                                            }
                                            return 1;
                                        } else {
                                            int v1_4 = this.j;
                                            int v3_5 = this.k;
                                            int v7_0 = this.i;
                                            if (v7_0 != 0) {
                                                v7_0.m(v1_4, v3_5, (v4_1 - v1_4), (v5_1 - v3_5));
                                                this.s(this.i.a);
                                                this.invalidate();
                                            }
                                            this.j = v4_1;
                                            this.k = v5_1;
                                            return 1;
                                        }
                                    } else {
                                        int v1_7 = this.j;
                                        int v3_6 = this.k;
                                        int v7_1 = this.i;
                                        if (v7_1 != 0) {
                                            v7_1.l(v1_7, v3_6, (v4_1 - v1_7), (v5_1 - v3_6));
                                            int v1_9 = this.i.a;
                                            this.r(v1_9, v1_9.getRotation());
                                            this.invalidate();
                                        }
                                        this.j = v4_1;
                                        this.k = v5_1;
                                        return 1;
                                    }
                                } else {
                                    int v3_7 = this.i;
                                    if (v3_7 != 0) {
                                        v3_7.i((v4_1 - this.j), (v5_1 - this.k));
                                        this.p(this.i.a);
                                        this.invalidate();
                                    }
                                    this.j = v4_1;
                                    this.k = v5_1;
                                    return 1;
                                }
                            } else {
                                if (v3_8 != 3) {
                                    if (v3_8 == 5) {
                                        this.h = 4;
                                        if (this.i == null) {
                                            int v3_11 = this.n.size();
                                            int v7_2 = 0;
                                            while (v7_2 < v3_11) {
                                                com.yunke.home.view.LiveLayerTouchView$i v8_2 = ((com.yunke.home.view.LiveLayerTouchView$i) this.n.valueAt(v7_2));
                                                if (this.g(v8_2, v4_1, v5_1)) {
                                                    if (this.i != null) {
                                                        com.yunke.home.view.LiveLayerTouchView.u = 0;
                                                    }
                                                    this.i = v8_2;
                                                    com.yunke.home.view.LiveLayerTouchView.u = 1;
                                                    this.h = 1;
                                                    this.j = v4_1;
                                                    this.k = v5_1;
                                                    v1_12 = 1;
                                                }
                                                v7_2++;
                                            }
                                            if ((v1_12 == 0) && ((this.i != null) && (this.h == 0))) {
                                                com.yunke.home.view.LiveLayerTouchView.u = 0;
                                                this.i = 0;
                                                this.invalidate();
                                            }
                                        }
                                    } else {
                                        if (v3_8 == 6) {
                                            int v1_16 = this.i;
                                            if (v1_16 != 0) {
                                                v1_16.d();
                                            }
                                            this.u();
                                            this.h = 0;
                                            return 0;
                                        }
                                    }
                                    return v1_12;
                                }
                            }
                        }
                    }
                } else {
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    public final void p(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.s != null) {
            this.post(new com.yunke.home.view.LiveLayerTouchView$e(this, p2));
        }
        return;
    }

    public final void q()
    {
        if (this.s != null) {
            this.post(new com.yunke.home.view.LiveLayerTouchView$g(this));
        }
        return;
    }

    public final void r(com.LanSongSDK.box.LSOCamLayer p2, float p3)
    {
        if (this.s != null) {
            this.post(new com.yunke.home.view.LiveLayerTouchView$b(this, p2, p3));
        }
        return;
    }

    public final void s(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.s != null) {
            this.post(new com.yunke.home.view.LiveLayerTouchView$f(this, p2));
        }
        return;
    }

    public void setDisableSelectLine(boolean p1)
    {
        com.yunke.home.view.LiveLayerTouchView.v = p1;
        return;
    }

    public void setLayerProvider(com.yunke.home.view.i p1)
    {
        this.p = p1;
        return;
    }

    public void setOnLayerTouchListener(com.yunke.home.view.LiveLayerTouchView$j p1)
    {
        this.s = p1;
        return;
    }

    public void setTouchEnable(boolean p1)
    {
        this.t = p1;
        return;
    }

    public void setTouchPlayer(com.lansosdk.box.LSOLayerRender p1)
    {
        this.q = p1;
        return;
    }

    public final void t(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.s != null) {
            this.post(new com.yunke.home.view.LiveLayerTouchView$a(this, p2));
        }
        return;
    }

    public final void u()
    {
        if (this.s != null) {
            this.post(new com.yunke.home.view.LiveLayerTouchView$h(this));
        }
        return;
    }

    public void v(com.LanSongSDK.box.LSOCamLayer p2, float p3, float p4)
    {
        if (p2 != null) {
            p2.setPosition(((p3 * ((float) p2.getCompWidth())) / ((float) this.getWidth())), ((p4 * ((float) p2.getCompHeight())) / ((float) this.getHeight())));
            com.lansosdk.box.LSOLayerRender v1_1 = this.q;
            if (v1_1 != null) {
                v1_1.forceRenderOnlyWindows();
            }
        }
        return;
    }

    public void w(com.lansosdk.box.LSOLayerRender p4, com.LanSongSDK.box.LSOCamLayer p5)
    {
        if ((p4 != null) && (p5 != null)) {
            this.q = p4;
            this.r = p5;
            this.e();
            com.yunke.home.view.LiveLayerTouchView$i v4_1 = new com.yunke.home.view.LiveLayerTouchView$i(this, this.getContext(), this.getWidth(), this.getHeight());
            v4_1.c(p5, this);
            android.util.SparseArray v5_1 = this.n;
            int v0_1 = (this.g + 1);
            this.g = v0_1;
            v5_1.put(v0_1, v4_1);
            this.invalidate();
            return;
        } else {
            android.util.Log.w("LiveLayerTouchView", "setLayer: player or layer is null");
            return;
        }
    }
}
