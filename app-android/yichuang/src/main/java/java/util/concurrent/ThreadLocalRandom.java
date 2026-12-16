package java.util.concurrent;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.security.AccessControlContext;
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import jdk.internal.misc.Unsafe;
import jdk.internal.misc.VM;
import jdk.internal.util.random.RandomSupport;

@RandomSupport.RandomGeneratorProperties(equidistribution = 1, i = 64, j = 0, k = 0, name = "ThreadLocalRandom")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ThreadLocalRandom extends Random {
    static final String BAD_BOUND = "bound must be positive";
    static final String BAD_RANGE = "bound must be greater than origin";
    static final String BAD_SIZE = "size must be non-negative";
    private static final long GOLDEN_GAMMA = -7046029254386353131L;
    private static final int PROBE_INCREMENT = -1640531527;
    private static final long SEEDER_INCREMENT = -4942790177534073029L;
    private static final long serialVersionUID = -5851777807851030925L;
    boolean initialized = true;
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("rnd", Long.TYPE), new ObjectStreamField("initialized", Boolean.TYPE)};
    private static final Unsafe U = Unsafe.getUnsafe();
    private static final long SEED = U.objectFieldOffset(Thread.class, "threadLocalRandomSeed");
    private static final long PROBE = U.objectFieldOffset(Thread.class, "threadLocalRandomProbe");
    private static final long SECONDARY = U.objectFieldOffset(Thread.class, "threadLocalRandomSecondarySeed");
    private static final long THREADLOCALS = U.objectFieldOffset(Thread.class, "threadLocals");
    private static final long INHERITABLETHREADLOCALS = U.objectFieldOffset(Thread.class, "inheritableThreadLocals");
    private static final long INHERITEDACCESSCONTROLCONTEXT = U.objectFieldOffset(Thread.class, "inheritedAccessControlContext");
    private static final AtomicInteger probeGenerator = new AtomicInteger();
    private static final ThreadLocalRandom instance = new ThreadLocalRandom();
    private static final AtomicLong seeder = new AtomicLong(RandomSupport.mixMurmur64(System.currentTimeMillis()) ^ RandomSupport.mixMurmur64(System.nanoTime()));

    private static int mix32(long z) {
        long z2 = ((z >>> 33) ^ z) * (-49064778989728563L);
        return (int) ((((z2 >>> 33) ^ z2) * (-4265267296055464877L)) >>> 32);
    }

    private ThreadLocalRandom() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void localInit() {
        int p = probeGenerator.addAndGet(-1640531527);
        int probe = p == 0 ? 1 : p;
        long seed = RandomSupport.mixMurmur64(seeder.getAndAdd(SEEDER_INCREMENT));
        Thread t = Thread.currentThread();
        U.putLong(t, SEED, seed);
        U.putInt(t, PROBE, probe);
    }

    public static ThreadLocalRandom current() {
        if (U.getInt(Thread.currentThread(), PROBE) == 0) {
            localInit();
        }
        return instance;
    }

    @Override // java.util.Random
    public void setSeed(long seed) {
        if (this.initialized) {
            throw new UnsupportedOperationException();
        }
    }

    final long nextSeed() {
        Unsafe unsafe = U;
        Thread t = Thread.currentThread();
        long j = SEED;
        long r = (U.getLong(t, SEED) + (t.getId() << 1)) - 7046029254386353131L;
        unsafe.putLong(t, j, r);
        return r;
    }

    @Override // java.util.Random
    protected int next(int bits) {
        return nextInt() >>> (32 - bits);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int getProbe() {
        return U.getInt(Thread.currentThread(), PROBE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int advanceProbe(int probe) {
        int probe2 = probe ^ (probe << 13);
        int probe3 = probe2 ^ (probe2 >>> 17);
        int probe4 = probe3 ^ (probe3 << 5);
        U.putInt(Thread.currentThread(), PROBE, probe4);
        return probe4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int nextSecondarySeed() {
        int r;
        Thread t = Thread.currentThread();
        int r2 = U.getInt(t, SECONDARY);
        if (r2 != 0) {
            int r3 = (r2 << 13) ^ r2;
            int r4 = r3 ^ (r3 >>> 17);
            r = r4 ^ (r4 << 5);
        } else {
            int r5 = mix32(seeder.getAndAdd(SEEDER_INCREMENT));
            if (r5 != 0) {
                r = r5;
            } else {
                r = 1;
            }
        }
        U.putInt(t, SECONDARY, r);
        return r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void eraseThreadLocals(Thread thread) {
        U.putReference(thread, THREADLOCALS, null);
        U.putReference(thread, INHERITABLETHREADLOCALS, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void setInheritedAccessControlContext(Thread thread, AccessControlContext acc) {
        U.putReferenceRelease(thread, INHERITEDACCESSCONTROLCONTEXT, acc);
    }

    static {
        String sec = VM.getSavedProperty("java.util.secureRandomSeed");
        if (Boolean.parseBoolean(sec)) {
            byte[] seedBytes = SecureRandom.getSeed(8);
            long s = seedBytes[0] & 255;
            for (int i = 1; i < 8; i++) {
                s = (s << 8) | (seedBytes[i] & 255);
            }
            seeder.set(s);
        }
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        ObjectOutputStream.PutField fields = s.putFields();
        fields.put("rnd", U.getLong(Thread.currentThread(), SEED));
        fields.put("initialized", true);
        s.writeFields();
    }

    private Object readResolve() {
        return current();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static final class ThreadLocalRandomProxy extends Random {
        static final Random PROXY = new ThreadLocalRandomProxy();

        private ThreadLocalRandomProxy() {
        }

        @Override // java.util.Random, java.util.random.RandomGenerator
        public int nextInt() {
            return ThreadLocalRandom.current().nextInt();
        }

        @Override // java.util.Random, java.util.random.RandomGenerator
        public long nextLong() {
            return ThreadLocalRandom.current().nextLong();
        }
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public boolean nextBoolean() {
        return super.nextBoolean();
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public int nextInt() {
        return mix32(nextSeed());
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public int nextInt(int bound) {
        return super.nextInt(bound);
    }

    @Override // java.util.random.RandomGenerator
    /* renamed from: nextInt */
    public int lambda$ints$1(int origin, int bound) {
        return super.lambda$ints$1(origin, bound);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public long nextLong() {
        return RandomSupport.mixMurmur64(nextSeed());
    }

    @Override // java.util.random.RandomGenerator
    public long nextLong(long bound) {
        return super.nextLong(bound);
    }

    @Override // java.util.random.RandomGenerator
    /* renamed from: nextLong */
    public long lambda$longs$2(long origin, long bound) {
        return super.lambda$longs$2(origin, bound);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public float nextFloat() {
        return super.nextFloat();
    }

    @Override // java.util.random.RandomGenerator
    public float nextFloat(float bound) {
        return super.nextFloat(bound);
    }

    @Override // java.util.random.RandomGenerator
    public float nextFloat(float origin, float bound) {
        return super.nextFloat(origin, bound);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public double nextDouble() {
        return super.nextDouble();
    }

    @Override // java.util.random.RandomGenerator
    public double nextDouble(double bound) {
        return super.nextDouble(bound);
    }

    @Override // java.util.random.RandomGenerator
    /* renamed from: nextDouble */
    public double lambda$doubles$0(double origin, double bound) {
        return super.lambda$doubles$0(origin, bound);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public IntStream ints(long streamSize) {
        return RandomSupport.AbstractSpliteratorGenerator.ints(ThreadLocalRandomProxy.PROXY, streamSize);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public IntStream ints() {
        return RandomSupport.AbstractSpliteratorGenerator.ints(ThreadLocalRandomProxy.PROXY);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public IntStream ints(long streamSize, int randomNumberOrigin, int randomNumberBound) {
        return RandomSupport.AbstractSpliteratorGenerator.ints(ThreadLocalRandomProxy.PROXY, streamSize, randomNumberOrigin, randomNumberBound);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public IntStream ints(int randomNumberOrigin, int randomNumberBound) {
        return RandomSupport.AbstractSpliteratorGenerator.ints(ThreadLocalRandomProxy.PROXY, randomNumberOrigin, randomNumberBound);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public LongStream longs(long streamSize) {
        return RandomSupport.AbstractSpliteratorGenerator.longs(ThreadLocalRandomProxy.PROXY, streamSize);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public LongStream longs() {
        return RandomSupport.AbstractSpliteratorGenerator.longs(ThreadLocalRandomProxy.PROXY);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public LongStream longs(long streamSize, long randomNumberOrigin, long randomNumberBound) {
        return RandomSupport.AbstractSpliteratorGenerator.longs(ThreadLocalRandomProxy.PROXY, streamSize, randomNumberOrigin, randomNumberBound);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public LongStream longs(long randomNumberOrigin, long randomNumberBound) {
        return RandomSupport.AbstractSpliteratorGenerator.longs(ThreadLocalRandomProxy.PROXY, randomNumberOrigin, randomNumberBound);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public DoubleStream doubles(long streamSize) {
        return RandomSupport.AbstractSpliteratorGenerator.doubles(ThreadLocalRandomProxy.PROXY, streamSize);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public DoubleStream doubles() {
        return RandomSupport.AbstractSpliteratorGenerator.doubles(ThreadLocalRandomProxy.PROXY);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public DoubleStream doubles(long streamSize, double randomNumberOrigin, double randomNumberBound) {
        return RandomSupport.AbstractSpliteratorGenerator.doubles(ThreadLocalRandomProxy.PROXY, streamSize, randomNumberOrigin, randomNumberBound);
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public DoubleStream doubles(double randomNumberOrigin, double randomNumberBound) {
        return RandomSupport.AbstractSpliteratorGenerator.doubles(ThreadLocalRandomProxy.PROXY, randomNumberOrigin, randomNumberBound);
    }
}
