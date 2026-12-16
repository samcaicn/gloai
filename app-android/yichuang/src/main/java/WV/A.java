package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class A extends AbstractC2024v {
    @Override // WV.AbstractC2024v
    public final boolean a(C c, C2216y c2216y, C2216y c2216y2) {
        synchronized (c) {
            try {
                if (c.b == c2216y) {
                    c.b = c2216y2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // WV.AbstractC2024v
    public final boolean b(C c, Object obj, Object obj2) {
        synchronized (c) {
            try {
                if (c.a == obj) {
                    c.a = obj2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // WV.AbstractC2024v
    public final boolean c(C c, B b, B b2) {
        synchronized (c) {
            try {
                if (c.c == b) {
                    c.c = b2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // WV.AbstractC2024v
    public final void d(B b, B b2) {
        b.b = b2;
    }

    @Override // WV.AbstractC2024v
    public final void e(B b, Thread thread) {
        b.a = thread;
    }
}
