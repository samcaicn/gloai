package java.util.random;

import java.util.Objects;
import java.util.function.DoubleSupplier;
import java.util.function.Function;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import java.util.random.RandomGenerator;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import jdk.internal.util.random.RandomSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface RandomGenerator {
    long nextLong();

    static RandomGenerator of(String name) {
        Objects.requireNonNull(name);
        return RandomGeneratorFactory.of(name, RandomGenerator.class);
    }

    static RandomGenerator getDefault() {
        return of("L32X64MixRandom");
    }

    default boolean isDeprecated() {
        return getClass().isAnnotationPresent(Deprecated.class);
    }

    default DoubleStream doubles() {
        return DoubleStream.generate(new DoubleSupplier() { // from class: java.util.random.RandomGenerator$$ExternalSyntheticLambda3
            @Override // java.util.function.DoubleSupplier
            public final double getAsDouble() {
                return RandomGenerator.this.nextDouble();
            }
        }).sequential();
    }

    default DoubleStream doubles(final double randomNumberOrigin, final double randomNumberBound) {
        RandomSupport.checkRange(randomNumberOrigin, randomNumberBound);
        return DoubleStream.generate(new DoubleSupplier() { // from class: java.util.random.RandomGenerator$$ExternalSyntheticLambda1
            @Override // java.util.function.DoubleSupplier
            public final double getAsDouble() {
                double lambda$doubles$0;
                lambda$doubles$0 = RandomGenerator.this.lambda$doubles$0(randomNumberOrigin, randomNumberBound);
                return lambda$doubles$0;
            }
        }).sequential();
    }

    default DoubleStream doubles(long streamSize) {
        RandomSupport.checkStreamSize(streamSize);
        return doubles().limit(streamSize);
    }

    default DoubleStream doubles(long streamSize, double randomNumberOrigin, double randomNumberBound) {
        RandomSupport.checkStreamSize(streamSize);
        RandomSupport.checkRange(randomNumberOrigin, randomNumberBound);
        return doubles(randomNumberOrigin, randomNumberBound).limit(streamSize);
    }

    default IntStream ints() {
        return IntStream.generate(new IntSupplier() { // from class: java.util.random.RandomGenerator$$ExternalSyntheticLambda5
            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                return RandomGenerator.this.nextInt();
            }
        }).sequential();
    }

    default IntStream ints(final int randomNumberOrigin, final int randomNumberBound) {
        RandomSupport.checkRange(randomNumberOrigin, randomNumberBound);
        return IntStream.generate(new IntSupplier() { // from class: java.util.random.RandomGenerator$$ExternalSyntheticLambda2
            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                int lambda$ints$1;
                lambda$ints$1 = RandomGenerator.this.lambda$ints$1(randomNumberOrigin, randomNumberBound);
                return lambda$ints$1;
            }
        }).sequential();
    }

    default IntStream ints(long streamSize) {
        RandomSupport.checkStreamSize(streamSize);
        return ints().limit(streamSize);
    }

    default IntStream ints(long streamSize, int randomNumberOrigin, int randomNumberBound) {
        RandomSupport.checkStreamSize(streamSize);
        RandomSupport.checkRange(randomNumberOrigin, randomNumberBound);
        return ints(randomNumberOrigin, randomNumberBound).limit(streamSize);
    }

    default LongStream longs() {
        return LongStream.generate(new LongSupplier() { // from class: java.util.random.RandomGenerator$$ExternalSyntheticLambda0
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return RandomGenerator.this.nextLong();
            }
        }).sequential();
    }

    default LongStream longs(final long randomNumberOrigin, final long randomNumberBound) {
        RandomSupport.checkRange(randomNumberOrigin, randomNumberBound);
        return LongStream.generate(new LongSupplier() { // from class: java.util.random.RandomGenerator$$ExternalSyntheticLambda4
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                long lambda$longs$2;
                lambda$longs$2 = RandomGenerator.this.lambda$longs$2(randomNumberOrigin, randomNumberBound);
                return lambda$longs$2;
            }
        }).sequential();
    }

    default LongStream longs(long streamSize) {
        RandomSupport.checkStreamSize(streamSize);
        return longs().limit(streamSize);
    }

    default LongStream longs(long streamSize, long randomNumberOrigin, long randomNumberBound) {
        RandomSupport.checkStreamSize(streamSize);
        RandomSupport.checkRange(randomNumberOrigin, randomNumberBound);
        return longs(randomNumberOrigin, randomNumberBound).limit(streamSize);
    }

    default boolean nextBoolean() {
        return nextInt() < 0;
    }

    default void nextBytes(byte[] bytes) {
        int i = 0;
        int len = bytes.length;
        int i2 = len >> 3;
        while (true) {
            int words = i2 - 1;
            if (i2 <= 0) {
                break;
            }
            long rnd = nextLong();
            int i3 = 8;
            while (true) {
                int n = i3 - 1;
                if (i3 > 0) {
                    bytes[i] = (byte) rnd;
                    rnd >>>= 8;
                    i++;
                    i3 = n;
                }
            }
            i2 = words;
        }
        if (i < len) {
            long rnd2 = nextLong();
            while (i < len) {
                bytes[i] = (byte) rnd2;
                rnd2 >>>= 8;
                i++;
            }
        }
    }

    default float nextFloat() {
        return (nextInt() >>> 8) * 5.9604645E-8f;
    }

    default float nextFloat(float bound) {
        RandomSupport.checkBound(bound);
        return RandomSupport.boundedNextFloat(this, bound);
    }

    default float nextFloat(float origin, float bound) {
        RandomSupport.checkRange(origin, bound);
        return RandomSupport.boundedNextFloat(this, origin, bound);
    }

    default double nextDouble() {
        return (nextLong() >>> 11) * 1.1102230246251565E-16d;
    }

    default double nextDouble(double bound) {
        RandomSupport.checkBound(bound);
        return RandomSupport.boundedNextDouble(this, bound);
    }

    /* renamed from: nextDouble, reason: merged with bridge method [inline-methods] */
    default double lambda$doubles$0(double origin, double bound) {
        RandomSupport.checkRange(origin, bound);
        return RandomSupport.boundedNextDouble(this, origin, bound);
    }

    default int nextInt() {
        return (int) (nextLong() >>> 32);
    }

    default int nextInt(int bound) {
        RandomSupport.checkBound(bound);
        return RandomSupport.boundedNextInt(this, bound);
    }

    /* renamed from: nextInt, reason: merged with bridge method [inline-methods] */
    default int lambda$ints$1(int origin, int bound) {
        RandomSupport.checkRange(origin, bound);
        return RandomSupport.boundedNextInt(this, origin, bound);
    }

    default long nextLong(long bound) {
        RandomSupport.checkBound(bound);
        return RandomSupport.boundedNextLong(this, bound);
    }

    /* renamed from: nextLong, reason: merged with bridge method [inline-methods] */
    default long lambda$longs$2(long origin, long bound) {
        RandomSupport.checkRange(origin, bound);
        return RandomSupport.boundedNextLong(this, origin, bound);
    }

    default double nextGaussian() {
        return RandomSupport.computeNextGaussian(this);
    }

    default double nextGaussian(double mean, double stddev) {
        if (stddev < 0.0d) {
            throw new IllegalArgumentException("standard deviation must be non-negative");
        }
        return (RandomSupport.computeNextGaussian(this) * stddev) + mean;
    }

    default double nextExponential() {
        return RandomSupport.computeNextExponential(this);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface StreamableGenerator extends RandomGenerator {
        Stream<RandomGenerator> rngs();

        static StreamableGenerator of(String name) {
            Objects.requireNonNull(name);
            return (StreamableGenerator) RandomGeneratorFactory.of(name, StreamableGenerator.class);
        }

        default Stream<RandomGenerator> rngs(long streamSize) {
            RandomSupport.checkStreamSize(streamSize);
            return rngs().limit(streamSize);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface SplittableGenerator extends StreamableGenerator {
        SplittableGenerator split();

        SplittableGenerator split(SplittableGenerator splittableGenerator);

        Stream<SplittableGenerator> splits(long j);

        Stream<SplittableGenerator> splits(long j, SplittableGenerator splittableGenerator);

        Stream<SplittableGenerator> splits(SplittableGenerator splittableGenerator);

        static SplittableGenerator of(String name) {
            Objects.requireNonNull(name);
            return (SplittableGenerator) RandomGeneratorFactory.of(name, SplittableGenerator.class);
        }

        default Stream<SplittableGenerator> splits() {
            return splits(this);
        }

        static /* synthetic */ RandomGenerator lambda$rngs$0(SplittableGenerator x) {
            return x;
        }

        @Override // java.util.random.RandomGenerator.StreamableGenerator
        default Stream<RandomGenerator> rngs() {
            return splits().map(new Function() { // from class: java.util.random.RandomGenerator$SplittableGenerator$$ExternalSyntheticLambda0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return RandomGenerator.SplittableGenerator.lambda$rngs$0((RandomGenerator.SplittableGenerator) obj);
                }
            });
        }

        static /* synthetic */ RandomGenerator lambda$rngs$1(SplittableGenerator x) {
            return x;
        }

        @Override // java.util.random.RandomGenerator.StreamableGenerator
        default Stream<RandomGenerator> rngs(long streamSize) {
            return splits(streamSize).map(new Function() { // from class: java.util.random.RandomGenerator$SplittableGenerator$$ExternalSyntheticLambda1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return RandomGenerator.SplittableGenerator.lambda$rngs$1((RandomGenerator.SplittableGenerator) obj);
                }
            });
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface JumpableGenerator extends StreamableGenerator {
        JumpableGenerator copy();

        void jump();

        double jumpDistance();

        static JumpableGenerator of(String name) {
            Objects.requireNonNull(name);
            return (JumpableGenerator) RandomGeneratorFactory.of(name, JumpableGenerator.class);
        }

        default Stream<RandomGenerator> jumps() {
            return (Stream) Stream.generate(new Supplier() { // from class: java.util.random.RandomGenerator$JumpableGenerator$$ExternalSyntheticLambda0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return RandomGenerator.JumpableGenerator.this.copyAndJump();
                }
            }).sequential();
        }

        default Stream<RandomGenerator> jumps(long streamSize) {
            return jumps().limit(streamSize);
        }

        @Override // java.util.random.RandomGenerator.StreamableGenerator
        default Stream<RandomGenerator> rngs() {
            return jumps();
        }

        @Override // java.util.random.RandomGenerator.StreamableGenerator
        default Stream<RandomGenerator> rngs(long streamSize) {
            return jumps(streamSize);
        }

        default RandomGenerator copyAndJump() {
            RandomGenerator result = copy();
            jump();
            return result;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface LeapableGenerator extends JumpableGenerator {
        @Override // java.util.random.RandomGenerator.JumpableGenerator
        LeapableGenerator copy();

        void leap();

        double leapDistance();

        static LeapableGenerator of(String name) {
            Objects.requireNonNull(name);
            return (LeapableGenerator) RandomGeneratorFactory.of(name, LeapableGenerator.class);
        }

        default Stream<JumpableGenerator> leaps() {
            return (Stream) Stream.generate(new Supplier() { // from class: java.util.random.RandomGenerator$LeapableGenerator$$ExternalSyntheticLambda0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return RandomGenerator.LeapableGenerator.this.copyAndLeap();
                }
            }).sequential();
        }

        default Stream<JumpableGenerator> leaps(long streamSize) {
            return leaps().limit(streamSize);
        }

        default JumpableGenerator copyAndLeap() {
            JumpableGenerator result = copy();
            leap();
            return result;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface ArbitrarilyJumpableGenerator extends LeapableGenerator {
        @Override // java.util.random.RandomGenerator.LeapableGenerator, java.util.random.RandomGenerator.JumpableGenerator
        ArbitrarilyJumpableGenerator copy();

        void jump(double d);

        void jumpPowerOfTwo(int i);

        static ArbitrarilyJumpableGenerator of(String name) {
            Objects.requireNonNull(name);
            return (ArbitrarilyJumpableGenerator) RandomGeneratorFactory.of(name, ArbitrarilyJumpableGenerator.class);
        }

        @Override // java.util.random.RandomGenerator.JumpableGenerator
        default void jump() {
            jump(jumpDistance());
        }

        default Stream<ArbitrarilyJumpableGenerator> jumps(final double distance) {
            return (Stream) Stream.generate(new Supplier() { // from class: java.util.random.RandomGenerator$ArbitrarilyJumpableGenerator$$ExternalSyntheticLambda0
                @Override // java.util.function.Supplier
                public final Object get() {
                    RandomGenerator.ArbitrarilyJumpableGenerator lambda$jumps$0;
                    lambda$jumps$0 = RandomGenerator.ArbitrarilyJumpableGenerator.this.lambda$jumps$0(distance);
                    return lambda$jumps$0;
                }
            }).sequential();
        }

        default Stream<ArbitrarilyJumpableGenerator> jumps(long streamSize, double distance) {
            return jumps(distance).limit(streamSize);
        }

        @Override // java.util.random.RandomGenerator.LeapableGenerator
        default void leap() {
            jump(leapDistance());
        }

        /* renamed from: copyAndJump, reason: merged with bridge method [inline-methods] */
        default ArbitrarilyJumpableGenerator lambda$jumps$0(double distance) {
            ArbitrarilyJumpableGenerator result = copy();
            jump(distance);
            return result;
        }
    }
}
