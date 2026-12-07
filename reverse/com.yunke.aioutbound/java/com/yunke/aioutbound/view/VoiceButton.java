package com.yunke.aioutbound.view;
public class VoiceButton extends android.view.View {
    public static final int[] l;
    public final android.graphics.Paint a;
    public final java.util.ArrayList b;
    public final int c;
    public final int d;
    public ka e;
    public final android.view.animation.BounceInterpolator f;
    public float g;
    public boolean h;
    public boolean i;
    public int j;
    public boolean k;

    static VoiceButton()
    {
        int[] v0_1 = new int[7];
        v0_1 = {15, 20, 25, 30, 25, 20, 15};
        com.yunke.aioutbound.view.VoiceButton.l = v0_1;
        return;
    }

    public VoiceButton(android.content.Context p1)
    {
        super(p1);
        super.b = new java.util.ArrayList();
        super.c = 8;
        super.d = 16;
        super.f = new android.view.animation.BounceInterpolator();
        super.g = 1054280253;
        super.h = 1;
        super.i = 0;
        super.j = 0;
        super.k = 0;
        return;
    }

    public VoiceButton(android.content.Context p13, android.util.AttributeSet p14)
    {
        super(p13, p14);
        ie4 v14_2 = new java.util.ArrayList();
        super.b = v14_2;
        super.c = 8;
        super.d = 16;
        super.f = new android.view.animation.BounceInterpolator();
        super.g = 1054280253;
        float[] v2 = new float[30];
        v2 = {1045220557, 1050253722, 1056964608, 1061997773, 1056964608, 1058642330, 1060320051, 1056964608, 1061997773, 1065353216, 1061997773, 1056964608, 1060320051, 1058642330, 1056964608, 1061997773, 1065353216, 1061997773, 1056964608, 1061997773, 1065353216, 1061997773, 1060320051, 1056964608, 1061997773, 1065353216, 1061997773, 1056964608, 1050253722, 1045220557};
        super.h = 1;
        super.i = 0;
        super.j = 0;
        super.k = 0;
        int v5_1 = new android.graphics.Paint();
        super.a = v5_1;
        v5_1.setColor(android.graphics.Color.parseColor("#2B95FD"));
        v5_1.setStyle(android.graphics.Paint$Style.FILL);
        v5_1.setStrokeCap(android.graphics.Paint$Cap.ROUND);
        v5_1.setStrokeJoin(android.graphics.Paint$Join.ROUND);
        p13.getResources().getDisplayMetrics();
        v14_2.clear();
        Thread v13_3 = 0;
        while (v13_3 < 30) {
            int v5_2 = v2[v13_3];
            int v6_7 = ((int) (1109393408 * v5_2));
            ez4 v8_0 = super.c;
            java.util.Random v7_1 = new android.graphics.RectF(((float) ((- v8_0) / 2)), ((float) ((- v6_7) / 2)), ((float) (v8_0 / 2)), ((float) (v6_7 / 2)));
            ez4 v8_4 = new ez4();
            v8_4.d = 1;
            v8_4.e = 1065353216;
            v8_4.f = 0;
            v8_4.g = 0;
            v8_4.b = v6_7;
            v8_4.a = v7_1;
            v8_4.c = new java.util.Random().nextInt(v6_7);
            v8_4.e = (1073741824 * v5_2);
            v8_4.g = ((int) ((1065353216 / v5_2) * 1137180672));
            v14_2.add(v8_4);
            v13_3++;
        }
        new Thread(new ie4(super, 8)).start();
        return;
    }

    public final void a(int p2)
    {
        this.i = 1;
        int v0_2 = android.os.Message.obtain();
        v0_2.obj = Integer.valueOf(p2);
        v0_2.what = 3;
        this.e.sendMessage(v0_2);
        if (this.h) {
            this.e.removeMessages(2);
            this.e.sendEmptyMessage(2);
            this.h = 0;
        }
        return;
    }

    public final void b()
    {
        this.e.removeCallbacksAndMessages(0);
        this.e.getLooper().quit();
        return;
    }

    public final void onDraw(android.graphics.Canvas p9)
    {
        p9.save();
        p9.translate((((float) this.getWidth()) / 1073741824), (((float) this.getHeight()) / 1073741824));
        java.util.ArrayList v0_0 = this.b;
        float v1_2 = ((float) (this.c + this.d));
        p9.translate((- (((((float) (v0_0.size() - 1)) * 1065353216) / 1073741824) * v1_2)), 0);
        int v2_7 = v0_0.size();
        int v4 = 0;
        while (v4 < v2_7) {
            android.graphics.RectF v5_0 = v0_0.get(v4);
            v4++;
            p9.drawRoundRect(((ez4) v5_0).a, 1084227584, 1084227584, this.a);
            p9.translate(v1_2, 0);
        }
        p9.restore();
        return;
    }

    public final void onSizeChanged(int p1, int p2, int p3, int p4)
    {
        super.onSizeChanged(p1, p2, p3, p4);
        this.e.sendEmptyMessage(1);
        return;
    }
}
