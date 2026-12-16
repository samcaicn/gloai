package WV;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oT, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1608oT extends AbstractSet {
    public final int a = -1;
    public final /* synthetic */ C1672pT b;

    public C1608oT(C1672pT c1672pT) {
        this.b = c1672pT;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i;
        C1480mT c1480mT;
        C1672pT c1672pT = this.b;
        Object[] objArr = c1672pT.a;
        int i2 = this.a;
        if (i2 == -1) {
            i = 0;
        } else {
            i = c1672pT.b[i2];
        }
        int i3 = c1672pT.b[i2 + 1];
        if (i2 == -1) {
            c1480mT = C1672pT.f;
        } else {
            c1480mT = C1799rT.b;
        }
        if (Arrays.binarySearch(objArr, i, i3, obj, c1480mT) < 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1544nT(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i;
        int[] iArr = this.b.b;
        int i2 = this.a;
        int i3 = iArr[i2 + 1];
        if (i2 == -1) {
            i = 0;
        } else {
            i = iArr[i2];
        }
        return i3 - i;
    }
}
