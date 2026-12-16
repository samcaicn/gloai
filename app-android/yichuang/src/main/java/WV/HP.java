package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HP extends AbstractC0229Iv {
    public final transient Object d;

    public HP(Object obj) {
        this.d = obj;
    }

    @Override // WV.AbstractC0229Iv, WV.AbstractC2275yv
    public final AbstractC0125Ev b() {
        return AbstractC0125Ev.n(this.d);
    }

    @Override // WV.AbstractC2275yv
    public final int c(int i, Object[] objArr) {
        objArr[i] = this.d;
        return i + 1;
    }

    @Override // WV.AbstractC2275yv, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.d.equals(obj);
    }

    @Override // WV.AbstractC2275yv
    public final boolean g() {
        return false;
    }

    @Override // WV.AbstractC2275yv
    /* renamed from: h */
    public final QW iterator() {
        return new C2213xx(this.d);
    }

    @Override // WV.AbstractC0229Iv, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC1915tH.a("[", this.d.toString(), "]");
    }
}
