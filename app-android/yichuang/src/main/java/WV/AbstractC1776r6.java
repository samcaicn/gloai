package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.r6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1776r6 {
    public static Boolean a;

    public static boolean a(boolean z) {
        boolean z2 = true;
        if (z) {
            return true;
        }
        Boolean bool = a;
        if (bool != null) {
            return bool.booleanValue();
        }
        if ("com.google.android.gms".equals(AbstractC0721ah.a.getPackageName()) && AbstractC1468mH.c("com.google.android.gms") < 15000000) {
            z2 = false;
        }
        Boolean valueOf = Boolean.valueOf(z2);
        a = valueOf;
        return valueOf.booleanValue();
    }
}
