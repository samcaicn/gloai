package WV;

import java.util.List;
import java.util.RandomAccess;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2279yz {
    public static List a(List list) {
        if (list instanceof AbstractC0125Ev) {
            return ((AbstractC0125Ev) list).o();
        }
        if (list instanceof C2215xz) {
            return ((C2215xz) list).a;
        }
        if (list instanceof RandomAccess) {
            return new C2215xz(list);
        }
        return new C2215xz(list);
    }
}
