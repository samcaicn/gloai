package WV;

import java.util.HashMap;
import java.util.concurrent.Executor;
import org.chromium.mojo.system.impl.CoreImpl;
import org.chromium.mojo.system.impl.WatcherImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class KL implements InterfaceC0885dD, InterfaceC0148Fs {
    public final C0084Dg a;
    public AbstractC1573nw b;
    public long c;
    public final HashMap d;
    public final Executor e;

    /* JADX WARN: Type inference failed for: r0v1, types: [org.chromium.mojo.system.impl.WatcherImpl, java.lang.Object] */
    public KL(ZC zc) {
        zc.B().getClass();
        ?? obj = new Object();
        obj.a = J.N.JO(8, obj);
        this.c = 1L;
        this.d = new HashMap();
        C0084Dg c0084Dg = new C0084Dg(zc, obj);
        this.a = c0084Dg;
        c0084Dg.d = new IL(this);
        CoreImpl B = zc.B();
        if (B != null) {
            this.e = AbstractC0726am.a(B);
        } else {
            this.e = null;
        }
    }

    @Override // WV.InterfaceC0885dD
    public final boolean A(NC nc, InterfaceC0820cD interfaceC0820cD) {
        CO a = nc.a();
        long j = this.c;
        long j2 = 1 + j;
        this.c = j2;
        if (j == 0) {
            this.c = j + 2;
            j = j2;
        }
        HashMap hashMap = this.d;
        if (!hashMap.containsKey(Long.valueOf(j))) {
            PC pc = a.d;
            a.a.putLong(24, j);
            pc.d = j;
            if (!this.a.R(a)) {
                return false;
            }
            hashMap.put(Long.valueOf(j), interfaceC0820cD);
            return true;
        }
        throw new IllegalStateException("Unable to find a new request identifier.");
    }

    @Override // WV.InterfaceC0148Fs
    public final ZC E() {
        C0084Dg c0084Dg = this.a;
        WatcherImpl watcherImpl = c0084Dg.c;
        long j = watcherImpl.a;
        if (j != 0) {
            watcherImpl.b = null;
            J.N.VJO(132, j, watcherImpl);
        }
        long j2 = watcherImpl.a;
        if (j2 != 0) {
            J.N.VJO(133, j2, watcherImpl);
            watcherImpl.a = 0L;
        }
        ZC q = c0084Dg.b.q();
        IL il = c0084Dg.d;
        if (il != null) {
            il.close();
        }
        return q;
    }

    @Override // WV.InterfaceC0820cD
    public final boolean R(NC nc) {
        return this.a.R(nc);
    }

    public final void a() {
        C0084Dg c0084Dg = this.a;
        c0084Dg.getClass();
        C1366kh c1366kh = C1366kh.c;
        c0084Dg.c.a(c0084Dg.b, c1366kh, c0084Dg.a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }
}
