package WV;

import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class ZW {
    public static final Unsafe a;
    public static final Class b;
    public static final YW c;
    public static final boolean d;
    public static final boolean e;
    public static final long f;
    public static final long g;
    public static final boolean h;

    /* JADX WARN: Can't wrap try/catch for region: R(19:1|(17:(1:66)(1:(1:68))|4|(6:45|46|47|48|(4:52|53|(1:55)|58)|(14:51|7|(12:37|38|39|10|11|12|(1:14)(3:25|26|(1:30))|(1:24)(1:17)|18|(1:20)|21|22)|9|10|11|12|(0)(0)|(0)|24|18|(0)|21|22))|6|7|(14:35|37|38|39|10|11|12|(0)(0)|(0)|24|18|(0)|21|22)|9|10|11|12|(0)(0)|(0)|24|18|(0)|21|22)|3|4|(7:43|45|46|47|48|(0)|(0))|6|7|(0)|9|10|11|12|(0)(0)|(0)|24|18|(0)|21|22) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0121, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x006e, code lost:
    
        if (r10.getType() == r11) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0137 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.ZW.<clinit>():void");
    }

    public static Object a(Class cls) {
        try {
            return a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static int b(Class cls) {
        if (e) {
            return c.a(cls);
        }
        return -1;
    }

    public static void c(Class cls) {
        if (e) {
            c.b(cls);
        }
    }

    public static boolean d(Class cls) {
        Class cls2 = AbstractC1324k1.a;
        try {
            Class cls3 = b;
            Class cls4 = Boolean.TYPE;
            cls3.getMethod("peekLong", cls, cls4);
            cls3.getMethod("pokeLong", cls, Long.TYPE, cls4);
            Class cls5 = Integer.TYPE;
            cls3.getMethod("pokeInt", cls, cls5, cls4);
            cls3.getMethod("peekInt", cls, cls4);
            cls3.getMethod("pokeByte", cls, Byte.TYPE);
            cls3.getMethod("peekByte", cls);
            cls3.getMethod("pokeByteArray", cls, byte[].class, cls5, cls5);
            cls3.getMethod("peekByteArray", cls, byte[].class, cls5, cls5);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    public static Unsafe e() {
        try {
            return (Unsafe) AccessController.doPrivileged((PrivilegedExceptionAction) new Object());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void f(byte[] bArr, long j, byte b2) {
        c.m(bArr, f + j, b2);
    }

    public static void g(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int h2 = c.h(j2, obj);
        int i = ((~((int) j)) & 3) << 3;
        i(((255 & b2) << i) | (h2 & (~(255 << i))), j2, obj);
    }

    public static void h(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        i(((255 & b2) << i) | (c.h(j2, obj) & (~(255 << i))), j2, obj);
    }

    public static void i(int i, long j, Object obj) {
        c.p(i, j, obj);
    }

    public static void j(Object obj, long j, long j2) {
        c.q(obj, j, j2);
    }

    public static void k(Object obj, long j, Object obj2) {
        c.r(obj, j, obj2);
    }
}
