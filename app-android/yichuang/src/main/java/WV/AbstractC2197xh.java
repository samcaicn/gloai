package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2197xh extends AbstractC1256j implements InterfaceC0915dh {
    public AbstractC2197xh() {
        super(C0850ch.a);
    }

    public abstract void c(InterfaceC2005uh interfaceC2005uh, Runnable runnable);

    public boolean e() {
        return !(this instanceof GW);
    }

    @Override // WV.AbstractC1256j, WV.InterfaceC2005uh
    public final InterfaceC2005uh h(InterfaceC1941th interfaceC1941th) {
        boolean z;
        boolean z2 = interfaceC1941th instanceof AbstractC1321k;
        C2265yl c2265yl = C2265yl.a;
        if (z2) {
            AbstractC1321k abstractC1321k = (AbstractC1321k) interfaceC1941th;
            if (this.a != abstractC1321k) {
                abstractC1321k.getClass();
                z = false;
            } else {
                abstractC1321k.getClass();
                z = true;
            }
            if (z) {
                abstractC1321k.getClass();
                throw null;
            }
        } else if (C0850ch.a == interfaceC1941th) {
            return c2265yl;
        }
        return this;
    }

    @Override // WV.AbstractC1256j, WV.InterfaceC2005uh
    public final InterfaceC1877sh i(InterfaceC1941th interfaceC1941th) {
        boolean z;
        if (interfaceC1941th instanceof AbstractC1321k) {
            AbstractC1321k abstractC1321k = (AbstractC1321k) interfaceC1941th;
            if (this.a != abstractC1321k) {
                abstractC1321k.getClass();
                z = false;
            } else {
                abstractC1321k.getClass();
                z = true;
            }
            if (z) {
                abstractC1321k.getClass();
                throw null;
            }
            return null;
        }
        if (C0850ch.a == interfaceC1941th) {
            return this;
        }
        return null;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0242Ji.a(this);
    }
}
