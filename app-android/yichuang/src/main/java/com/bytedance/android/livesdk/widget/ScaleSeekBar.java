package com.bytedance.android.livesdk.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ScaleSeekBar extends AppCompatSeekBar {
    private final Paint a;
    private final float b;
    private String c;
    private String d;
    private int e;
    private float f;
    private float g;
    private int h;

    public ScaleSeekBar(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ScaleSeekBar(android.content.Context r6, android.util.AttributeSet r7, int r8) {
        /*
            r5 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.content.Context r6 = (android.content.Context) r6
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            android.util.AttributeSet r7 = (android.util.AttributeSet) r7
            r5.<init>(r6, r7, r8)
            r8 = -1
            r5.e = r8
            r0 = 1106247680(0x41f00000, float:30.0)
            r5.f = r0
            r2 = 1092616192(0x41200000, float:10.0)
            r5.g = r2
            int[] r3 = com.byted.broadcast.lite.R.styleable.ttlive_ScaleSeekBar
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r7, r3)
            if (r6 == 0) goto La5
            int r7 = com.byted.broadcast.lite.R.styleable.ttlive_ScaleSeekBar_ttlive_textColor
            java.lang.String r3 = "styleable"
            java.lang.String r4 = "ttlive_ScaleSeekBar_ttlive_textColor"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r3, r4)
            int r7 = r6.getColor(r7, r8)
            r5.e = r7
            int r7 = com.byted.broadcast.lite.R.styleable.ttlive_ScaleSeekBar_ttlive_textSize
            java.lang.String r8 = "ttlive_ScaleSeekBar_ttlive_textSize"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r3, r8)
            float r7 = r6.getDimension(r7, r0)
            r5.f = r7
            int r7 = com.byted.broadcast.lite.R.styleable.ttlive_ScaleSeekBar_ttlive_textMarginBottom
            java.lang.String r8 = "ttlive_ScaleSeekBar_ttlive_textMarginBottom"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r3, r8)
            float r7 = r6.getDimension(r7, r2)
            r5.g = r7
            int r7 = com.byted.broadcast.lite.R.styleable.ttlive_ScaleSeekBar_ttlive_textInterval
            java.lang.String r8 = "ttlive_ScaleSeekBar_ttlive_textInterval"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r3, r8)
            r8 = 1077936128(0x40400000, float:3.0)
            android.content.res.Resources r0 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r5, r1)
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r0 = r0 * r8
            r8 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r8
            int r8 = (int) r0
            int r7 = r6.getDimensionPixelOffset(r7, r8)
            r5.h = r7
            int r7 = com.byted.broadcast.lite.R.styleable.ttlive_ScaleSeekBar_ttlive_textStart
            java.lang.String r8 = "ttlive_ScaleSeekBar_ttlive_textStart"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r3, r8)
            java.lang.String r7 = r6.getString(r7)
            r5.d = r7
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            java.lang.String r8 = ""
            if (r7 == 0) goto L8c
            r5.d = r8
        L8c:
            int r7 = com.byted.broadcast.lite.R.styleable.ttlive_ScaleSeekBar_ttlive_textEnd
            java.lang.String r0 = "ttlive_ScaleSeekBar_ttlive_textEnd"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r3, r0)
            java.lang.String r7 = r6.getString(r7)
            r5.c = r7
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto La2
            r5.c = r8
        La2:
            r6.recycle()
        La5:
            android.graphics.Paint r6 = new android.graphics.Paint
            r6.<init>()
            r5.a = r6
            int r7 = r5.e
            r6.setColor(r7)
            float r7 = r5.f
            r6.setTextSize(r7)
            r7 = 1
            r6.setAntiAlias(r7)
            float r7 = r6.descent()
            float r6 = r6.ascent()
            float r7 = r7 - r6
            r5.b = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.ScaleSeekBar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        if (mode == Integer.MIN_VALUE) {
            measuredHeight = ((int) (((this.a.descent() - this.a.ascent()) + this.g) * 2.0f)) + getMeasuredHeight();
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    public synchronized void onDraw(Canvas canvas) {
        int bottom = getBottom();
        int top = getTop();
        setBottom((int) (bottom - ((this.b + getPaddingTop()) + this.g)));
        setTop((int) (top + this.b + getPaddingTop() + this.g));
        canvas.save();
        canvas.translate(0.0f, this.b + getPaddingTop() + this.g);
        super.onDraw(canvas);
        canvas.restore();
        setBottom(bottom);
        setTop(top);
        String str = this.d + String.valueOf(getProgress()) + this.c;
        if (com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && Build.VERSION.SDK_INT >= 17) {
            canvas.drawText(str, ((getWidth() - getPaddingLeft()) - getPaddingRight()) - ((((((getWidth() - getPaddingLeft()) - getPaddingRight()) * r0) / 100) - getPaddingStart()) + (this.a.measureText(str) / 2.0f)), (this.b + getPaddingTop()) - this.h, this.a);
        } else {
            canvas.drawText(str, (((((getWidth() - getPaddingLeft()) - getPaddingRight()) * r0) / 100) + getPaddingLeft()) - (this.a.measureText(str) / 2.0f), (this.b + getPaddingTop()) - this.h, this.a);
        }
    }
}
