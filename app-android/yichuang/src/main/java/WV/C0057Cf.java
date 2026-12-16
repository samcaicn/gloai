package WV;

import java.io.Serializable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Cf, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0057Cf implements InterfaceC2005uh, Serializable {
    public final InterfaceC2005uh a;
    public final InterfaceC1877sh b;

    public C0057Cf(InterfaceC2005uh interfaceC2005uh, InterfaceC1877sh interfaceC1877sh) {
        this.a = interfaceC2005uh;
        this.b = interfaceC1877sh;
    }

    @Override // WV.InterfaceC2005uh
    public final Object b(Object obj, InterfaceC0172Gq interfaceC0172Gq) {
        return interfaceC0172Gq.e(this.a.b(obj, interfaceC0172Gq), this.b);
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof C0057Cf) {
                C0057Cf c0057Cf = (C0057Cf) obj;
                c0057Cf.getClass();
                int i = 2;
                C0057Cf c0057Cf2 = c0057Cf;
                int i2 = 2;
                while (true) {
                    InterfaceC2005uh interfaceC2005uh = c0057Cf2.a;
                    if (interfaceC2005uh instanceof C0057Cf) {
                        c0057Cf2 = (C0057Cf) interfaceC2005uh;
                    } else {
                        c0057Cf2 = null;
                    }
                    if (c0057Cf2 == null) {
                        break;
                    }
                    i2++;
                }
                C0057Cf c0057Cf3 = this;
                while (true) {
                    InterfaceC2005uh interfaceC2005uh2 = c0057Cf3.a;
                    if (interfaceC2005uh2 instanceof C0057Cf) {
                        c0057Cf3 = (C0057Cf) interfaceC2005uh2;
                    } else {
                        c0057Cf3 = null;
                    }
                    if (c0057Cf3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        InterfaceC1877sh interfaceC1877sh = this.b;
                        if (!AbstractC1190hx.a(c0057Cf.i(interfaceC1877sh.getKey()), interfaceC1877sh)) {
                            z = false;
                            break;
                        }
                        InterfaceC2005uh interfaceC2005uh3 = this.a;
                        if (interfaceC2005uh3 instanceof C0057Cf) {
                            this = (C0057Cf) interfaceC2005uh3;
                        } else {
                            InterfaceC1877sh interfaceC1877sh2 = (InterfaceC1877sh) interfaceC2005uh3;
                            z = AbstractC1190hx.a(c0057Cf.i(interfaceC1877sh2.getKey()), interfaceC1877sh2);
                            break;
                        }
                    }
                    if (z) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // WV.InterfaceC2005uh
    public final InterfaceC2005uh h(InterfaceC1941th interfaceC1941th) {
        InterfaceC1877sh interfaceC1877sh = this.b;
        InterfaceC1877sh i = interfaceC1877sh.i(interfaceC1941th);
        InterfaceC2005uh interfaceC2005uh = this.a;
        if (i != null) {
            return interfaceC2005uh;
        }
        InterfaceC2005uh h = interfaceC2005uh.h(interfaceC1941th);
        if (h == interfaceC2005uh) {
            return this;
        }
        if (h == C2265yl.a) {
            return interfaceC1877sh;
        }
        return new C0057Cf(h, interfaceC1877sh);
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // WV.InterfaceC2005uh
    public final InterfaceC1877sh i(InterfaceC1941th interfaceC1941th) {
        while (true) {
            InterfaceC1877sh i = this.b.i(interfaceC1941th);
            if (i != null) {
                return i;
            }
            InterfaceC2005uh interfaceC2005uh = this.a;
            if (interfaceC2005uh instanceof C0057Cf) {
                this = (C0057Cf) interfaceC2005uh;
            } else {
                return interfaceC2005uh.i(interfaceC1941th);
            }
        }
    }

    @Override // WV.InterfaceC2005uh
    public final InterfaceC2005uh k(InterfaceC2005uh interfaceC2005uh) {
        return AbstractC1813rh.a(this, interfaceC2005uh);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [WV.Gq, java.lang.Object] */
    public final String toString() {
        return "[" + ((String) b("", new Object())) + ']';
    }
}
