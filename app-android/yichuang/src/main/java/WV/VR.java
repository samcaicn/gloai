package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class VR implements SR {
    public static final UR d = new Object();
    public final J10 a = new Object();
    public volatile SR b;
    public Object c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.J10] */
    public VR(SR sr) {
        this.b = sr;
    }

    @Override // WV.SR
    public final Object get() {
        SR sr = this.b;
        UR ur = d;
        if (sr != ur) {
            synchronized (this.a) {
                try {
                    if (this.b != ur) {
                        Object obj = this.b.get();
                        this.c = obj;
                        this.b = ur;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj = this.b;
        if (obj == d) {
            obj = AbstractC1915tH.a("<supplier that returned ", String.valueOf(this.c), ">");
        }
        return AbstractC1915tH.a("Suppliers.memoize(", String.valueOf(obj), ")");
    }
}
