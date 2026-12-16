package WV;

import org.chromium.mojo.system.MojoException;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1445lw implements InterfaceC1637ow {
    public final C1381kw a;

    public AbstractC1445lw(CoreImpl coreImpl, InterfaceC0885dD interfaceC0885dD) {
        this.a = new C1381kw(coreImpl, interfaceC0885dD);
    }

    public abstract C1381kw b();

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
    }
}
