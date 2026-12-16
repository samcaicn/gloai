package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mQ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1477mQ {
    public static final C1349kQ d = new Object();
    public final AbstractC1477mQ a;
    public final C2243yP b;
    public boolean c = false;

    public AbstractC1477mQ(AbstractC1477mQ abstractC1477mQ, C2243yP c2243yP) {
        this.a = abstractC1477mQ;
        this.b = c2243yP;
    }

    public static AbstractC1477mQ b(AbstractC1477mQ abstractC1477mQ, AbstractC1477mQ abstractC1477mQ2) {
        abstractC1477mQ.getClass();
        AbstractC1477mQ abstractC1477mQ3 = C1413lQ.e;
        if (abstractC1477mQ == abstractC1477mQ3) {
            return abstractC1477mQ2;
        }
        abstractC1477mQ2.getClass();
        if (abstractC1477mQ2 == abstractC1477mQ3) {
            return abstractC1477mQ;
        }
        AbstractC0229Iv<AbstractC1477mQ> j = AbstractC0229Iv.j(2, abstractC1477mQ, abstractC1477mQ2);
        if (j.isEmpty()) {
            return abstractC1477mQ3;
        }
        if (j.size() == 1) {
            return (AbstractC1477mQ) j.iterator().next();
        }
        int i = 0;
        for (AbstractC1477mQ abstractC1477mQ4 : j) {
            do {
                i += abstractC1477mQ4.b.c;
                abstractC1477mQ4 = abstractC1477mQ4.a;
            } while (abstractC1477mQ4 != null);
        }
        if (i == 0) {
            return C1413lQ.e;
        }
        C2243yP c2243yP = new C2243yP(i);
        for (AbstractC1477mQ abstractC1477mQ5 : j) {
            do {
                int i2 = 0;
                while (true) {
                    C2243yP c2243yP2 = abstractC1477mQ5.b;
                    if (i2 >= c2243yP2.c) {
                        break;
                    }
                    C1349kQ c1349kQ = (C1349kQ) c2243yP2.e(i2);
                    C2243yP c2243yP3 = abstractC1477mQ5.b;
                    c2243yP.put(c1349kQ, c2243yP3.h(i2));
                    c2243yP3.e(i2);
                    i2++;
                }
                abstractC1477mQ5 = abstractC1477mQ5.a;
            } while (abstractC1477mQ5 != null);
        }
        return new AbstractC1477mQ(null, c2243yP).c();
    }

    public final boolean a() {
        if (!this.b.containsKey(d)) {
            AbstractC1477mQ abstractC1477mQ = this.a;
            if (abstractC1477mQ == null || !abstractC1477mQ.a()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final AbstractC1477mQ c() {
        if (!this.c) {
            this.c = true;
            AbstractC1477mQ abstractC1477mQ = this.a;
            if (abstractC1477mQ != null && this.b.isEmpty()) {
                return abstractC1477mQ;
            }
            return this;
        }
        throw new IllegalStateException("Already frozen");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanExtras<");
        for (AbstractC1477mQ abstractC1477mQ = this; abstractC1477mQ != null; abstractC1477mQ = abstractC1477mQ.a) {
            for (int i = 0; i < abstractC1477mQ.b.c; i++) {
                sb.append(this.b.h(i));
                sb.append("], ");
            }
        }
        sb.append(">");
        return sb.toString();
    }
}
