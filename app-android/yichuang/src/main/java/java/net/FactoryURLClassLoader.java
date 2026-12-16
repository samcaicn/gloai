package java.net;

import java.security.AccessControlContext;

/* compiled from: URLClassLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
final class FactoryURLClassLoader extends URLClassLoader {
    static {
        ClassLoader.registerAsParallelCapable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FactoryURLClassLoader(URL[] urls, ClassLoader parent, AccessControlContext acc) {
        super(urls, parent, acc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FactoryURLClassLoader(URL[] urls, AccessControlContext acc) {
        super(urls, acc);
    }

    @Override // java.lang.ClassLoader
    public final Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
        int i;
        SecurityManager sm = System.getSecurityManager();
        if (sm != null && (i = name.lastIndexOf(46)) != -1) {
            sm.checkPackageAccess(name.substring(0, i));
        }
        return super.loadClass(name, resolve);
    }
}
