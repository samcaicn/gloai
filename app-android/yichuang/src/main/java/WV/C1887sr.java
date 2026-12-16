package WV;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1887sr implements Iterator, InterfaceC1639oy {
    public Object a;
    public int b = -2;
    public final /* synthetic */ C1951tr c;

    public C1887sr(C1951tr c1951tr) {
        this.c = c1951tr;
    }

    public final void a() {
        Object g;
        int i = this.b;
        C1951tr c1951tr = this.c;
        if (i == -2) {
            c1951tr.getClass();
            AbstractC1832s abstractC1832s = AbstractC1086gK.a;
            g = Integer.valueOf(AbstractC1086gK.a.a().nextInt(2147418112) + 65536);
        } else {
            g = c1951tr.a.g(this.a);
        }
        this.a = g;
        this.b = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b < 0) {
            a();
        }
        if (this.b == 1) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b < 0) {
            a();
        }
        if (this.b != 0) {
            Object obj = this.a;
            this.b = -1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
