package com.yunke.home.view;
public class VoiceButton extends android.view.View {
    public static int[] q;
    public final int a;
    public android.graphics.Paint b;
    public java.util.List c;
    public int d;
    public int e;
    public com.yunke.home.view.VoiceButton$b f;
    public android.view.animation.Interpolator g;
    public final float h;
    public final float i;
    public float j;
    public int k;
    public volatile boolean l;
    public float[] m;
    public boolean n;
    public int o;
    public boolean p;

    static VoiceButton()
    {
        int[] v0_1 = new int[7];
        v0_1 = {15, 20, 25, 30, 25, 20, 15};
        com.yunke.home.view.VoiceButton.q = v0_1;
        return;
    }

    public VoiceButton(android.content.Context p2)
    {
        super(p2);
        super.a = 20;
        super.c = new java.util.ArrayList();
        super.d = 10;
        super.e = 10;
        super.g = new android.view.animation.BounceInterpolator();
        super.h = 1054280253;
        super.i = 1061997773;
        super.j = 1054280253;
        super.k = 15;
        super.l = 0;
        int v0_2 = new float[21];
        v0_2 = {1045220557, 1050253722, 1053609165, 1056964608, 1058642330, 1060320051, 1056964608, 1050253722, 1056964608, 1061997773, 1065353216, 1061997773, 1056964608, 1050253722, 1056964608, 1060320051, 1058642330, 1056964608, 1053609165, 1050253722, 1045220557};
        super.m = v0_2;
        super.n = 1;
        super.o = 0;
        super.p = 0;
        return;
    }

    public VoiceButton(android.content.Context p2, android.util.AttributeSet p3)
    {
        super(p2, p3);
        super.a = 20;
        super.c = new java.util.ArrayList();
        super.d = 10;
        super.e = 10;
        super.g = new android.view.animation.BounceInterpolator();
        super.h = 1054280253;
        super.i = 1061997773;
        super.j = 1054280253;
        super.k = 15;
        super.l = 0;
        android.graphics.Paint$Join v0_2 = new float[21];
        v0_2 = {1045220557, 1050253722, 1053609165, 1056964608, 1058642330, 1060320051, 1056964608, 1050253722, 1056964608, 1061997773, 1065353216, 1061997773, 1056964608, 1050253722, 1056964608, 1060320051, 1058642330, 1056964608, 1053609165, 1050253722, 1045220557};
        super.m = v0_2;
        super.n = 1;
        super.o = 0;
        super.p = 0;
        com.yunke.home.view.s v3_8 = new android.graphics.Paint();
        super.b = v3_8;
        v3_8.setColor(android.graphics.Color.parseColor("#2B95FD"));
        super.b.setStyle(android.graphics.Paint$Style.FILL);
        super.b.setStrokeCap(android.graphics.Paint$Cap.ROUND);
        super.b.setStrokeJoin(android.graphics.Paint$Join.ROUND);
        super.k = com.yunke.home.view.VoiceButton.l(p2, ((float) super.k));
        super.k();
        new Thread(new com.yunke.home.view.s(super)).start();
        return;
    }

    public static synthetic void a(com.yunke.home.view.VoiceButton p0)
    {
        p0.m();
        return;
    }

    public static bridge synthetic int b(com.yunke.home.view.VoiceButton p0)
    {
        return p0.o;
    }

    public static bridge synthetic boolean c(com.yunke.home.view.VoiceButton p0)
    {
        return p0.p;
    }

    public static bridge synthetic android.view.animation.Interpolator d(com.yunke.home.view.VoiceButton p0)
    {
        return p0.g;
    }

    public static bridge synthetic float e(com.yunke.home.view.VoiceButton p0)
    {
        return p0.j;
    }

    public static bridge synthetic void f(com.yunke.home.view.VoiceButton p0, int p1)
    {
        p0.o = p1;
        return;
    }

    public static bridge synthetic void g(com.yunke.home.view.VoiceButton p0, boolean p1)
    {
        p0.p = p1;
        return;
    }

    public static bridge synthetic void h(com.yunke.home.view.VoiceButton p0, float p1)
    {
        p0.j = p1;
        return;
    }

    public static bridge synthetic int[] i()
    {
        return com.yunke.home.view.VoiceButton.q;
    }

    public static int l(android.content.Context p0, float p1)
    {
        return ((int) ((p1 * p0.getResources().getDisplayMetrics().density) + 1056964608));
    }

    public void j(int p2)
    {
        int v0_0 = android.os.Message.obtain();
        v0_0.obj = Integer.valueOf(p2);
        v0_0.what = 3;
        this.f.sendMessage(v0_0);
        if (this.n) {
            this.f.removeMessages(2);
            this.f.sendEmptyMessage(2);
            this.n = 0;
        }
        return;
    }

    public final void k()
    {
        this.c.clear();
        float[] v0_1 = this.m;
        int v1 = v0_1.length;
        int v2 = 0;
        while (v2 < v1) {
            java.util.List v3_3 = v0_1[v2];
            float v4_0 = ((int) (1101004800 * v3_3));
            com.yunke.home.view.VoiceButton$a v6_0 = this.d;
            java.util.Random v5_1 = new android.graphics.RectF(((float) ((- v6_0) / 2)), ((float) ((- v4_0) / 2)), ((float) (v6_0 / 2)), ((float) (v4_0 / 2)));
            com.yunke.home.view.VoiceButton$a v6_4 = new com.yunke.home.view.VoiceButton$a(0);
            v6_4.b = v4_0;
            v6_4.a = v5_1;
            v6_4.c = new java.util.Random().nextInt(v4_0);
            v6_4.e = v3_3;
            v6_4.g = ((int) ((1065353216 / v3_3) * 1137180672));
            this.c.add(v6_4);
            v2++;
        }
        return;
    }

    public final synthetic void m()
    {
        android.os.Looper.prepare();
        this.f = new com.yunke.home.view.VoiceButton$b(this, android.os.Looper.myLooper());
        android.os.Looper.loop();
        return;
    }

    public void n()
    {
        int v0_0 = this.f;
        if (v0_0 != 0) {
            v0_0.removeCallbacksAndMessages(0);
            this.f.getLooper().quitSafely();
        }
        this.l = 1;
        return;
    }

    public void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        this.n();
        return;
    }

    public void onDraw(android.graphics.Canvas p6)
    {
        p6.save();
        p6.translate((((float) this.getWidth()) / 1073741824), (((float) this.getHeight()) / 1073741824));
        p6.translate((- (((((float) (this.c.size() - 1)) * 1065353216) / 1073741824) * ((float) (this.d + this.e)))), 0);
        java.util.Iterator v0_10 = this.c.iterator();
        while (v0_10.hasNext()) {
            p6.drawRoundRect(((com.yunke.home.view.VoiceButton$a) v0_10.next()).a, 1084227584, 1084227584, this.b);
            p6.translate(((float) (this.d + this.e)), 0);
        }
        p6.restore();
        return;
    }

    public void onSizeChanged(int p1, int p2, int p3, int p4)
    {
        super.onSizeChanged(p1, p2, p3, p4);
        if ((this.f != null) && (!this.l)) {
            this.f.sendEmptyMessage(1);
        }
        return;
    }
}
