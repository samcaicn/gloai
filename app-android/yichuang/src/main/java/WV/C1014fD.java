package WV;

import com.google.protobuf.InvalidProtocolBufferException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fD, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1014fD implements InterfaceC1154hN {
    public final RC a;
    public final OW b;
    public final boolean c;

    public C1014fD(OW ow, RC rc) {
        C1049fm c1049fm = AbstractC1114gm.a;
        this.b = ow;
        this.c = rc instanceof AbstractC1568nr;
        this.a = rc;
    }

    @Override // WV.InterfaceC1154hN
    public final boolean a(Object obj) {
        C1049fm c1049fm = AbstractC1114gm.a;
        return ((AbstractC1568nr) obj).e.d();
    }

    @Override // WV.InterfaceC1154hN
    public final int b(AbstractC1823rr abstractC1823rr) {
        this.b.getClass();
        int hashCode = abstractC1823rr.c.hashCode();
        if (this.c) {
            C1049fm c1049fm = AbstractC1114gm.a;
            return ((AbstractC1568nr) abstractC1823rr).e.a.hashCode() + (hashCode * 53);
        }
        return hashCode;
    }

    @Override // WV.InterfaceC1154hN
    public final void c(Object obj, Object obj2) {
        AbstractC1219iN.l(this.b, obj, obj2);
        if (this.c) {
            AbstractC1219iN.k(AbstractC1114gm.a, obj, obj2);
        }
    }

    @Override // WV.InterfaceC1154hN
    public final boolean d(AbstractC1823rr abstractC1823rr, AbstractC1823rr abstractC1823rr2) {
        this.b.getClass();
        if (!abstractC1823rr.c.equals(abstractC1823rr2.c)) {
            return false;
        }
        if (this.c) {
            C1049fm c1049fm = AbstractC1114gm.a;
            return ((AbstractC1568nr) abstractC1823rr).e.equals(((AbstractC1568nr) abstractC1823rr2).e);
        }
        return true;
    }

    @Override // WV.InterfaceC1154hN
    public final int e(AbstractC1823rr abstractC1823rr) {
        this.b.getClass();
        NW nw = abstractC1823rr.c;
        int i = nw.d;
        if (i == -1) {
            i = 0;
            for (int i2 = 0; i2 < nw.a; i2++) {
                int i3 = nw.b[i2] >>> 3;
                i += AbstractC0575We.b(3, (C0716ac) nw.c[i2]) + AbstractC0575We.g(i3) + AbstractC0575We.f(2) + (AbstractC0575We.f(1) * 2);
            }
            nw.d = i;
        }
        if (this.c) {
            C1049fm c1049fm = AbstractC1114gm.a;
            KP kp = ((AbstractC1568nr) abstractC1823rr).e.a;
            int i4 = kp.b;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                i5 += C0091Dn.c(kp.c(i6));
            }
            Iterator it = kp.d().iterator();
            while (it.hasNext()) {
                i5 += C0091Dn.c((Map.Entry) it.next());
            }
            return i + i5;
        }
        return i;
    }

    @Override // WV.InterfaceC1154hN
    public final void f(Object obj, C0601Xe c0601Xe) {
        C1049fm c1049fm = AbstractC1114gm.a;
        Iterator f = ((AbstractC1568nr) obj).e.f();
        if (!f.hasNext()) {
            this.b.getClass();
            NW nw = ((AbstractC1823rr) obj).c;
            nw.getClass();
            c0601Xe.getClass();
            for (int i = 0; i < nw.a; i++) {
                int i2 = nw.b[i] >>> 3;
                Object obj2 = nw.c[i];
                boolean z = obj2 instanceof C0716ac;
                AbstractC0575We abstractC0575We = c0601Xe.a;
                if (z) {
                    abstractC0575We.x(i2, (C0716ac) obj2);
                } else {
                    abstractC0575We.w((RC) obj2, i2);
                }
            }
            return;
        }
        ((AbstractC1632or) ((Map.Entry) f.next()).getKey()).getClass();
        throw null;
    }

    @Override // WV.InterfaceC1154hN
    public final void g(Object obj, C0497Te c0497Te, C0984em c0984em) {
        OW ow = this.b;
        ow.getClass();
        NW a = OW.a(obj);
        C1049fm c1049fm = AbstractC1114gm.a;
        C0091Dn o = ((AbstractC1568nr) obj).o();
        while (c0497Te.a() != Integer.MAX_VALUE) {
            try {
                C1014fD c1014fD = this;
                C0497Te c0497Te2 = c0497Te;
                C0984em c0984em2 = c0984em;
                if (!c1014fD.k(c0497Te2, c0984em2, o, ow, a)) {
                    break;
                }
                this = c1014fD;
                c0497Te = c0497Te2;
                c0984em = c0984em2;
            } finally {
                ((AbstractC1823rr) obj).c = a;
            }
        }
    }

    @Override // WV.InterfaceC1154hN
    public final Object h() {
        RC rc = this.a;
        if (rc instanceof AbstractC1823rr) {
            return (AbstractC1823rr) ((AbstractC1823rr) rc).h(EnumC1760qr.d, null, null);
        }
        return ((C1376kr) ((AbstractC1823rr) rc).h(EnumC1760qr.e, null, null)).e();
    }

    @Override // WV.InterfaceC1154hN
    public final void i(Object obj) {
        this.b.getClass();
        NW nw = ((AbstractC1823rr) obj).c;
        if (nw.e) {
            nw.e = false;
        }
        C1049fm c1049fm = AbstractC1114gm.a;
        ((AbstractC1568nr) obj).e.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[EDGE_INSN: B:34:0x007e->B:35:0x007e BREAK  A[LOOP:1: B:20:0x004b->B:28:0x004b], SYNTHETIC] */
    @Override // WV.InterfaceC1154hN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(java.lang.Object r11, byte[] r12, int r13, int r14, WV.P3 r15) {
        /*
            r10 = this;
            r0 = 0
            r1 = 3
            r2 = r11
            WV.rr r2 = (WV.AbstractC1823rr) r2
            WV.NW r3 = r2.c
            WV.NW r4 = WV.NW.f
            if (r3 != r4) goto L11
            WV.NW r3 = WV.NW.c()
            r2.c = r3
        L11:
            r8 = r3
            WV.nr r11 = (WV.AbstractC1568nr) r11
            r11.o()
        L17:
            if (r13 >= r14) goto L88
            int r6 = WV.Q3.h(r12, r13, r15)
            int r4 = r15.a
            WV.fm r11 = WV.AbstractC1114gm.a
            WV.em r11 = WV.C0984em.c
            r13 = 11
            WV.RC r2 = r10.a
            r3 = 2
            if (r4 == r13) goto L46
            r13 = r4 & 7
            if (r13 != r3) goto L3e
            int r13 = r4 >>> 3
            r11.a(r2, r13)
            r5 = r12
            r7 = r14
            r9 = r15
            int r13 = WV.Q3.f(r4, r5, r6, r7, r8, r9)
        L3a:
            r12 = r5
            r14 = r7
            r15 = r9
            goto L17
        L3e:
            r5 = r12
            r7 = r14
            r9 = r15
            int r13 = WV.Q3.m(r4, r5, r6, r7, r9)
            goto L17
        L46:
            r5 = r12
            r7 = r14
            r9 = r15
            r12 = 0
            r13 = r0
        L4b:
            if (r6 >= r7) goto L7d
            int r14 = WV.Q3.h(r5, r6, r9)
            int r15 = r9.a
            int r4 = r15 >>> 3
            r6 = r15 & 7
            if (r4 == r3) goto L67
            if (r4 == r1) goto L5c
            goto L73
        L5c:
            if (r6 != r3) goto L73
            int r6 = WV.Q3.a(r5, r14, r9)
            java.lang.Object r13 = r9.c
            WV.ac r13 = (WV.C0716ac) r13
            goto L4b
        L67:
            if (r6 != 0) goto L73
            int r6 = WV.Q3.h(r5, r14, r9)
            int r12 = r9.a
            r11.a(r2, r12)
            goto L4b
        L73:
            r4 = 12
            if (r15 != r4) goto L78
            goto L7e
        L78:
            int r6 = WV.Q3.m(r15, r5, r14, r7, r9)
            goto L4b
        L7d:
            r14 = r6
        L7e:
            if (r13 == 0) goto L86
            int r11 = r12 << 3
            r11 = r11 | r3
            r8.d(r11, r13)
        L86:
            r13 = r14
            goto L3a
        L88:
            r7 = r14
            if (r13 != r7) goto L8c
            return
        L8c:
            com.google.protobuf.InvalidProtocolBufferException r10 = com.google.protobuf.InvalidProtocolBufferException.g()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C1014fD.j(java.lang.Object, byte[], int, int, WV.P3):void");
    }

    public final boolean k(C0497Te c0497Te, C0984em c0984em, C0091Dn c0091Dn, OW ow, NW nw) {
        C0716ac c0716ac = null;
        C1049fm c1049fm = AbstractC1114gm.a;
        int i = c0497Te.b;
        RC rc = this.a;
        if (i != 11) {
            if ((i & 7) == 2) {
                c0984em.a(rc, i >>> 3);
                ow.getClass();
                return OW.b(0, c0497Te, nw);
            }
            return c0497Te.x();
        }
        int i2 = 0;
        while (c0497Te.a() != Integer.MAX_VALUE) {
            int i3 = c0497Te.b;
            if (i3 == 16) {
                c0497Te.w(0);
                i2 = c0497Te.a.C();
                c0984em.a(rc, i2);
            } else if (i3 == 26) {
                c0716ac = c0497Te.e();
            } else if (i3 == 12 || !c0497Te.x()) {
                break;
            }
        }
        if (c0497Te.b == 12) {
            if (c0716ac != null) {
                ow.getClass();
                nw.d((i2 << 3) | 2, c0716ac);
            }
            return true;
        }
        throw InvalidProtocolBufferException.a();
    }
}
