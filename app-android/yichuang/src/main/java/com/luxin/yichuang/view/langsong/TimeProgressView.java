package com.luxin.yichuang.view.langsong;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.luxin.yichuang.R;
import f.w.a.m.c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TimeProgressView extends View {
    public final RectF a;
    public final RectF b;
    public final Paint c;
    public final List<RectF> d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public float f244f;
    public boolean g;
    public a h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a();
    }

    public TimeProgressView(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new Paint(1);
        this.d = new ArrayList();
        this.e = 0L;
        this.g = true;
    }

    @RequiresApi(api = 21)
    public final void a(Canvas canvas) {
        this.b.right = this.f244f;
        this.c.setColor(getResources().getColor(R.color.bg_FF1D3D));
        canvas.drawRoundRect(this.b, c.i(2.0f), c.i(2.0f), this.c);
        if (this.d.size() != 0) {
            for (int i = 0; i < this.d.size(); i++) {
                this.c.setColor(-1);
                canvas.drawRoundRect(this.d.get(i), 0.0f, 0.0f, this.c);
            }
        }
    }

    @Override // android.view.View
    @RequiresApi(api = 21)
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(0);
        if (this.a.isEmpty()) {
            RectF rectF = this.a;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            rectF.right = getWidth();
            this.a.bottom = getMeasuredHeight();
            RectF rectF2 = this.b;
            RectF rectF3 = this.a;
            rectF2.top = rectF3.top;
            rectF2.left = rectF3.left;
            rectF2.bottom = rectF3.bottom;
            rectF2.right = rectF3.left;
            getMeasuredWidth();
        }
        this.c.setAntiAlias(true);
        this.c.setStyle(Paint.Style.FILL);
        this.c.setColor(getResources().getColor(2131099973));
        canvas.drawRoundRect(this.a, c.i(2.0f), c.i(2.0f), this.c);
        a(canvas);
        float f2 = this.f244f;
        float f3 = this.a.right;
        if (f2 >= f3) {
            this.f244f = f3;
            a aVar = this.h;
            if (aVar == null || !this.g) {
                return;
            }
            aVar.a();
            this.g = false;
            return;
        }
        this.g = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), i2);
    }

    public void setMaxTime(int i) {
        this.e = i;
        invalidate();
    }

    public void setOnTimeProgressListener(a aVar) {
        this.h = aVar;
    }

    public void setProgress(long j) {
        a aVar;
        if (j >= this.e * 1000 * 1000 && (aVar = this.h) != null) {
            aVar.a();
        }
        float width = ((((float) j) * 1.0f) / ((float) ((this.e * 1000) * 1000))) * this.a.width();
        this.f244f = width;
        this.b.right = width;
        invalidate();
    }

    public TimeProgressView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new Paint(1);
        this.d = new ArrayList();
        this.e = 0L;
        this.g = true;
    }

    public TimeProgressView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new Paint(1);
        this.d = new ArrayList();
        this.e = 0L;
        this.g = true;
    }
}
