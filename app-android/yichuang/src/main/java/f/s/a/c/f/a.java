package f.s.a.c.f;

import android.text.TextUtils;
import com.meicam.effect.sdk.NvsVideoEffect;
import com.meishe.nveffectkit.microShape.NveMicroShapeTypeEnum;
import f.s.a.l.d;
import java.util.Map;

/* compiled from: MicroShapeController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static final String a = "a";

    /* compiled from: MicroShapeController.java */
    /* renamed from: f.s.a.c.f.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static /* synthetic */ class C0217a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[NveMicroShapeTypeEnum.values().length];
            a = iArr;
            try {
                iArr[NveMicroShapeTypeEnum.HEAD_SIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[NveMicroShapeTypeEnum.CHEEKBONE_WIDTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[NveMicroShapeTypeEnum.JAW_WIDTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[NveMicroShapeTypeEnum.TEMPLE_WIDTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[NveMicroShapeTypeEnum.NASOLABIAL_FOLDS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[NveMicroShapeTypeEnum.DARK_CIRCLES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[NveMicroShapeTypeEnum.BRIGHTEN_EYES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[NveMicroShapeTypeEnum.WHITEN_TEETH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[NveMicroShapeTypeEnum.EYE_ANGLE_DEGREE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[NveMicroShapeTypeEnum.EYE_DISTANCE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[NveMicroShapeTypeEnum.EYE_HEIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[NveMicroShapeTypeEnum.EYE_WIDTH.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[NveMicroShapeTypeEnum.EYE_ARC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[NveMicroShapeTypeEnum.EYE_Y_OFFSET.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[NveMicroShapeTypeEnum.PHILTRUM.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[NveMicroShapeTypeEnum.NOSE_BRIDGE_WIDTH.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[NveMicroShapeTypeEnum.NOSE_HEAD.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[NveMicroShapeTypeEnum.EYEBROW_THICKNESS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[NveMicroShapeTypeEnum.EYEBROW_ANGLE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[NveMicroShapeTypeEnum.EYEBROW_Y_OFFSET.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[NveMicroShapeTypeEnum.EYEBROW_X_OFFSET.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
        }
    }

    /* compiled from: MicroShapeController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final a a = new a(null);
    }

    public /* synthetic */ a(C0217a c0217a) {
        this();
    }

    public static a c() {
        return b.a;
    }

    public void a(f.s.a.g.a aVar) {
        if (aVar != null && aVar.b()) {
            NvsVideoEffect d = f.s.a.c.b.a.e().d();
            g(aVar, d);
            f.s.a.c.a.a().d(d, aVar.a());
            return;
        }
        b();
    }

    public final void b() {
        NvsVideoEffect d = f.s.a.c.b.a.e().d();
        if (d == null) {
            d.c(a, "setShapeDegree: Need useShapeData first!");
            return;
        }
        for (NveMicroShapeTypeEnum nveMicroShapeTypeEnum : NveMicroShapeTypeEnum.values()) {
            d.setFloatVal(d(nveMicroShapeTypeEnum, true), 0.0d);
        }
    }

    public final String d(NveMicroShapeTypeEnum nveMicroShapeTypeEnum, boolean z) {
        String str;
        String str2;
        String str3;
        String str4 = "";
        switch (C0217a.a[nveMicroShapeTypeEnum.ordinal()]) {
            case 1:
                str = "Head Size Warp Degree";
                str2 = "Warp Head Size Custom Package Id";
                String str5 = str;
                str4 = str2;
                str3 = str5;
                break;
            case 2:
                str = "Face Mesh Malar Width Degree";
                str2 = "Face Mesh Malar Width Custom Package Id";
                String str52 = str;
                str4 = str2;
                str3 = str52;
                break;
            case 3:
                str = "Face Mesh Jaw Width Degree";
                str2 = "Face Mesh Jaw Width Custom Package Id";
                String str522 = str;
                str4 = str2;
                str3 = str522;
                break;
            case 4:
                str = "Face Mesh Temple Width Degree";
                str2 = "Face Mesh Temple Width Custom Package Id";
                String str5222 = str;
                str4 = str2;
                str3 = str5222;
                break;
            case 5:
                str3 = "Advanced Beauty Remove Nasolabial Folds Intensity";
                break;
            case 6:
                str3 = "Advanced Beauty Remove Dark Circles Intensity";
                break;
            case 7:
                str3 = "Advanced Beauty Brighten Eyes Intensity";
                break;
            case 8:
                str3 = "Advanced Beauty Whiten Teeth Intensity";
                break;
            case 9:
                str = "Face Mesh Eye Angle Degree";
                str2 = "Face Mesh Eye Angle Custom Package Id";
                String str52222 = str;
                str4 = str2;
                str3 = str52222;
                break;
            case 10:
                str = "Face Mesh Eye Distance Degree";
                str2 = "Face Mesh Eye Distance Custom Package Id";
                String str522222 = str;
                str4 = str2;
                str3 = str522222;
                break;
            case 11:
                str = "Face Mesh Eye Height Degree";
                str2 = "Face Mesh Eye Height Custom Package Id";
                String str5222222 = str;
                str4 = str2;
                str3 = str5222222;
                break;
            case 12:
                str = "Face Mesh Eye Width Degree";
                str2 = "Face Mesh Eye Width Custom Package Id";
                String str52222222 = str;
                str4 = str2;
                str3 = str52222222;
                break;
            case 13:
                str = "Face Mesh Eye Arc Degree";
                str2 = "Face Mesh Eye Arc Custom Package Id";
                String str522222222 = str;
                str4 = str2;
                str3 = str522222222;
                break;
            case 14:
                str = "Face Mesh Eye Y Offset Degree";
                str2 = "Face Mesh Eye Y Offset Custom Package Id";
                String str5222222222 = str;
                str4 = str2;
                str3 = str5222222222;
                break;
            case 15:
                str = "Face Mesh Philtrum Length Degree";
                str2 = "Face Mesh Philtrum Length Custom Package Id";
                String str52222222222 = str;
                str4 = str2;
                str3 = str52222222222;
                break;
            case 16:
                str = "Face Mesh Nose Bridge Width Degree";
                str2 = "Face Mesh Nose Bridge Width Custom Package Id";
                String str522222222222 = str;
                str4 = str2;
                str3 = str522222222222;
                break;
            case 17:
                str = "Face Mesh Nose Head Width Degree";
                str2 = "Face Mesh Nose Head Width Custom Package Id";
                String str5222222222222 = str;
                str4 = str2;
                str3 = str5222222222222;
                break;
            case 18:
                str = "Face Mesh Eyebrow Thickness Degree";
                str2 = "Face Mesh Eyebrow Thickness Custom Package Id";
                String str52222222222222 = str;
                str4 = str2;
                str3 = str52222222222222;
                break;
            case 19:
                str = "Face Mesh Eyebrow Angle Degree";
                str2 = "Face Mesh Eyebrow Angle Custom Package Id";
                String str522222222222222 = str;
                str4 = str2;
                str3 = str522222222222222;
                break;
            case 20:
                str = "Face Mesh Eyebrow Y Offset Degree";
                str2 = "Face Mesh Eyebrow Y Offset Custom Package Id";
                String str5222222222222222 = str;
                str4 = str2;
                str3 = str5222222222222222;
                break;
            case 21:
                str = "Face Mesh Eyebrow X Offset Degree";
                str2 = "Face Mesh Eyebrow X Offset Custom Package Id";
                String str52222222222222222 = str;
                str4 = str2;
                str3 = str52222222222222222;
                break;
            default:
                str3 = "";
                break;
        }
        return z ? str3 : str4;
    }

    public void e(NveMicroShapeTypeEnum nveMicroShapeTypeEnum, f.s.a.g.b bVar) {
        NvsVideoEffect d = f.s.a.c.b.a.e().d();
        if (d == null) {
            d.c(a, "setMicroShapeDegree: Need useMicroShapeData first!");
        } else {
            d.setFloatVal(d(nveMicroShapeTypeEnum, true), bVar.a());
        }
    }

    public void f(NveMicroShapeTypeEnum nveMicroShapeTypeEnum, f.s.a.g.b bVar) {
        NvsVideoEffect d = f.s.a.c.b.a.e().d();
        if (d == null) {
            d.c(a, "setMicroShapePackage: nvsVideoEffect is null!");
            return;
        }
        String d2 = d(nveMicroShapeTypeEnum, false);
        if (TextUtils.isEmpty(d2)) {
            return;
        }
        d.setStringVal(d2, bVar.b());
    }

    public final void g(f.s.a.g.a aVar, NvsVideoEffect nvsVideoEffect) {
        for (Map.Entry<NveMicroShapeTypeEnum, f.s.a.g.b> entry : aVar.f().entrySet()) {
            NveMicroShapeTypeEnum key = entry.getKey();
            f.s.a.g.b value = entry.getValue();
            String d = d(key, true);
            String d2 = d(key, false);
            if (!TextUtils.isEmpty(d2)) {
                nvsVideoEffect.setStringVal(d2, value.b());
            }
            nvsVideoEffect.setFloatVal(d, value.a());
        }
    }

    public a() {
    }
}
