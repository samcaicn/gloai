package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.j, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1256j implements InterfaceC1877sh {
    public final InterfaceC1941th a;

    public AbstractC1256j(InterfaceC1941th interfaceC1941th) {
        this.a = interfaceC1941th;
    }

    @Override // WV.InterfaceC2005uh
    public final Object b(Object obj, InterfaceC0172Gq interfaceC0172Gq) {
        return interfaceC0172Gq.e(obj, this);
    }

    @Override // WV.InterfaceC1877sh
    public final InterfaceC1941th getKey() {
        return this.a;
    }

    @Override // WV.InterfaceC2005uh
    public InterfaceC2005uh h(InterfaceC1941th interfaceC1941th) {
        if (AbstractC1190hx.a(getKey(), interfaceC1941th)) {
            return C2265yl.a;
        }
        return this;
    }

    @Override // WV.InterfaceC2005uh
    public InterfaceC1877sh i(InterfaceC1941th interfaceC1941th) {
        if (AbstractC1190hx.a(getKey(), interfaceC1941th)) {
            return this;
        }
        return null;
    }

    @Override // WV.InterfaceC2005uh
    public final InterfaceC2005uh k(InterfaceC2005uh interfaceC2005uh) {
        return AbstractC1813rh.a(this, interfaceC2005uh);
    }
}
