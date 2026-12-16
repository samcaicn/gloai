package WV;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hA, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C1141hA {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(C1141hA.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(C1141hA.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(C1141hA.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        r6 = ((WV.VK) r6).a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        if (r5.get(r4) == r3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final WV.C1141hA f() {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = WV.C1141hA.b
            java.lang.Object r1 = r0.get(r9)
            WV.hA r1 = (WV.C1141hA) r1
            r2 = 0
            r3 = r1
        La:
            r4 = r2
        Lb:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = WV.C1141hA.a
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L24
            if (r1 != r3) goto L16
            goto L2d
        L16:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L1d
            goto L2d
        L1d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L16
            goto L0
        L24:
            boolean r7 = r9.j()
            if (r7 == 0) goto L2b
            return r2
        L2b:
            if (r6 != 0) goto L2e
        L2d:
            return r3
        L2e:
            boolean r7 = r6 instanceof WV.UG
            if (r7 == 0) goto L38
            WV.UG r6 = (WV.UG) r6
            r6.a(r3)
            goto L0
        L38:
            boolean r7 = r6 instanceof WV.VK
            if (r7 == 0) goto L58
            if (r4 == 0) goto L51
            WV.VK r6 = (WV.VK) r6
            WV.hA r6 = r6.a
        L42:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L4a
            r3 = r4
            goto La
        L4a:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L42
            goto L0
        L51:
            java.lang.Object r3 = r0.get(r3)
            WV.hA r3 = (WV.C1141hA) r3
            goto Lb
        L58:
            r4 = r6
            WV.hA r4 = (WV.C1141hA) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C1141hA.f():WV.hA");
    }

    public final void g(C1141hA c1141hA) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            C1141hA c1141hA2 = (C1141hA) atomicReferenceFieldUpdater.get(c1141hA);
            if (h() != c1141hA) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(c1141hA, c1141hA2, this)) {
                if (atomicReferenceFieldUpdater.get(c1141hA) != c1141hA2) {
                    break;
                }
            }
            if (j()) {
                c1141hA.f();
                return;
            }
            return;
        }
    }

    public final Object h() {
        while (true) {
            Object obj = a.get(this);
            if (!(obj instanceof UG)) {
                return obj;
            }
            ((UG) obj).a(this);
        }
    }

    public final C1141hA i() {
        VK vk;
        C1141hA c1141hA;
        Object h = h();
        if (h instanceof VK) {
            vk = (VK) h;
        } else {
            vk = null;
        }
        if (vk != null && (c1141hA = vk.a) != null) {
            return c1141hA;
        }
        return (C1141hA) h;
    }

    public boolean j() {
        return h() instanceof VK;
    }

    public String toString() {
        return new C1076gA(this) + '@' + AbstractC0242Ji.a(this);
    }
}
