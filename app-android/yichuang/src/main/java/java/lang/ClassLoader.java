package java.lang;

import dalvik.system.PathClassLoader;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.ProtectionDomain;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import jdk.internal.reflect.CallerSensitive;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class ClassLoader {
    private transient long allocator;
    private transient long classTable;
    private final String name;
    private final Map<String, Package> packages;
    private final ClassLoader parent;
    public final Map<List<Class<?>>, Class<?>> proxyCache;

    /* renamed from: -$$Nest$smcreateSystemClassLoader, reason: not valid java name */
    static /* bridge */ /* synthetic */ ClassLoader m69$$Nest$smcreateSystemClassLoader() {
        return createSystemClassLoader();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class SystemClassLoader {
        public static ClassLoader loader = ClassLoader.m69$$Nest$smcreateSystemClassLoader();

        private SystemClassLoader() {
        }
    }

    private static ClassLoader createSystemClassLoader() {
        String classPath = System.getProperty("java.class.path", ".");
        String librarySearchPath = System.getProperty("java.library.path", String.EMPTY);
        return new PathClassLoader(classPath, librarySearchPath, BootClassLoader.getInstance());
    }

    private static Void checkCreateClassLoader() {
        return checkCreateClassLoader(null);
    }

    private static Void checkCreateClassLoader(String name) {
        if (name != null && name.isEmpty()) {
            throw new IllegalArgumentException("name must be non-empty or null");
        }
        return null;
    }

    private ClassLoader(Void unused, String name, ClassLoader parent) {
        this.proxyCache = new HashMap();
        this.packages = Collections.synchronizedMap(new HashMap());
        this.name = name;
        this.parent = parent;
    }

    protected ClassLoader(String name, ClassLoader parent) {
        this(checkCreateClassLoader(name), name, parent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ClassLoader(ClassLoader parent) {
        this(checkCreateClassLoader(), null, parent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ClassLoader() {
        this(checkCreateClassLoader(), null, getSystemClassLoader());
    }

    public String getName() {
        return this.name;
    }

    final String name() {
        return this.name;
    }

    public Class<?> loadClass(String name) throws ClassNotFoundException {
        return loadClass(name, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
        Class<?> c = findLoadedClass(name);
        if (c == null) {
            try {
                if (this.parent != null) {
                    c = this.parent.loadClass(name, false);
                } else {
                    c = findBootstrapClassOrNull(name);
                }
            } catch (ClassNotFoundException e) {
            }
            if (c == null) {
                return findClass(name);
            }
            return c;
        }
        return c;
    }

    protected Class<?> findClass(String name) throws ClassNotFoundException {
        throw new ClassNotFoundException(name);
    }

    @Deprecated(since = "1.1")
    protected final Class<?> defineClass(byte[] b, int off, int len) throws ClassFormatError {
        throw new UnsupportedOperationException("can't load this type of class file");
    }

    protected final Class<?> defineClass(String name, byte[] b, int off, int len) throws ClassFormatError {
        throw new UnsupportedOperationException("can't load this type of class file");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Class<?> defineClass(String name, byte[] b, int off, int len, ProtectionDomain protectionDomain) throws ClassFormatError {
        throw new UnsupportedOperationException("can't load this type of class file");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Class<?> defineClass(String name, ByteBuffer b, ProtectionDomain protectionDomain) throws ClassFormatError {
        throw new UnsupportedOperationException("can't load this type of class file");
    }

    protected final void resolveClass(Class<?> c) {
    }

    protected final Class<?> findSystemClass(String name) throws ClassNotFoundException {
        return Class.forName(name, false, getSystemClassLoader());
    }

    private Class<?> findBootstrapClassOrNull(String name) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Class<?> findLoadedClass(String name) {
        ClassLoader loader;
        if (this == BootClassLoader.getInstance()) {
            loader = null;
        } else {
            loader = this;
        }
        return VMClassLoader.findLoadedClass(loader, name);
    }

    protected final void setSigners(Class<?> c, Object[] signers) {
    }

    public URL getResource(String name) {
        URL url;
        if (this.parent != null) {
            url = this.parent.getResource(name);
        } else {
            url = getBootstrapResource(name);
        }
        if (url == null) {
            URL url2 = findResource(name);
            return url2;
        }
        return url;
    }

    public Enumeration<URL> getResources(String name) throws IOException {
        Enumeration<URL>[] tmp = new Enumeration[2];
        if (this.parent != null) {
            tmp[0] = this.parent.getResources(name);
        } else {
            tmp[0] = getBootstrapResources(name);
        }
        tmp[1] = findResources(name);
        return new CompoundEnumeration(tmp);
    }

    public Stream<URL> resources(final String name) {
        Objects.requireNonNull(name);
        final int characteristics = 1280;
        Supplier<Spliterator<URL>> si = new Supplier() { // from class: java.lang.ClassLoader$$ExternalSyntheticLambda1
            @Override // java.util.function.Supplier
            public final Object get() {
                Spliterator lambda$resources$0;
                lambda$resources$0 = ClassLoader.this.lambda$resources$0(name, characteristics);
                return lambda$resources$0;
            }
        };
        return StreamSupport.stream(si, 1280, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Spliterator lambda$resources$0(String name, int characteristics) {
        try {
            return Spliterators.spliteratorUnknownSize(getResources(name).asIterator(), characteristics);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    protected URL findResource(String name) {
        return null;
    }

    protected Enumeration<URL> findResources(String name) throws IOException {
        return Collections.emptyEnumeration();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @CallerSensitive
    public static boolean registerAsParallelCapable() {
        return true;
    }

    public final boolean isRegisteredAsParallelCapable() {
        return true;
    }

    public static URL getSystemResource(String name) {
        ClassLoader system = getSystemClassLoader();
        if (system == null) {
            return getBootstrapResource(name);
        }
        return system.getResource(name);
    }

    public static Enumeration<URL> getSystemResources(String name) throws IOException {
        ClassLoader system = getSystemClassLoader();
        if (system == null) {
            return getBootstrapResources(name);
        }
        return system.getResources(name);
    }

    private static URL getBootstrapResource(String name) {
        return null;
    }

    private static Enumeration<URL> getBootstrapResources(String name) throws IOException {
        return null;
    }

    public InputStream getResourceAsStream(String name) {
        URL url = getResource(name);
        if (url != null) {
            try {
                return url.openStream();
            } catch (IOException e) {
                return null;
            }
        }
        return null;
    }

    public static InputStream getSystemResourceAsStream(String name) {
        URL url = getSystemResource(name);
        if (url != null) {
            try {
                return url.openStream();
            } catch (IOException e) {
                return null;
            }
        }
        return null;
    }

    @CallerSensitive
    public final ClassLoader getParent() {
        return this.parent;
    }

    @CallerSensitive
    public static ClassLoader getPlatformClassLoader() {
        return BootClassLoader.getInstance();
    }

    @CallerSensitive
    public static ClassLoader getSystemClassLoader() {
        return SystemClassLoader.loader;
    }

    boolean isAncestor(ClassLoader cl) {
        ClassLoader acl = this;
        do {
            acl = acl.parent;
            if (cl == acl) {
                return true;
            }
        } while (acl != null);
        return false;
    }

    private static boolean needsClassLoaderPermissionCheck(ClassLoader from, ClassLoader to) {
        if (from == to || from == null) {
            return false;
        }
        return !to.isAncestor(from);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ClassLoader getClassLoader(Class<?> caller) {
        if (caller == null) {
            return null;
        }
        return caller.getClassLoader();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Package definePackage(String name, String specTitle, String specVersion, String specVendor, String implTitle, String implVersion, String implVendor, URL sealBase) throws IllegalArgumentException {
        Objects.requireNonNull(name);
        Package p = new Package(name, specTitle, specVersion, specVendor, implTitle, implVersion, implVendor, sealBase, this);
        if (this.packages.putIfAbsent(name, p) == null) {
            return p;
        }
        throw new IllegalArgumentException(name);
    }

    public final Package getDefinedPackage(String name) {
        Objects.requireNonNull(name, "name cannot be null");
        return this.packages.get(name);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Package[] lambda$getDefinedPackages$1(int x$0) {
        return new Package[x$0];
    }

    public final Package[] getDefinedPackages() {
        return (Package[]) this.packages.values().toArray(new IntFunction() { // from class: java.lang.ClassLoader$$ExternalSyntheticLambda2
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                return ClassLoader.lambda$getDefinedPackages$1(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated(since = "9")
    public Package getPackage(String name) {
        return this.packages.get(name);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Package[] lambda$getPackages$2(int x$0) {
        return new Package[x$0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Package[] getPackages() {
        return (Package[]) this.packages.values().toArray(new IntFunction() { // from class: java.lang.ClassLoader$$ExternalSyntheticLambda0
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                return ClassLoader.lambda$getPackages$2(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String findLibrary(String libname) {
        return null;
    }

    public void setDefaultAssertionStatus(boolean enabled) {
    }

    public void setPackageAssertionStatus(String packageName, boolean enabled) {
    }

    public void setClassAssertionStatus(String className, boolean enabled) {
    }

    public void clearAssertionStatus() {
    }
}
