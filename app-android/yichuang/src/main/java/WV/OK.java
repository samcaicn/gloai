package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class OK extends AbstractC0229Iv {
    public final transient QK d;
    public final transient PK e;

    public OK(QK qk, PK pk) {
        this.d = qk;
        this.e = pk;
    }

    @Override // WV.AbstractC0229Iv, WV.AbstractC2275yv
    public final AbstractC0125Ev b() {
        return this.e;
    }

    @Override // WV.AbstractC2275yv
    public final int c(int i, Object[] objArr) {
        return this.e.c(i, objArr);
    }

    @Override // WV.AbstractC2275yv, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // WV.AbstractC2275yv
    public final boolean g() {
        return true;
    }

    @Override // WV.AbstractC2275yv
    /* renamed from: h */
    public final QW iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.f;
    }
}
