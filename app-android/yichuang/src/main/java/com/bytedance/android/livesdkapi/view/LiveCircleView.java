package com.bytedance.android.livesdkapi.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveCircleView extends View {
    private int cx;
    private int cy;
    public boolean isCatonFuncOptEnabled;
    private int mCircleAlpha;
    private Paint mCirclePaint;
    private float mCircleRadius;
    private float mCircleStrokeWidth;
    private Context mContext;
    private int mInterval;
    private Paint mPaint;
    private float mStrokeWidth;
    private float radius;

    public LiveCircleView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    public LiveCircleView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveCircleView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r5 = 255(0xff, float:3.57E-43)
            r2.mCircleAlpha = r5
            r5 = 0
            r2.isCatonFuncOptEnabled = r5
            r2.init(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.view.LiveCircleView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void init(Context context, AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes((AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), R.styleable.ttlive_LiveCircleView);
        this.mStrokeWidth = (int) obtainStyledAttributes.getDimension(ZeusTransformUtils.mapRes(R.styleable.ttlive_LiveCircleView_live_strokeWidth, "styleable", "ttlive_LiveCircleView_live_strokeWidth"), UIUtils.dip2Px(context2, 1.5f));
        obtainStyledAttributes.recycle();
        this.mContext = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mPaint = new Paint();
        this.mPaint.setShader(new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, Color.parseColor("#FF1764"), Color.parseColor("#ED3495"), Shader.TileMode.MIRROR));
        this.mPaint.setAntiAlias(true);
        this.mPaint.setDither(true);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(UIUtils.dip2Px(context2, 1.5f));
        this.mCirclePaint = new Paint(this.mPaint);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.cx = getMeasuredWidth() / 2;
        this.cy = getMeasuredHeight() / 2;
        float measuredHeight = (getMeasuredHeight() / 2) - getPaddingBottom();
        this.radius = measuredHeight;
        this.mCircleRadius = measuredHeight;
        this.mInterval = getPaddingBottom();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.cx, this.cy, this.radius, this.mPaint);
        canvas.drawCircle(this.cx, this.cy, this.mCircleRadius, this.mCirclePaint);
    }

    public void setStrokeWidth(int i) {
        this.mStrokeWidth = i;
    }

    public void setFraction(float f) {
        float f2 = this.radius + (this.mInterval * f);
        float f3 = this.mStrokeWidth * (1.0f - f);
        if (!this.isCatonFuncOptEnabled || Math.abs(f2 - this.mCircleRadius) >= 0.5f || Math.abs(this.mCircleStrokeWidth - f3) >= 0.5f) {
            this.mCircleRadius = f2;
            this.mCircleStrokeWidth = f3;
            this.mCirclePaint.setStrokeWidth(f3);
            postInvalidate();
        }
    }

    public void setColors(int i, int i2) {
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, i, i2, Shader.TileMode.MIRROR);
        this.mPaint.setShader(linearGradient);
        this.mCirclePaint.setShader(linearGradient);
    }
}
