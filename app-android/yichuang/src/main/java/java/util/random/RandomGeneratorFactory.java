package java.util.random;

import java.lang.reflect.Constructor;
import java.math.BigInteger;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.random.RandomGenerator;
import java.util.stream.Stream;
import jdk.internal.util.random.RandomSupport;
import jdk.random.L128X1024MixRandom;
import jdk.random.L128X128MixRandom;
import jdk.random.L128X256MixRandom;
import jdk.random.L32X64MixRandom;
import jdk.random.L64X1024MixRandom;
import jdk.random.L64X128MixRandom;
import jdk.random.L64X128StarStarRandom;
import jdk.random.L64X256MixRandom;
import jdk.random.Xoroshiro128PlusPlus;
import jdk.random.Xoshiro256PlusPlus;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class RandomGeneratorFactory<T extends RandomGenerator> {
    private volatile Constructor<T> ctor;
    private Constructor<T> ctorBytes;
    private Constructor<T> ctorLong;
    private volatile RandomSupport.RandomGeneratorProperties properties;
    private final ServiceLoader.Provider<? extends RandomGenerator> provider;

    /* renamed from: $r8$lambda$BDa7JqTZ6xXcm5RbUzCWKaE-Oco, reason: not valid java name */
    public static /* synthetic */ RandomGeneratorFactory m453$r8$lambda$BDa7JqTZ6xXcm5RbUzCWKaEOco(ServiceLoader.Provider provider) {
        return new RandomGeneratorFactory(provider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class FactoryMapHolder {
        static final Map<String, ServiceLoader.Provider<? extends RandomGenerator>> FACTORY_MAP = createFactoryMap();

        private FactoryMapHolder() {
        }

        private static Map<String, ServiceLoader.Provider<? extends RandomGenerator>> createFactoryMap() {
            return Map.ofEntries(entryFor(L32X64MixRandom.class, new Supplier() { // from class: java.util.random.RandomGeneratorFactory$FactoryMapHolder$$ExternalSyntheticLambda0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new L32X64MixRandom();
                }
            }), entryFor(L64X128MixRandom.class, new Supplier() { // from class: java.util.random.RandomGeneratorFactory$FactoryMapHolder$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new L64X128MixRandom();
                }
            }), entryFor(L64X128StarStarRandom.class, new Supplier() { // from class: java.util.random.RandomGeneratorFactory$FactoryMapHolder$$ExternalSyntheticLambda2
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new L64X128StarStarRandom();
                }
            }), entryFor(L64X256MixRandom.class, new Supplier() { // from class: java.util.random.RandomGeneratorFactory$FactoryMapHolder$$ExternalSyntheticLambda3
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new L64X256MixRandom();
                }
            }), entryFor(L64X1024MixRandom.class, new Supplier() { // from class: java.util.random.RandomGeneratorFactory$FactoryMapHolder$$ExternalSyntheticLambda4
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new L64X1024MixRandom();
                }
            }), entryFor(L128X128MixRandom.class, new Supplier() { // from class: java.util.random.RandomGeneratorFactory$FactoryMapHolder$$ExternalSyntheticLambda5
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new L128X128MixRandom();
                }
            }), entryFor(L128X256MixRandom.class, new Supplier() { // from class: java.util.random.RandomGeneratorFactory$FactoryMapHolder$$ExternalSyntheticLambda6
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new L128X256MixRandom();
                }
            }), entryFor(L128X1024MixRandom.class, new Supplier() { // from class: java.util.random.RandomGeneratorFactory$FactoryMapHolder$$ExternalSyntheticLambda7
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new L128X1024MixRandom();
                }
            }), entryFor(Xoroshiro128PlusPlus.class, new Supplier() { // from class: java.util.random.RandomGeneratorFactory$FactoryMapHolder$$ExternalSyntheticLambda8
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new Xoroshiro128PlusPlus();
                }
            }), entryFor(Xoshiro256PlusPlus.class, new Supplier() { // from class: java.util.random.RandomGeneratorFactory$FactoryMapHolder$$ExternalSyntheticLambda9
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new Xoshiro256PlusPlus();
                }
            }));
        }

        private static <T extends RandomGenerator> Map.Entry<String, ServiceLoader.Provider<T>> entryFor(final Class<T> clazz, final Supplier<T> supplier) {
            return Map.entry(clazz.getSimpleName(), new ServiceLoader.Provider<T>() { // from class: java.util.random.RandomGeneratorFactory.FactoryMapHolder.1
                @Override // java.util.ServiceLoader.Provider
                public Class<? extends T> type() {
                    return Class.this;
                }

                @Override // java.util.ServiceLoader.Provider, java.util.function.Supplier
                public T get() {
                    return (T) supplier.get();
                }
            });
        }
    }

    private RandomGeneratorFactory(ServiceLoader.Provider<? extends RandomGenerator> provider) {
        this.provider = provider;
    }

    private static Map<String, ServiceLoader.Provider<? extends RandomGenerator>> getFactoryMap() {
        return FactoryMapHolder.FACTORY_MAP;
    }

    private RandomSupport.RandomGeneratorProperties getProperties() {
        if (this.properties == null) {
            synchronized (this.provider) {
                if (this.properties == null) {
                    this.properties = (RandomSupport.RandomGeneratorProperties) this.provider.type().getDeclaredAnnotation(RandomSupport.RandomGeneratorProperties.class);
                    Objects.requireNonNull(this.properties, ((Object) this.provider.type()) + " missing annotation");
                }
            }
        }
        return this.properties;
    }

    private boolean isSubclass(Class<? extends RandomGenerator> category) {
        return isSubclass(category, this.provider);
    }

    private static boolean isSubclass(Class<? extends RandomGenerator> category, ServiceLoader.Provider<? extends RandomGenerator> provider) {
        return provider != null && category.isAssignableFrom(provider.type());
    }

    private static ServiceLoader.Provider<? extends RandomGenerator> findProvider(String name, Class<? extends RandomGenerator> category) throws IllegalArgumentException {
        Map<String, ServiceLoader.Provider<? extends RandomGenerator>> fm = getFactoryMap();
        ServiceLoader.Provider<? extends RandomGenerator> provider = fm.get(name);
        if (provider == null) {
            throw new IllegalArgumentException("No implementation of the random number generator algorithm \"" + name + "\" is available");
        }
        if (!isSubclass(category, provider)) {
            throw new IllegalArgumentException("The random number generator algorithm \"" + name + "\" is not implemented with the interface \"" + category.getSimpleName() + "\"");
        }
        return provider;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T extends RandomGenerator> T of(String name, Class<T> category) throws IllegalArgumentException {
        return (T) findProvider(name, category).get();
    }

    static <T extends RandomGenerator> RandomGeneratorFactory<T> factoryOf(String name, Class<T> category) throws IllegalArgumentException {
        ServiceLoader.Provider<? extends RandomGenerator> uncheckedProvider = findProvider(name, category);
        return new RandomGeneratorFactory<>(uncheckedProvider);
    }

    private void getConstructors(final Class<? extends RandomGenerator> randomGeneratorClass) {
        if (this.ctor == null) {
            synchronized (this.provider) {
                if (this.ctor == null) {
                    Objects.requireNonNull(randomGeneratorClass);
                    PrivilegedExceptionAction<Constructor<?>[]> ctorAction = new PrivilegedExceptionAction() { // from class: java.util.random.RandomGeneratorFactory$$ExternalSyntheticLambda0
                        @Override // java.security.PrivilegedExceptionAction
                        public final Object run() {
                            return Class.this.getConstructors();
                        }
                    };
                    try {
                        Constructor<T> tmpCtor = null;
                        Constructor<T> tmpCtorLong = null;
                        Constructor<T> tmpCtorBytes = null;
                        for (Constructor<T> constructor : (Constructor[]) AccessController.doPrivileged(ctorAction)) {
                            Class<?>[] parameterTypes = constructor.getParameterTypes();
                            if (parameterTypes.length == 0) {
                                tmpCtor = constructor;
                            } else if (parameterTypes.length == 1) {
                                Class<?> argType = parameterTypes[0];
                                if (argType == Long.TYPE) {
                                    tmpCtorLong = constructor;
                                } else if (argType == byte[].class) {
                                    tmpCtorBytes = constructor;
                                }
                            }
                        }
                        if (tmpCtor == null) {
                            throw new IllegalStateException("Random algorithm " + name() + " is missing a default constructor");
                        }
                        this.ctorBytes = tmpCtorBytes;
                        this.ctorLong = tmpCtorLong;
                        this.ctor = tmpCtor;
                    } catch (PrivilegedActionException e) {
                    }
                }
            }
        }
    }

    private void ensureConstructors() {
        getConstructors(this.provider.type());
    }

    public static <T extends RandomGenerator> RandomGeneratorFactory<T> of(String name) {
        Objects.requireNonNull(name);
        RandomGeneratorFactory<T> factory = factoryOf(name, RandomGenerator.class);
        return factory;
    }

    public static RandomGeneratorFactory<RandomGenerator> getDefault() {
        return factoryOf("L32X64MixRandom", RandomGenerator.class);
    }

    public static Stream<RandomGeneratorFactory<RandomGenerator>> all() {
        Map<String, ServiceLoader.Provider<? extends RandomGenerator>> fm = getFactoryMap();
        return fm.values().stream().filter(new Predicate() { // from class: java.util.random.RandomGeneratorFactory$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return RandomGeneratorFactory.lambda$all$0((ServiceLoader.Provider) obj);
            }
        }).map(new Function() { // from class: java.util.random.RandomGeneratorFactory$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return RandomGeneratorFactory.m453$r8$lambda$BDa7JqTZ6xXcm5RbUzCWKaEOco((ServiceLoader.Provider) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$all$0(ServiceLoader.Provider p) {
        return !p.type().isAnnotationPresent(Deprecated.class) && p.type().isAnnotationPresent(RandomSupport.RandomGeneratorProperties.class);
    }

    public String name() {
        return this.provider.type().getSimpleName();
    }

    public String group() {
        return getProperties().group();
    }

    public int stateBits() {
        RandomSupport.RandomGeneratorProperties properties = getProperties();
        int i = properties.i();
        int k = properties.k();
        if (i == 0 && k == 0) {
            return Integer.MAX_VALUE;
        }
        return i + k;
    }

    public int equidistribution() {
        return getProperties().equidistribution();
    }

    public BigInteger period() {
        RandomSupport.RandomGeneratorProperties properties = getProperties();
        int i = properties.i();
        int j = properties.j();
        int k = properties.k();
        if (i == 0 && j == 0 && k == 0) {
            return BigInteger.ZERO;
        }
        return BigInteger.ONE.shiftLeft(i).subtract(BigInteger.valueOf(j)).shiftLeft(k);
    }

    public boolean isStatistical() {
        return !getProperties().isStochastic();
    }

    public boolean isStochastic() {
        return getProperties().isStochastic();
    }

    public boolean isHardware() {
        return getProperties().isHardware();
    }

    public boolean isArbitrarilyJumpable() {
        return isSubclass(RandomGenerator.ArbitrarilyJumpableGenerator.class);
    }

    public boolean isJumpable() {
        return isSubclass(RandomGenerator.JumpableGenerator.class);
    }

    public boolean isLeapable() {
        return isSubclass(RandomGenerator.LeapableGenerator.class);
    }

    public boolean isSplittable() {
        return isSubclass(RandomGenerator.SplittableGenerator.class);
    }

    public boolean isStreamable() {
        return isSubclass(RandomGenerator.StreamableGenerator.class);
    }

    public boolean isDeprecated() {
        return this.provider.type().isAnnotationPresent(Deprecated.class);
    }

    public T create() {
        try {
            ensureConstructors();
            return this.ctor.newInstance(new Object[0]);
        } catch (Exception ex) {
            throw new IllegalStateException("Random algorithm " + name() + " is missing a default constructor", ex);
        }
    }

    public T create(long seed) {
        try {
            ensureConstructors();
            return this.ctorLong.newInstance(Long.valueOf(seed));
        } catch (Exception e) {
            return create();
        }
    }

    public T create(byte[] seed) {
        Objects.requireNonNull(seed, "seed must not be null");
        try {
            ensureConstructors();
            return this.ctorBytes.newInstance(seed);
        } catch (Exception e) {
            return create();
        }
    }
}
