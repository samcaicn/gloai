package WV;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.mojo.system.MojoException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1304jj implements InterfaceC1876sg {
    public final Set a = Collections.newSetFromMap(new WeakHashMap());

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1876sg) it.next()).a(mojoException);
        }
    }
}
