package com.bytedance.android.livesdk.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class EdgeTransparentView extends FrameLayout {
    private Paint a;
    private int b;
    private float c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int[] j;
    private float[] k;

    public EdgeTransparentView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public EdgeTransparentView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r5 = 0
            r2.b = r5
            r5 = 0
            r2.c = r5
            r5 = 1
            r2.d = r5
            int r0 = r5 << r5
            r2.e = r0
            r0 = 1
            r1 = 2
            int r0 = r0 << r1
            r2.f = r0
            int r5 = r5 << 3
            r2.g = r5
            int[] r5 = new int[r1]
            r5 = {x003e: FILL_ARRAY_DATA , data: [-1, 0} // fill-array
            r2.j = r5
            float[] r5 = new float[r1]
            r5 = {x0046: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            r2.k = r5
            r2.a(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.EdgeTransparentView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void a(Context context, AttributeSet attributeSet) {
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public void a(int i, float f) {
        this.b = i;
        this.c = f;
        invalidate();
    }

    public void a(int[] iArr, float[] fArr) {
        this.j = iArr;
        this.k = fArr;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
        this.h = getWidth();
        this.i = getHeight();
    }

    public void a() {
        this.a.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.c, this.j, this.k, Shader.TileMode.CLAMP));
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        if ((this.b & this.d) != 0) {
            canvas.drawRect(0.0f, 0.0f, this.h, this.c, this.a);
        }
        if ((this.b & this.e) != 0) {
            int save = canvas.save();
            canvas.rotate(180.0f, this.h / 2.0f, this.i / 2.0f);
            canvas.drawRect(0.0f, 0.0f, this.h, this.c, this.a);
            canvas.restoreToCount(save);
        }
        float f = (this.i - this.h) / 2.0f;
        if ((this.b & this.f) != 0) {
            int save2 = canvas.save();
            canvas.rotate(270.0f, this.h / 2.0f, this.i / 2.0f);
            canvas.translate(0.0f, f);
            canvas.drawRect(0.0f - f, 0.0f, this.h + f, this.c, this.a);
            canvas.restoreToCount(save2);
        }
        if ((this.b & this.g) != 0) {
            int save3 = canvas.save();
            canvas.rotate(90.0f, this.h / 2.0f, this.i / 2.0f);
            canvas.translate(0.0f, f);
            canvas.drawRect(0.0f - f, 0.0f, this.h + f, this.c, this.a);
            canvas.restoreToCount(save3);
        }
        canvas.restoreToCount(saveLayer);
        return drawChild;
    }
}
