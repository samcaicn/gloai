package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.RectF;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RotateHeadView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class an extends View {
    private Paint a;
    private Paint b;
    private int c;
    private int d;
    private int e;
    private int f;
    private Context g;
    private int h;
    private int i;
    private int j;
    private int k;
    private RectF l;
    private a m;
    private a n;
    private PathEffect o;
    private float p;
    private float q;
    private float r;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public an(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r2.b = r0
            r0 = 12
            r2.j = r0
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.an.<init>(android.content.Context):void");
    }

    private void a(Context context) {
        this.g = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.e = 0;
        this.f = 0;
        this.l = new RectF();
        this.m = new a(0);
        this.n = new a(0);
        this.o = new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f);
        this.p = UIUtils.dip2Px(this.g, 1.9f);
        this.q = UIUtils.dip2Px(this.g, 2.0f);
        this.r = UIUtils.dip2Px(this.g, 2.0f) / 2.0f;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = View.MeasureSpec.getSize(i);
        this.d = View.MeasureSpec.getSize(i2);
        float dip2Px = UIUtils.dip2Px(this.g, 1.0f);
        this.l.set(dip2Px, dip2Px, this.c - dip2Px, this.d - dip2Px);
    }

    public void setColor(int i) {
        this.k = i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.a == null) {
            Paint paint = new Paint();
            this.a = paint;
            paint.setAntiAlias(true);
            this.a.setStyle(Paint.Style.STROKE);
        }
        this.a.setColor(this.k);
        this.a.setPathEffect(this.o);
        this.a.setStrokeWidth(this.p);
        canvas.drawArc(this.l, this.e / 4.0f, 359.0f, false, this.a);
        this.a.setPathEffect(null);
        int a2 = a(this.e);
        if (this.e % 90 == 45) {
            int i = this.f;
            int i2 = this.h;
            this.i = (i - i2) - 1;
            this.f = i2 + 1;
        }
        if (a2 == 0) {
            this.f += this.i;
        }
        this.a.setStrokeWidth(this.q);
        canvas.drawArc(this.l, this.f - this.j, a2, false, this.a);
        this.m.a(this.f - this.j);
        this.n.a((this.f - this.j) + a2);
        this.b.setColor(this.k);
        canvas.drawCircle(this.m.a(), this.m.b(), this.r, this.b);
        canvas.drawCircle(this.n.a(), this.n.b(), this.r, this.b);
        int i3 = this.f;
        this.h = a2 + i3;
        this.e = (this.e + 1) % 360;
        this.f = (i3 + 1) % 360;
        postInvalidateDelayed(15L);
    }

    public int a(int i) {
        int sin = (int) (Math.sin((i * 3.141592653589793d) / 90.0d) * 345.0d * (-1.0d));
        return ((i < 0 || i >= 45) && (135 > i || i >= 225) && (315 > i || i >= 360)) ? sin : -sin;
    }

    /* compiled from: RotateHeadView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a {
        float a = 2.0f;
        private float c;
        private float d;

        public a(int i) {
            a(i);
        }

        public float a() {
            return this.c;
        }

        public float b() {
            return this.d;
        }

        public void a(int i) {
            float dip2Px = (an.this.c - UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.this.g, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2.0f)) / this.a;
            double d = (i * 3.141592653589793d) / 180.0d;
            this.c = (an.this.c / this.a) + (((float) Math.cos(d)) * dip2Px);
            this.d = (an.this.d / this.a) + (((float) Math.sin(d)) * dip2Px);
        }
    }
}
