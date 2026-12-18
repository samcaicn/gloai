package glide.s_.a.c.c;

import com.meicam.effect.sdk.NvsVideoEffect;

/* compiled from: MatteController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public static final String f81072a = "e";

    /* compiled from: MatteController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public static final e f81073a = new e();
    }

    public e() {
    }

    public static e b() {
        return b.f81073a;
    }

    public void a() {
        NvsVideoEffect d2 = glide.s_.a.c.b.a.e().d();
        if (d2 == null) {
            glide.s_.a.l.d.c(f81072a, "closeBeautyMatte: ArScene is null!");
        } else {
            d2.setFloatVal("Advanced Beauty Matte Intensity", 0.0d);
            d2.setFloatVal("Advanced Beauty Matte Fill Radius", 0.0d);
        }
    }

    public void c(glide.s_.a.b.a aVar, float f2) {
        aVar.e("Advanced Beauty Matte Intensity", Float.valueOf(f2));
    }
}
