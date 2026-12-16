package WV;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.iB, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1207iB implements Iterator, InterfaceC1639oy {
    public final C1334kB a;
    public int b;
    public int c = -1;
    public int d;
    public final /* synthetic */ int e;

    public C1207iB(C1334kB c1334kB, int i) {
        this.e = i;
        this.a = c1334kB;
        this.d = c1334kB.h;
        b();
    }

    public final void a() {
        if (this.a.h == this.d) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public final void b() {
        while (true) {
            int i = this.b;
            C1334kB c1334kB = this.a;
            if (i < c1334kB.f && c1334kB.c[i] < 0) {
                this.b = i + 1;
            } else {
                return;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b < this.a.f) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.e) {
            case 0:
                a();
                int i = this.b;
                C1334kB c1334kB = this.a;
                if (i < c1334kB.f) {
                    this.b = i + 1;
                    this.c = i;
                    C1270jB c1270jB = new C1270jB(c1334kB, i);
                    b();
                    return c1270jB;
                }
                throw new NoSuchElementException();
            case 1:
                a();
                int i2 = this.b;
                C1334kB c1334kB2 = this.a;
                if (i2 < c1334kB2.f) {
                    this.b = i2 + 1;
                    this.c = i2;
                    Object obj = c1334kB2.a[i2];
                    b();
                    return obj;
                }
                throw new NoSuchElementException();
            default:
                a();
                int i3 = this.b;
                C1334kB c1334kB3 = this.a;
                if (i3 < c1334kB3.f) {
                    this.b = i3 + 1;
                    this.c = i3;
                    Object obj2 = c1334kB3.b[i3];
                    b();
                    return obj2;
                }
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        a();
        if (this.c != -1) {
            C1334kB c1334kB = this.a;
            c1334kB.b();
            c1334kB.i(this.c);
            this.c = -1;
            this.d = c1334kB.h;
            return;
        }
        throw new IllegalStateException("Call next() before removing element from the iterator.");
    }
}
