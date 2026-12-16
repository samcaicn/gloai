package com.bytedance.android.live.effect.soundeffect;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: HollowCircleProgressView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010\"\u001a\u00020\u001eH\u0002J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0014J\u0018\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nH\u0014J\u000e\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\nJ\u000e\u0010)\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\fJ\u000e\u0010*\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010+\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\nJ\u000e\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\nR\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013¨\u0006."}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/HollowCircleProgressView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bgPaint", "Landroid/graphics/Paint;", "bgcolor", "", "circleHalfWidth", "", "circleRadius", "circleWidth", "height", "getHeight$liveeffect_release", "()I", "setHeight$liveeffect_release", "(I)V", "maxProgress", NotificationCompat.CATEGORY_PROGRESS, "progressPaint", "rectF", "Landroid/graphics/RectF;", "startAngle", "width", "getWidth$liveeffect_release", "setWidth$liveeffect_release", "drawArc", "", "canvas", "Landroid/graphics/Canvas;", "drawBackground", "init", "onDraw", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setBgCircleColor", "color", "setCircleWidth", "setMaxProgress", "setProgress", "setStartAngle", "angle", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HollowCircleProgressView extends View {

    /* renamed from: a, reason: collision with root package name */
    private Paint f4043a;

    /* renamed from: b, reason: collision with root package name */
    private Paint f4044b;

    /* renamed from: c, reason: collision with root package name */
    private int f4045c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private float i;
    private float j;
    private float k;
    private final RectF l;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HollowCircleProgressView(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.util.AttributeSet r6 = (android.util.AttributeSet) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            r4.<init>(r5, r6)
            r0 = 100
            r4.g = r0
            if (r6 == 0) goto L75
            int[] r1 = com.byted.broadcast.lite.R.styleable.HollowCircleProgressView
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r1)
            int r6 = com.byted.broadcast.lite.R.styleable.HollowCircleProgressView_ttlive_effect_loading_circle_radius
            java.lang.String r1 = "styleable"
            java.lang.String r2 = "HollowCircleProgressView_ttlive_effect_loading_circle_radius"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r1, r2)
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r6 = r5.getDimension(r6, r2)
            r4.j = r6
            int r6 = com.byted.broadcast.lite.R.styleable.HollowCircleProgressView_ttlive_effect_loading_circle_width
            java.lang.String r3 = "HollowCircleProgressView_ttlive_effect_loading_circle_width"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r1, r3)
            float r6 = r5.getDimension(r6, r2)
            r4.k = r6
            int r6 = com.byted.broadcast.lite.R.styleable.HollowCircleProgressView_ttlive_effect_background_color
            java.lang.String r2 = "HollowCircleProgressView_ttlive_effect_background_color"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r1, r2)
            r2 = 0
            int r6 = r5.getColor(r6, r2)
            r4.e = r6
            int r6 = com.byted.broadcast.lite.R.styleable.HollowCircleProgressView_ttlive_effect_loading_progress
            java.lang.String r3 = "HollowCircleProgressView_ttlive_effect_loading_progress"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r1, r3)
            int r6 = r5.getInteger(r6, r2)
            r4.f = r6
            int r6 = com.byted.broadcast.lite.R.styleable.HollowCircleProgressView_ttlive_effect_loading_max_progress
            java.lang.String r2 = "HollowCircleProgressView_ttlive_effect_loading_max_progress"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r1, r2)
            int r6 = r5.getInteger(r6, r0)
            r4.g = r6
            r5.recycle()
        L75:
            r4.a()
            android.graphics.RectF r5 = new android.graphics.RectF
            r6 = 0
            r5.<init>(r6, r6, r6, r6)
            r4.l = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.soundeffect.HollowCircleProgressView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* renamed from: getWidth$liveeffect_release, reason: from getter */
    public final int getF4045c() {
        return this.f4045c;
    }

    public final void setWidth$liveeffect_release(int i) {
        this.f4045c = i;
    }

    /* renamed from: getHeight$liveeffect_release, reason: from getter */
    public final int getD() {
        return this.d;
    }

    public final void setHeight$liveeffect_release(int i) {
        this.d = i;
    }

    private final void a() {
        Paint paint = new Paint();
        this.f4043a = paint;
        if (paint == null) {
            l.c("bgPaint");
        }
        paint.setColor(this.e);
        Paint paint2 = this.f4043a;
        if (paint2 == null) {
            l.c("bgPaint");
        }
        paint2.setAntiAlias(true);
        Paint paint3 = this.f4043a;
        if (paint3 == null) {
            l.c("bgPaint");
        }
        paint3.setStyle(Paint.Style.FILL);
        Paint paint4 = new Paint();
        this.f4044b = paint4;
        if (paint4 == null) {
            l.c("progressPaint");
        }
        paint4.setColor(ViewCompat.MEASURED_STATE_MASK);
        Paint paint5 = this.f4044b;
        if (paint5 == null) {
            l.c("progressPaint");
        }
        paint5.setStyle(Paint.Style.STROKE);
        Paint paint6 = this.f4044b;
        if (paint6 == null) {
            l.c("progressPaint");
        }
        paint6.setStrokeWidth(this.k);
        Paint paint7 = this.f4044b;
        if (paint7 == null) {
            l.c("progressPaint");
        }
        paint7.setStrokeCap(Paint.Cap.ROUND);
        Paint paint8 = this.f4044b;
        if (paint8 == null) {
            l.c("progressPaint");
        }
        paint8.setXfermode((Xfermode) ZeusTransformUtils.preCheckCast(new PorterDuffXfermode(PorterDuff.Mode.CLEAR), Xfermode.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.f4045c = View.MeasureSpec.getSize(widthMeasureSpec);
        this.d = View.MeasureSpec.getSize(heightMeasureSpec);
        float f = this.f4045c / 2.0f;
        this.i = f;
        if (this.j == -1.0f) {
            this.j = (3 * f) / 7;
        }
        if (this.k == -1.0f) {
            float f2 = (f * 2) / 7;
            this.k = f2;
            setCircleWidth(f2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int saveLayer;
        l.d(canvas, "canvas");
        super.onDraw(canvas);
        if (Build.VERSION.SDK_INT >= 21) {
            saveLayer = canvas.saveLayer(0.0f, 0.0f, this.f4045c, this.d, null);
        } else {
            saveLayer = canvas.saveLayer(0.0f, 0.0f, this.f4045c, this.d, null, 31);
        }
        a(canvas);
        b(canvas);
        canvas.restoreToCount(saveLayer);
    }

    private final void a(Canvas canvas) {
        float f = this.i;
        Paint paint = this.f4043a;
        if (paint == null) {
            l.c("bgPaint");
        }
        canvas.drawCircle(f, f, f, paint);
    }

    private final void b(Canvas canvas) {
        float f = this.j;
        if (f > 0) {
            RectF rectF = this.l;
            int i = this.f4045c;
            rectF.set((i / 2) - f, (this.d / 2) - f, (i / 2) + f, (i / 2) + f);
        } else {
            RectF rectF2 = this.l;
            float f2 = this.i;
            rectF2.set(f2, f2, this.f4045c - f2, this.d - f2);
        }
        RectF rectF3 = this.l;
        float f3 = this.h - 90;
        float f4 = ((this.f * 1.0f) / this.g) * 360;
        Paint paint = this.f4044b;
        if (paint == null) {
            l.c("progressPaint");
        }
        canvas.drawArc(rectF3, f3, f4, false, paint);
    }

    public final void setProgress(int progress) {
        this.f = progress;
        invalidate();
    }

    public final void setMaxProgress(int maxProgress) {
        this.g = maxProgress;
    }

    public final void setBgCircleColor(int color) {
        Paint paint = this.f4043a;
        if (paint == null) {
            l.c("bgPaint");
        }
        paint.setColor(color);
    }

    public final void setCircleWidth(float width) {
        Paint paint = this.f4044b;
        if (paint == null) {
            l.c("progressPaint");
        }
        paint.setStrokeWidth(width);
    }

    public final void setStartAngle(int angle) {
        this.h = angle;
    }
}
