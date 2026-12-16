package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Dv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0099Dv extends AbstractC0125Ev {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ AbstractC0125Ev e;

    public C0099Dv(AbstractC0125Ev abstractC0125Ev, int i, int i2) {
        this.e = abstractC0125Ev;
        this.c = i;
        this.d = i2;
    }

    @Override // WV.AbstractC2275yv
    public final Object[] d() {
        return this.e.d();
    }

    @Override // WV.AbstractC2275yv
    public final int e() {
        return this.e.f() + this.c + this.d;
    }

    @Override // WV.AbstractC2275yv
    public final int f() {
        return this.e.f() + this.c;
    }

    @Override // WV.AbstractC2275yv
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.e.get(i + this.c);
    }

    @Override // WV.AbstractC0125Ev, java.util.List
    /* renamed from: p */
    public final AbstractC0125Ev subList(int i, int i2) {
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
