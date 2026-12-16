package WV;

import java.util.AbstractMap;
import java.util.Objects;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MK extends AbstractC0125Ev {
    public final /* synthetic */ NK c;

    public MK(NK nk) {
        this.c = nk;
    }

    @Override // WV.AbstractC2275yv
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        NK nk = this.c;
        int i2 = nk.f;
        int i3 = i * 2;
        Object[] objArr = nk.e;
        Object obj = objArr[i3];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i3 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.f;
    }
}
