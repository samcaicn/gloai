package WV;

import java.util.Objects;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class LK extends AbstractC0125Ev {
    public static final LK e = new LK(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public LK(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // WV.AbstractC0125Ev, WV.AbstractC2275yv
    public final int c(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // WV.AbstractC2275yv
    public final Object[] d() {
        return this.c;
    }

    @Override // WV.AbstractC2275yv
    public final int e() {
        return this.d;
    }

    @Override // WV.AbstractC2275yv
    public final int f() {
        return 0;
    }

    @Override // WV.AbstractC2275yv
    public final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
