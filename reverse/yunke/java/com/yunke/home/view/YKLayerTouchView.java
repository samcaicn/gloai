package com.yunke.home.view;
public class YKLayerTouchView extends android.view.View {
    public static int A = 2;
    public static int B = 3;
    public static int C = 4;
    public static int D = 5;
    public static int E = 6;
    public static int F = 7;
    public static int G = 8;
    public static boolean H = True;
    public static boolean I = True;
    public static int y = 0;
    public static int z = 1;
    public android.graphics.Bitmap a;
    public android.graphics.Bitmap b;
    public android.graphics.Bitmap c;
    public android.graphics.Bitmap d;
    public android.graphics.Bitmap e;
    public android.graphics.Bitmap f;
    public android.graphics.Bitmap g;
    public int h;
    public android.content.Context i;
    public int j;
    public com.yunke.home.view.YKLayerTouchView$k k;
    public float l;
    public float m;
    public android.graphics.Paint n;
    public final android.graphics.Paint o;
    public java.util.LinkedHashMap p;
    public android.graphics.Point q;
    public boolean r;
    public boolean s;
    public boolean t;
    public com.lansosdk.box.LSOLayerRender u;
    public com.LanSongSDK.box.LSOCamLayer v;
    public com.yunke.home.view.YKLayerTouchView$l w;
    public boolean x;

    static YKLayerTouchView()
    {
        return;
    }

    public YKLayerTouchView(android.content.Context p3)
    {
        super(p3);
        super.n = new android.graphics.Paint();
        super.o = new android.graphics.Paint();
        super.p = new java.util.LinkedHashMap();
        super.q = new android.graphics.Point(0, 0);
        super.r = 1;
        super.s = 0;
        super.t = 0;
        super.w = 0;
        super.x = 1;
        super.l(p3);
        return;
    }

    public YKLayerTouchView(android.content.Context p2, android.util.AttributeSet p3)
    {
        super(p2, p3);
        super.n = new android.graphics.Paint();
        super.o = new android.graphics.Paint();
        super.p = new java.util.LinkedHashMap();
        super.q = new android.graphics.Point(0, 0);
        super.r = 1;
        super.s = 0;
        super.t = 0;
        super.w = 0;
        super.x = 1;
        super.l(p2);
        return;
    }

