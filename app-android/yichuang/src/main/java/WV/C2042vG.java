package WV;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vG, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2042vG {
    public final Runnable a;
    public final R3 b = new R3();
    public C0015Ap c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public C2042vG(Runnable runnable) {
        OnBackInvokedCallback onBackInvokedCallback;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                onBackInvokedCallback = new C1723qG(new C1467mG(this, 0), new C1467mG(this, 1), new C1531nG(this, 0), new C1531nG(this, 1));
            } else {
                final C1531nG c1531nG = new C1531nG(this, 2);
                onBackInvokedCallback = new OnBackInvokedCallback() { // from class: WV.oG
                    public final void onBackInvoked() {
                        C1531nG.this.a();
                    }
                };
            }
            this.d = onBackInvokedCallback;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void a() {
        C0015Ap c0015Ap;
        C0015Ap c0015Ap2 = this.c;
        if (c0015Ap2 == null) {
            R3 r3 = this.b;
            ListIterator listIterator = r3.listIterator(r3.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    c0015Ap = listIterator.previous();
                    if (((C0015Ap) c0015Ap).a) {
                        break;
                    }
                } else {
                    c0015Ap = 0;
                    break;
                }
            }
            c0015Ap2 = c0015Ap;
        }
        this.c = null;
        if (c0015Ap2 != null) {
            c0015Ap2.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    public final void b() {
        C0015Ap c0015Ap;
        C0015Ap c0015Ap2 = this.c;
        if (c0015Ap2 == null) {
            R3 r3 = this.b;
            r3.getClass();
            ListIterator listIterator = r3.listIterator(r3.c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    c0015Ap = listIterator.previous();
                    if (((C0015Ap) c0015Ap).a) {
                        break;
                    }
                } else {
                    c0015Ap = 0;
                    break;
                }
            }
            c0015Ap2 = c0015Ap;
        }
        this.c = null;
        if (c0015Ap2 != null) {
            C0301Lp c0301Lp = c0015Ap2.d;
            c0301Lp.i = true;
            c0301Lp.y(true);
            int i = 0;
            c0301Lp.i = false;
            if (c0301Lp.h != null) {
                ArrayList arrayList = c0301Lp.n;
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(C0301Lp.C(c0301Lp.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj == null) {
                            Iterator it = linkedHashSet.iterator();
                            if (it.hasNext()) {
                                throw null;
                            }
                        } else {
                            throw new ClassCastException();
                        }
                    }
                }
                ArrayList arrayList2 = c0301Lp.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = ((C0612Xp) obj2).b;
                    if (abstractComponentCallbacksC1117gp != null) {
                        abstractComponentCallbacksC1117gp.m = false;
                    }
                }
                Iterator it2 = c0301Lp.e(new ArrayList(Collections.singletonList(c0301Lp.h)), 0, 1).iterator();
                while (it2.hasNext()) {
                    C0852cj c0852cj = (C0852cj) it2.next();
                    ArrayList arrayList3 = c0852cj.c;
                    c0852cj.j(arrayList3);
                    c0852cj.c(arrayList3);
                }
                ArrayList arrayList4 = c0301Lp.h.a;
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj3 = arrayList4.get(i);
                    i++;
                    AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = ((C0612Xp) obj3).b;
                    if (abstractComponentCallbacksC1117gp2 != null && abstractComponentCallbacksC1117gp2.G == null) {
                        c0301Lp.f(abstractComponentCallbacksC1117gp2).k();
                    }
                }
                c0301Lp.h = null;
                c0301Lp.Z();
                return;
            }
            if (c0301Lp.j.a) {
                c0301Lp.M();
                return;
            } else {
                c0301Lp.g.b();
                return;
            }
        }
        this.a.run();
    }

    public final void c(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        OnBackInvokedCallback onBackInvokedCallback = this.d;
        if (onBackInvokedDispatcher != null && onBackInvokedCallback != null) {
            if (z && !this.f) {
                AbstractC1659pG.a(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = true;
            } else if (!z && this.f) {
                AbstractC1659pG.b(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = false;
            }
        }
    }

    public final void d() {
        boolean z = this.g;
        boolean z2 = false;
        R3 r3 = this.b;
        if (r3 == null || !r3.isEmpty()) {
            Iterator<E> it = r3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((C0015Ap) it.next()).a) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 != z && Build.VERSION.SDK_INT >= 33) {
            c(z2);
        }
    }
}
