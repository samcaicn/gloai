package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RK extends AbstractC0229Iv {
    public static final Object[] i;
    public static final RK j;
    public final transient Object[] d;
    public final transient int e;
    public final transient Object[] f;
    public final transient int g;
    public final transient int h;

    static {
        Object[] objArr = new Object[0];
        i = objArr;
        j = new RK(0, 0, 0, objArr, objArr);
    }

    public RK(int i2, int i3, int i4, Object[] objArr, Object[] objArr2) {
        this.d = objArr;
        this.e = i2;
        this.f = objArr2;
        this.g = i3;
        this.h = i4;
    }

    @Override // WV.AbstractC2275yv
    public final int c(int i2, Object[] objArr) {
        Object[] objArr2 = this.d;
        int i3 = this.h;
        System.arraycopy(objArr2, 0, objArr, i2, i3);
        return i2 + i3;
    }

    @Override // WV.AbstractC2275yv, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f;
            if (objArr.length != 0) {
                int a = AbstractC0329Ms.a(obj.hashCode());
                while (true) {
                    int i2 = a & this.g;
                    Object obj2 = objArr[i2];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    a = i2 + 1;
                }
            }
        }
        return false;
    }

    @Override // WV.AbstractC2275yv
    public final Object[] d() {
        return this.d;
    }

    @Override // WV.AbstractC2275yv
    public final int e() {
        return this.h;
    }

    @Override // WV.AbstractC2275yv
    public final int f() {
        return 0;
    }

    @Override // WV.AbstractC2275yv
    public final boolean g() {
        return false;
    }

    @Override // WV.AbstractC2275yv
    /* renamed from: h */
    public final QW iterator() {
        return b().listIterator(0);
    }

    @Override // WV.AbstractC0229Iv, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.e;
    }

    @Override // WV.AbstractC0229Iv
    public final AbstractC0125Ev k() {
        return AbstractC0125Ev.i(this.h, this.d);
    }

    @Override // WV.AbstractC0229Iv
    public final boolean l() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
