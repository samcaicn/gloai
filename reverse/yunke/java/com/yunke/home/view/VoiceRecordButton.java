package com.yunke.home.view;
public class VoiceRecordButton extends android.view.View {
    public static int[] s;
    public final int a;
    public android.graphics.Paint b;
    public java.util.List c;
    public int d;
    public int e;
    public com.yunke.home.view.VoiceRecordButton$b f;
    public android.view.animation.Interpolator g;
    public final float h;
    public final float i;
    public float j;
    public int k;
    public volatile boolean l;
    public volatile boolean m;
    public float[] n;
    public boolean o;
    public boolean p;
    public int q;
    public boolean r;

    static VoiceRecordButton()
    {
        int[] v0_1 = new int[7];
        v0_1 = {15, 20, 25, 30, 25, 20, 15};
        com.yunke.home.view.VoiceRecordButton.s = v0_1;
        return;
    }

    public VoiceRecordButton(android.content.Context p3)
    {
        super(p3);
        super.a = 40;
        super.c = new java.util.ArrayList();
        super.d = 8;
        super.e = (8 * 2);
        super.g = new android.view.animation.BounceInterpolator();
        super.h = 1054280253;
        super.i = 1061997773;
        super.j = 1054280253;
        super.k = 15;
        super.l = 0;
        super.m = 0;
        int v1_2 = new float[30];
        v1_2 = {1045220557, 1050253722, 1056964608, 1061997773, 1056964608, 1058642330, 1060320051, 1056964608, 1061997773, 1065353216, 1061997773, 1056964608, 1060320051, 1058642330, 1056964608, 1061997773, 1065353216, 1061997773, 1056964608, 1061997773, 1065353216, 1061997773, 1060320051, 1056964608, 1061997773, 1065353216, 1061997773, 1056964608, 1050253722, 1045220557};
        super.n = v1_2;
        super.o = 1;
        super.p = 0;
        super.q = 0;
        super.r = 0;
        super.n(p3, 0);
        return;
    }

    public VoiceRecordButton(android.content.Context p3, android.util.AttributeSet p4)
    {
        super(p3, p4);
        super.a = 40;
        super.c = new java.util.ArrayList();
        super.d = 8;
        super.e = (8 * 2);
        super.g = new android.view.animation.BounceInterpolator();
        super.h = 1054280253;
        super.i = 1061997773;
        super.j = 1054280253;
        super.k = 15;
        super.l = 0;
        super.m = 0;
        int v1_2 = new float[30];
        v1_2 = {1045220557, 1050253722, 1056964608, 1061997773, 1056964608, 1058642330, 1060320051, 1056964608, 1061997773, 1065353216, 1061997773, 1056964608, 1060320051, 1058642330, 1056964608, 1061997773, 1065353216, 1061997773, 1056964608, 1061997773, 1065353216, 1061997773, 1060320051, 1056964608, 1061997773, 1065353216, 1061997773, 1056964608, 1050253722, 1045220557};
        super.n = v1_2;
        super.o = 1;
        super.p = 0;
        super.q = 0;
        super.r = 0;
        super.n(p3, p4);
        return;
    }

    public static bridge synthetic int a(com.yunke.home.view.VoiceRecordButton p0)
    {
        return p0.q;
    }

    public static bridge synthetic boolean b(com.yunke.home.view.VoiceRecordButton p0)
    {
        return p0.r;
    }

    public static bridge synthetic boolean c(com.yunke.home.view.VoiceRecordButton p0)
    {
        return p0.p;
    }

    public static bridge synthetic com.yunke.home.view.VoiceRecordButton$b d(com.yunke.home.view.VoiceRecordButton p0)
    {
        return p0.f;
    }

    public static bridge synthetic android.view.animation.Interpolator e(com.yunke.home.view.VoiceRecordButton p0)
    {
        return p0.g;
    }

    public static bridge synthetic float f(com.yunke.home.view.VoiceRecordButton p0)
    {
        return p0.j;
    }

    public static bridge synthetic void g(com.yunke.home.view.VoiceRecordButton p0, int p1)
    {
        p0.q = p1;
        return;
    }

    public static bridge synthetic void h(com.yunke.home.view.VoiceRecordButton p0, boolean p1)
    {
        p0.r = p1;
        return;
    }

    public static bridge synthetic void i(com.yunke.home.view.VoiceRecordButton p0, float p1)
    {
        p0.j = p1;
        return;
    }

