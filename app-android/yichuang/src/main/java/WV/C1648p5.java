package WV;

import java.util.concurrent.Executor;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.p5, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1648p5 implements InterfaceC0885dD, InterfaceC0148Fs {
    public final KL a;
    public final Executor b;
    public final Exception c = new Exception("AutocloseableRouter allocated at:");
    public boolean d;

    public C1648p5(CoreImpl coreImpl, KL kl) {
        this.a = kl;
        this.b = AbstractC0726am.a(coreImpl);
    }

    @Override // WV.InterfaceC0885dD
    public final boolean A(NC nc, InterfaceC0820cD interfaceC0820cD) {
        return this.a.A(nc, interfaceC0820cD);
    }

    @Override // WV.InterfaceC0148Fs
    public final ZC E() {
        return this.a.E();
    }

    @Override // WV.InterfaceC0820cD
    public final boolean R(NC nc) {
        return this.a.a.R(nc);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
        this.d = true;
    }

    public final void finalize() {
        if (this.d) {
            super.finalize();
        } else {
            this.b.execute(new RunnableC1584o5(this));
            throw new IllegalStateException("Warning: Router objects should be explicitly closed when no longer required otherwise you may leak handles.", this.c);
        }
    }
}
