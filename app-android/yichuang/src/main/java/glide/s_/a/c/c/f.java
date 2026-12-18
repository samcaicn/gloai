package glide.s_.a.c.c;

import com.meicam.effect.sdk.NvsVideoEffect;

/* compiled from: ReddeningController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f {

    /* compiled from: ReddeningController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public static final f f81074a = new f();
    }

    public f() {
    }

    public static f b() {
        return b.f81074a;
    }

    public void a() {
        NvsVideoEffect d2 = glide.s_.a.c.b.a.e().d();
        if (d2 == null) {
            return;
        }
        d2.setFloatVal("Beauty Reddening", 0.0d);
    }

    public void c(glide.s_.a.b.a aVar, float f2) {
        aVar.e("Beauty Reddening", Float.valueOf(f2));
    }
}
