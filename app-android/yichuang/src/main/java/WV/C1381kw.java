package WV;

import java.io.Closeable;
import org.chromium.mojo.system.MojoException;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1381kw implements InterfaceC1876sg, Closeable {
    public final CoreImpl a;
    public final InterfaceC0885dD b;
    public int c;

    public C1381kw(CoreImpl coreImpl, InterfaceC0885dD interfaceC0885dD) {
        this.a = coreImpl;
        this.b = interfaceC0885dD;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
    }
}
