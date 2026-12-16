package com.bytedance.android.livesdk.chatroom.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: LiveCircleProgressView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\u0018\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0014J\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\nJ\u000e\u0010!\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\"\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010#\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\nJ\u000e\u0010$\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\nJ\u000e\u0010%\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\nJ\u000e\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\nR\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000f¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/LiveCircleProgressView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bgPaint", "Landroid/graphics/Paint;", "circleHalfWidth", "", "height", "getHeight$liveui_release", "()I", "setHeight$liveui_release", "(I)V", "maxProgress", "progress", "progressPaint", "startAngle", "width", "getWidth$liveui_release", "setWidth$liveui_release", "init", "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setBgCircleColor", "color", "setBgCircleWidth", "setCircleWidth", "setMaxProgress", "setProgress", "setProgressColor", "setStartAngle", "angle", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveCircleProgressView extends View {
    private Paint a;
    private Paint b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveCircleProgressView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4)
            r3 = 100
            r2.f = r3
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.LiveCircleProgressView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* renamed from: getWidth$liveui_release, reason: from getter */
    public final int getC() {
        return this.c;
    }

    public final void setWidth$liveui_release(int i) {
        this.c = i;
    }

    /* renamed from: getHeight$liveui_release, reason: from getter */
    public final int getD() {
        return this.d;
    }

    public final void setHeight$liveui_release(int i) {
        this.d = i;
    }

    private final void a() {
        Paint paint = new Paint();
        this.a = paint;
        if (paint == null) {
            kotlin.jvm.internal.l.c("bgPaint");
        }
        paint.setAntiAlias(true);
        Paint paint2 = this.a;
        if (paint2 == null) {
            kotlin.jvm.internal.l.c("bgPaint");
        }
        paint2.setStyle(Paint.Style.STROKE);
        Paint paint3 = this.a;
        if (paint3 == null) {
            kotlin.jvm.internal.l.c("bgPaint");
        }
        Paint paint4 = new Paint(paint3);
        this.b = paint4;
        if (paint4 == null) {
            kotlin.jvm.internal.l.c("progressPaint");
        }
        paint4.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.c = View.MeasureSpec.getSize(widthMeasureSpec);
        this.d = View.MeasureSpec.getSize(heightMeasureSpec);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.l.d(canvas, "canvas");
        super.onDraw(canvas);
        int i = this.c;
        float f = i / 2.0f;
        float f2 = this.d / 2.0f;
        float f3 = (i / 2.0f) - this.h;
        Paint paint = this.a;
        if (paint == null) {
            kotlin.jvm.internal.l.c("bgPaint");
        }
        canvas.drawCircle(f, f2, f3, paint);
        int i2 = this.h;
        RectF rectF = new RectF(i2, i2, this.c - i2, this.d - i2);
        float f4 = this.g - 90;
        float f5 = ((this.e * 1.0f) / this.f) * 360;
        Paint paint2 = this.b;
        if (paint2 == null) {
            kotlin.jvm.internal.l.c("progressPaint");
        }
        canvas.drawArc(rectF, f4, f5, false, paint2);
    }

    public final void setProgress(int progress) {
        this.e = progress;
        invalidate();
    }

    public final void setMaxProgress(int maxProgress) {
        this.f = maxProgress;
    }

    public final void setBgCircleColor(int color) {
        Paint paint = this.a;
        if (paint == null) {
            kotlin.jvm.internal.l.c("bgPaint");
        }
        paint.setColor(color);
    }

    public final void setProgressColor(int color) {
        Paint paint = this.b;
        if (paint == null) {
            kotlin.jvm.internal.l.c("progressPaint");
        }
        paint.setColor(color);
    }

    public final void setCircleWidth(int width) {
        Paint paint = this.b;
        if (paint == null) {
            kotlin.jvm.internal.l.c("progressPaint");
        }
        paint.setStrokeWidth(width);
    }

    public final void setBgCircleWidth(int width) {
        this.h = width / 2;
        Paint paint = this.a;
        if (paint == null) {
            kotlin.jvm.internal.l.c("bgPaint");
        }
        paint.setStrokeWidth(width);
    }

    public final void setStartAngle(int angle) {
        this.g = angle;
    }
}
