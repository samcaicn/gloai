package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Cv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0073Cv extends AbstractC0125Ev {
    public final transient AbstractC0125Ev c;

    public C0073Cv(AbstractC0125Ev abstractC0125Ev) {
        this.c = abstractC0125Ev;
    }

    @Override // WV.AbstractC0125Ev, WV.AbstractC2275yv, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.c.contains(obj);
    }

    @Override // WV.AbstractC2275yv
    public final boolean g() {
        return this.c.g();
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC0125Ev abstractC0125Ev = this.c;
        abstractC0125Ev.size();
        return abstractC0125Ev.get((abstractC0125Ev.size() - 1) - i);
    }

    @Override // WV.AbstractC0125Ev, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.c.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r0.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // WV.AbstractC0125Ev, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.c.indexOf(obj);
        if (indexOf >= 0) {
            return (r0.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // WV.AbstractC0125Ev
    public final AbstractC0125Ev o() {
        return this.c;
    }

    @Override // WV.AbstractC0125Ev, java.util.List
    /* renamed from: p */
    public final AbstractC0125Ev subList(int i, int i2) {
        AbstractC0125Ev abstractC0125Ev = this.c;
        abstractC0125Ev.size();
        return abstractC0125Ev.subList(abstractC0125Ev.size() - i2, abstractC0125Ev.size() - i).o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
