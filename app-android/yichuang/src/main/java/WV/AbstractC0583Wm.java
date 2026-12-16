package WV;

import com.google.android.gms.common.Feature;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Wm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0583Wm {
    public static final Feature a;
    public static final Feature b;
    public static final Feature[] c;

    static {
        Feature feature = new Feature(1L, "feature_standalone_safe_browsing");
        a = feature;
        Feature feature2 = new Feature(1L, "feature_supported_threat_types");
        b = feature2;
        c = new Feature[]{feature, feature2};
    }
}
