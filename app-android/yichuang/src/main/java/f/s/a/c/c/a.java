package f.s.a.c.c;

import com.meicam.effect.sdk.NvsVideoEffect;
import com.meishe.nveffectkit.beauty.NveBeautyBlurTypeEnum;

/* compiled from: BeautyBlurController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static final String a = "a";

    /* compiled from: BeautyBlurController.java */
    /* renamed from: f.s.a.c.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static /* synthetic */ class C0213a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[NveBeautyBlurTypeEnum.values().length];
            a = iArr;
            try {
                iArr[NveBeautyBlurTypeEnum.BuffingSkin.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[NveBeautyBlurTypeEnum.AdvancedBuffingSkin1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[NveBeautyBlurTypeEnum.AdvancedBuffingSkin2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[NveBeautyBlurTypeEnum.AdvancedBuffingSkin3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[NveBeautyBlurTypeEnum.AdvancedBuffingSkin4.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: BeautyBlurController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final a a = new a(null);
    }

    public /* synthetic */ a(C0213a c0213a) {
        this();
    }

    public static a d() {
        return b.a;
    }

    public void a(f.s.a.b.a aVar) {
        f(aVar, f.s.a.c.b.a.e().d());
    }

    public void b() {
        NvsVideoEffect d = f.s.a.c.b.a.e().d();
        if (d == null) {
            return;
        }
        d.setFloatVal("Beauty Strength", 0.0d);
        d.setFloatVal("Advanced Beauty Intensity", 0.0d);
    }

    public float c(f.s.a.b.a aVar) {
        NvsVideoEffect d = f.s.a.c.b.a.e().d();
        if (d == null) {
            f.s.a.l.d.c(a, "getBlurIntensity: arSceneFaceEffect is null!");
            if (aVar.a() == null) {
                return 0.0f;
            }
            if (aVar.a().containsKey("Advanced Beauty Enable") && aVar.a().containsKey("Advanced Beauty Intensity")) {
                return ((Float) aVar.a().get("Advanced Beauty Intensity")).floatValue();
            }
            if (aVar.a().containsKey("Beauty Strength")) {
                return ((Float) aVar.a().get("Beauty Strength")).floatValue();
            }
            return 0.0f;
        }
        if (d.getBooleanVal("Advanced Beauty Enable") && !NveBeautyBlurTypeEnum.BuffingSkin.equals(aVar.g())) {
            return (float) d.getFloatVal("Advanced Beauty Intensity");
        }
        return (float) d.getFloatVal("Beauty Strength");
    }

    public void e(f.s.a.b.a aVar, float f2) {
        if (NveBeautyBlurTypeEnum.BuffingSkin.equals(aVar.g())) {
            aVar.e("Beauty Strength", Float.valueOf(f2));
        } else {
            aVar.e("Advanced Beauty Intensity", Float.valueOf(f2));
        }
    }

    public final void f(f.s.a.b.a aVar, NvsVideoEffect nvsVideoEffect) {
        Boolean bool = Boolean.TRUE;
        if (nvsVideoEffect == null) {
            f.s.a.l.d.c(a, "useBlurDataByType: arSceneFaceEffect is NULL!");
            return;
        }
        NveBeautyBlurTypeEnum g = aVar.g();
        if (g == null) {
            f.s.a.l.d.c(a, "useBlurDataByType: beautyBlurTypeEnum need set!");
            return;
        }
        int i = C0213a.a[g.ordinal()];
        if (i == 1) {
            aVar.e("Beauty Strength", Float.valueOf(aVar.f()));
            aVar.e("Advanced Beauty Intensity", Float.valueOf(0.0f));
            aVar.e("Advanced Beauty Type", 0);
            aVar.e("Advanced Beauty Enable", Boolean.FALSE);
            return;
        }
        if (i == 2) {
            aVar.e("Beauty Strength", Float.valueOf(0.0f));
            aVar.e("Advanced Beauty Intensity", Float.valueOf(aVar.f()));
            aVar.e("Advanced Beauty Type", 0);
            aVar.e("Advanced Beauty Enable", bool);
            return;
        }
        if (i == 3) {
            aVar.e("Beauty Strength", Float.valueOf(0.0f));
            aVar.e("Advanced Beauty Intensity", Float.valueOf(aVar.f()));
            aVar.e("Advanced Beauty Type", 1);
            aVar.e("Advanced Beauty Enable", bool);
            return;
        }
        if (i == 4) {
            aVar.e("Beauty Strength", Float.valueOf(0.0f));
            aVar.e("Advanced Beauty Intensity", Float.valueOf(aVar.f()));
            aVar.e("Advanced Beauty Type", 2);
            aVar.e("Advanced Beauty Enable", bool);
            return;
        }
        if (i != 5) {
            return;
        }
        aVar.e("Beauty Strength", Float.valueOf(0.0f));
        aVar.e("Advanced Beauty Intensity", Float.valueOf(aVar.f()));
        aVar.e("Advanced Beauty Type", 3);
        aVar.e("Advanced Beauty Enable", bool);
    }

    public a() {
    }
}
