package WV;

import java.util.Comparator;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mT, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1480mT implements Comparator {
    public final /* synthetic */ int a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int a = AbstractC1736qT.a(obj);
                int a2 = AbstractC1736qT.a(obj2);
                if (a == a2) {
                    if (a != 1) {
                        if (a != 2) {
                            if (a != 3) {
                                return ((Double) obj).compareTo((Double) obj2);
                            }
                            return ((Long) obj).compareTo((Long) obj2);
                        }
                        return ((String) obj).compareTo((String) obj2);
                    }
                    return ((Boolean) obj).compareTo((Boolean) obj2);
                }
                if (a != 0 && a2 != 0) {
                    return a - a2;
                }
                throw null;
            default:
                return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
        }
    }
}
