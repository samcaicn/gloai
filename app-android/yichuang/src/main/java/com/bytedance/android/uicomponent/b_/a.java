package com.bytedance.android.uicomponent.b_;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* compiled from: EaseCubicInterpolator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements Interpolator {
    private int c = 0;
    protected final PointF a = new PointF();
    protected final PointF b = new PointF();

    public static double a(double d, double d2, double d3, double d4, double d5) {
        double d6 = 1.0d - d;
        double d7 = d * d;
        double d8 = d6 * d6;
        return (d8 * d6 * d2) + (d8 * 3.0d * d * d3) + (d6 * 3.0d * d7 * d4) + (d7 * d * d5);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        int i = this.c;
        float f2 = f;
        while (true) {
            if (i >= 4096) {
                break;
            }
            f2 = (i * 1.0f) / 4096.0f;
            if (a(f2, 0.0d, this.a.x, this.b.x, 1.0d) >= f) {
                this.c = i;
                break;
            }
            i++;
        }
        double a = a(f2, 0.0d, this.a.y, this.b.y, 1.0d);
        if (a > 0.999d) {
            a = 1.0d;
            this.c = 0;
        }
        return (float) a;
    }
}
