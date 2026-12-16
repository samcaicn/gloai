package WV;

import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1573nw implements InterfaceC0885dD {
    public final CoreImpl a;
    public final InterfaceC1637ow b;

    public AbstractC1573nw(CoreImpl coreImpl, InterfaceC1637ow interfaceC1637ow) {
        this.a = coreImpl;
        this.b = interfaceC1637ow;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }
}
