package WV;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kG, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1339kG implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ C1403lG d;

    public C1339kG(C1403lG c1403lG) {
        this.d = c1403lG;
        c1403lG.b++;
        this.a = c1403lG.a.size();
    }

    public final void a() {
        if (!this.c) {
            this.c = true;
            C1403lG c1403lG = this.d;
            int i = c1403lG.b - 1;
            c1403lG.b = i;
            if (i <= 0 && c1403lG.d) {
                c1403lG.d = false;
                ArrayList arrayList = c1403lG.a;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (arrayList.get(size) == null) {
                        arrayList.remove(size);
                    }
                }
            }
        }
    }

    public final void b() {
        C1403lG c1403lG = this.d;
        boolean z = c1403lG.e;
        a();
        c1403lG.b++;
        this.a = c1403lG.a.size();
        this.c = false;
        this.b = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C1403lG c1403lG = this.d;
        boolean z = c1403lG.e;
        int i = this.b;
        while (i < this.a && c1403lG.a.get(i) == null) {
            i++;
        }
        if (i < this.a) {
            return true;
        }
        a();
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ArrayList arrayList;
        C1403lG c1403lG = this.d;
        boolean z = c1403lG.e;
        while (true) {
            int i = this.b;
            int i2 = this.a;
            arrayList = c1403lG.a;
            if (i >= i2 || arrayList.get(i) != null) {
                break;
            }
            this.b++;
        }
        int i3 = this.b;
        if (i3 < this.a) {
            this.b = i3 + 1;
            return arrayList.get(i3);
        }
        a();
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
