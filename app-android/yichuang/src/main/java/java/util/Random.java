package java.util;

import android.compat.Compatibility;
import dalvik.system.VMRuntime;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.IntSupplier;
import java.util.random.RandomGenerator;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import jdk.internal.misc.Unsafe;
import jdk.internal.util.random.RandomSupport;

@RandomSupport.RandomGeneratorProperties(equidistribution = 0, i = 48, j = 0, k = 0, name = "Random")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Random implements RandomGenerator, Serializable {
    private static final double DOUBLE_UNIT = 1.1102230246251565E-16d;
    public static final long STREAM_INT_DIFFERS_FROM_NEXT_INT = 308103782;
    private static final long addend = 11;
    private static final long mask = 281474976710655L;
    private static final long multiplier = 25214903917L;
    private static final long seedOffset;
    static final long serialVersionUID = 3905348978240129619L;
    private boolean haveNextNextGaussian;
    private double nextNextGaussian;
    private final AtomicLong seed;
    private static final AtomicLong seedUniquifier = new AtomicLong(8682522807148012L);
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("seed", Long.TYPE), new ObjectStreamField("nextNextGaussian", Double.TYPE), new ObjectStreamField("haveNextNextGaussian", Boolean.TYPE)};
    private static final Unsafe unsafe = Unsafe.getUnsafe();

    public Random() {
        this(seedUniquifier() ^ System.nanoTime());
    }

    private static long seedUniquifier() {
        long current;
        long next;
        do {
            current = seedUniquifier.get();
            next = 1181783497276652981L * current;
        } while (!seedUniquifier.compareAndSet(current, next));
        return next;
    }

    static {
        try {
            seedOffset = unsafe.objectFieldOffset(Random.class.getDeclaredField("seed"));
        } catch (Exception ex) {
            throw new Error(ex);
        }
    }

    public Random(long seed) {
        this.haveNextNextGaussian = false;
        if (getClass() == Random.class) {
            this.seed = new AtomicLong(initialScramble(seed));
        } else {
            this.seed = new AtomicLong();
            setSeed(seed);
        }
    }

    private static long initialScramble(long seed) {
        return (multiplier ^ seed) & mask;
    }

    public synchronized void setSeed(long seed) {
        this.seed.set(initialScramble(seed));
        this.haveNextNextGaussian = false;
    }

    protected int next(int bits) {
        long oldseed;
        long nextseed;
        AtomicLong seed = this.seed;
        do {
            oldseed = seed.get();
            nextseed = ((multiplier * oldseed) + addend) & mask;
        } while (!seed.compareAndSet(oldseed, nextseed));
        return (int) (nextseed >>> (48 - bits));
    }

    @Override // java.util.random.RandomGenerator
    public void nextBytes(byte[] bytes) {
        int i = 0;
        int len = bytes.length;
        while (i < len) {
            int rnd = nextInt();
            int i2 = Math.min(len - i, 4);
            while (true) {
                int n = i2 - 1;
                if (i2 > 0) {
                    bytes[i] = (byte) rnd;
                    rnd >>= 8;
                    i++;
                    i2 = n;
                }
            }
        }
    }

    @Override // java.util.random.RandomGenerator
    public int nextInt() {
        return next(32);
    }

    @Override // java.util.random.RandomGenerator
    public int nextInt(int bound) {
        if (bound <= 0) {
            throw new IllegalArgumentException(RandomSupport.BAD_BOUND);
        }
        int r = next(31);
        int m = bound - 1;
        if ((bound & m) == 0) {
            return (int) ((bound * r) >> 31);
        }
        int u = r;
        while (true) {
            int r2 = u % bound;
            if ((u - r2) + m >= 0) {
                return r2;
            }
            u = next(31);
        }
    }

    @Override // java.util.random.RandomGenerator
    public long nextLong() {
        return (next(32) << 32) + next(32);
    }

    @Override // java.util.random.RandomGenerator
    public boolean nextBoolean() {
        return next(1) != 0;
    }

    @Override // java.util.random.RandomGenerator
    public float nextFloat() {
        return next(24) / 1.6777216E7f;
    }

    @Override // java.util.random.RandomGenerator
    public double nextDouble() {
        return ((next(26) << 27) + next(27)) * DOUBLE_UNIT;
    }

    @Override // java.util.random.RandomGenerator
    public synchronized double nextGaussian() {
        if (this.haveNextNextGaussian) {
            this.haveNextNextGaussian = false;
            return this.nextNextGaussian;
        }
        while (true) {
            double v1 = (nextDouble() * 2.0d) - 1.0d;
            double v2 = (nextDouble() * 2.0d) - 1.0d;
            double s = (v1 * v1) + (v2 * v2);
            if (s < 1.0d && s != 0.0d) {
                double multiplier2 = StrictMath.sqrt((StrictMath.log(s) * (-2.0d)) / s);
                this.nextNextGaussian = v2 * multiplier2;
                this.haveNextNextGaussian = true;
                return v1 * multiplier2;
            }
        }
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = s.readFields();
        long seedVal = fields.get("seed", -1L);
        if (seedVal < seedOffset) {
            throw new StreamCorruptedException("Random: invalid seed");
        }
        resetSeed(seedVal);
        this.nextNextGaussian = fields.get("nextNextGaussian", 0.0d);
        this.haveNextNextGaussian = fields.get("haveNextNextGaussian", false);
    }

    private synchronized void writeObject(ObjectOutputStream s) throws IOException {
        ObjectOutputStream.PutField fields = s.putFields();
        fields.put("seed", this.seed.get());
        fields.put("nextNextGaussian", this.nextNextGaussian);
        fields.put("haveNextNextGaussian", this.haveNextNextGaussian);
        s.writeFields();
    }

    private void resetSeed(long seedVal) {
        unsafe.putReferenceVolatile(this, seedOffset, new AtomicLong(seedVal));
    }

    @Override // java.util.random.RandomGenerator
    public IntStream ints(long streamSize) {
        return RandomSupport.AbstractSpliteratorGenerator.ints(this, streamSize);
    }

    @Override // java.util.random.RandomGenerator
    public IntStream ints() {
        if (VMRuntime.getSdkVersion() >= 35 && Compatibility.isChangeEnabled(STREAM_INT_DIFFERS_FROM_NEXT_INT)) {
            return RandomSupport.AbstractSpliteratorGenerator.ints(this);
        }
        return IntStream.generate(new IntSupplier() { // from class: java.util.Random$$ExternalSyntheticLambda1
            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                return Random.this.nextInt();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: boundedNextInt, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public int lambda$ints$1(int origin, int bound) {
        int n = bound - origin;
        if (n > 0) {
            return nextInt(n) + origin;
        }
        while (true) {
            int r = nextInt();
            if (r >= origin && r < bound) {
                return r;
            }
        }
    }

    @Override // java.util.random.RandomGenerator
    public IntStream ints(long streamSize, final int randomNumberOrigin, final int randomNumberBound) {
        if (VMRuntime.getSdkVersion() >= 35 && Compatibility.isChangeEnabled(STREAM_INT_DIFFERS_FROM_NEXT_INT)) {
            return RandomSupport.AbstractSpliteratorGenerator.ints(this, streamSize, randomNumberOrigin, randomNumberBound);
        }
        RandomSupport.checkStreamSize(streamSize);
        RandomSupport.checkRange(randomNumberOrigin, randomNumberBound);
        return IntStream.generate(new IntSupplier() { // from class: java.util.Random$$ExternalSyntheticLambda0
            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int lambda$ints$0;
                lambda$ints$0 = Random.this.lambda$ints$0(randomNumberOrigin, randomNumberBound);
                return lambda$ints$0;
            }
        }).limit(streamSize);
    }

    @Override // java.util.random.RandomGenerator
    public IntStream ints(final int randomNumberOrigin, final int randomNumberBound) {
        if (VMRuntime.getSdkVersion() >= 35 && Compatibility.isChangeEnabled(STREAM_INT_DIFFERS_FROM_NEXT_INT)) {
            return RandomSupport.AbstractSpliteratorGenerator.ints(this, randomNumberOrigin, randomNumberBound);
        }
        RandomSupport.checkRange(randomNumberOrigin, randomNumberBound);
        return IntStream.generate(new IntSupplier() { // from class: java.util.Random$$ExternalSyntheticLambda2
            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int lambda$ints$1;
                lambda$ints$1 = Random.this.lambda$ints$1(randomNumberOrigin, randomNumberBound);
                return lambda$ints$1;
            }
        });
    }

    @Override // java.util.random.RandomGenerator
    public LongStream longs(long streamSize) {
        return RandomSupport.AbstractSpliteratorGenerator.longs(this, streamSize);
    }

    @Override // java.util.random.RandomGenerator
    public LongStream longs() {
        return RandomSupport.AbstractSpliteratorGenerator.longs(this);
    }

    @Override // java.util.random.RandomGenerator
    public LongStream longs(long streamSize, long randomNumberOrigin, long randomNumberBound) {
        return RandomSupport.AbstractSpliteratorGenerator.longs(this, streamSize, randomNumberOrigin, randomNumberBound);
    }

    @Override // java.util.random.RandomGenerator
    public LongStream longs(long randomNumberOrigin, long randomNumberBound) {
        return RandomSupport.AbstractSpliteratorGenerator.longs(this, randomNumberOrigin, randomNumberBound);
    }

    @Override // java.util.random.RandomGenerator
    public DoubleStream doubles(long streamSize) {
        return RandomSupport.AbstractSpliteratorGenerator.doubles(this, streamSize);
    }

    @Override // java.util.random.RandomGenerator
    public DoubleStream doubles() {
        return RandomSupport.AbstractSpliteratorGenerator.doubles(this);
    }

    @Override // java.util.random.RandomGenerator
    public DoubleStream doubles(long streamSize, double randomNumberOrigin, double randomNumberBound) {
        return RandomSupport.AbstractSpliteratorGenerator.doubles(this, streamSize, randomNumberOrigin, randomNumberBound);
    }

    @Override // java.util.random.RandomGenerator
    public DoubleStream doubles(double randomNumberOrigin, double randomNumberBound) {
        return RandomSupport.AbstractSpliteratorGenerator.doubles(this, randomNumberOrigin, randomNumberBound);
    }
}
