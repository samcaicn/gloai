package com.yunke.home.view.layer;
public class PasterLayerTouchView extends android.view.View {
    public static boolean A = True;
    public static boolean z = True;
    public android.graphics.Bitmap a;
    public android.graphics.Bitmap b;
    public android.graphics.Bitmap c;
    public android.graphics.Bitmap d;
    public android.graphics.Bitmap e;
    public android.graphics.Bitmap f;
    public android.graphics.Bitmap g;
    public android.graphics.Bitmap h;
    public int i;
    public int j;
    public com.yunke.home.view.layer.PasterLayerTouchView$j k;
    public float l;
    public float m;
    public final android.graphics.Paint n;
    public final android.graphics.Paint o;
    public final java.util.LinkedHashMap p;
    public final android.graphics.Point q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public com.lansosdk.box.LSOLayerRender v;
    public com.LanSongSDK.box.LSOCamLayer w;
    public com.yunke.home.view.layer.PasterLayerTouchView$k x;
    public boolean y;

    static PasterLayerTouchView()
    {
        return;
    }

    public PasterLayerTouchView(android.content.Context p3)
    {
        super(p3);
        super.n = new android.graphics.Paint();
        super.o = new android.graphics.Paint();
        super.p = new java.util.LinkedHashMap();
        super.q = new android.graphics.Point(0, 0);
        super.r = 0;
        super.s = 0;
        super.t = 0;
        super.u = 0;
        super.x = 0;
        super.y = 1;
        super.n(p3);
        return;
    }

    public PasterLayerTouchView(android.content.Context p2, android.util.AttributeSet p3)
    {
        super(p2, p3);
        super.n = new android.graphics.Paint();
        super.o = new android.graphics.Paint();
        super.p = new java.util.LinkedHashMap();
        super.q = new android.graphics.Point(0, 0);
        super.r = 0;
        super.s = 0;
        super.t = 0;
        super.u = 0;
        super.x = 0;
        super.y = 1;
        super.n(p2);
        return;
    }

