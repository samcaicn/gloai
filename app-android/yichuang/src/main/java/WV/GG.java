package WV;

import java.util.concurrent.Executor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class GG implements InterfaceC1991uT {
    public final Executor a;
    public final Object b = new Object();
    public final HG c;

    public GG(Executor executor, HG hg) {
        this.a = executor;
        this.c = hg;
    }

    @Override // WV.InterfaceC1991uT
    public final void a(ET et) {
        if (et.j()) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        return;
                    }
                    this.a.execute(new FG(this, et));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
