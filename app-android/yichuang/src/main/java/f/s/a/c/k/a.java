package f.s.a.c.k;

import com.meicam.effect.sdk.NvsVideoEffect;
import com.meishe.nveffectkit.shape.NveShapeTypeEnum;
import f.s.a.l.d;
import java.util.Map;

/* compiled from: ShapeController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {

    /* compiled from: ShapeController.java */
    /* renamed from: f.s.a.c.k.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static /* synthetic */ class C0222a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[NveShapeTypeEnum.values().length];
            a = iArr;
            try {
                iArr[NveShapeTypeEnum.FACE_WIDTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[NveShapeTypeEnum.FACE_LENGTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[NveShapeTypeEnum.FACE_SIZE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[NveShapeTypeEnum.FORE_HEAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[NveShapeTypeEnum.CHIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[NveShapeTypeEnum.EYE_SIZE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[NveShapeTypeEnum.EYE_ANGLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[NveShapeTypeEnum.NOSE_WIDTH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[NveShapeTypeEnum.NOSE_LENGTH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[NveShapeTypeEnum.MOUTH_SIZE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[NveShapeTypeEnum.MOUTH_CORNER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* compiled from: ShapeController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final a a = new a(null);
    }

    public /* synthetic */ a(C0222a c0222a) {
        this();
    }

    public static a c() {
        return b.a;
    }

    public void a(f.s.a.k.a aVar) {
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
            d.c("ShapeController", "setShapeDegree: Need useShapeData first!");
            return;
        }
        for (NveShapeTypeEnum nveShapeTypeEnum : NveShapeTypeEnum.values()) {
            d.setFloatVal(d(nveShapeTypeEnum, true), 0.0d);
        }
    }

    public final String d(NveShapeTypeEnum nveShapeTypeEnum, boolean z) {
        String str;
        String str2;
        String str3;
        String str4 = "";
        switch (C0222a.a[nveShapeTypeEnum.ordinal()]) {
            case 1:
                str = "Face Mesh Face Width Degree";
                str2 = "Face Mesh Face Width Custom Package Id";
                String str5 = str;
                str4 = str2;
                str3 = str5;
                break;
            case 2:
                str = "Face Mesh Face Length Degree";
                str2 = "Face Mesh Face Length Custom Package Id";
                String str52 = str;
                str4 = str2;
                str3 = str52;
                break;
            case 3:
                str = "Face Mesh Face Size Degree";
                str2 = "Face Mesh Face Size Custom Package Id";
                String str522 = str;
                str4 = str2;
                str3 = str522;
                break;
            case 4:
                str = "Face Mesh Forehead Height Degree";
                str2 = "Face Mesh Forehead Height Custom Package Id";
                String str5222 = str;
                str4 = str2;
                str3 = str5222;
                break;
            case 5:
                str = "Face Mesh Chin Length Degree";
                str2 = "Face Mesh Chin Length Custom Package Id";
                String str52222 = str;
                str4 = str2;
                str3 = str52222;
                break;
            case 6:
                str = "Face Mesh Eye Size Degree";
                str2 = "Face Mesh Eye Size Custom Package Id";
                String str522222 = str;
                str4 = str2;
                str3 = str522222;
                break;
            case 7:
                str = "Face Mesh Eye Corner Stretch Degree";
                str2 = "Face Mesh Eye Corner Stretch Custom Package Id";
                String str5222222 = str;
                str4 = str2;
                str3 = str5222222;
                break;
            case 8:
                str = "Face Mesh Nose Width Degree";
                str2 = "Face Mesh Nose Width Custom Package Id";
                String str52222222 = str;
                str4 = str2;
                str3 = str52222222;
                break;
            case 9:
                str = "Face Mesh Nose Length Degree";
                str2 = "Face Mesh Nose Length Custom Package Id";
                String str522222222 = str;
                str4 = str2;
                str3 = str522222222;
                break;
            case 10:
                str = "Face Mesh Mouth Size Degree";
                str2 = "Face Mesh Mouth Size Custom Package Id";
                String str5222222222 = str;
                str4 = str2;
                str3 = str5222222222;
                break;
            case 11:
                str = "Face Mesh Mouth Corner Lift Degree";
                str2 = "Face Mesh Mouth Corner Lift Custom Package Id";
                String str52222222222 = str;
                str4 = str2;
                str3 = str52222222222;
                break;
            default:
                str3 = "";
                break;
        }
        return z ? str3 : str4;
    }

    public void e(NveShapeTypeEnum nveShapeTypeEnum, f.s.a.k.b bVar) {
        NvsVideoEffect d = f.s.a.c.b.a.e().d();
        if (d == null) {
            d.c("ShapeController", "setShapeDegree: nvsVideoEffect is NUll");
        } else {
            d.setFloatVal(d(nveShapeTypeEnum, true), bVar.a());
        }
    }

    public void f(NveShapeTypeEnum nveShapeTypeEnum, f.s.a.k.b bVar) {
        NvsVideoEffect d = f.s.a.c.b.a.e().d();
        if (d == null) {
            d.c("ShapeController", "setShapePackage: nvsVideoEffect is NUll");
        } else {
            d.setStringVal(d(nveShapeTypeEnum, false), bVar.b());
        }
    }

    public final void g(f.s.a.k.a aVar, NvsVideoEffect nvsVideoEffect) {
        for (Map.Entry<NveShapeTypeEnum, f.s.a.k.b> entry : aVar.f().entrySet()) {
            NveShapeTypeEnum key = entry.getKey();
            f.s.a.k.b value = entry.getValue();
            String d = d(key, true);
            String d2 = d(key, false);
            nvsVideoEffect.setFloatVal(d, value.a());
            nvsVideoEffect.setStringVal(d2, value.b());
        }
    }

    public a() {
    }
}
