package WV;

import com.google.android.gms.common.Feature;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ym, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0635Ym {
    public static final Feature a;
    public static final Feature b;
    public static final Feature[] c;

    static {
        Feature feature = new Feature(2L, "sms_code_autofill");
        Feature feature2 = new Feature(2L, "sms_code_browser");
        a = feature2;
        Feature feature3 = new Feature(1L, "sms_retrieve");
        Feature feature4 = new Feature(3L, "user_consent");
        b = feature4;
        c = new Feature[]{feature, feature2, feature3, feature4, new Feature(1L, "missed_call_retriever")};
    }
}
