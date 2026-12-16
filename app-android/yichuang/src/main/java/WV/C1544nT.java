package WV;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nT, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1544nT implements Iterator {
    public int a = 0;
    public final /* synthetic */ C1608oT b;

    public C1544nT(C1608oT c1608oT) {
        this.b = c1608oT;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a < this.b.size()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i;
        int i2 = this.a;
        C1608oT c1608oT = this.b;
        if (i2 < c1608oT.size()) {
            C1672pT c1672pT = c1608oT.b;
            Object[] objArr = c1672pT.a;
            int i3 = c1608oT.a;
            if (i3 == -1) {
                i = 0;
            } else {
                i = c1672pT.b[i3];
            }
            Object obj = objArr[i + i2];
            this.a = i2 + 1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
