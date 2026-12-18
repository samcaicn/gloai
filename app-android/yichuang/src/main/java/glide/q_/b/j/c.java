package glide.q_.b.j;

import android.widget.ImageView;
import l.m.b.f;

/* compiled from: SVGAScaleInfo.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public float f79838a;

    /* renamed from: b, reason: collision with root package name */
    public float f79839b;

    /* renamed from: c, reason: collision with root package name */
    public float f79840c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f79841d = 1.0f;

    /* renamed from: e, reason: collision with root package name */
    public boolean f79842e;

    public final boolean a() {
        return this.f79842e;
    }

    public final float b() {
        return this.f79840c;
    }

    public final float c() {
        return this.f79841d;
    }

    public final float d() {
        return this.f79838a;
    }

    public final float e() {
        return this.f79839b;
    }

    public final void f(float f2, float f3, float f4, float f5, ImageView.ScaleType scaleType) {
        glide.f(scaleType, "scaleType");
        if (f2 == 0.0f || f3 == 0.0f || f4 == 0.0f || f5 == 0.0f) {
            return;
        }
        g();
        float f6 = (f2 - f4) / 2.0f;
        float f7 = (f3 - f5) / 2.0f;
        float f8 = f4 / f5;
        float f9 = f2 / f3;
        float f10 = f3 / f5;
        float f11 = f2 / f4;
        switch (b.f79837a[scaleType.ordinal()]) {
            case 1:
                this.f79838a = f6;
                this.f79839b = f7;
                return;
            case 2:
                if (f8 > f9) {
                    this.f79842e = false;
                    this.f79840c = f10;
                    this.f79841d = f10;
                    this.f79838a = (f2 - (f4 * f10)) / 2.0f;
                    return;
                }
                this.f79842e = true;
                this.f79840c = f11;
                this.f79841d = f11;
                this.f79839b = (f3 - (f5 * f11)) / 2.0f;
                return;
            case 3:
                if (f4 < f2 && f5 < f3) {
                    this.f79838a = f6;
                    this.f79839b = f7;
                    return;
                } else {
                    if (f8 > f9) {
                        this.f79842e = true;
                        this.f79840c = f11;
                        this.f79841d = f11;
                        this.f79839b = (f3 - (f5 * f11)) / 2.0f;
                        return;
                    }
                    this.f79842e = false;
                    this.f79840c = f10;
                    this.f79841d = f10;
                    this.f79838a = (f2 - (f4 * f10)) / 2.0f;
                    return;
                }
            case 4:
                if (f8 > f9) {
                    this.f79842e = true;
                    this.f79840c = f11;
                    this.f79841d = f11;
                    this.f79839b = (f3 - (f5 * f11)) / 2.0f;
                    return;
                }
                this.f79842e = false;
                this.f79840c = f10;
                this.f79841d = f10;
                this.f79838a = (f2 - (f4 * f10)) / 2.0f;
                return;
            case 5:
                if (f8 > f9) {
                    this.f79842e = true;
                    this.f79840c = f11;
                    this.f79841d = f11;
                    return;
                } else {
                    this.f79842e = false;
                    this.f79840c = f10;
                    this.f79841d = f10;
                    return;
                }
            case 6:
                if (f8 > f9) {
                    this.f79842e = true;
                    this.f79840c = f11;
                    this.f79841d = f11;
                    this.f79839b = f3 - (f5 * f11);
                    return;
                }
                this.f79842e = false;
                this.f79840c = f10;
                this.f79841d = f10;
                this.f79838a = f2 - (f4 * f10);
                return;
            case 7:
                Math.max(f11, f10);
                this.f79842e = f11 > f10;
                this.f79840c = f11;
                this.f79841d = f10;
                return;
            default:
                this.f79842e = true;
                this.f79840c = f11;
                this.f79841d = f11;
                return;
        }
    }

    public final void g() {
        this.f79838a = 0.0f;
        this.f79839b = 0.0f;
        this.f79840c = 1.0f;
        this.f79841d = 1.0f;
        this.f79842e = false;
    }
}
