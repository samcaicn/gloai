package java.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import jdk.internal.misc.VM;
import jdk.internal.reflect.CallerSensitive;
import jdk.internal.reflect.Reflection;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class ServiceLoader<S> implements Iterable<S> {
    private boolean loadedAllProviders;
    private final ClassLoader loader;
    private Iterator<Provider<S>> lookupIterator1;
    private Iterator<Provider<S>> lookupIterator2;
    private int reloadCount;
    private final Class<S> service;
    private final List<S> instantiatedProviders = new ArrayList();
    private final List<Provider<S>> loadedProviders = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface Provider<S> extends Supplier<S> {
        @Override // java.util.function.Supplier
        S get();

        Class<? extends S> type();
    }

    private ServiceLoader(Class<?> caller, Class<S> svc, ClassLoader cl) {
        Objects.requireNonNull(svc);
        if (VM.isBooted()) {
            checkCaller(caller, svc);
            if (cl == null) {
                cl = ClassLoader.getSystemClassLoader();
            }
        } else {
            cl = null;
        }
        this.service = svc;
        this.loader = cl;
    }

    private static void checkCaller(Class<?> caller, Class<?> svc) {
        if (caller == null) {
            fail(svc, "no caller to check if it declares `uses`");
        }
        int mods = svc.getModifiers();
        if (!Reflection.verifyMemberAccess(caller, svc, null, mods)) {
            fail(svc, "service type not accessible to " + ((Object) caller));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fail(Class<?> service, String msg, Throwable cause) throws ServiceConfigurationError {
        throw new ServiceConfigurationError(service.getName() + ": " + msg, cause);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fail(Class<?> service, String msg) throws ServiceConfigurationError {
        throw new ServiceConfigurationError(service.getName() + ": " + msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fail(Class<?> service, URL u, int line, String msg) throws ServiceConfigurationError {
        fail(service, ((Object) u) + ":" + line + ": " + msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Constructor<?> getConstructor(final Class<?> clazz) {
        PrivilegedExceptionAction<Constructor<?>> pa = new PrivilegedExceptionAction<Constructor<?>>() { // from class: java.util.ServiceLoader.1
            @Override // java.security.PrivilegedExceptionAction
            public Constructor<?> run() throws Exception {
                Constructor<?> ctor = clazz.getConstructor(new Class[0]);
                ctor.setAccessible(true);
                return ctor;
            }
        };
        try {
            Constructor<?> ctor = (Constructor) AccessController.doPrivileged(pa);
            return ctor;
        } catch (Throwable th) {
            x = th;
            if (x instanceof PrivilegedActionException) {
                x = x.getCause();
            }
            String cn = clazz.getName();
            fail(this.service, cn + " Unable to get public no-arg constructor", x);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class ProviderImpl<S> implements Provider<S> {
        final Constructor<? extends S> ctor;
        final Method factoryMethod = null;
        final Class<S> service;
        final Class<? extends S> type;

        ProviderImpl(Class<S> service, Class<? extends S> type, Constructor<? extends S> ctor) {
            this.service = service;
            this.type = type;
            this.ctor = ctor;
        }

        @Override // java.util.ServiceLoader.Provider
        public Class<? extends S> type() {
            return this.type;
        }

        @Override // java.util.ServiceLoader.Provider, java.util.function.Supplier
        public S get() {
            if (this.factoryMethod != null) {
                return invokeFactoryMethod();
            }
            return newInstance();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private S invokeFactoryMethod() {
            S s = null;
            Throwable exc = null;
            try {
                s = this.factoryMethod.invoke(null, new Object[0]);
            } catch (Throwable x) {
                exc = x;
            }
            if (exc != null) {
                if (exc instanceof InvocationTargetException) {
                    exc = exc.getCause();
                }
                ServiceLoader.fail(this.service, ((Object) this.factoryMethod) + " failed", exc);
            }
            if (s == null) {
                ServiceLoader.fail(this.service, ((Object) this.factoryMethod) + " returned null");
            }
            S p = s;
            return p;
        }

        private S newInstance() {
            S p = null;
            Throwable exc = null;
            try {
                p = this.ctor.newInstance(new Object[0]);
            } catch (Throwable x) {
                exc = x;
            }
            if (exc != null) {
                if (exc instanceof InvocationTargetException) {
                    exc = exc.getCause();
                }
                String cn = this.ctor.getDeclaringClass().getName();
                ServiceLoader.fail(this.service, "Provider " + cn + " could not be instantiated", exc);
            }
            return p;
        }

        public int hashCode() {
            return Objects.hash(this.service, this.type);
        }

        public boolean equals(Object ob) {
            if (ob instanceof ProviderImpl) {
                ProviderImpl<?> that = (ProviderImpl) ob;
                if (this.service == that.service && this.type == that.type) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public final class LazyClassPathLookupIterator<T> implements Iterator<Provider<T>> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static final String PREFIX = "META-INF/services/";
        Enumeration<URL> configs;
        ServiceConfigurationError nextError;
        Provider<T> nextProvider;
        Iterator<String> pending;
        Set<String> providerNames = new HashSet();

        LazyClassPathLookupIterator() {
        }

        private int parseLine(URL u, BufferedReader r, int lc, Set<String> names) throws IOException {
            String ln = r.readLine();
            if (ln == null) {
                return -1;
            }
            int ci = ln.indexOf(35);
            if (ci >= 0) {
                ln = ln.substring(0, ci);
            }
            String ln2 = ln.trim();
            int n = ln2.length();
            if (n != 0) {
                if (ln2.indexOf(32) >= 0 || ln2.indexOf(9) >= 0) {
                    ServiceLoader.fail(ServiceLoader.this.service, u, lc, "Illegal configuration-file syntax");
                }
                int cp = ln2.codePointAt(0);
                if (!Character.isJavaIdentifierStart(cp)) {
                    ServiceLoader.fail(ServiceLoader.this.service, u, lc, "Illegal provider-class name: " + ln2);
                }
                int start = Character.charCount(cp);
                int i = start;
                while (i < n) {
                    int cp2 = ln2.codePointAt(i);
                    if (!Character.isJavaIdentifierPart(cp2) && cp2 != 46) {
                        ServiceLoader.fail(ServiceLoader.this.service, u, lc, "Illegal provider-class name: " + ln2);
                    }
                    i += Character.charCount(cp2);
                }
                if (this.providerNames.add(ln2)) {
                    names.add(ln2);
                }
            }
            return lc + 1;
        }

        private Iterator<String> parse(URL u) {
            int parseLine;
            Set<String> names = new LinkedHashSet<>();
            try {
                URLConnection uc = u.openConnection();
                uc.setUseCaches($assertionsDisabled);
                InputStream in = uc.getInputStream();
                try {
                    BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
                    int lc = 1;
                    do {
                        try {
                            parseLine = parseLine(u, r, lc, names);
                            lc = parseLine;
                        } finally {
                        }
                    } while (parseLine >= 0);
                    r.close();
                    if (in != null) {
                        in.close();
                    }
                } finally {
                }
            } catch (IOException x) {
                ServiceLoader.fail(ServiceLoader.this.service, "Error accessing configuration file", x);
            }
            return names.iterator();
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0097 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0098  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0049 -> B:3:0x0049). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x003e -> B:3:0x0049). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private java.lang.Class<?> nextProviderClass() {
            /*
                r6 = this;
                java.util.Enumeration<java.net.URL> r0 = r6.configs
                if (r0 != 0) goto L49
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L3d
                r0.<init>()     // Catch: java.io.IOException -> L3d
                java.lang.String r1 = "META-INF/services/"
                java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.io.IOException -> L3d
                java.util.ServiceLoader r1 = java.util.ServiceLoader.this     // Catch: java.io.IOException -> L3d
                java.lang.Class r1 = java.util.ServiceLoader.m366$$Nest$fgetservice(r1)     // Catch: java.io.IOException -> L3d
                java.lang.String r1 = r1.getName()     // Catch: java.io.IOException -> L3d
                java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.io.IOException -> L3d
                java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L3d
                java.util.ServiceLoader r1 = java.util.ServiceLoader.this     // Catch: java.io.IOException -> L3d
                java.lang.ClassLoader r1 = java.util.ServiceLoader.m363$$Nest$fgetloader(r1)     // Catch: java.io.IOException -> L3d
                if (r1 != 0) goto L30
                java.util.Enumeration r1 = java.lang.ClassLoader.getSystemResources(r0)     // Catch: java.io.IOException -> L3d
                r6.configs = r1     // Catch: java.io.IOException -> L3d
                goto L3c
            L30:
                java.util.ServiceLoader r1 = java.util.ServiceLoader.this     // Catch: java.io.IOException -> L3d
                java.lang.ClassLoader r1 = java.util.ServiceLoader.m363$$Nest$fgetloader(r1)     // Catch: java.io.IOException -> L3d
                java.util.Enumeration r1 = r1.getResources(r0)     // Catch: java.io.IOException -> L3d
                r6.configs = r1     // Catch: java.io.IOException -> L3d
            L3c:
                goto L49
            L3d:
                r0 = move-exception
                java.util.ServiceLoader r1 = java.util.ServiceLoader.this
                java.lang.Class r1 = java.util.ServiceLoader.m366$$Nest$fgetservice(r1)
                java.lang.String r2 = "Error locating configuration files"
                java.util.ServiceLoader.m370$$Nest$smfail(r1, r2, r0)
            L49:
                java.util.Iterator<java.lang.String> r0 = r6.pending
                r1 = 0
                if (r0 == 0) goto L8f
                java.util.Iterator<java.lang.String> r0 = r6.pending
                boolean r0 = r0.hasNext()
                if (r0 != 0) goto L57
                goto L8f
            L57:
                java.util.Iterator<java.lang.String> r0 = r6.pending
                java.lang.Object r0 = r0.next()
                java.lang.String r0 = (java.lang.String) r0
                java.util.ServiceLoader r2 = java.util.ServiceLoader.this     // Catch: java.lang.ClassNotFoundException -> L6b
                java.lang.ClassLoader r2 = java.util.ServiceLoader.m363$$Nest$fgetloader(r2)     // Catch: java.lang.ClassNotFoundException -> L6b
                r3 = 0
                java.lang.Class r1 = java.lang.Class.forName(r0, r3, r2)     // Catch: java.lang.ClassNotFoundException -> L6b
                return r1
            L6b:
                r2 = move-exception
                java.util.ServiceLoader r3 = java.util.ServiceLoader.this
                java.lang.Class r3 = java.util.ServiceLoader.m366$$Nest$fgetservice(r3)
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "Provider "
                java.lang.StringBuilder r4 = r4.append(r5)
                java.lang.StringBuilder r4 = r4.append(r0)
                java.lang.String r5 = " not found"
                java.lang.StringBuilder r4 = r4.append(r5)
                java.lang.String r4 = r4.toString()
                java.util.ServiceLoader.m370$$Nest$smfail(r3, r4, r2)
                return r1
            L8f:
                java.util.Enumeration<java.net.URL> r0 = r6.configs
                boolean r0 = r0.hasMoreElements()
                if (r0 != 0) goto L98
                return r1
            L98:
                java.util.Enumeration<java.net.URL> r0 = r6.configs
                java.lang.Object r0 = r0.nextElement()
                java.net.URL r0 = (java.net.URL) r0
                java.util.Iterator r0 = r6.parse(r0)
                r6.pending = r0
                goto L49
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.ServiceLoader.LazyClassPathLookupIterator.nextProviderClass():java.lang.Class");
        }

        private boolean hasNextService() {
            Class<?> clazz;
            while (this.nextProvider == null && this.nextError == null) {
                try {
                    clazz = nextProviderClass();
                } catch (ServiceConfigurationError e) {
                    this.nextError = e;
                }
                if (clazz == null) {
                    return $assertionsDisabled;
                }
                if (ServiceLoader.this.service.isAssignableFrom(clazz)) {
                    Constructor<? extends S> ctor = ServiceLoader.this.getConstructor(clazz);
                    ProviderImpl<S> p = new ProviderImpl<>(ServiceLoader.this.service, clazz, ctor);
                    this.nextProvider = p;
                } else {
                    ClassCastException cce = new ClassCastException(ServiceLoader.this.service.getCanonicalName() + " is not assignable from " + clazz.getCanonicalName());
                    ServiceLoader.fail(ServiceLoader.this.service, clazz.getName() + " not a subtype", cce);
                }
            }
            return true;
        }

        private Provider<T> nextService() {
            if (!hasNextService()) {
                throw new NoSuchElementException();
            }
            Provider<T> provider = this.nextProvider;
            if (provider != null) {
                this.nextProvider = null;
                return provider;
            }
            ServiceConfigurationError e = this.nextError;
            this.nextError = null;
            throw e;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return hasNextService();
        }

        @Override // java.util.Iterator
        public Provider<T> next() {
            return nextService();
        }
    }

    private Iterator<Provider<S>> newLookupIterator() {
        return new LazyClassPathLookupIterator();
    }

    @Override // java.lang.Iterable, java.util.Set
    public Iterator<S> iterator() {
        if (this.lookupIterator1 == null) {
            this.lookupIterator1 = newLookupIterator();
        }
        return new Iterator<S>() { // from class: java.util.ServiceLoader.2
            final int expectedReloadCount;
            int index;

            {
                this.expectedReloadCount = ServiceLoader.this.reloadCount;
            }

            private void checkReloadCount() {
                if (ServiceLoader.this.reloadCount != this.expectedReloadCount) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                checkReloadCount();
                if (this.index < ServiceLoader.this.instantiatedProviders.size()) {
                    return true;
                }
                return ServiceLoader.this.lookupIterator1.hasNext();
            }

            @Override // java.util.Iterator
            public S next() {
                S s;
                checkReloadCount();
                if (this.index < ServiceLoader.this.instantiatedProviders.size()) {
                    s = (S) ServiceLoader.this.instantiatedProviders.get(this.index);
                } else {
                    s = (S) ((Provider) ServiceLoader.this.lookupIterator1.next()).get();
                    ServiceLoader.this.instantiatedProviders.add(s);
                }
                this.index++;
                return s;
            }
        };
    }

    public Stream<Provider<S>> stream() {
        if (this.loadedAllProviders) {
            return this.loadedProviders.stream();
        }
        if (this.lookupIterator2 == null) {
            this.lookupIterator2 = newLookupIterator();
        }
        Spliterator<Provider<S>> s = new ProviderSpliterator<>(this.lookupIterator2);
        return StreamSupport.stream(s, false);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class ProviderSpliterator<T> implements Spliterator<Provider<T>> {
        final int expectedReloadCount;
        int index;
        final Iterator<Provider<T>> iterator;

        ProviderSpliterator(Iterator<Provider<T>> iterator) {
            this.expectedReloadCount = ServiceLoader.this.reloadCount;
            this.iterator = iterator;
        }

        @Override // java.util.Spliterator
        public Spliterator<Provider<T>> trySplit() {
            return null;
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super Provider<T>> action) {
            if (ServiceLoader.this.reloadCount != this.expectedReloadCount) {
                throw new ConcurrentModificationException();
            }
            Provider<T> next = null;
            if (this.index < ServiceLoader.this.loadedProviders.size()) {
                List list = ServiceLoader.this.loadedProviders;
                int i = this.index;
                this.index = i + 1;
                next = (Provider) list.get(i);
            } else if (this.iterator.hasNext()) {
                Provider<T> next2 = this.iterator.next();
                next = next2;
                ServiceLoader.this.loadedProviders.add(next);
                this.index++;
            } else {
                ServiceLoader.this.loadedAllProviders = true;
            }
            if (next != null) {
                action.accept(next);
                return true;
            }
            return false;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return 16;
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return Long.MAX_VALUE;
        }
    }

    @CallerSensitive
    public static <S> ServiceLoader<S> load(Class<S> service, ClassLoader loader) {
        return new ServiceLoader<>(Reflection.getCallerClass(), service, loader);
    }

    @CallerSensitive
    public static <S> ServiceLoader<S> load(Class<S> service) {
        ClassLoader cl = Thread.currentThread().getContextClassLoader();
        return new ServiceLoader<>(Reflection.getCallerClass(), service, cl);
    }

    @CallerSensitive
    public static <S> ServiceLoader<S> loadInstalled(Class<S> service) {
        ClassLoader prev = null;
        for (ClassLoader cl = ClassLoader.getSystemClassLoader(); cl != null; cl = cl.getParent()) {
            prev = cl;
        }
        return new ServiceLoader<>(Reflection.getCallerClass(), service, prev);
    }

    public Optional<S> findFirst() {
        Iterator<S> iterator = iterator();
        if (iterator.hasNext()) {
            return Optional.of(iterator.next());
        }
        return Optional.empty();
    }

    public void reload() {
        this.lookupIterator1 = null;
        this.instantiatedProviders.clear();
        this.lookupIterator2 = null;
        this.loadedProviders.clear();
        this.loadedAllProviders = false;
        this.reloadCount++;
    }

    public static <S> S loadFromSystemProperty(Class<S> cls) {
        try {
            String property = System.getProperty(cls.getName());
            if (property != null) {
                return (S) ClassLoader.getSystemClassLoader().loadClass(property).newInstance();
            }
            return null;
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    public String toString() {
        return "java.util.ServiceLoader[" + this.service.getName() + "]";
    }
}
