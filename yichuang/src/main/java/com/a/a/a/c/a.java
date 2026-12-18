package com.a.a.a.c;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.core.graphics.ColorUtils;
import com.a.a.a.a_.e;
import com.a.a.a.a_.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BallPulseFooter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends com.a.a.a.f.a implements e {

    /* renamed from: a, reason: collision with root package name */
    protected boolean f478a;

    /* renamed from: b, reason: collision with root package name */
    protected boolean f479b;

    /* renamed from: c, reason: collision with root package name */
    protected Paint f480c;
    protected int d;
    protected int e;
    protected float f;
    protected long g;
    protected boolean h;
    protected TimeInterpolator i;

    public a(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.util.AttributeSet r6 = (android.util.AttributeSet) r6
            r0 = 0
            r4.<init>(r5, r6, r0)
            r1 = -1118482(0xffffffffffeeeeee, float:NaN)
            r4.d = r1
            r1 = -1615546(0xffffffffffe75946, float:NaN)
            r4.e = r1
            r1 = 0
            r4.g = r1
            r4.h = r0
            android.view.animation.AccelerateDecelerateInterpolator r1 = new android.view.animation.AccelerateDecelerateInterpolator
            r1.<init>()
            r4.i = r1
            r1 = 1114636288(0x42700000, float:60.0)
            int r1 = com.a.a.a.h.b.a(r1)
            r4.setMinimumHeight(r1)
            int[] r1 = com.byted.broadcast.lite.R.styleable.BallPulseFooter
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r1)
            android.graphics.Paint r6 = new android.graphics.Paint
            r6.<init>()
            r4.f480c = r6
            r1 = -1
            r6.setColor(r1)
            android.graphics.Paint r6 = r4.f480c
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL
            r6.setStyle(r1)
            android.graphics.Paint r6 = r4.f480c
            r1 = 1
            r6.setAntiAlias(r1)
            com.a.a.a.b.c r6 = com.a.a.a.b.c.f475a
            r4.x = r6
            com.a.a.a.b.c[] r6 = com.a.a.a.b.c.f
            int r1 = com.byted.broadcast.lite.R.styleable.BallPulseFooter_srlClassicsSpinnerStyle
            java.lang.String r2 = "styleable"
            java.lang.String r3 = "BallPulseFooter_srlClassicsSpinnerStyle"
            int r1 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r2, r3)
            com.a.a.a.b.c r3 = r4.x
            int r3 = r3.g
            int r1 = r5.getInt(r1, r3)
            r6 = r6[r1]
            r4.x = r6
            int r6 = com.byted.broadcast.lite.R.styleable.BallPulseFooter_srlNormalColor
            java.lang.String r1 = "BallPulseFooter_srlNormalColor"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r2, r1)
            boolean r6 = r5.hasValue(r6)
            if (r6 == 0) goto L8c
            int r6 = com.byted.broadcast.lite.R.styleable.BallPulseFooter_srlNormalColor
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r2, r1)
            int r6 = r5.getColor(r6, r0)
            r4.a(r6)
        L8c:
            int r6 = com.byted.broadcast.lite.R.styleable.BallPulseFooter_srlAnimatingColor
            java.lang.String r1 = "BallPulseFooter_srlAnimatingColor"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r2, r1)
            boolean r6 = r5.hasValue(r6)
            if (r6 == 0) goto La7
            int r6 = com.byted.broadcast.lite.R.styleable.BallPulseFooter_srlAnimatingColor
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r2, r1)
            int r6 = r5.getColor(r6, r0)
            r4.b(r6)
        La7:
            r5.recycle()
            r5 = 1082130432(0x40800000, float:4.0)
            int r5 = com.a.a.a.h.b.a(r5)
            float r5 = (float) r5
            r4.f = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.a.c.a.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float min = Math.min(width, height);
        float f = this.f;
        float f2 = (min - (f * 2.0f)) / 6.0f;
        float f3 = f2 * 2.0f;
        float f4 = (width / 2.0f) - (f + f3);
        float f5 = height / 2.0f;
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (i < 3) {
            int i2 = i + 1;
            long j = (currentTimeMillis - this.g) - (i2 * 120);
            float interpolation = this.i.getInterpolation(j > 0 ? ((float) (j % 750)) / 750.0f : 0.0f);
            canvas.save();
            float f6 = i;
            canvas.translate((f3 * f6) + f4 + (this.f * f6), f5);
            if (interpolation < 0.5d) {
                float f7 = 1.0f - ((interpolation * 2.0f) * 0.7f);
                canvas.scale(f7, f7);
            } else {
                float f8 = ((interpolation * 2.0f) * 0.7f) - 0.4f;
                canvas.scale(f8, f8);
            }
            canvas.drawCircle(0.0f, 0.0f, f2, this.f480c);
            canvas.restore();
            i = i2;
        }
        super.dispatchDraw(canvas);
        if (this.h) {
            invalidate();
        }
    }

    @Override // com.a.a.a.f.a, com.a.a.a.a_.g
    public void a(i iVar, int i, int i2) {
        if (this.h) {
            return;
        }
        invalidate();
        this.h = true;
        this.g = System.currentTimeMillis();
        this.f480c.setColor(this.e);
    }

    @Override // com.a.a.a.f.a, com.a.a.a.a_.g
    public int a(i iVar, boolean z) {
        this.h = false;
        this.g = 0L;
        this.f480c.setColor(this.d);
        return 0;
    }

    @Override // com.a.a.a.f.a, com.a.a.a.a_.g
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (!this.f479b && iArr.length > 1) {
            b(iArr[0]);
            this.f479b = false;
        }
        if (this.f478a) {
            return;
        }
        if (iArr.length > 1) {
            a(iArr[1]);
        } else if (iArr.length > 0) {
            a(ColorUtils.compositeColors(-1711276033, iArr[0]));
        }
        this.f478a = false;
    }

    public a a(int i) {
        this.d = i;
        this.f478a = true;
        if (!this.h) {
            this.f480c.setColor(i);
        }
        return this;
    }

    public a b(int i) {
        this.e = i;
        this.f479b = true;
        if (this.h) {
            this.f480c.setColor(i);
        }
        return this;
    }
}
