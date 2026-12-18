package q.e;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import jxl.biff.BaseCompoundFile;
import q.e.e.d;
import q.e.e.e;
import q.e.e.f;

/* compiled from: LoggerFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c {
    public static volatile int a;
    public static e b = new e();
    public static q.e.e.c c = new q.e.e.c();
    public static final String[] d;
    public static String e;

    static {
        glide.c("slf4j.detectLoggerNameMismatch");
        d = new String[]{"1.6", "1.7"};
        e = "org/slf4j/impl/StaticLoggerBinder.class";
    }

    public static final void a() {
        Set<URL> set = null;
        try {
            if (!k()) {
                set = f();
                q(set);
            }
            q.e.f.b_.c();
            a = 3;
            p(set);
            g();
            n();
            b.b();
        } catch (Exception e2) {
            e(e2);
            throw new IllegalStateException("Unexpected initialization failure", e2);
        } catch (NoClassDefFoundError e3) {
            if (l(e3.getMessage())) {
                a = 4;
                glide.a("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
                glide.a("Defaulting to no-operation (NOP) logger implementation");
                glide.a("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
                return;
            }
            e(e3);
            throw e3;
        } catch (NoSuchMethodError e4) {
            String message = e4.getMessage();
            if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                a = 2;
                glide.a("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                glide.a("Your binding is version 1.5.5 or earlier.");
                glide.a("Upgrade your binding to version 1.6.x.");
            }
            throw e4;
        }
    }

    public static void b(q.e.d.c cVar, int i2) {
        if (cVar.a().d()) {
            c(i2);
        } else {
            if (cVar.a().e()) {
                return;
            }
            d();
        }
    }

    public static void c(int i2) {
        glide.a("A number (" + i2 + ") of logging calls during the initialization phase have been intercepted and are");
        glide.a("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        glide.a("See also http://www.slf4j.org/codes.html#replay");
    }

    public static void d() {
        glide.a("The following set of substitute loggers may have been accessed");
        glide.a("during the initialization phase. Logging calls during this");
        glide.a("phase were not honored. However, subsequent logging calls to these");
        glide.a("loggers will work as normally expected.");
        glide.a("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    public static void e(Throwable th) {
        a = 2;
        glide.b("Failed to instantiate SLF4J LoggerFactory", th);
    }

    public static Set<URL> f() {
        Enumeration<URL> resources;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = c.class.getClassLoader();
            if (classLoader == null) {
                resources = ClassLoader.getSystemResources(e);
            } else {
                resources = classLoader.getResources(e);
            }
            while (resources.hasMoreElements()) {
                linkedHashSet.add(resources.nextElement());
            }
        } catch (IOException e2) {
            glide.b("Error getting resources from path", e2);
        }
        return linkedHashSet;
    }

    public static void g() {
        synchronized (b) {
            b.e();
            for (d dVar : b.d()) {
                dVar.h(i(dVar.getName()));
            }
        }
    }

    public static a h() {
        if (a == 0) {
            synchronized (c.class) {
                if (a == 0) {
                    a = 1;
                    m();
                }
            }
        }
        int i2 = a;
        if (i2 == 1) {
            return b;
        }
        if (i2 == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory could not be successfully initialized. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i2 == 3) {
            return q.e.f.b_.c().a();
        }
        if (i2 == 4) {
            return c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    public static b i(String str) {
        return h().a(str);
    }

    public static boolean j(Set<URL> set) {
        return set.size() > 1;
    }

    public static boolean k() {
        String d2 = glide.d("java.vendor.url");
        if (d2 == null) {
            return false;
        }
        return d2.toLowerCase().contains("android");
    }

    public static boolean l(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("org/slf4j/impl/StaticLoggerBinder") || str.contains("org.slf4j.impl.StaticLoggerBinder");
    }

    public static final void m() {
        a();
        if (a == 3) {
            r();
        }
    }

    public static void n() {
        LinkedBlockingQueue<q.e.d.c> c2 = b.c();
        int size = c2.size();
        ArrayList<q.e.d.c> arrayList = new ArrayList(BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
        int i2 = 0;
        while (c2.drainTo(arrayList, BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE) != 0) {
            for (q.e.d.c cVar : arrayList) {
                o(cVar);
                int i3 = i2 + 1;
                if (i2 == 0) {
                    b(cVar, size);
                }
                i2 = i3;
            }
            arrayList.clear();
        }
    }

    public static void o(q.e.d.c cVar) {
        if (cVar == null) {
            return;
        }
        d a2 = cVar.a();
        String name = a2.getName();
        if (!a2.f()) {
            if (a2.e()) {
                return;
            }
            if (a2.d()) {
                a2.g(cVar);
                return;
            } else {
                glide.a(name);
                return;
            }
        }
        throw new IllegalStateException("Delegate logger cannot be null at this state.");
    }

    public static void p(Set<URL> set) {
        if (set == null || !j(set)) {
            return;
        }
        glide.a("Actual binding is of type [" + q.e.f.b_.c().b() + "]");
    }

    public static void q(Set<URL> set) {
        if (j(set)) {
            glide.a("Class path contains multiple SLF4J bindings.");
            Iterator<URL> it = set.iterator();
            while (it.hasNext()) {
                glide.a("Found binding in [" + it.next() + "]");
            }
            glide.a("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    public static final void r() {
        try {
            String str = q.e.f.b_.c;
            boolean z = false;
            for (String str2 : d) {
                if (str.startsWith(str2)) {
                    z = true;
                }
            }
            if (z) {
                return;
            }
            glide.a("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(d).toString());
            glide.a("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            glide.b("Unexpected problem occured during version sanity check", th);
        }
    }
}
