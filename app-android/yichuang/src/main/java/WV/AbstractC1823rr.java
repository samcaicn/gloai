package WV;

import com.google.protobuf.UninitializedMessageException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1823rr extends AbstractC1705q {
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public int b;
    public NW c;

    public static void e(AbstractC1823rr abstractC1823rr) {
        if (abstractC1823rr != null && !j(abstractC1823rr, true)) {
            throw new UninitializedMessageException().a();
        }
    }

    public static Object i(Method method, RC rc, Object... objArr) {
        try {
            return method.invoke(rc, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean j(AbstractC1823rr abstractC1823rr, boolean z) {
        Object obj;
        byte byteValue = ((Byte) abstractC1823rr.h(EnumC1760qr.a, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        C2109wJ c2109wJ = C2109wJ.c;
        c2109wJ.getClass();
        boolean a = c2109wJ.a(abstractC1823rr.getClass()).a(abstractC1823rr);
        if (z) {
            EnumC1760qr enumC1760qr = EnumC1760qr.b;
            if (a) {
                obj = abstractC1823rr;
            } else {
                obj = null;
            }
            abstractC1823rr.h(enumC1760qr, obj, null);
        }
        return a;
    }

    public static void m(Class cls, AbstractC1823rr abstractC1823rr) {
        abstractC1823rr.b &= Integer.MAX_VALUE;
        d.put(cls, abstractC1823rr);
    }

    @Override // WV.SC
    public final boolean a() {
        return j(this, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2109wJ c2109wJ = C2109wJ.c;
        c2109wJ.getClass();
        return c2109wJ.a(getClass()).d(this, (AbstractC1823rr) obj);
    }

    public final int f() {
        C2109wJ c2109wJ = C2109wJ.c;
        c2109wJ.getClass();
        return c2109wJ.a(getClass()).b(this);
    }

    public final int g(InterfaceC1154hN interfaceC1154hN) {
        if (interfaceC1154hN == null) {
            C2109wJ c2109wJ = C2109wJ.c;
            c2109wJ.getClass();
            return c2109wJ.a(getClass()).e(this);
        }
        return interfaceC1154hN.e(this);
    }

    public abstract Object h(EnumC1760qr enumC1760qr, Object obj, Object obj2);

    public final int hashCode() {
        if (k()) {
            return f();
        }
        if (this.a == 0) {
            this.a = f();
        }
        return this.a;
    }

    public final boolean k() {
        if ((this.b & Integer.MIN_VALUE) != 0) {
            return true;
        }
        return false;
    }

    public final void l() {
        C2109wJ c2109wJ = C2109wJ.c;
        c2109wJ.getClass();
        c2109wJ.a(getClass()).i(this);
        this.b &= Integer.MAX_VALUE;
    }

    public final void n(AbstractC0575We abstractC0575We) {
        C2109wJ c2109wJ = C2109wJ.c;
        c2109wJ.getClass();
        InterfaceC1154hN a = c2109wJ.a(getClass());
        C0601Xe c0601Xe = abstractC0575We.a;
        if (c0601Xe == null) {
            c0601Xe = new C0601Xe(abstractC0575We);
        }
        a.f(this, c0601Xe);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = TC.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        TC.c(this, sb, 0);
        return sb.toString();
    }
}
