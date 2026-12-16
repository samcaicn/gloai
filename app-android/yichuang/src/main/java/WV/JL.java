package WV;

import java.util.concurrent.Executor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JL implements InterfaceC0820cD {
    public boolean a;
    public final /* synthetic */ KL b;

    public JL(KL kl) {
        this.b = kl;
    }

    @Override // WV.InterfaceC0820cD
    public final boolean R(NC nc) {
        this.a = true;
        return this.b.a.R(nc);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    public final void finalize() {
        KL kl;
        Executor executor;
        if (!this.a && (executor = (kl = this.b).e) != null) {
            executor.execute(new HL(kl));
        }
        super.finalize();
    }
}
