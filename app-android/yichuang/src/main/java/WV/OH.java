package WV;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class OH {
    public static final Object f = new Object();
    public static volatile C2095w5 g;
    public static final C1757qo h;
    public static final AtomicInteger i;
    public final PH a;
    public final String b;
    public final C1972uA c;
    public volatile int d = -1;
    public volatile Object e;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, WV.qo] */
    static {
        new AtomicReference();
        h = new Object();
        i = new AtomicInteger();
    }

    public OH(PH ph, String str, C1972uA c1972uA, C1717qA c1717qA) {
        ph.getClass();
        if (ph.a != null) {
            this.a = ph;
            this.b = str;
            this.c = c1972uA;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    public static void c(final Context context) {
        SR vr;
        Context context2;
        synchronized (f) {
            try {
                C2095w5 c2095w5 = g;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                if (c2095w5 == null || c2095w5.a != context) {
                    if (c2095w5 != null) {
                        C1812rg.c();
                        NO.c();
                        synchronized (C2272ys.class) {
                            try {
                                C2272ys c2272ys = C2272ys.c;
                                if (c2272ys != null && (context2 = c2272ys.a) != null && c2272ys.b != null) {
                                    context2.getContentResolver().unregisterContentObserver(C2272ys.c.b);
                                }
                                C2272ys.c = null;
                            } finally {
                            }
                        }
                    }
                    SR sr = new SR() { // from class: WV.MH
                        @Override // WV.SR
                        public final Object get() {
                            ZG zg;
                            Context context3 = context;
                            ZG zg2 = AbstractC0355Ns.a;
                            if (zg2 == null) {
                                synchronized (AbstractC0355Ns.class) {
                                    try {
                                        zg = AbstractC0355Ns.a;
                                        if (zg == null) {
                                            zg = AbstractC0381Os.b(context3);
                                            AbstractC0355Ns.a = zg;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                return zg;
                            }
                            return zg2;
                        }
                    };
                    if (sr instanceof Serializable) {
                        vr = new TR(sr);
                    } else {
                        vr = new VR(sr);
                    }
                    g = new C2095w5(context, vr);
                    i.incrementAndGet();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C1972uA a(Object obj) {
        if (obj instanceof String) {
            try {
                return C1717qA.a(Base64.decode((String) obj, 3));
            } catch (IOException | IllegalArgumentException unused) {
            }
        }
        String str = this.a.c;
        String str2 = this.b;
        if (!str.isEmpty()) {
            str2 = str.concat(str2);
        }
        Log.e("PhenotypeFlag", "Invalid byte[] value for " + str2 + ": " + String.valueOf(obj));
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:76|(5:90|(1:92)|85|86|87)(1:78)|79|80|81|82|(1:84)|85|86|87) */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00cf, code lost:
    
        if ("com.google.android.gms".equals(r6.packageName) != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0191 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0196  */
    /* JADX WARN: Type inference failed for: r6v23, types: [java.lang.Object, java.lang.Runnable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b() {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.OH.b():java.lang.Object");
    }
}
