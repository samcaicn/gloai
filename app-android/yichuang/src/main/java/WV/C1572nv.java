package WV;

import java.lang.ref.WeakReference;
import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.mojo.system.MojoException;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1572nv implements InterfaceC1637ow {
    public final WeakReference a;
    public final C0691aD b;

    public C1572nv(ImeAdapterImpl imeAdapterImpl, C0691aD c0691aD) {
        this.a = new WeakReference(imeAdapterImpl);
        this.b = c0691aD;
        KL kl = new KL(c0691aD);
        CoreImpl coreImpl = c0691aD.b;
        kl.a.e = this;
        kl.b = new AbstractC1573nw(coreImpl, this);
        kl.a();
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
    }
}
