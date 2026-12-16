package WV;

import java.io.Closeable;
import org.chromium.mojo.bindings.DeserializationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class S1 implements InterfaceC0820cD, Closeable {
    public final T1 a;

    public S1(T1 t1) {
        this.a = t1;
    }

    @Override // WV.InterfaceC0820cD
    public final boolean R(NC nc) {
        boolean z;
        try {
            PC pc = nc.a().d;
            if (pc.b == 2 && pc.b(6)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                T1 t1 = this.a;
                t1.b.R(new AbstractC1925tR(8).c(t1.a, new PC(2, 6, t1.c)));
                return true;
            }
            return false;
        } catch (DeserializationException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
