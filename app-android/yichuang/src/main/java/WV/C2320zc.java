package WV;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2320zc extends AbstractC0789bk implements InterfaceC0786bh, InterfaceC0189Hh {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(C2320zc.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(C2320zc.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(C2320zc.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final InterfaceC0786bh d;
    public final InterfaceC2005uh e;

    public C2320zc(InterfaceC0786bh interfaceC0786bh) {
        super(1);
        this.d = interfaceC0786bh;
        this.e = interfaceC0786bh.d();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = K0.a;
    }

    @Override // WV.AbstractC0789bk
    public final void a(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof K0)) {
                if (!(obj2 instanceof C0239Jf)) {
                    if (obj2 instanceof C0187Hf) {
                        C0187Hf c0187Hf = (C0187Hf) obj2;
                        if (c0187Hf.d == null) {
                            Object obj3 = c0187Hf.a;
                            InterfaceC1886sq interfaceC1886sq = c0187Hf.b;
                            C0187Hf c0187Hf2 = new C0187Hf(obj3, interfaceC1886sq, c0187Hf.c, cancellationException);
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0187Hf2)) {
                                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                                    break;
                                }
                            }
                            if (interfaceC1886sq != null) {
                                try {
                                    interfaceC1886sq.g(cancellationException);
                                    return;
                                } catch (Throwable th) {
                                    AbstractC0033Bh.a(this.e, new RuntimeException("Exception in resume onCancellation handler for " + this, th));
                                    return;
                                }
                            }
                            return;
                        }
                        throw new IllegalStateException("Must be called at most once");
                    }
                    C0187Hf c0187Hf3 = new C0187Hf(obj2, null, null, cancellationException);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0187Hf3)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    return;
                }
                return;
            }
            throw new IllegalStateException("Not completed");
        }
    }

    @Override // WV.AbstractC0789bk
    public final InterfaceC0786bh b() {
        return this.d;
    }

    @Override // WV.InterfaceC0189Hh
    public final InterfaceC0189Hh c() {
        InterfaceC0786bh interfaceC0786bh = this.d;
        if (interfaceC0786bh instanceof InterfaceC0189Hh) {
            return (InterfaceC0189Hh) interfaceC0786bh;
        }
        return null;
    }

    @Override // WV.InterfaceC0786bh
    public final InterfaceC2005uh d() {
        return this.e;
    }

    @Override // WV.AbstractC0789bk
    public final Throwable e(Object obj) {
        Throwable e = super.e(obj);
        if (e != null) {
            return e;
        }
        return null;
    }

    @Override // WV.InterfaceC0786bh
    public final void f(Object obj) {
        Throwable a = AL.a(obj);
        if (a != null) {
            obj = new C0239Jf(a);
        }
        int i = this.c;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof K0) {
                boolean z = obj instanceof C0239Jf;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!o()) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = h;
                    InterfaceC1497mk interfaceC1497mk = (InterfaceC1497mk) atomicReferenceFieldUpdater2.get(this);
                    if (interfaceC1497mk != null) {
                        interfaceC1497mk.b();
                        atomicReferenceFieldUpdater2.set(this, QF.a);
                    }
                }
                k(i);
                return;
            }
            if (obj2 instanceof C0080Dc) {
                C0080Dc c0080Dc = (C0080Dc) obj2;
                c0080Dc.getClass();
                if (C0080Dc.c.compareAndSet(c0080Dc, 0, 1)) {
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    @Override // WV.AbstractC0789bk
    public final Object g(Object obj) {
        if (obj instanceof C0187Hf) {
            return ((C0187Hf) obj).a;
        }
        return obj;
    }

    @Override // WV.AbstractC0789bk
    public final Object i() {
        return g.get(this);
    }

    public final void j(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof K0)) {
                return;
            }
            C0080Dc c0080Dc = new C0080Dc(this, th);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0080Dc)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            if (!o()) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = h;
                InterfaceC1497mk interfaceC1497mk = (InterfaceC1497mk) atomicReferenceFieldUpdater2.get(this);
                if (interfaceC1497mk != null) {
                    interfaceC1497mk.b();
                    atomicReferenceFieldUpdater2.set(this, QF.a);
                }
            }
            k(this.c);
            return;
        }
    }

    public final void k(int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        boolean z;
        boolean z2;
        do {
            atomicIntegerFieldUpdater = f;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 == 1) {
                    boolean z3 = false;
                    if (i == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    InterfaceC0786bh interfaceC0786bh = this.d;
                    if (!z && (interfaceC0786bh instanceof C0658Zj)) {
                        if (i != 1 && i != 2) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        int i4 = this.c;
                        if (i4 == 1 || i4 == 2) {
                            z3 = true;
                        }
                        if (z2 == z3) {
                            AbstractC2197xh abstractC2197xh = ((C0658Zj) interfaceC0786bh).d;
                            InterfaceC2005uh interfaceC2005uh = ((C0658Zj) interfaceC0786bh).e.b;
                            if (abstractC2197xh.e()) {
                                abstractC2197xh.c(interfaceC2005uh, this);
                                return;
                            }
                            AbstractC0297Ll a = DU.a();
                            if (a.b >= 4294967296L) {
                                R3 r3 = a.d;
                                if (r3 == null) {
                                    r3 = new R3();
                                    a.d = r3;
                                }
                                r3.addLast(this);
                                return;
                            }
                            a.s(true);
                            try {
                                AbstractC0853ck.a(this, interfaceC0786bh, true);
                                do {
                                } while (a.t());
                            } finally {
                                try {
                                    return;
                                } finally {
                                }
                            }
                            return;
                        }
                    }
                    AbstractC0853ck.a(this, interfaceC0786bh, z);
                    return;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    public final Object l() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        boolean o = o();
        do {
            atomicIntegerFieldUpdater = f;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 2) {
                    if (o) {
                        p();
                    }
                    Object obj = g.get(this);
                    if (!(obj instanceof C0239Jf)) {
                        int i3 = this.c;
                        if (i3 == 1 || i3 == 2) {
                            InterfaceC0438Qx interfaceC0438Qx = (InterfaceC0438Qx) this.e.i(C0412Px.a);
                            if (interfaceC0438Qx != null && !interfaceC0438Qx.a()) {
                                CancellationException s = ((C0672Zx) interfaceC0438Qx).s();
                                a(obj, s);
                                throw s;
                            }
                        }
                        return g(obj);
                    }
                    throw ((C0239Jf) obj).a;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (((InterfaceC1497mk) h.get(this)) == null) {
            n();
        }
        if (o) {
            p();
        }
        return EnumC0163Gh.a;
    }

    public final void m() {
        InterfaceC1497mk n = n();
        if (n != null && !(g.get(this) instanceof K0)) {
            n.b();
            h.set(this, QF.a);
        }
    }

    public final InterfaceC1497mk n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC0438Qx interfaceC0438Qx = (InterfaceC0438Qx) this.e.i(C0412Px.a);
        if (interfaceC0438Qx == null) {
            return null;
        }
        InterfaceC1497mk a = AbstractC0516Tx.a(interfaceC0438Qx, true, new C0717ad(this), 2);
        do {
            atomicReferenceFieldUpdater = h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, a)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return a;
    }

    public final boolean o() {
        if (this.c == 2) {
            if (C0658Zj.h.get((C0658Zj) this.d) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void p() {
        C0658Zj c0658Zj;
        InterfaceC0786bh interfaceC0786bh = this.d;
        Throwable th = null;
        if (interfaceC0786bh instanceof C0658Zj) {
            c0658Zj = (C0658Zj) interfaceC0786bh;
        } else {
            c0658Zj = null;
        }
        if (c0658Zj == null) {
            return;
        }
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0658Zj.h;
            Object obj = atomicReferenceFieldUpdater.get(c0658Zj);
            VS vs = AbstractC0724ak.b;
            if (obj != vs) {
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(c0658Zj, obj, null)) {
                    if (atomicReferenceFieldUpdater.get(c0658Zj) != obj) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                }
                th = (Throwable) obj;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(c0658Zj, vs, this)) {
                if (atomicReferenceFieldUpdater.get(c0658Zj) != vs) {
                    break;
                }
            }
        }
        if (th != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = h;
            InterfaceC1497mk interfaceC1497mk = (InterfaceC1497mk) atomicReferenceFieldUpdater2.get(this);
            if (interfaceC1497mk != null) {
                interfaceC1497mk.b();
                atomicReferenceFieldUpdater2.set(this, QF.a);
            }
            j(th);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(AbstractC0242Ji.b(this.d));
        sb.append("){");
        Object obj = g.get(this);
        if (obj instanceof K0) {
            str = "Active";
        } else if (obj instanceof C0080Dc) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(AbstractC0242Ji.a(this));
        return sb.toString();
    }
}
