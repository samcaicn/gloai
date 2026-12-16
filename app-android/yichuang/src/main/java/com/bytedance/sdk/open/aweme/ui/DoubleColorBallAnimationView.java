package com.bytedance.sdk.open.aweme.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DoubleColorBallAnimationView extends View {
    private final float a;
    private final float b;
    private final float c;
    private final float d;
    private final float e;
    private final long f;
    private int g;
    private int h;
    private Paint i;
    private final PorterDuffXfermode j;
    private float k;
    private boolean l;
    private boolean m;
    private int n;
    private boolean o;
    private long p;
    private int q;
    private float r;
    private float s;
    private float t;
    private float u;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DoubleColorBallAnimationView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r0 = 0
            r2.<init>(r3, r4, r0)
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.open.aweme.ui.DoubleColorBallAnimationView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DoubleColorBallAnimationView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            r4 = 1048576000(0x3e800000, float:0.25)
            r2.a = r4
            r4 = 1052770304(0x3ec00000, float:0.375)
            r2.b = r4
            r4 = 1042536202(0x3e23d70a, float:0.16)
            r2.c = r4
            r4 = 1050924810(0x3ea3d70a, float:0.32)
            r2.d = r4
            r4 = 1137180672(0x43c80000, float:400.0)
            r2.e = r4
            r4 = 17
            r2.f = r4
            android.graphics.PorterDuffXfermode r4 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.XOR
            r4.<init>(r5)
            r2.j = r4
            r4 = 0
            r2.l = r4
            r2.m = r4
            r2.n = r4
            r2.o = r4
            r4 = -1
            r2.p = r4
            r4 = -1
            r2.q = r4
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.open.aweme.ui.DoubleColorBallAnimationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private float a(float f) {
        return ((double) f) < 0.5d ? 2.0f * f * f : ((f * 2.0f) * (2.0f - f)) - 1.0f;
    }

    private void a(Context context) {
        this.g = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getColor(ZeusTransformUtils.mapRes(R.color.aweme_open_loading_color1, "color", "aweme_open_loading_color1"));
        this.h = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getColor(ZeusTransformUtils.mapRes(R.color.aweme_open_loading_color2, "color", "aweme_open_loading_color2"));
    }

    private Paint d() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    private void e() {
        this.p = -1L;
        if (this.q <= 0) {
            setProgressBarInfo(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.default_loading_side, "dimen", "default_loading_side")));
        }
        int min = Math.min(getMeasuredHeight(), getMeasuredWidth());
        if (this.q > min && min > 0) {
            setProgressBarInfo(min);
        }
        if (this.i == null) {
            this.i = d();
        }
        this.m = true;
    }

    public boolean a() {
        return this.o;
    }

    public void b() {
        e();
        this.o = true;
        this.l = true;
        postInvalidate();
    }

    public void c() {
        this.o = false;
        this.m = false;
        this.k = 0.0f;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if ((a() || !this.l) && this.m) {
            if (this.l) {
                long nanoTime = System.nanoTime() / 1000000;
                if (this.p < 0) {
                    this.p = nanoTime;
                }
                float f = ((float) (nanoTime - this.p)) / 400.0f;
                this.k = f;
                int i = (int) f;
                r1 = ((this.n + i) & 1) == 1;
                this.k = f - i;
            }
            float a = a(this.k);
            float f2 = this.q;
            int saveLayer = canvas.saveLayer(0.0f, 0.0f, f2, f2, this.i, 31);
            float f3 = (this.u * a) + this.t;
            double d = a;
            float f4 = a * 2.0f;
            if (d >= 0.5d) {
                f4 = 2.0f - f4;
            }
            float f5 = this.s;
            float f6 = (0.25f * f4 * f5) + f5;
            this.i.setColor(r1 ? this.h : this.g);
            canvas.drawCircle(f3, this.r, f6, this.i);
            float f7 = this.q - f3;
            float f8 = this.s;
            float f9 = f8 - ((f4 * 0.375f) * f8);
            this.i.setColor(r1 ? this.g : this.h);
            this.i.setXfermode(this.j);
            canvas.drawCircle(f7, this.r, f9, this.i);
            this.i.setXfermode(null);
            canvas.restoreToCount(saveLayer);
            postInvalidateDelayed(17L);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.q <= min || min <= 0) {
            return;
        }
        setProgressBarInfo(min);
    }

    public void setCycleBias(int i) {
        this.n = i;
    }

    public void setProgress(float f) {
        if (!this.m) {
            e();
        }
        this.k = f;
        this.o = false;
        this.l = false;
        postInvalidate();
    }

    public void setProgressBarInfo(int i) {
        if (i > 0) {
            this.q = i;
            float f = i;
            this.r = f / 2.0f;
            float f2 = (i >> 1) * 0.32f;
            this.s = f2;
            float f3 = (0.16f * f) + f2;
            this.t = f3;
            this.u = f - (f3 * 2.0f);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            b();
        } else {
            c();
        }
    }
}
