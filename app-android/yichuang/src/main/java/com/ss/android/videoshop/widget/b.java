package com.ss.android.videoshop.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;

/* compiled from: RoundViewDelegate.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private final RectF a = new RectF();
    private float b;
    private final Paint c;

    /* renamed from: d, reason: collision with root package name */
    private final Paint f431d;

    public b() {
        Paint paint = new Paint();
        this.c = paint;
        Paint paint2 = new Paint();
        this.f431d = paint2;
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        paint2.setAntiAlias(true);
        paint2.setColor(-16777216);
    }

    public void a(float f2) {
        this.b = f2;
    }

    public void a(int i, int i2) {
        this.a.set(0.0f, 0.0f, i, i2);
    }

    public void a(Canvas canvas) {
        canvas.saveLayer(this.a, this.f431d, 31);
        RectF rectF = this.a;
        float f2 = this.b;
        canvas.drawRoundRect(rectF, f2, f2, this.f431d);
        canvas.saveLayer(this.a, this.c, 31);
    }
}
