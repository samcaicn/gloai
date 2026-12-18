package com.scwang.smart.refresh.footer;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import com.google.zxing.R;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import glide.u_.a.a.b.a.c;
import glide.u_.a.a.b.a.f;
import glide.u_.a.a.b.b.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class BallPulseFooter extends SimpleComponent implements c {
    public boolean d;
    public boolean e;
    public Paint f;
    public int g;
    public int h;
    public float i;
    public long j;
    public boolean k;
    public TimeInterpolator l;

    public BallPulseFooter(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float min = Math.min(width, height);
        float f = this.i;
        float f2 = (min - (f * 2.0f)) / 6.0f;
        float f3 = f2 * 2.0f;
        float f4 = (width / 2.0f) - (f + f3);
        float f5 = height / 2.0f;
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (i < 3) {
            int i2 = i + 1;
            long j = (currentTimeMillis - this.j) - (i2 * R.styleable.AppCompatTheme_windowFixedWidthMajor);
            float interpolation = this.l.getInterpolation(j > 0 ? ((float) (j % 750)) / 750.0f : 0.0f);
            canvas.save();
            float f6 = i;
            canvas.translate((f3 * f6) + f4 + (this.i * f6), f5);
            if (interpolation < 0.5d) {
                float f7 = 1.0f - ((interpolation * 2.0f) * 0.7f);
                canvas.scale(f7, f7);
            } else {
                float f8 = ((interpolation * 2.0f) * 0.7f) - 0.4f;
                canvas.scale(f8, f8);
            }
            canvas.drawCircle(0.0f, 0.0f, f2, this.f);
            canvas.restore();
            i = i2;
        }
        super.dispatchDraw(canvas);
        if (this.k) {
            invalidate();
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent
    public int m(@NonNull f fVar, boolean z) {
        this.k = false;
        this.j = 0L;
        this.f.setColor(this.g);
        return 0;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent
    public void q(@NonNull f fVar, int i, int i2) {
        if (this.k) {
            return;
        }
        invalidate();
        this.k = true;
        this.j = System.currentTimeMillis();
        this.f.setColor(this.h);
    }

    public BallPulseFooter r(@ColorInt int i) {
        this.h = i;
        this.e = true;
        if (this.k) {
            this.f.setColor(i);
        }
        return this;
    }

    public BallPulseFooter s(@ColorInt int i) {
        this.g = i;
        this.d = true;
        if (!this.k) {
            this.f.setColor(i);
        }
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (!this.e && iArr.length > 1) {
            r(iArr[0]);
            this.e = false;
        }
        if (this.d) {
            return;
        }
        if (iArr.length > 1) {
            s(iArr[1]);
        } else if (iArr.length > 0) {
            s(ColorUtils.compositeColors(-1711276033, iArr[0]));
        }
        this.d = false;
    }

    public BallPulseFooter t(b bVar) {
        this.b = bVar;
        return this;
    }

    public BallPulseFooter(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.g = -1118482;
        this.h = -1615546;
        this.j = 0L;
        this.k = false;
        this.l = new AccelerateDecelerateInterpolator();
        setMinimumHeight(glide.u_.a.a.b.e.b.c(60.0f));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.scwang.smart.refresh.footer.ball.R.styleable.BallPulseFooter);
        Paint paint = new Paint();
        this.f = paint;
        paint.setColor(-1);
        this.f.setStyle(Paint.Style.FILL);
        this.f.setAntiAlias(true);
        b bVar = b.d;
        this.b = bVar;
        this.b = b.i[obtainStyledAttributes.getInt(com.scwang.smart.refresh.footer.ball.R.styleable.BallPulseFooter_srlClassicsSpinnerStyle, bVar.a)];
        int i = com.scwang.smart.refresh.footer.ball.R.styleable.BallPulseFooter_srlNormalColor;
        if (obtainStyledAttributes.hasValue(i)) {
            s(obtainStyledAttributes.getColor(i, 0));
        }
        int i2 = com.scwang.smart.refresh.footer.ball.R.styleable.BallPulseFooter_srlAnimatingColor;
        if (obtainStyledAttributes.hasValue(i2)) {
            r(obtainStyledAttributes.getColor(i2, 0));
        }
        obtainStyledAttributes.recycle();
        this.i = glide.u_.a.a.b.e.b.c(4.0f);
    }
}
