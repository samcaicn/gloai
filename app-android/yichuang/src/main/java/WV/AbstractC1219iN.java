package WV;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.iN, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1219iN {
    public static final OW a;

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.OW, java.lang.Object] */
    static {
        C2109wJ c2109wJ = C2109wJ.c;
        a = new Object();
    }

    public static void A(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof C1124gw;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                C1124gw c1124gw = (C1124gw) list;
                if (z) {
                    abstractC0575We.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < c1124gw.c; i4++) {
                        i3 += AbstractC0575We.g(c1124gw.e(i4));
                    }
                    abstractC0575We.C(i3);
                    while (i2 < c1124gw.c) {
                        abstractC0575We.C(c1124gw.e(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < c1124gw.c) {
                    abstractC0575We.B(i, c1124gw.e(i2));
                    i2++;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += AbstractC0575We.g(((Integer) list.get(i6)).intValue());
                }
                abstractC0575We.C(i5);
                while (i2 < list.size()) {
                    abstractC0575We.C(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                abstractC0575We.B(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void B(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof IA;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                IA ia = (IA) list;
                if (z) {
                    abstractC0575We.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < 0; i4++) {
                        i3 += AbstractC0575We.h(ia.d(i4));
                    }
                    abstractC0575We.C(i3);
                    while (i2 < 0) {
                        abstractC0575We.E(ia.d(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < 0) {
                    abstractC0575We.D(i, ia.d(i2));
                    i2++;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += AbstractC0575We.h(((Long) list.get(i6)).longValue());
                }
                abstractC0575We.C(i5);
                while (i2 < list.size()) {
                    abstractC0575We.E(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                abstractC0575We.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static int a(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1124gw) {
            C1124gw c1124gw = (C1124gw) list;
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC0575We.h(c1124gw.e(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += AbstractC0575We.h(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC0575We.f(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC0575We.f(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1124gw) {
            C1124gw c1124gw = (C1124gw) list;
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC0575We.h(c1124gw.e(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += AbstractC0575We.h(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int e(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IA) {
            IA ia = (IA) list;
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC0575We.h(ia.d(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += AbstractC0575We.h(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1124gw) {
            C1124gw c1124gw = (C1124gw) list;
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC0575We.c(c1124gw.e(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += AbstractC0575We.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IA) {
            IA ia = (IA) list;
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC0575We.d(ia.d(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += AbstractC0575We.d(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static int h(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1124gw) {
            C1124gw c1124gw = (C1124gw) list;
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC0575We.g(c1124gw.e(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += AbstractC0575We.g(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IA) {
            IA ia = (IA) list;
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC0575We.h(ia.d(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += AbstractC0575We.h(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static Object j(Object obj, int i, InterfaceC0126Ew interfaceC0126Ew, InterfaceC0100Dw interfaceC0100Dw, Object obj2, OW ow) {
        if (interfaceC0100Dw == null) {
            return obj2;
        }
        if (interfaceC0126Ew != null) {
            int size = interfaceC0126Ew.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = (Integer) interfaceC0126Ew.get(i3);
                int intValue = num.intValue();
                if (interfaceC0100Dw.a(intValue)) {
                    if (i3 != i2) {
                        interfaceC0126Ew.set(i2, num);
                    }
                    i2++;
                } else {
                    obj2 = n(obj, i, intValue, obj2, ow);
                }
            }
            if (i2 != size) {
                interfaceC0126Ew.subList(i2, size).clear();
            }
            return obj2;
        }
        Iterator it = interfaceC0126Ew.iterator();
        while (it.hasNext()) {
            int intValue2 = ((Integer) it.next()).intValue();
            if (!interfaceC0100Dw.a(intValue2)) {
                obj2 = n(obj, i, intValue2, obj2, ow);
                it.remove();
            }
        }
        return obj2;
    }

    public static void k(C1049fm c1049fm, Object obj, Object obj2) {
        c1049fm.getClass();
        C0091Dn c0091Dn = ((AbstractC1568nr) obj2).e;
        if (!c0091Dn.a.isEmpty()) {
            C0091Dn o = ((AbstractC1568nr) obj).o();
            o.getClass();
            KP kp = c0091Dn.a;
            int i = kp.b;
            for (int i2 = 0; i2 < i; i2++) {
                o.h(kp.c(i2));
            }
            Iterator it = kp.d().iterator();
            while (it.hasNext()) {
                o.h((Map.Entry) it.next());
            }
        }
    }

    public static void l(OW ow, Object obj, Object obj2) {
        ow.getClass();
        AbstractC1823rr abstractC1823rr = (AbstractC1823rr) obj;
        NW nw = abstractC1823rr.c;
        NW nw2 = ((AbstractC1823rr) obj2).c;
        NW nw3 = NW.f;
        if (!nw3.equals(nw2)) {
            if (nw3.equals(nw)) {
                int i = nw.a + nw2.a;
                int[] copyOf = Arrays.copyOf(nw.b, i);
                System.arraycopy(nw2.b, 0, copyOf, nw.a, nw2.a);
                Object[] copyOf2 = Arrays.copyOf(nw.c, i);
                System.arraycopy(nw2.c, 0, copyOf2, nw.a, nw2.a);
                nw = new NW(i, copyOf, copyOf2, true);
            } else {
                nw.getClass();
                if (!nw2.equals(nw3)) {
                    if (nw.e) {
                        int i2 = nw.a + nw2.a;
                        nw.a(i2);
                        System.arraycopy(nw2.b, 0, nw.b, nw.a, nw2.a);
                        System.arraycopy(nw2.c, 0, nw.c, nw.a, nw2.a);
                        nw.a = i2;
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        abstractC1823rr.c = nw;
    }

    public static boolean m(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static Object n(Object obj, int i, int i2, Object obj2, OW ow) {
        if (obj2 == null) {
            ow.getClass();
            obj2 = OW.a(obj);
        }
        ow.getClass();
        ((NW) obj2).d(i << 3, Long.valueOf(i2));
        return obj2;
    }

    public static void o(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof AbstractC0131Fb;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                if (z) {
                    abstractC0575We.A(i, 2);
                    abstractC0575We.C(0);
                    return;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    boolean z3 = AbstractC0575We.b;
                    i3++;
                }
                abstractC0575We.C(i3);
                while (i2 < list.size()) {
                    abstractC0575We.j(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                abstractC0575We.k(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
        }
    }

    public static void p(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof AbstractC1625ok;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                AbstractC1625ok abstractC1625ok = (AbstractC1625ok) list;
                if (z) {
                    abstractC0575We.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < 0; i4++) {
                        abstractC1625ok.d(i4);
                        double d = abstractC1625ok.b[i4];
                        boolean z3 = AbstractC0575We.b;
                        i3 += 8;
                    }
                    abstractC0575We.C(i3);
                    while (i2 < 0) {
                        abstractC1625ok.d(i2);
                        abstractC0575We.r(Double.doubleToRawLongBits(abstractC1625ok.b[i2]));
                        i2++;
                    }
                    return;
                }
                while (i2 < 0) {
                    abstractC1625ok.d(i2);
                    double d2 = abstractC1625ok.b[i2];
                    abstractC0575We.getClass();
                    abstractC0575We.q(i, Double.doubleToRawLongBits(d2));
                    i2++;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Double) list.get(i6)).getClass();
                    boolean z4 = AbstractC0575We.b;
                    i5 += 8;
                }
                abstractC0575We.C(i5);
                while (i2 < list.size()) {
                    abstractC0575We.r(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                double doubleValue = ((Double) list.get(i2)).doubleValue();
                abstractC0575We.getClass();
                abstractC0575We.q(i, Double.doubleToRawLongBits(doubleValue));
                i2++;
            }
        }
    }

    public static void q(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof C1124gw;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                C1124gw c1124gw = (C1124gw) list;
                if (z) {
                    abstractC0575We.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < c1124gw.c; i4++) {
                        i3 += AbstractC0575We.h(c1124gw.e(i4));
                    }
                    abstractC0575We.C(i3);
                    while (i2 < c1124gw.c) {
                        abstractC0575We.t(c1124gw.e(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < c1124gw.c) {
                    abstractC0575We.s(i, c1124gw.e(i2));
                    i2++;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += AbstractC0575We.h(((Integer) list.get(i6)).intValue());
                }
                abstractC0575We.C(i5);
                while (i2 < list.size()) {
                    abstractC0575We.t(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                abstractC0575We.s(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void r(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof C1124gw;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                C1124gw c1124gw = (C1124gw) list;
                if (z) {
                    abstractC0575We.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < c1124gw.c; i4++) {
                        c1124gw.e(i4);
                        boolean z3 = AbstractC0575We.b;
                        i3 += 4;
                    }
                    abstractC0575We.C(i3);
                    while (i2 < c1124gw.c) {
                        abstractC0575We.p(c1124gw.e(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < c1124gw.c) {
                    abstractC0575We.o(i, c1124gw.e(i2));
                    i2++;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    boolean z4 = AbstractC0575We.b;
                    i5 += 4;
                }
                abstractC0575We.C(i5);
                while (i2 < list.size()) {
                    abstractC0575We.p(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                abstractC0575We.o(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void s(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof IA;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                IA ia = (IA) list;
                if (z) {
                    abstractC0575We.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < 0; i4++) {
                        ia.d(i4);
                        boolean z3 = AbstractC0575We.b;
                        i3 += 8;
                    }
                    abstractC0575We.C(i3);
                    while (i2 < 0) {
                        abstractC0575We.r(ia.d(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < 0) {
                    abstractC0575We.q(i, ia.d(i2));
                    i2++;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Long) list.get(i6)).getClass();
                    boolean z4 = AbstractC0575We.b;
                    i5 += 8;
                }
                abstractC0575We.C(i5);
                while (i2 < list.size()) {
                    abstractC0575We.r(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                abstractC0575We.q(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof AbstractC0118Eo;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                AbstractC0118Eo abstractC0118Eo = (AbstractC0118Eo) list;
                if (z) {
                    abstractC0575We.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < 0; i4++) {
                        abstractC0118Eo.d(i4);
                        float f = abstractC0118Eo.b[i4];
                        boolean z3 = AbstractC0575We.b;
                        i3 += 4;
                    }
                    abstractC0575We.C(i3);
                    while (i2 < 0) {
                        abstractC0118Eo.d(i2);
                        abstractC0575We.p(Float.floatToRawIntBits(abstractC0118Eo.b[i2]));
                        i2++;
                    }
                    return;
                }
                while (i2 < 0) {
                    abstractC0118Eo.d(i2);
                    float f2 = abstractC0118Eo.b[i2];
                    abstractC0575We.getClass();
                    abstractC0575We.o(i, Float.floatToRawIntBits(f2));
                    i2++;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Float) list.get(i6)).getClass();
                    boolean z4 = AbstractC0575We.b;
                    i5 += 4;
                }
                abstractC0575We.C(i5);
                while (i2 < list.size()) {
                    abstractC0575We.p(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                float floatValue = ((Float) list.get(i2)).floatValue();
                abstractC0575We.getClass();
                abstractC0575We.o(i, Float.floatToRawIntBits(floatValue));
                i2++;
            }
        }
    }

    public static void u(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof C1124gw;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                C1124gw c1124gw = (C1124gw) list;
                if (z) {
                    abstractC0575We.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < c1124gw.c; i4++) {
                        i3 += AbstractC0575We.h(c1124gw.e(i4));
                    }
                    abstractC0575We.C(i3);
                    while (i2 < c1124gw.c) {
                        abstractC0575We.t(c1124gw.e(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < c1124gw.c) {
                    abstractC0575We.s(i, c1124gw.e(i2));
                    i2++;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += AbstractC0575We.h(((Integer) list.get(i6)).intValue());
                }
                abstractC0575We.C(i5);
                while (i2 < list.size()) {
                    abstractC0575We.t(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                abstractC0575We.s(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void v(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof IA;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                IA ia = (IA) list;
                if (z) {
                    abstractC0575We.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < 0; i4++) {
                        i3 += AbstractC0575We.h(ia.d(i4));
                    }
                    abstractC0575We.C(i3);
                    while (i2 < 0) {
                        abstractC0575We.E(ia.d(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < 0) {
                    abstractC0575We.D(i, ia.d(i2));
                    i2++;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += AbstractC0575We.h(((Long) list.get(i6)).longValue());
                }
                abstractC0575We.C(i5);
                while (i2 < list.size()) {
                    abstractC0575We.E(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                abstractC0575We.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void w(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof C1124gw;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                C1124gw c1124gw = (C1124gw) list;
                if (z) {
                    abstractC0575We.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < c1124gw.c; i4++) {
                        c1124gw.e(i4);
                        boolean z3 = AbstractC0575We.b;
                        i3 += 4;
                    }
                    abstractC0575We.C(i3);
                    while (i2 < c1124gw.c) {
                        abstractC0575We.p(c1124gw.e(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < c1124gw.c) {
                    abstractC0575We.o(i, c1124gw.e(i2));
                    i2++;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    boolean z4 = AbstractC0575We.b;
                    i5 += 4;
                }
                abstractC0575We.C(i5);
                while (i2 < list.size()) {
                    abstractC0575We.p(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                abstractC0575We.o(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof IA;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                IA ia = (IA) list;
                if (z) {
                    abstractC0575We.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < 0; i4++) {
                        ia.d(i4);
                        boolean z3 = AbstractC0575We.b;
                        i3 += 8;
                    }
                    abstractC0575We.C(i3);
                    while (i2 < 0) {
                        abstractC0575We.r(ia.d(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < 0) {
                    abstractC0575We.q(i, ia.d(i2));
                    i2++;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Long) list.get(i6)).getClass();
                    boolean z4 = AbstractC0575We.b;
                    i5 += 8;
                }
                abstractC0575We.C(i5);
                while (i2 < list.size()) {
                    abstractC0575We.r(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                abstractC0575We.q(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof C1124gw;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                C1124gw c1124gw = (C1124gw) list;
                if (z) {
                    abstractC0575We.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < c1124gw.c; i4++) {
                        i3 += AbstractC0575We.c(c1124gw.e(i4));
                    }
                    abstractC0575We.C(i3);
                    while (i2 < c1124gw.c) {
                        int e = c1124gw.e(i2);
                        abstractC0575We.C((e >> 31) ^ (e << 1));
                        i2++;
                    }
                    return;
                }
                while (i2 < c1124gw.c) {
                    int e2 = c1124gw.e(i2);
                    abstractC0575We.B(i, (e2 >> 31) ^ (e2 << 1));
                    i2++;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += AbstractC0575We.c(((Integer) list.get(i6)).intValue());
                }
                abstractC0575We.C(i5);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    abstractC0575We.C((intValue >> 31) ^ (intValue << 1));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                abstractC0575We.B(i, (intValue2 >> 31) ^ (intValue2 << 1));
                i2++;
            }
        }
    }

    public static void z(int i, List list, C0601Xe c0601Xe, boolean z) {
        if (list != null && !list.isEmpty()) {
            c0601Xe.getClass();
            boolean z2 = list instanceof IA;
            AbstractC0575We abstractC0575We = c0601Xe.a;
            int i2 = 0;
            if (z2) {
                IA ia = (IA) list;
                if (z) {
                    abstractC0575We.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < 0; i4++) {
                        i3 += AbstractC0575We.d(ia.d(i4));
                    }
                    abstractC0575We.C(i3);
                    while (i2 < 0) {
                        long d = ia.d(i2);
                        abstractC0575We.E((d >> 63) ^ (d << 1));
                        i2++;
                    }
                    return;
                }
                while (i2 < 0) {
                    long d2 = ia.d(i2);
                    abstractC0575We.D(i, (d2 >> 63) ^ (d2 << 1));
                    i2++;
                }
                return;
            }
            if (z) {
                abstractC0575We.A(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += AbstractC0575We.d(((Long) list.get(i6)).longValue());
                }
                abstractC0575We.C(i5);
                while (i2 < list.size()) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    abstractC0575We.E((longValue >> 63) ^ (longValue << 1));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue2 = ((Long) list.get(i2)).longValue();
                abstractC0575We.D(i, (longValue2 >> 63) ^ (longValue2 << 1));
                i2++;
            }
        }
    }
}
