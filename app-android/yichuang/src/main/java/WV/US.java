package WV;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class US implements InterfaceC0405Pq, InterfaceC0786bh, InterfaceC0189Hh, Serializable {
    public final InterfaceC0786bh a;
    public final InterfaceC2005uh b;
    public transient InterfaceC0786bh c;
    public final int d;

    public US(InterfaceC0786bh interfaceC0786bh) {
        InterfaceC2005uh interfaceC2005uh;
        if (interfaceC0786bh != null) {
            interfaceC2005uh = interfaceC0786bh.d();
        } else {
            interfaceC2005uh = null;
        }
        this.a = interfaceC0786bh;
        this.b = interfaceC2005uh;
        this.d = 2;
    }

    @Override // WV.InterfaceC0405Pq
    public final int b() {
        return this.d;
    }

    @Override // WV.InterfaceC0189Hh
    public final InterfaceC0189Hh c() {
        InterfaceC0786bh interfaceC0786bh = this.a;
        if (interfaceC0786bh instanceof InterfaceC0189Hh) {
            return (InterfaceC0189Hh) interfaceC0786bh;
        }
        return null;
    }

    @Override // WV.InterfaceC0786bh
    public final InterfaceC2005uh d() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // WV.InterfaceC0786bh
    public final void f(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C2320zc c2320zc;
        while (true) {
            US us = this;
            InterfaceC0786bh interfaceC0786bh = us.a;
            try {
                obj = us.i(obj);
                if (obj == EnumC0163Gh.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new C2303zL(th);
            }
            InterfaceC0786bh interfaceC0786bh2 = us.c;
            if (interfaceC0786bh2 != null && interfaceC0786bh2 != us) {
                C0658Zj c0658Zj = (C0658Zj) interfaceC0786bh2;
                do {
                    atomicReferenceFieldUpdater = C0658Zj.h;
                } while (atomicReferenceFieldUpdater.get(c0658Zj) == AbstractC0724ak.b);
                Object obj2 = atomicReferenceFieldUpdater.get(c0658Zj);
                if (obj2 instanceof C2320zc) {
                    c2320zc = (C2320zc) obj2;
                } else {
                    c2320zc = null;
                }
                if (c2320zc != null) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C2320zc.h;
                    InterfaceC1497mk interfaceC1497mk = (InterfaceC1497mk) atomicReferenceFieldUpdater2.get(c2320zc);
                    if (interfaceC1497mk != null) {
                        interfaceC1497mk.b();
                        atomicReferenceFieldUpdater2.set(c2320zc, QF.a);
                    }
                }
            }
            us.c = C0213If.a;
            if (interfaceC0786bh instanceof US) {
                this = interfaceC0786bh;
            } else {
                interfaceC0786bh.f(obj);
                return;
            }
        }
    }

    public abstract InterfaceC0786bh h(InterfaceC0786bh interfaceC0786bh, Object obj);

    public abstract Object i(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.StackTraceElement] */
    public final String j() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        String str2;
        Integer num;
        int i2;
        StringBuilder sb = new StringBuilder("Continuation at ");
        InterfaceC0216Ii interfaceC0216Ii = (InterfaceC0216Ii) getClass().getAnnotation(InterfaceC0216Ii.class);
        String str3 = null;
        if (interfaceC0216Ii != null) {
            int v = interfaceC0216Ii.v();
            if (v <= 1) {
                int i3 = -1;
                try {
                    Field declaredField = getClass().getDeclaredField("label");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(this);
                    if (obj instanceof Integer) {
                        num = (Integer) obj;
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        i2 = num.intValue();
                    } else {
                        i2 = 0;
                    }
                    i = i2 - 1;
                } catch (Exception unused) {
                    i = -1;
                }
                if (i >= 0) {
                    i3 = interfaceC0216Ii.l()[i];
                }
                RD rd = SD.b;
                RD rd2 = SD.a;
                if (rd == null) {
                    try {
                        RD rd3 = new RD(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                        SD.b = rd3;
                        rd = rd3;
                    } catch (Exception unused2) {
                        SD.b = rd2;
                        rd = rd2;
                    }
                }
                if (rd != rd2 && (method = rd.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = rd.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                    Method method3 = rd.c;
                    if (method3 != null) {
                        str2 = method3.invoke(invoke2, null);
                    } else {
                        str2 = null;
                    }
                    if (str2 instanceof String) {
                        str3 = str2;
                    }
                }
                if (str3 == null) {
                    str = interfaceC0216Ii.c();
                } else {
                    str = str3 + '/' + interfaceC0216Ii.c();
                }
                str3 = new StackTraceElement(str, interfaceC0216Ii.m(), interfaceC0216Ii.f(), i3);
            } else {
                throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
            }
        }
        if (str3 == null) {
            str3 = getClass().getName();
        }
        sb.append((Object) str3);
        return sb.toString();
    }

    public final String toString() {
        if (this.a == null) {
            CK.a.getClass();
            String obj = getClass().getGenericInterfaces()[0].toString();
            if (obj.startsWith("kotlin.jvm.functions.")) {
                return obj.substring(21);
            }
            return obj;
        }
        return j();
    }
}
