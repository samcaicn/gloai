package WV;

import java.io.Serializable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TR implements SR, Serializable {
    public final transient J10 a = new Object();
    public final SR b;
    public volatile transient boolean c;
    public transient Object d;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.J10] */
    public TR(SR sr) {
        this.b = sr;
    }

    @Override // WV.SR
    public final Object get() {
        if (!this.c) {
            synchronized (this.a) {
                try {
                    if (!this.c) {
                        Object obj = this.b.get();
                        this.d = obj;
                        this.c = true;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.d;
    }

    public final String toString() {
        Object obj;
        if (this.c) {
            obj = AbstractC1915tH.a("<supplier that returned ", String.valueOf(this.d), ">");
        } else {
            obj = this.b;
        }
        return AbstractC1915tH.a("Suppliers.memoize(", String.valueOf(obj), ")");
    }
}
