package WV;

import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.IsomorphicObjectBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ux, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2021ux implements IsomorphicObjectBoundaryInterface {
    public abstract AbstractC2099w9 a();

    @Override // org.chromium.support_lib_boundary.IsomorphicObjectBoundaryInterface
    public final Object getOrCreatePeer(Callable callable) {
        AbstractC2099w9 a = a();
        if (a == null) {
            return null;
        }
        Object obj = a.a;
        if (obj == null) {
            try {
                Object call = callable.call();
                a.a = call;
                return call;
            } catch (Exception e) {
                throw new RuntimeException("Could not create peered object", e);
            }
        }
        return obj;
    }
}
