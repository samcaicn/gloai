package WV;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Fg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0136Fg implements InterfaceC0960eO {
    public final AtomicReference a;

    public C0136Fg(InterfaceC0960eO interfaceC0960eO) {
        this.a = new AtomicReference(interfaceC0960eO);
    }

    @Override // WV.InterfaceC0960eO
    public final Iterator iterator() {
        InterfaceC0960eO interfaceC0960eO = (InterfaceC0960eO) this.a.getAndSet(null);
        if (interfaceC0960eO != null) {
            return interfaceC0960eO.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
