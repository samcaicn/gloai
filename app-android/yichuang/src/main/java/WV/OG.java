package WV;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class OG extends com.google.common.util.concurrent.m {
    public QG e;
    public final int f;

    public OG(QG qg, int i) {
        this.e = qg;
        this.f = i;
    }

    @Override // com.google.common.util.concurrent.m
    public final void k() {
        AtomicLong atomicLong;
        long j;
        int i;
        int i2;
        boolean z;
        QG qg = this.e;
        this.e = null;
        if (qg == null) {
            return;
        }
        do {
            atomicLong = qg.b;
            j = atomicLong.get();
            i = (int) j;
            i2 = (int) (j >>> 32);
            if (i != Integer.MIN_VALUE) {
                if (i == -2147483647) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i2++;
                }
            } else {
                throw new AssertionError("Refcount is: " + j);
            }
        } while (!atomicLong.compareAndSet(j, (i2 << 32) | ((i - 1) & 4294967295L)));
        if (!z) {
            return;
        }
        while (true) {
            AtomicReference atomicReference = qg.c;
            PG pg = (PG) atomicReference.get();
            if (pg != null) {
                if (pg.e <= this.f) {
                    pg.cancel(true);
                    while (!atomicReference.compareAndSet(pg, null)) {
                        if (atomicReference.get() != pg) {
                            break;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
    }

    @Override // com.google.common.util.concurrent.m
    public final String s() {
        InterfaceC0876d4 interfaceC0876d4;
        QG qg = this.e;
        if (qg == null || (interfaceC0876d4 = qg.a.a) == null) {
            return null;
        }
        String a = AbstractC1915tH.a("callable=[", String.valueOf(interfaceC0876d4), "]");
        PG pg = (PG) this.e.c.get();
        if (pg != null) {
            return a + ", trial=[" + String.valueOf(pg) + "]";
        }
        return a;
    }
}
