package WV;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lG, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1403lG implements Iterable {
    public int b;
    public int c;
    public boolean d;
    public final ArrayList a = new ArrayList();
    public final boolean e = true;

    public final boolean b(Object obj) {
        if (obj != null) {
            ArrayList arrayList = this.a;
            if (!arrayList.contains(obj)) {
                arrayList.add(obj);
                this.c++;
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean c(Object obj) {
        ArrayList arrayList;
        int indexOf;
        if (obj == null || (indexOf = (arrayList = this.a).indexOf(obj)) == -1) {
            return false;
        }
        if (this.b == 0) {
            arrayList.remove(indexOf);
        } else {
            this.d = true;
            arrayList.set(indexOf, null);
        }
        this.c--;
        return true;
    }

    public final void clear() {
        boolean z;
        this.c = 0;
        int i = this.b;
        ArrayList arrayList = this.a;
        if (i == 0) {
            arrayList.clear();
            return;
        }
        int size = arrayList.size();
        boolean z2 = this.d;
        if (size != 0) {
            z = true;
        } else {
            z = false;
        }
        this.d = z2 | z;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.set(i2, null);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1339kG(this);
    }
}
