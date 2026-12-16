package WV;

import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NK extends AbstractC0229Iv {
    public final transient QK d;
    public final transient Object[] e;
    public final transient int f;

    public NK(QK qk, Object[] objArr, int i) {
        this.d = qk;
        this.e = objArr;
        this.f = i;
    }

    @Override // WV.AbstractC2275yv
    public final int c(int i, Object[] objArr) {
        return b().c(i, objArr);
    }

    @Override // WV.AbstractC2275yv, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.d.get(key))) {
                return true;
            }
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
        return b().listIterator(0);
    }

    @Override // WV.AbstractC0229Iv
    public final AbstractC0125Ev k() {
        return new MK(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f;
    }
}
