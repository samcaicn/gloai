package l.k;

import java.lang.reflect.Method;
import l.m.b.f;

/* compiled from: PlatformImplementations.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a {

    /* compiled from: PlatformImplementations.kt */
    /* renamed from: l.k.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class C0030a {
        public static final Method a;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0042 A[EDGE_INSN: B:10:0x0042->B:11:0x0042 BREAK  A[LOOP:0: B:2:0x000e->B:9:0x003e], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x003e A[LOOP:0: B:2:0x000e->B:9:0x003e, LOOP_END] */
        static {
            /*
                java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
                java.lang.reflect.Method[] r1 = r0.getMethods()
                java.lang.String r2 = "throwableClass.methods"
                l.m.b.f.b(r1, r2)
                int r2 = r1.length
                r3 = 0
                r4 = 0
            Le:
                if (r4 >= r2) goto L41
                r5 = r1[r4]
                java.lang.String r6 = "it"
                l.m.b.f.b(r5, r6)
                java.lang.String r6 = r5.getName()
                java.lang.String r7 = "addSuppressed"
                boolean r6 = l.m.b.f.a(r6, r7)
                if (r6 == 0) goto L3a
                java.lang.Class[] r6 = r5.getParameterTypes()
                java.lang.String r7 = "it.parameterTypes"
                l.m.b.f.b(r6, r7)
                java.lang.Object r6 = l.i.f.k(r6)
                java.lang.Class r6 = (java.lang.Class) r6
                boolean r6 = l.m.b.f.a(r6, r0)
                if (r6 == 0) goto L3a
                r6 = 1
                goto L3b
            L3a:
                r6 = 0
            L3b:
                if (r6 == 0) goto L3e
                goto L42
            L3e:
                int r4 = r4 + 1
                goto Le
            L41:
                r5 = 0
            L42:
                l.k.a.C0030a.a = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: l.k.a.C0030a.<clinit>():void");
        }
    }

    public void a(Throwable th, Throwable th2) {
        f.f(th, "cause");
        f.f(th2, "exception");
        Method method = C0030a.a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }
}
