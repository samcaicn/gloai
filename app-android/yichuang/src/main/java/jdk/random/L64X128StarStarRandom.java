package jdk.random;

import java.util.concurrent.atomic.AtomicLong;
import java.util.random.RandomGenerator;
import jdk.internal.util.random.RandomSupport;

@RandomSupport.RandomGeneratorProperties(equidistribution = 2, group = "LXM", i = 128, j = 1, k = 64, name = "L64X128StarStarRandom")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class L64X128StarStarRandom extends RandomSupport.AbstractSplittableWithBrineGenerator {
    private static final long M = -3372029247567499371L;
    private static final AtomicLong defaultGen = new AtomicLong(RandomSupport.initialSeed());
    private final long a;
    private long s;
    private long x0;
    private long x1;

    public L64X128StarStarRandom(long a, long s, long x0, long x1) {
        this.a = 1 | a;
        this.s = s;
        this.x0 = x0;
        this.x1 = x1;
        if ((x0 | x1) == 0) {
            long v = s + RandomSupport.GOLDEN_RATIO_64;
            this.x0 = RandomSupport.mixStafford13(v);
            this.x1 = RandomSupport.mixStafford13(RandomSupport.GOLDEN_RATIO_64 + v);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public L64X128StarStarRandom(long r12) {
        /*
            r11 = this;
            r0 = 7640891576956012809(0x6a09e667f3bcc909, double:6.344059688352416E202)
            long r0 = r0 ^ r12
            r12 = r0
            long r3 = jdk.internal.util.random.RandomSupport.mixMurmur64(r0)
            long r7 = jdk.internal.util.random.RandomSupport.mixStafford13(r12)
            r0 = -7046029254386353131(0x9e3779b97f4a7c15, double:-4.0765893351549374E-163)
            long r0 = r0 + r12
            long r9 = jdk.internal.util.random.RandomSupport.mixStafford13(r0)
            r5 = 1
            r2 = r11
            r2.<init>(r3, r5, r7, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jdk.random.L64X128StarStarRandom.<init>(long):void");
    }

    public L64X128StarStarRandom() {
        this(defaultGen.getAndAdd(RandomSupport.GOLDEN_RATIO_64));
    }

    public L64X128StarStarRandom(byte[] seed) {
        long[] data = RandomSupport.convertSeedBytesToLongs(seed, 4, 2);
        long a = data[0];
        long s = data[1];
        long x0 = data[2];
        long x1 = data[3];
        this.a = 1 | a;
        this.s = s;
        this.x0 = x0;
        this.x1 = x1;
    }

    @Override // jdk.internal.util.random.RandomSupport.AbstractSplittableWithBrineGenerator
    public RandomGenerator.SplittableGenerator split(RandomGenerator.SplittableGenerator source, long brine) {
        return new L64X128StarStarRandom(brine << 1, source.nextLong(), source.nextLong(), source.nextLong());
    }

    @Override // java.util.random.RandomGenerator
    public long nextLong() {
        long result = Long.rotateLeft((this.s + this.x0) * 5, 7) * 9;
        this.s = (this.s * M) + this.a;
        long q0 = this.x0;
        long q1 = this.x1 ^ q0;
        long q02 = (Long.rotateLeft(q0, 24) ^ q1) ^ (q1 << 16);
        long q12 = Long.rotateLeft(q1, 37);
        this.x0 = q02;
        this.x1 = q12;
        return result;
    }
}
