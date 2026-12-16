package f.f.a.b;

import android.content.Context;
import androidx.annotation.ColorInt;
import f.f.a.d.d;
import f.f.a.f.b;

/* compiled from: OptionsPickerBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public f.f.a.c.a f77840a;

    public a(Context context, d dVar) {
        f.f.a.c.a aVar = new f.f.a.c.a(1);
        this.f77840a = aVar;
        aVar.f77861t = context;
        aVar.f77842a = dVar;
    }

    public <T> b<T> a() {
        return new b<>(this.f77840a);
    }

    public a b(int i2) {
        this.f77840a.E = i2;
        return this;
    }

    public a c(@ColorInt int i2) {
        this.f77840a.H = i2;
        return this;
    }

    public a d(int i2) {
        this.f77840a.P = i2;
        return this;
    }

    public a e(float f2) {
        this.f77840a.f77841J = f2;
        return this;
    }

    public a f(boolean z) {
        this.f77840a.L = z;
        return this;
    }

    public a g(int i2) {
        this.f77840a.G = i2;
        return this;
    }

    public a h(String str) {
        this.f77840a.w = str;
        return this;
    }
}
