package com.bytedance.android.live.core.widget;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* compiled from: EaseCubicInterpolator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    protected final PointF f3762a;

    /* renamed from: b, reason: collision with root package name */
    protected final PointF f3763b;

    /* renamed from: c, reason: collision with root package name */
    private int f3764c;

    public static double a(double d, double d2, double d3, double d4, double d5) {
        double d6 = 1.0d - d;
        double d7 = d * d;
        double d8 = d6 * d6;
        return (d8 * d6 * d2) + (d8 * 3.0d * d * d3) + (d6 * 3.0d * d7 * d4) + (d7 * d * d5);
    }

    public b() {
        this.f3764c = 0;
        this.f3762a = new PointF();
        this.f3763b = new PointF();
    }

    public b(float f, float f2, float f3, float f4) {
        this.f3764c = 0;
        PointF pointF = new PointF();
        this.f3762a = pointF;
        PointF pointF2 = new PointF();
        this.f3763b = pointF2;
        pointF.x = f;
        pointF.y = f2;
        pointF2.x = f3;
        pointF2.y = f4;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        int i = this.f3764c;
        float f2 = f;
        while (true) {
            if (i >= 4096) {
                break;
            }
            f2 = (i * 1.0f) / 4096.0f;
            if (a(f2, 0.0d, this.f3762a.x, this.f3763b.x, 1.0d) >= f) {
                this.f3764c = i;
                break;
            }
            i++;
        }
        double a2 = a(f2, 0.0d, this.f3762a.y, this.f3763b.y, 1.0d);
        if (a2 > 0.999d) {
            a2 = 1.0d;
            this.f3764c = 0;
        }
        return (float) a2;
    }
}