    public YKLayerTouchView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.n = new android.graphics.Paint();
        super.o = new android.graphics.Paint();
        super.p = new java.util.LinkedHashMap();
        super.q = new android.graphics.Point(0, 0);
        super.r = 1;
        super.s = 0;
        super.t = 0;
        super.w = 0;
        super.x = 1;
        super.l(p1);
        return;
    }

    public static bridge synthetic boolean a(com.yunke.home.view.YKLayerTouchView p0)
    {
        return p0.s;
    }

    public static bridge synthetic boolean b(com.yunke.home.view.YKLayerTouchView p0)
    {
        return p0.t;
    }

    public static bridge synthetic com.lansosdk.box.LSOLayerRender c(com.yunke.home.view.YKLayerTouchView p0)
    {
        return p0.u;
    }

    public static bridge synthetic com.yunke.home.view.YKLayerTouchView$l d(com.yunke.home.view.YKLayerTouchView p0)
    {
        return p0.w;
    }

    public static bridge synthetic android.graphics.Paint e(com.yunke.home.view.YKLayerTouchView p0)
    {
        return p0.o;
    }

    public static bridge synthetic boolean f(com.yunke.home.view.YKLayerTouchView p0)
    {
        return p0.x;
    }

    public static void n(android.graphics.Point p5, float p6, float p7, float p8)
    {
        float v8_1 = ((float) Math.sin(Math.toRadians(((double) p8))));
        float v0_1 = ((float) Math.cos(Math.toRadians(((double) p8))));
        int v1 = p5.x;
        float v3_0 = p5.y;
        p5.set(((int) ((((((float) v1) - p6) * v0_1) + p6) - ((((float) v3_0) - p7) * v8_1))), ((int) ((p7 + ((((float) v3_0) - p7) * v0_1)) + ((((float) v1) - p6) * v8_1))));
        return;
    }

    public void g()
    {
        this.p.clear();
        this.invalidate();
        return;
    }

    public boolean h(android.graphics.RectF p4, float p5, float p6)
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

    public final boolean i(com.yunke.home.view.YKLayerTouchView$k p3, float p4, float p5)
    {
        this.q.set(((int) p4), ((int) p5));
        com.yunke.home.view.YKLayerTouchView.n(this.q, p3.m.centerX(), p3.m.centerY(), (- p3.o));
        boolean v2_1 = this.q;
        return p3.m.contains(((float) v2_1.x), ((float) v2_1.y));
    }

    public com.LanSongSDK.box.LSOPoint j(com.LanSongSDK.box.LSOCamLayer p4)
    {
        com.LanSongSDK.box.LSOPoint v3_5 = new com.LanSongSDK.box.LSOPoint;
        v3_5((((p4.getPositionX() * ((float) this.getWidth())) * 1065353216) / ((float) p4.getCompWidth())), (((p4.getPositionY() * ((float) this.getHeight())) * 1065353216) / ((float) p4.getCompHeight())));
        return v3_5;
    }

    public com.LanSongSDK.box.LSORect k(com.LanSongSDK.box.LSOCamLayer p7)
    {
        float v0_0 = p7.getPositionX();
        float v1_2 = p7.getPositionY();
        float v2_1 = p7.getScaleWidth();
        float v3_1 = p7.getScaleHeight();
        float v4_1 = (((float) this.getWidth()) / ((float) p7.getCompWidth()));
        com.LanSongSDK.box.LSORect v6_3 = (((float) this.getHeight()) / ((float) p7.getCompHeight()));
        com.LanSongSDK.box.LSORect v6_4 = new com.LanSongSDK.box.LSORect;
        v6_4(((v0_0 - (v2_1 / 1073741824)) * v4_1), ((v1_2 - (v3_1 / 1073741824)) * v6_3), (v2_1 * v4_1), (v3_1 * v6_3));
        return v6_4;
    }

    public final void l(android.content.Context p3)
    {
        this.i = p3;
        this.j = com.yunke.home.view.YKLayerTouchView.y;
        this.n.setColor(-1);
        this.n.setAlpha(100);
        com.yunke.home.view.YKLayerTouchView.I = 0;
        this.o.setColor(-1);
        this.o.setAntiAlias(1);
        return;
    }

    public void m(int p3, int p4)
    {
        if (this.u != null) {
            android.view.ViewGroup$LayoutParams v0_1 = this.getLayoutParams();
            if ((v0_1.height != p4) || (v0_1.width != p3)) {
                v0_1.height = p4;
                v0_1.width = p3;
                this.setLayoutParams(v0_1);
            }
        }
        return;
    }

    public final void o(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.w != null) {
            this.post(new com.yunke.home.view.YKLayerTouchView$e(this, p2));
        }
        return;
    }

    public void onDraw(android.graphics.Canvas p4)
    {
        super.onDraw(p4);
        java.util.Iterator v0_2 = this.p.keySet().iterator();
        while (v0_2.hasNext()) {
            com.yunke.home.view.YKLayerTouchView$k v1_3 = ((com.yunke.home.view.YKLayerTouchView$k) this.p.get(((Integer) v0_2.next())));
            if (v1_3 != null) {
                v1_3.b(p4);
            }
        }
        return;
    }

    public void onSizeChanged(int p1, int p2, int p3, int p4)
    {
        super.onSizeChanged(p1, p2, p3, p4);
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p12)
    {
        int v0_0 = super.onTouchEvent(p12);
        int v1_5 = this.u;
        if (v1_5 == 0) {
            return 0;
        } else {
            v1_5.setPreviewTempSize(this.getWidth(), this.getHeight());
            if (this.x) {
                int v1_2 = p12.getAction();
                int v3_5 = p12.getX();
                float v4_0 = p12.getY();
                int v1_4 = (v1_2 & 255);
                if (v1_4 == 0) {
                    int v1_1 = -1;
                    if (!this.p.isEmpty()) {
                        int v12_53 = this.p.keySet().iterator();
                        int v7_5 = 0;
                        while (v12_53.hasNext()) {
                            boolean v8_2 = ((Integer) v12_53.next());
                            com.yunke.home.view.YKLayerTouchView$k v9_2 = ((com.yunke.home.view.YKLayerTouchView$k) this.p.get(v8_2));
                            if (v9_2 != null) {
                                if (!v9_2.C.contains(v3_5, v4_0)) {
                                    if (!v9_2.G.contains(v3_5, v4_0)) {
                                        if (!this.h(v9_2.B, v3_5, v4_0)) {
                                            if ((!v9_2.D.contains(v3_5, v4_0)) || (!this.r)) {
                                                if (!v9_2.E.contains(v3_5, v4_0)) {
                                                    if ((!v9_2.F.contains(v3_5, v4_0)) || (!this.t)) {
                                                        if (!this.i(v9_2, v3_5, v4_0)) {
                                                            this.s();
                                                            v7_5 = 1;
                                                        } else {
                                                            this.k = v9_2;
                                                            com.yunke.home.view.YKLayerTouchView.H = 1;
                                                            this.j = com.yunke.home.view.YKLayerTouchView.z;
                                                            this.l = v3_5;
                                                            this.m = v4_0;
                                                            this.invalidate();
                                                        }
                                                    } else {
                                                        this.k = v9_2;
                                                        com.yunke.home.view.YKLayerTouchView.H = 1;
                                                        this.l = v3_5;
                                                        this.m = v4_0;
                                                        this.j = com.yunke.home.view.YKLayerTouchView.F;
                                                        this.invalidate();
                                                    }
                                                } else {
                                                    this.k = v9_2;
                                                    com.yunke.home.view.YKLayerTouchView.H = 1;
                                                    this.l = v3_5;
                                                    this.m = v4_0;
                                                    this.j = com.yunke.home.view.YKLayerTouchView.E;
                                                    this.s = (this.s ^ 1);
                                                    this.p(v9_2.c);
                                                    this.invalidate();
                                                }
                                            } else {
                                                this.k = v9_2;
                                                com.yunke.home.view.YKLayerTouchView.H = 1;
                                                this.l = v3_5;
                                                this.m = v4_0;
                                                this.j = com.yunke.home.view.YKLayerTouchView.D;
                                                this.s = (this.s ^ 1);
                                                this.q(v9_2.c);
                                                this.invalidate();
                                            }
                                        } else {
                                            this.k = v9_2;
                                            com.yunke.home.view.YKLayerTouchView.H = 1;
                                            this.j = com.yunke.home.view.YKLayerTouchView.B;
                                            this.l = v3_5;
                                            this.m = v4_0;
                                        }
                                    } else {
                                        this.k = v9_2;
                                        com.yunke.home.view.YKLayerTouchView.H = 1;
                                        this.j = com.yunke.home.view.YKLayerTouchView.G;
                                        this.l = v3_5;
                                        this.m = v4_0;
                                        this.invalidate();
                                    }
                                    v0_0 = 1;
                                    break;
                                } else {
                                    v1_1 = v8_2.intValue();
                                    this.j = com.yunke.home.view.YKLayerTouchView.A;
                                    this.t(v9_2.c, -1028390912);
                                    break;
                                }
                            }
                        }
                        int v12_12 = this.u;
                        if ((v12_12 != 0) && (this.v != null)) {
                            int v12_13 = v12_12.getTouchPointLayer(v3_5, v4_0);
                            if ((v12_13 != 0) && (v12_13 != this.v)) {
                                int v12_14 = this.j;
                                if ((v12_14 != com.yunke.home.view.YKLayerTouchView.A) && ((v12_14 != com.yunke.home.view.YKLayerTouchView.B) && ((v12_14 != com.yunke.home.view.YKLayerTouchView.G) && (v12_14 != com.yunke.home.view.YKLayerTouchView.E)))) {
                                    this.g();
                                    this.s();
                                    return 0;
                                }
                            }
                        }
                        if (v7_5 != 0) {
                            this.g();
                        }
                    } else {
                        int v12_41 = this.u;
                        if (v12_41 == 0) {
                        } else {
                            int v12_15 = v12_41.getTouchPointLayer(v3_5, v4_0);
                            if (v12_15 != 0) {
                                this.z(this.u, v12_15);
                                this.v(v12_15);
                            }
                        }
                    }
                    if ((v0_0 == 0) && ((this.k != null) && (this.j == com.yunke.home.view.YKLayerTouchView.y))) {
                        com.yunke.home.view.YKLayerTouchView.H = 0;
                        this.k = 0;
                        this.invalidate();
                    }
                    if (v1_1 > 0) {
                        int v12_18 = this.j;
                        if ((v12_18 == com.yunke.home.view.YKLayerTouchView.A) || ((v12_18 == com.yunke.home.view.YKLayerTouchView.D) || (v12_18 == com.yunke.home.view.YKLayerTouchView.E))) {
                            this.p.remove(Integer.valueOf(v1_1));
                            this.j = com.yunke.home.view.YKLayerTouchView.y;
                            this.invalidate();
                        }
                    }
                    return v0_0;
                } else {
                    if (v1_4 != 1) {
                        if (v1_4 == 2) {
                            int v12_21 = this.j;
                            if (v12_21 != com.yunke.home.view.YKLayerTouchView.z) {
                                if (v12_21 != com.yunke.home.view.YKLayerTouchView.B) {
                                    if (v12_21 == com.yunke.home.view.YKLayerTouchView.C) {
                                        int v12_22 = this.k;
                                        if (v12_22 != 0) {
                                            v12_22.i(v3_5, v4_0);
                                            this.u(this.k.c);
                                            this.invalidate();
                                        }
                                    }
                                    return 1;
                                } else {
                                    int v12_25 = this.l;
                                    int v1_6 = this.m;
                                    com.yunke.home.view.YKLayerTouchView$k v5_1 = this.k;
                                    if (v5_1 != null) {
                                        v5_1.m(v12_25, v1_6, (v3_5 - v12_25), (v4_0 - v1_6));
                                        this.u(this.k.c);
                                        this.invalidate();
                                    }
                                    this.l = v3_5;
                                    this.m = v4_0;
                                    return 1;
                                }
                            } else {
                                int v1_7 = this.k;
                                if (v1_7 != 0) {
                                    v1_7.j((v3_5 - this.l), (v4_0 - this.m));
                                    this.r(this.k.c);
                                    this.invalidate();
                                }
                                this.l = v3_5;
                                this.m = v4_0;
                                return 1;
                            }
                        } else {
                            if (v1_4 != 3) {
                                if (v1_4 == 5) {
                                    this.j = com.yunke.home.view.YKLayerTouchView.C;
                                    if (this.k == null) {
                                        int v12_38 = this.p.keySet().iterator();
                                        while (v12_38.hasNext()) {
                                            int v1_13 = ((com.yunke.home.view.YKLayerTouchView$k) this.p.get(((Integer) v12_38.next())));
                                            if (this.i(v1_13, v3_5, v4_0)) {
                                                if (this.k != null) {
                                                    com.yunke.home.view.YKLayerTouchView.H = 0;
                                                }
                                                this.k = v1_13;
                                                com.yunke.home.view.YKLayerTouchView.H = 1;
                                                this.j = com.yunke.home.view.YKLayerTouchView.z;
                                                this.l = v3_5;
                                                this.m = v4_0;
                                                v0_0 = 1;
                                            }
                                        }
                                        if ((v0_0 == 0) && ((this.k != null) && (this.j == com.yunke.home.view.YKLayerTouchView.y))) {
                                            com.yunke.home.view.YKLayerTouchView.H = 0;
                                            this.k = 0;
                                            this.invalidate();
                                        }
                                    }
                                } else {
                                    if (v1_4 == 6) {
                                        if (p12.getAction() == 1) {
                                            int v12_43 = this.j;
                                            if (v12_43 != com.yunke.home.view.YKLayerTouchView.F) {
                                                if (v12_43 != com.yunke.home.view.YKLayerTouchView.G) {
                                                    if ((v12_43 == com.yunke.home.view.YKLayerTouchView.E) && (this.k != null)) {
                                                        this.invalidate();
                                                    }
                                                } else {
                                                    int v12_45 = this.k;
                                                    if (v12_45 != 0) {
                                                        this.o(v12_45.c);
                                                        this.invalidate();
                                                    }
                                                }
                                            } else {
                                                int v12_48 = this.k;
                                                if (v12_48 != 0) {
                                                    this.w(v12_48.c);
                                                    this.invalidate();
                                                }
                                            }
                                        }
                                        int v12_50 = this.k;
                                        if (v12_50 != 0) {
                                            v12_50.d();
                                        }
                                        this.x();
                                        this.j = com.yunke.home.view.YKLayerTouchView.y;
                                        return 0;
                                    }
                                }
                                return v0_0;
                            }
                        }
                    }
                }
            } else {
                return 0;
            }
        }
    }

    public final void p(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.w != null) {
            this.post(new com.yunke.home.view.YKLayerTouchView$i(this, p2));
        }
        return;
    }

    public final void q(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.w != null) {
            this.post(new com.yunke.home.view.YKLayerTouchView$h(this, p2));
        }
        return;
    }

    public final void r(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.w != null) {
            this.post(new com.yunke.home.view.YKLayerTouchView$f(this, p2));
        }
        return;
    }

    public final void s()
    {
        if (this.w != null) {
            this.post(new com.yunke.home.view.YKLayerTouchView$a(this));
        }
        return;
    }

    public void setDisableSelectLine(boolean p1)
    {
        com.yunke.home.view.YKLayerTouchView.I = p1;
        return;
    }

    public void setMattingOn(boolean p1)
    {
        this.s = p1;
        this.invalidate();
        return;
    }

    public void setOnLayerTouchListener(com.yunke.home.view.YKLayerTouchView$l p1)
    {
        this.w = p1;
        return;
    }

    public void setShowMirrorIcon(boolean p1)
    {
        this.r = p1;
        this.invalidate();
        return;
    }

    public void setShowSwitchButton(boolean p1)
    {
        this.t = p1;
        this.invalidate();
        return;
    }

    public void setTouchEnable(boolean p1)
    {
        this.x = p1;
        return;
    }

    public void setTouchPlayer(com.lansosdk.box.LSOLayerRender p1)
    {
        this.u = p1;
        return;
    }

    public final void t(com.LanSongSDK.box.LSOCamLayer p2, float p3)
    {
        if (this.w != null) {
            this.post(new com.yunke.home.view.YKLayerTouchView$d(this, p2, p3));
        }
        return;
    }

    public final void u(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.w != null) {
            this.post(new com.yunke.home.view.YKLayerTouchView$g(this, p2));
        }
        return;
    }

    public final void v(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.w != null) {
            this.post(new com.yunke.home.view.YKLayerTouchView$c(this, p2));
        }
        return;
    }

    public final void w(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.w != null) {
            this.post(new com.yunke.home.view.YKLayerTouchView$j(this, p2));
        }
        return;
    }

    public final void x()
    {
        if (this.w != null) {
            this.post(new com.yunke.home.view.YKLayerTouchView$b(this));
        }
        return;
    }

    public void y(com.LanSongSDK.box.LSOCamLayer p2, float p3, float p4)
    {
        p2.setPosition(((p3 * ((float) p2.getCompWidth())) / ((float) this.getWidth())), ((p4 * ((float) p2.getCompHeight())) / ((float) this.getHeight())));
        com.lansosdk.box.LSOLayerRender v1_1 = this.u;
        if (v1_1 != null) {
            v1_1.forceRenderOnlyWindows();
        }
        return;
    }

    public void z(com.lansosdk.box.LSOLayerRender p4, com.LanSongSDK.box.LSOCamLayer p5)
    {
        this.u = p4;
        this.v = p5;
        this.g();
        com.yunke.home.view.YKLayerTouchView$k v4_1 = new com.yunke.home.view.YKLayerTouchView$k(this, this.getContext(), this.getWidth(), this.getHeight());
        v4_1.c(p5, this);
        java.util.LinkedHashMap v5_1 = this.p;
        Integer v0_1 = (this.h + 1);
        this.h = v0_1;
        v5_1.put(Integer.valueOf(v0_1), v4_1);
        this.invalidate();
        return;
    }
}
