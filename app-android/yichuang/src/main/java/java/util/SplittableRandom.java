package java.util;

import java.util.concurrent.atomic.AtomicLong;
import java.util.random.RandomGenerator;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import jdk.internal.util.random.RandomSupport;

@RandomSupport.RandomGeneratorProperties(equidistribution = 1, i = 64, j = 0, k = 0, name = "SplittableRandom")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class SplittableRandom implements RandomGenerator, RandomGenerator.SplittableGenerator {
    private static final long GOLDEN_GAMMA = -7046029254386353131L;
    private static final AtomicLong defaultGen = new AtomicLong(RandomSupport.initialSeed());
    private final long gamma;
    private AbstractSplittableGeneratorProxy proxy;
    private long seed;

    private SplittableRandom(long seed, long gamma) {
        this.seed = seed;
        this.gamma = gamma;
        this.proxy = new AbstractSplittableGeneratorProxy();
    }

    private static long mix64(long z) {
        long z2 = ((z >>> 30) ^ z) * (-4658895280553007687L);
        long z3 = ((z2 >>> 27) ^ z2) * (-7723592293110705685L);
        return (z3 >>> 31) ^ z3;
    }

    private static int mix32(long z) {
        long z2 = ((z >>> 33) ^ z) * 7109453100751455733L;
        return (int) ((((z2 >>> 28) ^ z2) * (-3808689974395783757L)) >>> 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long mixGamma(long z) {
        long z2 = ((z >>> 33) ^ z) * (-49064778989728563L);
        long z3 = ((z2 >>> 33) ^ z2) * (-4265267296055464877L);
        long z4 = ((z3 >>> 33) ^ z3) | 1;
        int n = Long.bitCount((z4 >>> 1) ^ z4);
        return n < 24 ? (-6148914691236517206L) ^ z4 : z4;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class AbstractSplittableGeneratorProxy extends RandomSupport.AbstractSplittableGenerator {
        private AbstractSplittableGeneratorProxy() {
        }

        @Override // java.util.random.RandomGenerator
        public int nextInt() {
            return SplittableRandom.this.nextInt();
        }

        @Override // java.util.random.RandomGenerator
        public long nextLong() {
            return SplittableRandom.this.nextLong();
        }

        @Override // java.util.random.RandomGenerator.SplittableGenerator
        public SplittableRandom split(RandomGenerator.SplittableGenerator source) {
            return new SplittableRandom(source.nextLong(), SplittableRandom.mixGamma(source.nextLong()));
        }
    }

    private long nextSeed() {
        long j = this.seed + this.gamma;
        this.seed = j;
        return j;
    }

    public SplittableRandom(long seed) {
        this(seed, -7046029254386353131L);
    }

    public SplittableRandom() {
        long s = defaultGen.getAndAdd(4354685564936845354L);
        this.seed = mix64(s);
        this.gamma = mixGamma((-7046029254386353131L) + s);
        this.proxy = new AbstractSplittableGeneratorProxy();
    }

    @Override // java.util.random.RandomGenerator.SplittableGenerator
    public SplittableRandom split() {
        return new SplittableRandom(nextLong(), mixGamma(nextSeed()));
    }

    @Override // java.util.random.RandomGenerator.SplittableGenerator
    public SplittableRandom split(RandomGenerator.SplittableGenerator source) {
        return new SplittableRandom(source.nextLong(), mixGamma(source.nextLong()));
    }

    @Override // java.util.random.RandomGenerator
    public int nextInt() {
        return mix32(nextSeed());
    }

    @Override // java.util.random.RandomGenerator
    public long nextLong() {
        return mix64(nextSeed());
    }

    @Override // java.util.random.RandomGenerator
    public void nextBytes(byte[] bytes) {
        this.proxy.nextBytes(bytes);
    }

    @Override // java.util.random.RandomGenerator.SplittableGenerator
    public Stream<RandomGenerator.SplittableGenerator> splits() {
        return this.proxy.splits();
    }

    @Override // java.util.random.RandomGenerator.SplittableGenerator
    public Stream<RandomGenerator.SplittableGenerator> splits(long streamSize) {
        return this.proxy.splits(streamSize, this);
    }

    @Override // java.util.random.RandomGenerator.SplittableGenerator
    public Stream<RandomGenerator.SplittableGenerator> splits(RandomGenerator.SplittableGenerator source) {
        return this.proxy.splits(Long.MAX_VALUE, source);
    }

    @Override // java.util.random.RandomGenerator.SplittableGenerator
    public Stream<RandomGenerator.SplittableGenerator> splits(long streamSize, RandomGenerator.SplittableGenerator source) {
        return this.proxy.splits(streamSize, source);
    }

    @Override // java.util.random.RandomGenerator
    public IntStream ints(long streamSize) {
        return this.proxy.ints(streamSize);
    }

    @Override // java.util.random.RandomGenerator
    public IntStream ints() {
        return this.proxy.ints();
    }

    @Override // java.util.random.RandomGenerator
    public IntStream ints(long streamSize, int randomNumberOrigin, int randomNumberBound) {
        return this.proxy.ints(streamSize, randomNumberOrigin, randomNumberBound);
    }

    @Override // java.util.random.RandomGenerator
    public IntStream ints(int randomNumberOrigin, int randomNumberBound) {
        return this.proxy.ints(randomNumberOrigin, randomNumberBound);
    }

    @Override // java.util.random.RandomGenerator
    public LongStream longs(long streamSize) {
        return this.proxy.longs(streamSize);
    }

    @Override // java.util.random.RandomGenerator
    public LongStream longs() {
        return this.proxy.longs();
    }

    @Override // java.util.random.RandomGenerator
    public LongStream longs(long streamSize, long randomNumberOrigin, long randomNumberBound) {
        return this.proxy.longs(streamSize, randomNumberOrigin, randomNumberBound);
    }

    @Override // java.util.random.RandomGenerator
    public LongStream longs(long randomNumberOrigin, long randomNumberBound) {
        return this.proxy.longs(randomNumberOrigin, randomNumberBound);
    }

    @Override // java.util.random.RandomGenerator
    public DoubleStream doubles(long streamSize) {
        return this.proxy.doubles(streamSize);
    }

    @Override // java.util.random.RandomGenerator
    public DoubleStream doubles() {
        return this.proxy.doubles();
    }

    @Override // java.util.random.RandomGenerator
    public DoubleStream doubles(long streamSize, double randomNumberOrigin, double randomNumberBound) {
        return this.proxy.doubles(streamSize, randomNumberOrigin, randomNumberBound);
    }

    @Override // java.util.random.RandomGenerator
    public DoubleStream doubles(double randomNumberOrigin, double randomNumberBound) {
        return this.proxy.doubles(randomNumberOrigin, randomNumberBound);
    }
}