    public static bridge synthetic int[] j()
    {
        return com.yunke.home.view.VoiceRecordButton.s;
    }

    public static int m(android.content.Context p0, float p1)
    {
        return ((int) ((p1 * p0.getResources().getDisplayMetrics().density) + 1056964608));
    }

    public void k(int p2)
    {
        if (this.f != null) {
            this.p = 1;
            int v0_3 = android.os.Message.obtain();
            v0_3.obj = Integer.valueOf(p2);
            v0_3.what = 3;
            this.f.sendMessage(v0_3);
            if (this.o) {
                this.f.removeMessages(2);
                this.f.sendEmptyMessage(2);
                this.o = 0;
            }
        }
        return;
    }

    public final void l()
    {
        this.c.clear();
        float[] v0_1 = this.n;
        int v1 = v0_1.length;
        int v2 = 0;
        while (v2 < v1) {
            java.util.List v3_3 = v0_1[v2];
            float v4_0 = ((int) (1109393408 * v3_3));
            com.yunke.home.view.VoiceRecordButton$a v6_0 = this.d;
            java.util.Random v5_1 = new android.graphics.RectF(((float) ((- v6_0) / 2)), ((float) ((- v4_0) / 2)), ((float) (v6_0 / 2)), ((float) (v4_0 / 2)));
            com.yunke.home.view.VoiceRecordButton$a v6_4 = new com.yunke.home.view.VoiceRecordButton$a(0);
            v6_4.b = v4_0;
            v6_4.a = v5_1;
            v6_4.c = new java.util.Random().nextInt(v4_0);
            v6_4.e = (1073741824 * v3_3);
            v6_4.g = ((int) ((1065353216 / v3_3) * 1137180672));
            this.c.add(v6_4);
            v2++;
        }
        return;
    }

    public final void n(android.content.Context p2, android.util.AttributeSet p3)
    {
        android.os.Looper v3_1 = new android.graphics.Paint();
        this.b = v3_1;
        v3_1.setColor(android.graphics.Color.parseColor("#2B95FD"));
        this.b.setStyle(android.graphics.Paint$Style.FILL);
        this.b.setStrokeCap(android.graphics.Paint$Cap.ROUND);
        this.b.setStrokeJoin(android.graphics.Paint$Join.ROUND);
        this.k = com.yunke.home.view.VoiceRecordButton.m(p2, ((float) this.k));
        this.l();
        this.f = new com.yunke.home.view.VoiceRecordButton$b(this, android.os.Looper.getMainLooper());
        return;
    }

    public void o(boolean p1)
    {
        this.p = p1;
        return;
    }

    public void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        this.q();
        return;
    }

    public void onDraw(android.graphics.Canvas p6)
    {
        p6.save();
        p6.translate((((float) this.getWidth()) / 1073741824), (((float) this.getHeight()) / 1073741824));
        p6.translate((- (((((float) (this.c.size() - 1)) * 1065353216) / 1073741824) * ((float) (this.d + this.e)))), 0);
        java.util.Iterator v0_10 = this.c.iterator();
        while (v0_10.hasNext()) {
            p6.drawRoundRect(((com.yunke.home.view.VoiceRecordButton$a) v0_10.next()).a, 1084227584, 1084227584, this.b);
            p6.translate(((float) (this.d + this.e)), 0);
        }
        p6.restore();
        return;
    }

    public void p()
    {
        this.q();
        return;
    }

    public final void q()
    {
        this.l = 0;
        this.m = 1;
        this.p = 0;
        com.yunke.home.view.VoiceRecordButton$b v2_1 = this.f;
        if (v2_1 != null) {
            v2_1.removeCallbacksAndMessages(0);
        }
        return;
    }

    public final void r()
    {
        int v0_0 = this.f;
        if (v0_0 != 0) {
            v0_0.removeMessages(1);
            this.f.removeMessages(2);
            this.f.removeMessages(3);
            this.f.removeMessages(4);
            return;
        } else {
            return;
        }
    }

    public void s()
    {
        if ((this.f != null) && (!this.l)) {
            this.m = 0;
            this.l = 1;
            this.p = 1;
            this.r();
            this.j = 1054280253;
            this.f.sendEmptyMessage(1);
            return;
        } else {
            return;
        }
    }

    public void t()
    {
        if ((this.f != null) && (this.l)) {
            this.m = 1;
            this.l = 0;
            this.p = 0;
            this.r();
            return;
        } else {
            return;
        }
    }
}
