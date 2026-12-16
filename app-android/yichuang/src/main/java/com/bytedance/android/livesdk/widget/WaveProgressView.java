package com.bytedance.android.livesdk.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WaveProgressView extends View {
    private final Paint a;
    private final Map<Float, Path> b;
    private int c;
    private int d;
    private String e;
    private int f;
    private int g;
    private float h;
    private float i;
    private ValueAnimator j;
    private Path k;

    public WaveProgressView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WaveProgressView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            java.util.Hashtable r5 = new java.util.Hashtable
            r5.<init>()
            r2.b = r5
            java.lang.String r5 = ""
            r2.e = r5
            r5 = 180(0xb4, float:2.52E-43)
            r2.f = r5
            r5 = -16776961(0xffffffffff0000ff, float:-1.7014636E38)
            r2.g = r5
            r5 = 1056964608(0x3f000000, float:0.5)
            r2.h = r5
            r5 = 1065353216(0x3f800000, float:1.0)
            r2.i = r5
            int[] r5 = com.byted.broadcast.lite.R.styleable.WaveProgressView
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r5)
            int r4 = com.byted.broadcast.lite.R.styleable.WaveProgressView_wave_progress_text_size
            java.lang.String r5 = "styleable"
            java.lang.String r0 = "WaveProgressView_wave_progress_text_size"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            int r0 = r2.f
            int r4 = r3.getDimensionPixelSize(r4, r0)
            r2.f = r4
            int r4 = com.byted.broadcast.lite.R.styleable.WaveProgressView_wave_progress_color
            java.lang.String r0 = "WaveProgressView_wave_progress_color"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            int r0 = r2.g
            int r4 = r3.getColor(r4, r0)
            r2.g = r4
            int r4 = com.byted.broadcast.lite.R.styleable.WaveProgressView_wave_progress_text
            java.lang.String r0 = "WaveProgressView_wave_progress_text"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.String r4 = r3.getString(r4)
            if (r4 == 0) goto L69
            r2.e = r4
        L69:
            r3.recycle()
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>()
            r2.a = r3
            int r4 = r2.g
            r3.setColor(r4)
            android.graphics.Typeface r4 = android.graphics.Typeface.DEFAULT_BOLD
            r3.setTypeface(r4)
            android.graphics.Paint$Style r4 = android.graphics.Paint.Style.FILL
            r3.setStyle(r4)
            int r4 = r2.f
            float r4 = (float) r4
            r3.setTextSize(r4)
            r4 = 1
            r3.setDither(r4)
            r3 = 2
            float[] r3 = new float[r3]
            r3 = {x00be: FILL_ARRAY_DATA , data: [-1082130432, 0} // fill-array
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofFloat(r3)
            r2.j = r3
            r0 = 1500(0x5dc, double:7.41E-321)
            r3.setDuration(r0)
            android.animation.ValueAnimator r3 = r2.j
            android.view.animation.LinearInterpolator r5 = new android.view.animation.LinearInterpolator
            r5.<init>()
            r3.setInterpolator(r5)
            android.animation.ValueAnimator r3 = r2.j
            r5 = -1
            r3.setRepeatCount(r5)
            android.animation.ValueAnimator r3 = r2.j
            r3.setRepeatMode(r4)
            android.animation.ValueAnimator r3 = r2.j
            com.bytedance.android.livesdk.widget.-$$Lambda$WaveProgressView$X4H4PC9EMWDx6mIOeo6aLzo2uyc r4 = new com.bytedance.android.livesdk.widget.-$$Lambda$WaveProgressView$X4H4PC9EMWDx6mIOeo6aLzo2uyc
            r4.<init>()
            r3.addUpdateListener(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.WaveProgressView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        this.i = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
        postInvalidate();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.k = null;
        this.b.clear();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(380, 1073741824);
        }
        if (View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(380, 1073741824);
        }
        setMeasuredDimension(i, i2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.c = getWidth();
        this.d = getHeight();
        this.a.setColor(this.g);
        float measureText = (int) ((this.c / 2) - (this.a.measureText(this.e) / 2.0f));
        float ascent = (int) ((this.d / 2) - ((this.a.ascent() + this.a.descent()) / 2.0f));
        canvas.drawText(this.e, measureText, ascent, this.a);
        if (this.k == null) {
            Path path = new Path();
            this.k = path;
            float f = this.c / 2;
            int i = this.d;
            path.addCircle(f, i / 2, i / 2, Path.Direction.CW);
            this.k.close();
        }
        canvas.clipPath(this.k);
        Path wavePath = getWavePath();
        canvas.translate(this.c * this.i, 0.0f);
        canvas.drawPath(wavePath, this.a);
        canvas.clipPath(wavePath);
        this.a.setColor(-1);
        canvas.drawText(this.e, measureText - (this.c * this.i), ascent, this.a);
    }

    private Path getWavePath() {
        float f = this.h;
        if (!this.b.containsKey(Float.valueOf(f))) {
            Path path = new Path();
            float f2 = 1.0f - f;
            path.moveTo(0.0f, this.d * f2);
            float f3 = this.c / 4;
            float f4 = this.d * f2;
            for (int i = 0; i < 2; i++) {
                int i2 = i * 4;
                path.quadTo((i2 + 1) * f3, f4 - (this.d * 0.1f), (i2 + 2) * f3, f4);
                path.quadTo((i2 + 3) * f3, (this.d * 0.1f) + f4, (i2 + 4) * f3, f4);
            }
            path.lineTo(this.c * 2, this.d);
            path.lineTo(0.0f, this.d);
            path.close();
            this.b.put(Float.valueOf(f), path);
        }
        return (Path) ZeusTransformUtils.preCheckCast(this.b.get(Float.valueOf(f)), Path.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getText() {
        return this.e;
    }

    public void setText(String str) {
        this.e = str;
    }

    public int getTextSize() {
        return this.f;
    }

    public void setTextSize(int i) {
        this.f = i;
    }

    public int getColor() {
        return this.g;
    }

    public void setColor(int i) {
        this.g = i;
    }

    public float getProgress() {
        return this.h;
    }

    public void setProgress(float f) {
        if (f > 1.0f || f < 0.0f) {
            return;
        }
        this.h = f;
        postInvalidate();
    }
}
