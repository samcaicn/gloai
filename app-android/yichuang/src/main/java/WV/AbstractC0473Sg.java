package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Sg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0473Sg {
    public static String a(String str, String[] strArr) {
        if (strArr != null) {
            String a = AbstractC1915tH.a("--", str, "=");
            for (String str2 : strArr) {
                if (str2 != null && str2.startsWith(a)) {
                    return str2.substring(a.length());
                }
            }
            return null;
        }
        return null;
    }
}
