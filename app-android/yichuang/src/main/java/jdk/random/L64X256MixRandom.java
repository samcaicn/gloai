package jdk.random;

import java.util.concurrent.atomic.AtomicLong;
import java.util.random.RandomGenerator;
import jdk.internal.util.random.RandomSupport;

@RandomSupport.RandomGeneratorProperties(equidistribution = 4, group = "LXM", i = 256, j = 1, k = 64, name = "L64X256MixRandom")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class L64X256MixRandom extends RandomSupport.AbstractSplittableWithBrineGenerator {
    private static final long M = -3372029247567499371L;
    private static final AtomicLong defaultGen = new AtomicLong(RandomSupport.initialSeed());
    private final long a;
    private long s;
    private long x0;
    private long x1;
    private long x2;
    private long x3;

    public L64X256MixRandom(long a, long s, long x0, long x1, long x2, long x3) {
        this.a = a | 1;
        this.s = s;
        this.x0 = x0;
        this.x1 = x1;
        this.x2 = x2;
        this.x3 = x3;
        if ((x0 | x1 | x2 | x3) == 0) {
            long v = s + RandomSupport.GOLDEN_RATIO_64;
            this.x0 = RandomSupport.mixStafford13(v);
            long v2 = v + RandomSupport.GOLDEN_RATIO_64;
            this.x1 = RandomSupport.mixStafford13(v2);
            long v3 = v2 + RandomSupport.GOLDEN_RATIO_64;
            this.x2 = RandomSupport.mixStafford13(v3);
            this.x3 = RandomSupport.mixStafford13(RandomSupport.GOLDEN_RATIO_64 + v3);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public L64X256MixRandom(long r18) {
        /*
            r17 = this;
            r0 = 7640891576956012809(0x6a09e667f3bcc909, double:6.344059688352416E202)
            long r0 = r18 ^ r0
            r2 = r0
            long r5 = jdk.internal.util.random.RandomSupport.mixMurmur64(r0)
            long r9 = jdk.internal.util.random.RandomSupport.mixStafford13(r2)
            r0 = -7046029254386353131(0x9e3779b97f4a7c15, double:-4.0765893351549374E-163)
            long r7 = r2 + r0
            r2 = r7
            long r11 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r2 + r0
            r2 = r7
            long r13 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r0 = r0 + r2
            long r15 = jdk.internal.util.random.RandomSupport.mixStafford13(r0)
            r7 = 1
            r4 = r17
            r4.<init>(r5, r7, r9, r11, r13, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jdk.random.L64X256MixRandom.<init>(long):void");
    }

    public L64X256MixRandom() {
        this(defaultGen.getAndAdd(RandomSupport.GOLDEN_RATIO_64));
    }

    public L64X256MixRandom(byte[] seed) {
        long[] data = RandomSupport.convertSeedBytesToLongs(seed, 6, 4);
        long a = data[0];
        long s = data[1];
        long x0 = data[2];
        long x1 = data[3];
        long x2 = data[4];
        long x3 = data[5];
        this.a = a | 1;
        this.s = s;
        this.x0 = x0;
        this.x1 = x1;
        this.x2 = x2;
        this.x3 = x3;
    }

    @Override // jdk.internal.util.random.RandomSupport.AbstractSplittableWithBrineGenerator
    public RandomGenerator.SplittableGenerator split(RandomGenerator.SplittableGenerator source, long brine) {
        return new L64X256MixRandom(brine << 1, source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong());
    }

    @Override // java.util.random.RandomGenerator
    public long nextLong() {
        long result = RandomSupport.mixLea64(this.s + this.x0);
        this.s = (this.s * M) + this.a;
        long q0 = this.x0;
        long q1 = this.x1;
        long t = q1 << 17;
        long q2 = this.x2 ^ q0;
        long q3 = this.x3 ^ q1;
        long q02 = q0 ^ q3;
        long q32 = Long.rotateLeft(q3, 45);
        this.x0 = q02;
        this.x1 = q1 ^ q2;
        this.x2 = q2 ^ t;
        this.x3 = q32;
        return result;
    }
}
