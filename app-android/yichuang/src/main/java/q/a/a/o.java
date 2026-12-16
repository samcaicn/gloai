package q.a.a;

import io.netty.handler.codec.dns.DefaultDnsRecordDecoder;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import jxl.biff.BaseCompoundFile;
import org.greenrobot.eventbus.EventBusException;

/* compiled from: SubscriberMethodFinder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class o {
    public static final Map<Class<?>, List<n>> d = new ConcurrentHashMap();
    public static final a[] e = new a[4];
    public List<q.a.a.r.b> a;
    public final boolean b;
    public final boolean c;

    /* compiled from: SubscriberMethodFinder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a {
        public final List<n> a = new ArrayList();
        public final Map<Class, Object> b = new HashMap();
        public final Map<String, Class> c = new HashMap();
        public final StringBuilder d = new StringBuilder(BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
        public Class<?> e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f489f;

        /* renamed from: g, reason: collision with root package name */
        public q.a.a.r.a f490g;

        public boolean a(Method method, Class<?> cls) {
            Object put = this.b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (b((Method) put, cls)) {
                    this.b.put(cls, this);
                } else {
                    throw new IllegalStateException();
                }
            }
            return b(method, cls);
        }

        public final boolean b(Method method, Class<?> cls) {
            this.d.setLength(0);
            this.d.append(method.getName());
            StringBuilder sb = this.d;
            sb.append('>');
            sb.append(cls.getName());
            String sb2 = this.d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.c.put(sb2, put);
            return false;
        }

        public void c(Class<?> cls) {
            this.e = cls;
            this.f489f = false;
            this.f490g = null;
        }

        public void d() {
            if (this.f489f) {
                this.e = null;
                return;
            }
            Class<? super Object> superclass = this.e.getSuperclass();
            this.e = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                this.e = null;
            }
        }

        public void e() {
            this.a.clear();
            this.b.clear();
            this.c.clear();
            this.d.setLength(0);
            this.e = null;
            this.f489f = false;
            this.f490g = null;
        }
    }

    public o(List<q.a.a.r.b> list, boolean z, boolean z2) {
        this.a = list;
        this.b = z;
        this.c = z2;
    }

    public List<n> a(Class<?> cls) {
        List<n> b;
        Map<Class<?>, List<n>> map = d;
        List<n> list = map.get(cls);
        if (list != null) {
            return list;
        }
        if (this.c) {
            b = c(cls);
        } else {
            b = b(cls);
        }
        if (!b.isEmpty()) {
            map.put(cls, b);
            return b;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }

    public final List<n> b(Class<?> cls) {
        a g2 = g();
        g2.c(cls);
        while (g2.e != null) {
            q.a.a.r.a f2 = f(g2);
            g2.f490g = f2;
            if (f2 != null) {
                for (n nVar : f2.a()) {
                    if (g2.a(nVar.a, nVar.c)) {
                        g2.a.add(nVar);
                    }
                }
            } else {
                d(g2);
            }
            g2.d();
        }
        return e(g2);
    }

    public final List<n> c(Class<?> cls) {
        a g2 = g();
        g2.c(cls);
        while (g2.e != null) {
            d(g2);
            g2.d();
        }
        return e(g2);
    }

    public final void d(a aVar) {
        Method[] methods;
        try {
            try {
                methods = aVar.e.getDeclaredMethods();
            } catch (LinkageError e2) {
                String str = "Could not inspect methods of " + aVar.e.getName();
                throw new EventBusException(this.c ? str + ". Please consider using EventBus annotation processor to avoid reflection." : str + ". Please make this class visible to EventBus annotation processor to avoid reflection.", e2);
            }
        } catch (Throwable unused) {
            methods = aVar.e.getMethods();
            aVar.f489f = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    l lVar = (l) method.getAnnotation(l.class);
                    if (lVar != null) {
                        Class<?> cls = parameterTypes[0];
                        if (aVar.a(method, cls)) {
                            aVar.a.add(new n(method, cls, lVar.threadMode(), lVar.priority(), lVar.sticky()));
                        }
                    }
                } else if (this.b && method.isAnnotationPresent(l.class)) {
                    throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + DefaultDnsRecordDecoder.ROOT + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.b && method.isAnnotationPresent(l.class)) {
                throw new EventBusException((method.getDeclaringClass().getName() + DefaultDnsRecordDecoder.ROOT + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    public final List<n> e(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.a);
        aVar.e();
        synchronized (e) {
            int i2 = 0;
            while (true) {
                if (i2 >= 4) {
                    break;
                }
                a[] aVarArr = e;
                if (aVarArr[i2] == null) {
                    aVarArr[i2] = aVar;
                    break;
                }
                i2++;
            }
        }
        return arrayList;
    }

    public final q.a.a.r.a f(a aVar) {
        q.a.a.r.a aVar2 = aVar.f490g;
        if (aVar2 != null && aVar2.b() != null) {
            q.a.a.r.a b = aVar.f490g.b();
            if (aVar.e == b.c()) {
                return b;
            }
        }
        List<q.a.a.r.b> list = this.a;
        if (list == null) {
            return null;
        }
        Iterator<q.a.a.r.b> it = list.iterator();
        while (it.hasNext()) {
            q.a.a.r.a a2 = it.next().a(aVar.e);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }

    public final a g() {
        synchronized (e) {
            for (int i2 = 0; i2 < 4; i2++) {
                a[] aVarArr = e;
                a aVar = aVarArr[i2];
                if (aVar != null) {
                    aVarArr[i2] = null;
                    return aVar;
                }
            }
            return new a();
        }
    }
}
