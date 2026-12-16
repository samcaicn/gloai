package WV;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Zx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C0672Zx implements InterfaceC0438Qx, InterfaceC1787rH {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(C0672Zx.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(C0672Zx.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public C0672Zx(boolean z) {
        C2201xl c2201xl;
        if (z) {
            c2201xl = AbstractC0738ay.g;
        } else {
            c2201xl = AbstractC0738ay.f;
        }
        this._state$volatile = c2201xl;
    }

    public static C0846cd B(C1141hA c1141hA) {
        while (c1141hA.j()) {
            C1141hA f = c1141hA.f();
            if (f == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1141hA.b;
                Object obj = atomicReferenceFieldUpdater.get(c1141hA);
                while (true) {
                    c1141hA = (C1141hA) obj;
                    if (!c1141hA.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c1141hA);
                }
            } else {
                c1141hA = f;
            }
        }
        while (true) {
            c1141hA = c1141hA.i();
            if (!c1141hA.j()) {
                if (c1141hA instanceof C0846cd) {
                    return (C0846cd) c1141hA;
                }
                if (c1141hA instanceof PF) {
                    return null;
                }
            }
        }
    }

    public static String G(Object obj) {
        if (obj instanceof C0620Xx) {
            C0620Xx c0620Xx = (C0620Xx) obj;
            if (c0620Xx.d()) {
                return "Cancelling";
            }
            if (c0620Xx.f()) {
                return "Completing";
            }
            return "Active";
        }
        if (obj instanceof InterfaceC0332Mv) {
            if (((InterfaceC0332Mv) obj).a()) {
                return "Active";
            }
            return "New";
        }
        if (obj instanceof C0239Jf) {
            return "Cancelled";
        }
        return "Completed";
    }

    public final Object A(Object obj) {
        Object H;
        C0239Jf c0239Jf;
        do {
            H = H(v(), obj);
            if (H == AbstractC0738ay.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof C0239Jf) {
                    c0239Jf = (C0239Jf) obj;
                } else {
                    c0239Jf = null;
                }
                if (c0239Jf != null) {
                    th = c0239Jf.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (H == AbstractC0738ay.c);
        return H;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, kotlinx.coroutines.CompletionHandlerException] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final void C(PF pf, Throwable th) {
        C1141hA c1141hA = (C1141hA) pf.h();
        CompletionHandlerException completionHandlerException = 0;
        while (!c1141hA.equals(pf)) {
            if (c1141hA instanceof AbstractC0464Rx) {
                AbstractC0568Vx abstractC0568Vx = (AbstractC0568Vx) c1141hA;
                try {
                    abstractC0568Vx.d(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != 0) {
                        AbstractC0374Ol.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new RuntimeException("Exception in completion handler " + abstractC0568Vx + " for " + this, th2);
                    }
                }
            }
            c1141hA = c1141hA.i();
            completionHandlerException = completionHandlerException;
        }
        if (completionHandlerException != 0) {
            x(completionHandlerException);
        }
        n(th);
    }

    public final void F(AbstractC0568Vx abstractC0568Vx) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C1141hA c1141hA = new C1141hA();
        abstractC0568Vx.getClass();
        C1141hA.b.set(c1141hA, abstractC0568Vx);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C1141hA.a;
        atomicReferenceFieldUpdater2.set(c1141hA, abstractC0568Vx);
        loop0: while (true) {
            if (abstractC0568Vx.h() != abstractC0568Vx) {
                break;
            }
            while (!atomicReferenceFieldUpdater2.compareAndSet(abstractC0568Vx, abstractC0568Vx, c1141hA)) {
                if (atomicReferenceFieldUpdater2.get(abstractC0568Vx) != abstractC0568Vx) {
                    break;
                }
            }
            c1141hA.g(abstractC0568Vx);
        }
        C1141hA i = abstractC0568Vx.i();
        do {
            atomicReferenceFieldUpdater = a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC0568Vx, i)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == abstractC0568Vx);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00be, code lost:
    
        if (r2 != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ce, code lost:
    
        if (WV.AbstractC0516Tx.a(r2.e, false, new WV.C0594Wx(r6, r1, r2, r8), 1) == WV.QF.a) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d3, code lost:
    
        r2 = B(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d7, code lost:
    
        if (r2 != null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d2, code lost:
    
        return WV.AbstractC0738ay.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00dd, code lost:
    
        return r(r1, r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H(java.lang.Object r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0672Zx.H(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // WV.InterfaceC0438Qx
    public boolean a() {
        Object v = v();
        if ((v instanceof InterfaceC0332Mv) && ((InterfaceC0332Mv) v).a()) {
            return true;
        }
        return false;
    }

    @Override // WV.InterfaceC2005uh
    public final Object b(Object obj, InterfaceC0172Gq interfaceC0172Gq) {
        return interfaceC0172Gq.e(obj, this);
    }

    public final boolean g(InterfaceC0332Mv interfaceC0332Mv, PF pf, AbstractC0568Vx abstractC0568Vx) {
        char c;
        C0646Yx c0646Yx = new C0646Yx(abstractC0568Vx, this, interfaceC0332Mv);
        do {
            C1141hA f = pf.f();
            if (f == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1141hA.b;
                Object obj = atomicReferenceFieldUpdater.get(pf);
                while (true) {
                    f = (C1141hA) obj;
                    if (!f.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(f);
                }
            }
            C1141hA.b.set(abstractC0568Vx, f);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C1141hA.a;
            atomicReferenceFieldUpdater2.set(abstractC0568Vx, pf);
            c0646Yx.c = pf;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(f, pf, c0646Yx)) {
                    if (c0646Yx.a(f) == null) {
                        c = 1;
                    } else {
                        c = 2;
                    }
                } else if (atomicReferenceFieldUpdater2.get(f) != pf) {
                    c = 0;
                    break;
                }
            }
            if (c == 1) {
                return true;
            }
        } while (c != 2);
        return false;
    }

    @Override // WV.InterfaceC1877sh
    public final InterfaceC1941th getKey() {
        return C0412Px.a;
    }

    @Override // WV.InterfaceC2005uh
    public final InterfaceC2005uh h(InterfaceC1941th interfaceC1941th) {
        if (AbstractC1190hx.a(C0412Px.a, interfaceC1941th)) {
            return C2265yl.a;
        }
        return this;
    }

    @Override // WV.InterfaceC2005uh
    public final InterfaceC1877sh i(InterfaceC1941th interfaceC1941th) {
        if (AbstractC1190hx.a(C0412Px.a, interfaceC1941th)) {
            return this;
        }
        return null;
    }

    @Override // WV.InterfaceC2005uh
    public final InterfaceC2005uh k(InterfaceC2005uh interfaceC2005uh) {
        return AbstractC1813rh.a(this, interfaceC2005uh);
    }

    public void l(Object obj) {
        j(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        r0 = WV.AbstractC0738ay.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        if (r0 != WV.AbstractC0738ay.b) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00fe, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001d, code lost:
    
        r0 = H(r0, new WV.C0239Jf(q(r10)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (r0 == WV.AbstractC0738ay.c) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
    
        if (r0 != WV.AbstractC0738ay.a) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
    
        r0 = null;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        r4 = v();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        if ((r4 instanceof WV.C0620Xx) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0093, code lost:
    
        if ((r4 instanceof WV.InterfaceC0332Mv) == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (r1 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0097, code lost:
    
        r1 = q(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009b, code lost:
    
        r5 = (WV.InterfaceC0332Mv) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0005, code lost:
    
        if ((r9 instanceof WV.C0490Sx) != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a2, code lost:
    
        if (r5.a() == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c6, code lost:
    
        r5 = H(r4, new WV.C0239Jf(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d1, code lost:
    
        if (r5 == WV.AbstractC0738ay.a) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d5, code lost:
    
        if (r5 == WV.AbstractC0738ay.c) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d7, code lost:
    
        r0 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0007, code lost:
    
        r0 = v();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f0, code lost:
    
        throw new java.lang.IllegalStateException(("Cannot happen in " + r4).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a4, code lost:
    
        r6 = u(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a8, code lost:
    
        if (r6 != null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ab, code lost:
    
        r7 = new WV.C0620Xx(r6, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b0, code lost:
    
        r4 = WV.C0672Zx.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b6, code lost:
    
        if (r4.compareAndSet(r9, r5, r7) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
    
        if ((r0 instanceof WV.InterfaceC0332Mv) == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c2, code lost:
    
        if (r4.get(r9) == r5) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b8, code lost:
    
        C(r6, r1);
        r10 = WV.AbstractC0738ay.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x005f, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f1, code lost:
    
        r10 = WV.AbstractC0738ay.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0046, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0047, code lost:
    
        r5 = (WV.C0620Xx) r4;
        r5.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0055, code lost:
    
        if (WV.C0620Xx.d.get(r5) != WV.AbstractC0738ay.e) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0057, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x005a, code lost:
    
        if (r5 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x005c, code lost:
    
        r10 = WV.AbstractC0738ay.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x005e, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0062, code lost:
    
        r5 = ((WV.C0620Xx) r4).d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if ((r0 instanceof WV.C0620Xx) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0069, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x006b, code lost:
    
        r1 = q(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0072, code lost:
    
        ((WV.C0620Xx) r4).b(r1);
        r10 = ((WV.C0620Xx) r4).c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x007f, code lost:
    
        if (r5 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0081, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0082, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0083, code lost:
    
        if (r0 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0085, code lost:
    
        C(((WV.C0620Xx) r4).a, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x008c, code lost:
    
        r10 = WV.AbstractC0738ay.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0059, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0070, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0090, code lost:
    
        throw r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00f7, code lost:
    
        if (r0 != WV.AbstractC0738ay.a) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00fc, code lost:
    
        if (r0 != WV.AbstractC0738ay.b) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0101, code lost:
    
        if (r0 != WV.AbstractC0738ay.d) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0103, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (((WV.C0620Xx) r0).f() == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0104, code lost:
    
        j(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0107, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0672Zx.m(java.lang.Object):boolean");
    }

    public final boolean n(Throwable th) {
        if (this instanceof C1282jN) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        InterfaceC0782bd interfaceC0782bd = (InterfaceC0782bd) b.get(this);
        if (interfaceC0782bd != null && interfaceC0782bd != QF.a) {
            if (interfaceC0782bd.c(th) || z) {
                return true;
            }
            return false;
        }
        return z;
    }

    public String o() {
        return "Job was cancelled";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.RuntimeException, kotlinx.coroutines.CompletionHandlerException] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable, kotlinx.coroutines.CompletionHandlerException] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final void p(InterfaceC0332Mv interfaceC0332Mv, Object obj) {
        C0239Jf c0239Jf;
        Throwable th;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        InterfaceC0782bd interfaceC0782bd = (InterfaceC0782bd) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0782bd != null) {
            interfaceC0782bd.b();
            atomicReferenceFieldUpdater.set(this, QF.a);
        }
        CompletionHandlerException completionHandlerException = 0;
        if (obj instanceof C0239Jf) {
            c0239Jf = (C0239Jf) obj;
        } else {
            c0239Jf = null;
        }
        if (c0239Jf != null) {
            th = c0239Jf.a;
        } else {
            th = null;
        }
        if (interfaceC0332Mv instanceof AbstractC0568Vx) {
            try {
                ((AbstractC0568Vx) interfaceC0332Mv).d(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + interfaceC0332Mv + " for " + this, th2));
                return;
            }
        }
        PF e = interfaceC0332Mv.e();
        if (e != null) {
            C1141hA c1141hA = (C1141hA) e.h();
            while (!c1141hA.equals(e)) {
                if (c1141hA instanceof AbstractC0568Vx) {
                    AbstractC0568Vx abstractC0568Vx = (AbstractC0568Vx) c1141hA;
                    try {
                        abstractC0568Vx.d(th);
                    } catch (Throwable th3) {
                        if (completionHandlerException != 0) {
                            AbstractC0374Ol.a(completionHandlerException, th3);
                        } else {
                            completionHandlerException = new RuntimeException("Exception in completion handler " + abstractC0568Vx + " for " + this, th3);
                        }
                    }
                }
                c1141hA = c1141hA.i();
                completionHandlerException = completionHandlerException;
            }
            if (completionHandlerException != 0) {
                x(completionHandlerException);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Throwable] */
    public final Throwable q(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        C0672Zx c0672Zx = (C0672Zx) ((InterfaceC1787rH) obj);
        Object v = c0672Zx.v();
        CancellationException cancellationException2 = null;
        if (v instanceof C0620Xx) {
            cancellationException = ((C0620Xx) v).c();
        } else if (v instanceof C0239Jf) {
            cancellationException = ((C0239Jf) v).a;
        } else if (!(v instanceof InterfaceC0332Mv)) {
            cancellationException = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + v).toString());
        }
        if (cancellationException instanceof CancellationException) {
            cancellationException2 = cancellationException;
        }
        if (cancellationException2 == null) {
            return new JobCancellationException("Parent job is ".concat(G(v)), cancellationException, c0672Zx);
        }
        return cancellationException2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object r(C0620Xx c0620Xx, Object obj) {
        C0239Jf c0239Jf;
        Throwable th;
        Object obj2;
        Throwable th2 = null;
        if (obj instanceof C0239Jf) {
            c0239Jf = (C0239Jf) obj;
        } else {
            c0239Jf = null;
        }
        if (c0239Jf != null) {
            th = c0239Jf.a;
        } else {
            th = null;
        }
        synchronized (c0620Xx) {
            c0620Xx.d();
            ArrayList g = c0620Xx.g(th);
            if (g.isEmpty()) {
                if (c0620Xx.d()) {
                    th2 = new JobCancellationException(o(), null, this);
                }
            } else {
                int size = g.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj3 = g.get(i);
                    i++;
                    if (!(((Throwable) obj3) instanceof CancellationException)) {
                        th2 = obj3;
                        break;
                    }
                }
                th2 = th2;
                if (th2 == null) {
                    th2 = (Throwable) g.get(0);
                }
            }
            if (th2 != null && g.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(g.size()));
                int size2 = g.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj4 = g.get(i2);
                    i2++;
                    Throwable th3 = (Throwable) obj4;
                    if (th3 != th2 && th3 != th2 && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                        AbstractC0374Ol.a(th2, th3);
                    }
                }
            }
        }
        if (th2 != null && th2 != th) {
            obj = new C0239Jf(th2);
        }
        if (th2 != null && (n(th2) || w(th2))) {
            C0239Jf.b.compareAndSet((C0239Jf) obj, 0, 1);
        }
        D(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        if (obj instanceof InterfaceC0332Mv) {
            obj2 = new C0358Nv((InterfaceC0332Mv) obj);
        } else {
            obj2 = obj;
        }
        while (!atomicReferenceFieldUpdater.compareAndSet(this, c0620Xx, obj2) && atomicReferenceFieldUpdater.get(this) == c0620Xx) {
        }
        p(c0620Xx, obj);
        return obj;
    }

    public final CancellationException s() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof C0620Xx) {
            Throwable c = ((C0620Xx) v).c();
            if (c != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c instanceof CancellationException) {
                    cancellationException = (CancellationException) c;
                }
                if (cancellationException == null) {
                    if (concat == null) {
                        concat = o();
                    }
                    cancellationException = new JobCancellationException(concat, c, this);
                }
                return cancellationException;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (!(v instanceof InterfaceC0332Mv)) {
            if (v instanceof C0239Jf) {
                Throwable th = ((C0239Jf) v).a;
                if (th instanceof CancellationException) {
                    cancellationException = (CancellationException) th;
                }
                if (cancellationException == null) {
                    return new JobCancellationException(o(), th, this);
                }
                return cancellationException;
            }
            return new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    public boolean t() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + G(v()) + '}');
        sb.append('@');
        sb.append(AbstractC0242Ji.a(this));
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [WV.PF, WV.hA] */
    public final PF u(InterfaceC0332Mv interfaceC0332Mv) {
        PF e = interfaceC0332Mv.e();
        if (e == null) {
            if (interfaceC0332Mv instanceof C2201xl) {
                return new C1141hA();
            }
            if (interfaceC0332Mv instanceof AbstractC0568Vx) {
                F((AbstractC0568Vx) interfaceC0332Mv);
                return null;
            }
            throw new IllegalStateException(("State should have list: " + interfaceC0332Mv).toString());
        }
        return e;
    }

    public final Object v() {
        while (true) {
            Object obj = a.get(this);
            if (!(obj instanceof UG)) {
                return obj;
            }
            ((UG) obj).a(this);
        }
    }

    public boolean w(Throwable th) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055 A[EDGE_INSN: B:31:0x0055->B:25:0x0055 BREAK  A[LOOP:0: B:7:0x000c->B:30:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y(WV.InterfaceC0438Qx r9) {
        /*
            r8 = this;
            WV.QF r0 = WV.QF.a
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = WV.C0672Zx.b
            if (r9 != 0) goto La
            r1.set(r8, r0)
            return
        La:
            WV.Zx r9 = (WV.C0672Zx) r9
        Lc:
            java.lang.Object r2 = r9.v()
            boolean r3 = r2 instanceof WV.C2201xl
            r4 = 1
            r5 = 0
            r6 = -1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = WV.C0672Zx.a
            if (r3 == 0) goto L36
            r3 = r2
            WV.xl r3 = (WV.C2201xl) r3
            boolean r3 = r3.a
            if (r3 == 0) goto L21
            goto L50
        L21:
            WV.xl r3 = WV.AbstractC0738ay.g
        L23:
            boolean r5 = r7.compareAndSet(r9, r2, r3)
            if (r5 == 0) goto L2e
            r9.getClass()
        L2c:
            r5 = r4
            goto L50
        L2e:
            java.lang.Object r5 = r7.get(r9)
            if (r5 == r2) goto L23
        L34:
            r5 = r6
            goto L50
        L36:
            boolean r3 = r2 instanceof WV.C0306Lv
            if (r3 == 0) goto L50
            r3 = r2
            WV.Lv r3 = (WV.C0306Lv) r3
            WV.PF r3 = r3.a
        L3f:
            boolean r5 = r7.compareAndSet(r9, r2, r3)
            if (r5 == 0) goto L49
            r9.getClass()
            goto L2c
        L49:
            java.lang.Object r5 = r7.get(r9)
            if (r5 == r2) goto L3f
            goto L34
        L50:
            if (r5 == 0) goto L55
            if (r5 == r4) goto L55
            goto Lc
        L55:
            WV.cd r2 = new WV.cd
            r2.<init>(r8)
            r3 = 2
            WV.mk r9 = WV.AbstractC0516Tx.a(r9, r4, r2, r3)
            WV.bd r9 = (WV.InterfaceC0782bd) r9
            r1.set(r8, r9)
            java.lang.Object r2 = r8.v()
            boolean r2 = r2 instanceof WV.InterfaceC0332Mv
            if (r2 != 0) goto L72
            r9.b()
            r1.set(r8, r0)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0672Zx.y(WV.Qx):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c1, code lost:
    
        return r1;
     */
    /* JADX WARN: Type inference failed for: r2v1, types: [WV.PF, WV.hA] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final WV.InterfaceC1497mk z(boolean r8, boolean r9, WV.InterfaceC0230Iw r10) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0672Zx.z(boolean, boolean, WV.Iw):WV.mk");
    }

    public void E() {
    }

    public void D(Object obj) {
    }

    public void j(Object obj) {
    }

    public void x(CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }
}
