package f.s.a.c.g;

import android.content.Context;
import com.meicam.effect.sdk.NvsEffectSdkContext;
import com.meishe.nveffectkit.constants.NveDetectionModelType;

/* compiled from: ModelController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {

    /* compiled from: ModelController.java */
    /* renamed from: f.s.a.c.g.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static /* synthetic */ class C0218a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[NveDetectionModelType.values().length];
            a = iArr;
            try {
                iArr[NveDetectionModelType.FACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[NveDetectionModelType.AVATAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[NveDetectionModelType.FAKE_FACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[NveDetectionModelType.EYEBALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[NveDetectionModelType.MAKEUP2.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[NveDetectionModelType.HAND.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[NveDetectionModelType.SEGMENTATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[NveDetectionModelType.FACE_COMMON.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[NveDetectionModelType.ADVANCED_BEAUTY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static boolean a(Context context, NveDetectionModelType nveDetectionModelType, String str) {
        switch (C0218a.a[nveDetectionModelType.ordinal()]) {
            case 1:
                return NvsEffectSdkContext.initHumanDetection(context, str, null, 11);
            case 2:
                return NvsEffectSdkContext.initHumanDetectionExt(context, str, null, 28);
            case 3:
                return NvsEffectSdkContext.setupHumanDetectionData(0, str);
            case 4:
                return NvsEffectSdkContext.initHumanDetectionExt(context, str, null, 4096);
            case 5:
                return NvsEffectSdkContext.setupHumanDetectionData(6, str);
            case 6:
                return NvsEffectSdkContext.initHumanDetectionExt(context, str, null, 1536);
            case 7:
                return NvsEffectSdkContext.initHumanDetectionExt(context, str, null, 256);
            case 8:
                return NvsEffectSdkContext.setupHumanDetectionData(7, str);
            case 9:
                return NvsEffectSdkContext.setupHumanDetectionData(8, str);
            default:
                return false;
        }
    }
}
