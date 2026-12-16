package WV;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Dn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0091Dn {
    public static final C0091Dn c = new C0091Dn(0);
    public final KP a = KP.f();
    public boolean b;

    public C0091Dn() {
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001e. Please report as an issue. */
    public static int b(q10 q10Var, int i, Object obj) {
        int size;
        int g;
        int f = AbstractC0575We.f(i);
        if (q10Var == q10.c) {
            Charset charset = AbstractC0152Fw.a;
            f *= 2;
        }
        int i2 = 4;
        switch (q10Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i2 = 8;
                return i2 + f;
            case 1:
                ((Float) obj).getClass();
                return i2 + f;
            case 2:
                i2 = AbstractC0575We.h(((Long) obj).longValue());
                return i2 + f;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                i2 = AbstractC0575We.h(((Long) obj).longValue());
                return i2 + f;
            case 4:
                i2 = AbstractC0575We.h(((Integer) obj).intValue());
                return i2 + f;
            case 5:
                ((Long) obj).getClass();
                i2 = 8;
                return i2 + f;
            case 6:
                ((Integer) obj).getClass();
                return i2 + f;
            case 7:
                ((Boolean) obj).getClass();
                i2 = 1;
                return i2 + f;
            case 8:
                if (obj instanceof C0716ac) {
                    size = ((C0716ac) obj).size();
                    g = AbstractC0575We.g(size);
                    i2 = g + size;
                    return i2 + f;
                }
                i2 = AbstractC0575We.e((String) obj);
                return i2 + f;
            case 9:
                AbstractC1823rr abstractC1823rr = (AbstractC1823rr) ((RC) obj);
                if (abstractC1823rr.k()) {
                    i2 = abstractC1823rr.g(null);
                    if (i2 < 0) {
                        throw new IllegalStateException(AbstractC0657Zi.a(i2, "serialized size must be non-negative, was "));
                    }
                } else {
                    i2 = abstractC1823rr.b & Integer.MAX_VALUE;
                    if (i2 == Integer.MAX_VALUE) {
                        i2 = abstractC1823rr.g(null);
                        if (i2 >= 0) {
                            abstractC1823rr.b = (abstractC1823rr.b & Integer.MIN_VALUE) | (i2 & Integer.MAX_VALUE);
                        } else {
                            throw new IllegalStateException(AbstractC0657Zi.a(i2, "serialized size must be non-negative, was "));
                        }
                    }
                }
                return i2 + f;
            case 10:
                AbstractC1823rr abstractC1823rr2 = (AbstractC1823rr) ((RC) obj);
                if (abstractC1823rr2.k()) {
                    size = abstractC1823rr2.g(null);
                    if (size < 0) {
                        throw new IllegalStateException(AbstractC0657Zi.a(size, "serialized size must be non-negative, was "));
                    }
                } else {
                    size = abstractC1823rr2.b & Integer.MAX_VALUE;
                    if (size == Integer.MAX_VALUE) {
                        size = abstractC1823rr2.g(null);
                        if (size >= 0) {
                            abstractC1823rr2.b = (Integer.MIN_VALUE & abstractC1823rr2.b) | (Integer.MAX_VALUE & size);
                        } else {
                            throw new IllegalStateException(AbstractC0657Zi.a(size, "serialized size must be non-negative, was "));
                        }
                    }
                }
                g = AbstractC0575We.g(size);
                i2 = g + size;
                return i2 + f;
            case 11:
                if (obj instanceof C0716ac) {
                    size = ((C0716ac) obj).size();
                    g = AbstractC0575We.g(size);
                } else {
                    size = ((byte[]) obj).length;
                    g = AbstractC0575We.g(size);
                }
                i2 = g + size;
                return i2 + f;
            case 12:
                i2 = AbstractC0575We.g(((Integer) obj).intValue());
                return i2 + f;
            case 13:
                i2 = obj instanceof InterfaceC0048Bw ? AbstractC0575We.h(((InterfaceC0048Bw) obj).a()) : AbstractC0575We.h(((Integer) obj).intValue());
                return i2 + f;
            case 14:
                ((Integer) obj).getClass();
                return i2 + f;
            case 15:
                ((Long) obj).getClass();
                i2 = 8;
                return i2 + f;
            case 16:
                i2 = AbstractC0575We.c(((Integer) obj).intValue());
                return i2 + f;
            case 17:
                i2 = AbstractC0575We.d(((Long) obj).longValue());
                return i2 + f;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int c(Map.Entry entry) {
        AbstractC1632or abstractC1632or = (AbstractC1632or) entry.getKey();
        entry.getValue();
        abstractC1632or.getClass();
        throw null;
    }

    public static boolean e(Map.Entry entry) {
        ((AbstractC1632or) entry.getKey()).getClass();
        throw null;
    }

    public static void j(AbstractC0575We abstractC0575We, q10 q10Var, int i, Object obj) {
        if (q10Var == q10.c) {
            Charset charset = AbstractC0152Fw.a;
            abstractC0575We.A(i, 3);
            ((AbstractC1823rr) ((RC) obj)).n(abstractC0575We);
            abstractC0575We.A(i, 4);
            return;
        }
        abstractC0575We.A(i, q10Var.b);
        switch (q10Var.ordinal()) {
            case 0:
                abstractC0575We.r(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                abstractC0575We.p(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                abstractC0575We.E(((Long) obj).longValue());
                return;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                abstractC0575We.E(((Long) obj).longValue());
                return;
            case 4:
                abstractC0575We.t(((Integer) obj).intValue());
                return;
            case 5:
                abstractC0575We.r(((Long) obj).longValue());
                return;
            case 6:
                abstractC0575We.p(((Integer) obj).intValue());
                return;
            case 7:
                abstractC0575We.j(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof C0716ac) {
                    abstractC0575We.n((C0716ac) obj);
                    return;
                } else {
                    abstractC0575We.z((String) obj);
                    return;
                }
            case 9:
                ((AbstractC1823rr) ((RC) obj)).n(abstractC0575We);
                return;
            case 10:
                abstractC0575We.v((RC) obj);
                return;
            case 11:
                if (obj instanceof C0716ac) {
                    abstractC0575We.n((C0716ac) obj);
                    return;
                } else {
                    byte[] bArr = (byte[]) obj;
                    abstractC0575We.l(bArr, bArr.length);
                    return;
                }
            case 12:
                abstractC0575We.C(((Integer) obj).intValue());
                return;
            case 13:
                if (obj instanceof InterfaceC0048Bw) {
                    abstractC0575We.t(((InterfaceC0048Bw) obj).a());
                    return;
                } else {
                    abstractC0575We.t(((Integer) obj).intValue());
                    return;
                }
            case 14:
                abstractC0575We.p(((Integer) obj).intValue());
                return;
            case 15:
                abstractC0575We.r(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                abstractC0575We.C((intValue >> 31) ^ (intValue << 1));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                abstractC0575We.E((longValue >> 63) ^ (longValue << 1));
                return;
            default:
                return;
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0091Dn clone() {
        C0091Dn c0091Dn = new C0091Dn();
        KP kp = this.a;
        int i = kp.b;
        for (int i2 = 0; i2 < i; i2++) {
            LP c2 = kp.c(i2);
            c0091Dn.i((AbstractC1632or) c2.a, c2.b);
        }
        for (Map.Entry entry : kp.d()) {
            c0091Dn.i((AbstractC1632or) entry.getKey(), entry.getValue());
        }
        return c0091Dn;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d() {
        /*
            r4 = this;
            WV.KP r4 = r4.a
            int r0 = r4.b
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L16
            WV.LP r3 = r4.c(r2)
            boolean r3 = e(r3)
            if (r3 != 0) goto L13
            goto L30
        L13:
            int r2 = r2 + 1
            goto L6
        L16:
            java.util.Set r4 = r4.d()
            java.util.Iterator r4 = r4.iterator()
        L1e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            boolean r0 = e(r0)
            if (r0 != 0) goto L1e
        L30:
            return r1
        L31:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0091Dn.d():boolean");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0091Dn)) {
            return false;
        }
        return this.a.equals(((C0091Dn) obj).a);
    }

    public final Iterator f() {
        KP kp = this.a;
        if (kp.isEmpty()) {
            return Collections.emptyIterator();
        }
        return ((NP) kp.entrySet()).iterator();
    }

    public final void g() {
        Map unmodifiableMap;
        if (this.b) {
            return;
        }
        KP kp = this.a;
        int i = kp.b;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = kp.c(i2).b;
            if (obj instanceof AbstractC1823rr) {
                ((AbstractC1823rr) obj).l();
            }
        }
        Iterator it = kp.d().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof AbstractC1823rr) {
                ((AbstractC1823rr) value).l();
            }
        }
        if (!kp.d) {
            for (int i3 = 0; i3 < kp.b; i3++) {
                ((AbstractC1632or) kp.c(i3).a).getClass();
            }
            Iterator it2 = kp.d().iterator();
            while (it2.hasNext()) {
                ((AbstractC1632or) ((Map.Entry) it2.next()).getKey()).getClass();
            }
        }
        if (!kp.d) {
            boolean isEmpty = kp.c.isEmpty();
            Map map = Collections.EMPTY_MAP;
            if (isEmpty) {
                unmodifiableMap = map;
            } else {
                unmodifiableMap = Collections.unmodifiableMap(kp.c);
            }
            kp.c = unmodifiableMap;
            if (!kp.f.isEmpty()) {
                map = Collections.unmodifiableMap(kp.f);
            }
            kp.f = map;
            kp.d = true;
        }
        this.b = true;
    }

    public final void h(Map.Entry entry) {
        AbstractC1632or abstractC1632or = (AbstractC1632or) entry.getKey();
        entry.getValue();
        abstractC1632or.getClass();
        throw null;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void i(AbstractC1632or abstractC1632or, Object obj) {
        abstractC1632or.getClass();
        Charset charset = AbstractC0152Fw.a;
        obj.getClass();
        throw null;
    }

    public C0091Dn(int i) {
        g();
        g();
    }
}