    public PasterLayerTouchView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.n = new android.graphics.Paint();
        super.o = new android.graphics.Paint();
        super.p = new java.util.LinkedHashMap();
        super.q = new android.graphics.Point(0, 0);
        super.r = 0;
        super.s = 0;
        super.t = 0;
        super.u = 0;
        super.x = 0;
        super.y = 1;
        super.n(p1);
        return;
    }

    public static bridge synthetic com.LanSongSDK.box.LSOCamLayer a(com.yunke.home.view.layer.PasterLayerTouchView p0)
    {
        return p0.w;
    }

    public static bridge synthetic boolean b(com.yunke.home.view.layer.PasterLayerTouchView p0)
    {
        return p0.r;
    }

    public static bridge synthetic boolean c(com.yunke.home.view.layer.PasterLayerTouchView p0)
    {
        return p0.u;
    }

    public static bridge synthetic boolean d(com.yunke.home.view.layer.PasterLayerTouchView p0)
    {
        return p0.t;
    }

    public static bridge synthetic com.lansosdk.box.LSOLayerRender e(com.yunke.home.view.layer.PasterLayerTouchView p0)
    {
        return p0.v;
    }

    public static bridge synthetic com.yunke.home.view.layer.PasterLayerTouchView$k f(com.yunke.home.view.layer.PasterLayerTouchView p0)
    {
        return p0.x;
    }

    public static bridge synthetic android.graphics.Paint g(com.yunke.home.view.layer.PasterLayerTouchView p0)
    {
        return p0.o;
    }

    public static bridge synthetic boolean h(com.yunke.home.view.layer.PasterLayerTouchView p0)
    {
        return p0.y;
    }

    public static void o(android.graphics.Point p5, float p6, float p7, float p8)
    {
        float v8_1 = ((float) Math.sin(Math.toRadians(((double) p8))));
        float v0_1 = ((float) Math.cos(Math.toRadians(((double) p8))));
        int v1 = p5.x;
        float v3_0 = p5.y;
        p5.set(((int) ((((((float) v1) - p6) * v0_1) + p6) - ((((float) v3_0) - p7) * v8_1))), ((int) ((p7 + ((((float) v3_0) - p7) * v0_1)) + ((((float) v1) - p6) * v8_1))));
        return;
    }

    public void i()
    {
        this.p.clear();
        this.invalidate();
        return;
    }

    public boolean j(android.graphics.RectF p4, float p5, float p6)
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

    public final boolean k(com.yunke.home.view.layer.PasterLayerTouchView$j p3, float p4, float p5)
    {
        this.q.set(((int) p4), ((int) p5));
        com.yunke.home.view.layer.PasterLayerTouchView.o(this.q, p3.q.centerX(), p3.q.centerY(), (- p3.s));
        boolean v2_1 = this.q;
        return p3.q.contains(((float) v2_1.x), ((float) v2_1.y));
    }

    public com.LanSongSDK.box.LSOPoint l(com.LanSongSDK.box.LSOCamLayer p4)
    {
        com.LanSongSDK.box.LSOPoint v3_5 = new com.LanSongSDK.box.LSOPoint;
        v3_5((((p4.getPositionX() * ((float) this.getWidth())) * 1065353216) / ((float) p4.getCompWidth())), (((p4.getPositionY() * ((float) this.getHeight())) * 1065353216) / ((float) p4.getCompHeight())));
        return v3_5;
    }

    public com.LanSongSDK.box.LSORect m(com.LanSongSDK.box.LSOCamLayer p7)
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

    public final void n(android.content.Context p4)
    {
        this.j = 0;
        this.n.setColor(android.graphics.Color.parseColor("#FC2B55"));
        this.n.setAlpha(100);
        com.yunke.home.view.layer.PasterLayerTouchView.A = 0;
        this.o.setColor(android.graphics.Color.parseColor("#FC2B55"));
        this.o.setAntiAlias(1);
        return;
    }

    public void onDraw(android.graphics.Canvas p4)
    {
        super.onDraw(p4);
        java.util.Iterator v0_2 = this.p.keySet().iterator();
        while (v0_2.hasNext()) {
            ((com.yunke.home.view.layer.PasterLayerTouchView$j) this.p.get(((Integer) v0_2.next()))).b(p4);
        }
        return;
    }

    public void onSizeChanged(int p1, int p2, int p3, int p4)
    {
        super.onSizeChanged(p1, p2, p3, p4);
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p19)
    {
        int v1_3 = super.onTouchEvent(p19);
        int v2_23 = this.v;
        com.yunke.home.view.layer.PasterLayerTouchView$j v3_0 = 0;
        if (v2_23 == 0) {
            return 0;
        } else {
            v2_23.setPreviewTempSize(this.getWidth(), this.getHeight());
            if (this.y) {
                int v2_3 = p19.getAction();
                com.lansosdk.box.LSOLayerRender v4_1 = p19.getX();
                float v5_1 = p19.getY();
                int v2_13 = (v2_3 & 255);
                if (v2_13 == 0) {
                    int v15_0;
                    com.yunke.home.view.layer.PasterLayerTouchView$j v17_0;
                    if (!this.p.isEmpty()) {
                        int v2_32 = this.p.keySet().iterator();
                        int v16 = 0;
                        while (v2_32.hasNext()) {
                            int v15_3 = ((Integer) v2_32.next());
                            v17_0 = v3_0;
                            com.yunke.home.view.layer.PasterLayerTouchView$j v3_8 = ((com.yunke.home.view.layer.PasterLayerTouchView$j) this.p.get(v15_3));
                            if (v3_8 != null) {
                                if (!v3_8.D.contains(v4_1, v5_1)) {
                                    if (!this.j(v3_8.C, v4_1, v5_1)) {
                                        if ((!v3_8.E.contains(v4_1, v5_1)) || (!this.r)) {
                                            if ((!v3_8.F.contains(v4_1, v5_1)) || (!this.t)) {
                                                if ((!v3_8.H.contains(v4_1, v5_1)) || (!this.u)) {
                                                    if ((!v3_8.I.contains(v4_1, v5_1)) || (!this.u)) {
                                                        if ((!v3_8.J.contains(v4_1, v5_1)) || (!this.u)) {
                                                            if (!this.k(v3_8, v4_1, v5_1)) {
                                                                this.s();
                                                                v16 = 1;
                                                                v3_0 = v17_0;
                                                            } else {
                                                                this.k = v3_8;
                                                                com.yunke.home.view.layer.PasterLayerTouchView.z = 1;
                                                                this.j = 1;
                                                                this.l = v4_1;
                                                                this.m = v5_1;
                                                                this.invalidate();
                                                            }
                                                        } else {
                                                            this.k = v3_8;
                                                            com.yunke.home.view.layer.PasterLayerTouchView.z = 1;
                                                            this.l = v4_1;
                                                            this.m = v5_1;
                                                            this.j = 9;
                                                            this.invalidate();
                                                        }
                                                    } else {
                                                        this.k = v3_8;
                                                        com.yunke.home.view.layer.PasterLayerTouchView.z = 1;
                                                        this.l = v4_1;
                                                        this.m = v5_1;
                                                        this.j = 8;
                                                        this.invalidate();
                                                    }
                                                } else {
                                                    this.k = v3_8;
                                                    com.yunke.home.view.layer.PasterLayerTouchView.z = 1;
                                                    this.l = v4_1;
                                                    this.m = v5_1;
                                                    this.j = 7;
                                                    this.invalidate();
                                                }
                                            } else {
                                                this.k = v3_8;
                                                com.yunke.home.view.layer.PasterLayerTouchView.z = 1;
                                                this.l = v4_1;
                                                this.m = v5_1;
                                                this.j = 6;
                                                this.invalidate();
                                            }
                                        } else {
                                            this.k = v3_8;
                                            com.yunke.home.view.layer.PasterLayerTouchView.z = 1;
                                            this.l = v4_1;
                                            this.m = v5_1;
                                            this.j = 5;
                                            this.s = (this.s ^ 1);
                                            this.q(v3_8.e);
                                            this.invalidate();
                                        }
                                    } else {
                                        this.k = v3_8;
                                        com.yunke.home.view.layer.PasterLayerTouchView.z = 1;
                                        this.j = 3;
                                        this.l = v4_1;
                                        this.m = v5_1;
                                    }
                                    v1_3 = 1;
                                    v15_0 = -1;
                                } else {
                                    v15_0 = v15_3.intValue();
                                    this.j = 2;
                                    this.p(v3_8.e);
                                }
                            } else {
                                v3_0 = v17_0;
                            }
                            int v2_2 = this.v;
                            if ((v2_2 != 0) && (this.w != null)) {
                                int v2_4 = v2_2.getTouchPointLayer(v4_1, v5_1);
                                if ((v2_4 != 0) && (v2_4 != this.w)) {
                                    int v2_5 = this.j;
                                    if ((v2_5 != 2) && (v2_5 != 3)) {
                                        this.i();
                                        this.s();
                                        return v17_0;
                                    }
                                }
                            }
                            if (v16 != 0) {
                                this.i();
                            }
                        }
                        v17_0 = v3_0;
                    } else {
                        int v2_29 = this.v;
                        if (v2_29 == 0) {
                        } else {
                            int v2_6 = v2_29.getTouchPointLayer(v4_1, v5_1);
                            if ((v2_6 != 0) && (v2_6.getTouchEnable())) {
                                this.z(this.v, v2_6);
                                this.v(v2_6);
                            }
                            v17_0 = 0;
                            v15_0 = -1;
                        }
                    }
                    if ((v1_3 == 0) && ((this.k != null) && (this.j == 0))) {
                        com.yunke.home.view.layer.PasterLayerTouchView.z = v17_0;
                        this.k = 0;
                        this.invalidate();
                    }
                    if (v15_0 > 0) {
                        int v2_10 = this.j;
                        if ((v2_10 == 2) || (v2_10 == 5)) {
                            this.p.remove(Integer.valueOf(v15_0));
                            this.j = v17_0;
                            this.invalidate();
                        }
                    }
                    return v1_3;
                } else {
                    if (v2_13 != 1) {
                        if (v2_13 == 2) {
                            int v1_4 = this.j;
                            if (v1_4 != 1) {
                                if (v1_4 != 3) {
                                    if (v1_4 == 4) {
                                        int v1_5 = this.k;
                                        if (v1_5 != 0) {
                                            v1_5.h(v4_1, v5_1);
                                            this.u(this.k.e);
                                            this.invalidate();
                                        }
                                    }
                                    return 1;
                                } else {
                                    int v1_8 = this.l;
                                    com.yunke.home.view.layer.PasterLayerTouchView$j v3_4 = this.m;
                                    boolean v7_0 = this.k;
                                    if (v7_0) {
                                        v7_0.l(v1_8, v3_4, (v4_1 - v1_8), (v5_1 - v3_4));
                                        this.u(this.k.e);
                                        this.invalidate();
                                    }
                                    this.l = v4_1;
                                    this.m = v5_1;
                                    return 1;
                                }
                            } else {
                                com.yunke.home.view.layer.PasterLayerTouchView$j v3_5 = this.k;
                                if (v3_5 != null) {
                                    v3_5.i((v4_1 - this.l), (v5_1 - this.m));
                                    this.r(this.k.e);
                                    this.invalidate();
                                }
                                this.l = v4_1;
                                this.m = v5_1;
                                return 1;
                            }
                        } else {
                            if (v2_13 != 3) {
                                if (v2_13 == 5) {
                                    this.j = 4;
                                    if (this.k == null) {
                                        int v2_20 = this.p.keySet().iterator();
                                        while (v2_20.hasNext()) {
                                            com.yunke.home.view.layer.PasterLayerTouchView$j v6_6 = ((com.yunke.home.view.layer.PasterLayerTouchView$j) this.p.get(((Integer) v2_20.next())));
                                            if (this.k(v6_6, v4_1, v5_1)) {
                                                if (this.k != null) {
                                                    com.yunke.home.view.layer.PasterLayerTouchView.z = 0;
                                                }
                                                this.k = v6_6;
                                                com.yunke.home.view.layer.PasterLayerTouchView.z = 1;
                                                this.j = 1;
                                                this.l = v4_1;
                                                this.m = v5_1;
                                                v1_3 = 1;
                                            }
                                        }
                                        if ((v1_3 == 0) && ((this.k != null) && (this.j == 0))) {
                                            com.yunke.home.view.layer.PasterLayerTouchView.z = 0;
                                            this.k = 0;
                                            this.invalidate();
                                        }
                                    }
                                } else {
                                    if (v2_13 == 6) {
                                        if (p19.getAction() == 1) {
                                            int v1_17 = this.j;
                                            if (v1_17 != 6) {
                                                if (v1_17 != 7) {
                                                    if (v1_17 != 8) {
                                                        if (v1_17 == 9) {
                                                            int v1_18 = this.k;
                                                            if (v1_18 != 0) {
                                                                this.t(v1_18.e, 1119092736);
                                                                this.invalidate();
                                                            }
                                                        }
                                                    } else {
                                                        int v1_20 = this.k;
                                                        if (v1_20 != 0) {
                                                            this.t(v1_20.e, 0);
                                                            this.invalidate();
                                                        }
                                                    }
                                                } else {
                                                    int v1_22 = this.k;
                                                    if (v1_22 != 0) {
                                                        this.t(v1_22.e, -1028390912);
                                                        this.invalidate();
                                                    }
                                                }
                                            } else {
                                                int v1_24 = this.k;
                                                if (v1_24 != 0) {
                                                    this.w(v1_24.e);
                                                    this.invalidate();
                                                }
                                            }
                                        }
                                        int v1_26 = this.k;
                                        if (v1_26 != 0) {
                                            v1_26.d();
                                        }
                                        this.x();
                                        this.j = 0;
                                        return 0;
                                    }
                                }
                                return v1_3;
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
        if (this.x != null) {
            this.post(new com.yunke.home.view.layer.PasterLayerTouchView$c(this, p2));
        }
        return;
    }

    public final void q(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.x != null) {
            this.post(new com.yunke.home.view.layer.PasterLayerTouchView$f(this, p2));
        }
        return;
    }

    public final void r(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.x != null) {
            this.post(new com.yunke.home.view.layer.PasterLayerTouchView$d(this, p2));
        }
        return;
    }

    public final void s()
    {
        if (this.x != null) {
            this.post(new com.yunke.home.view.layer.PasterLayerTouchView$h(this));
        }
        return;
    }

    public void setDisableSelectLine(boolean p1)
    {
        com.yunke.home.view.layer.PasterLayerTouchView.A = p1;
        return;
    }

    public void setMattingOn(boolean p1)
    {
        this.s = p1;
        this.invalidate();
        return;
    }

    public void setOnLayerTouchListener(com.yunke.home.view.layer.PasterLayerTouchView$k p1)
    {
        this.x = p1;
        return;
    }

    public void setShowGreenIcon(boolean p1)
    {
        this.r = p1;
        this.invalidate();
        return;
    }

    public void setShowRotationBox(boolean p1)
    {
        this.u = p1;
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
        this.y = p1;
        return;
    }

    public void setTouchPlayer(com.lansosdk.box.LSOLayerRender p1)
    {
        this.v = p1;
        return;
    }

    public final void t(com.LanSongSDK.box.LSOCamLayer p2, float p3)
    {
        if (this.x != null) {
            this.post(new com.yunke.home.view.layer.PasterLayerTouchView$b(this, p2, p3));
        }
        return;
    }

    public final void u(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.x != null) {
            this.post(new com.yunke.home.view.layer.PasterLayerTouchView$e(this, p2));
        }
        return;
    }

    public final void v(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.x != null) {
            this.post(new com.yunke.home.view.layer.PasterLayerTouchView$a(this, p2));
        }
        return;
    }

    public final void w(com.LanSongSDK.box.LSOCamLayer p2)
    {
        if (this.x != null) {
            this.post(new com.yunke.home.view.layer.PasterLayerTouchView$g(this, p2));
        }
        return;
    }

    public final void x()
    {
        if (this.x != null) {
            this.post(new com.yunke.home.view.layer.PasterLayerTouchView$i(this));
        }
        return;
    }

    public void y(com.LanSongSDK.box.LSOCamLayer p2, float p3, float p4)
    {
        p2.setPosition(((p3 * ((float) p2.getCompWidth())) / ((float) this.getWidth())), ((p4 * ((float) p2.getCompHeight())) / ((float) this.getHeight())));
        com.lansosdk.box.LSOLayerRender v1_1 = this.v;
        if (v1_1 != null) {
            v1_1.forceRenderOnlyWindows();
        }
        return;
    }

    public void z(com.lansosdk.box.LSOLayerRender p4, com.LanSongSDK.box.LSOCamLayer p5)
    {
        this.v = p4;
        this.w = p5;
        this.i();
        com.yunke.home.view.layer.PasterLayerTouchView$j v4_1 = new com.yunke.home.view.layer.PasterLayerTouchView$j(this, this.getContext(), this.getWidth(), this.getHeight());
        v4_1.c(p5, this);
        java.util.LinkedHashMap v5_1 = this.p;
        Integer v0_1 = (this.i + 1);
        this.i = v0_1;
        v5_1.put(Integer.valueOf(v0_1), v4_1);
        this.invalidate();
        return;
    }
}
