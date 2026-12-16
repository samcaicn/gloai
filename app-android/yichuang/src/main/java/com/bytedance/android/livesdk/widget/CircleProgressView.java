package com.bytedance.android.livesdk.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CircleProgressView extends View {
    private Paint a;
    private RectF b;
    private float c;
    private int d;
    private boolean e;
    private float f;

    public CircleProgressView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.b = new RectF();
        this.e = false;
        this.f = 0.0f;
        a();
    }

    public void setCounterClockWise(boolean z) {
        this.e = z;
    }

    public void setBorderColor(int i) {
        this.d = i;
        this.a.setColor(i);
    }

    public void setBorderWidth(float f) {
        this.c = f;
        this.a.setStrokeWidth(f);
    }

    private void a() {
        this.c = ZeusTransformUtils.getResources(this, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_shortcut_border_width, "dimen", "ttlive_shortcut_border_width"));
        this.d = ZeusTransformUtils.getResources(this, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getColor(ZeusTransformUtils.mapRes(R.color.ttlive_border_shortcut_gift, "color", "ttlive_border_shortcut_gift"));
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeCap(Paint.Cap.ROUND);
        this.a.setStrokeWidth(this.c);
        this.a.setColor(this.d);
    }

    public float getProgress() {
        return this.f;
    }

    public void setProgress(float f) {
        this.f = f;
        invalidate();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.b;
        float f = this.c;
        float f2 = i;
        rectF.set(f / 2.0f, f / 2.0f, f2 - (f / 2.0f), f2 - (f / 2.0f));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        canvas.drawArc(this.b, -90.0f, this.e ? -this.f : this.f, false, this.a);
    }
}
