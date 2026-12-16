package jdk.random;

import java.util.concurrent.atomic.AtomicLong;
import java.util.random.RandomGenerator;
import jdk.internal.util.random.RandomSupport;

@RandomSupport.RandomGeneratorProperties(equidistribution = 1, group = "LXM", i = 128, j = 1, k = 128, name = "L128X128MixRandom")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class L128X128MixRandom extends RandomSupport.AbstractSplittableWithBrineGenerator {
    private static final long ML = -3024805186288043011L;
    private static final AtomicLong defaultGen = new AtomicLong(RandomSupport.initialSeed());
    private final long ah;
    private final long al;
    private long sh;
    private long sl;
    private long x0;
    private long x1;

    public L128X128MixRandom(long ah, long al, long sh, long sl, long x0, long x1) {
        this.ah = ah;
        this.al = al | 1;
        this.sh = sh;
        this.sl = sl;
        this.x0 = x0;
        this.x1 = x1;
        if ((x0 | x1) == 0) {
            long v = sh + RandomSupport.GOLDEN_RATIO_64;
            this.x0 = RandomSupport.mixStafford13(v);
            this.x1 = RandomSupport.mixStafford13(RandomSupport.GOLDEN_RATIO_64 + v);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public L128X128MixRandom(long r18) {
        /*
            r17 = this;
            r0 = 7640891576956012809(0x6a09e667f3bcc909, double:6.344059688352416E202)
            long r0 = r18 ^ r0
            r2 = r0
            long r5 = jdk.internal.util.random.RandomSupport.mixMurmur64(r0)
            r0 = -7046029254386353131(0x9e3779b97f4a7c15, double:-4.0765893351549374E-163)
            long r7 = r2 + r0
            r2 = r7
            long r7 = jdk.internal.util.random.RandomSupport.mixMurmur64(r7)
            long r13 = jdk.internal.util.random.RandomSupport.mixStafford13(r2)
            long r0 = r0 + r2
            long r15 = jdk.internal.util.random.RandomSupport.mixStafford13(r0)
            r9 = 0
            r11 = 1
            r4 = r17
            r4.<init>(r5, r7, r9, r11, r13, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jdk.random.L128X128MixRandom.<init>(long):void");
    }

    public L128X128MixRandom() {
        this(defaultGen.getAndAdd(RandomSupport.GOLDEN_RATIO_64));
    }

    public L128X128MixRandom(byte[] seed) {
        long[] data = RandomSupport.convertSeedBytesToLongs(seed, 6, 2);
        long ah = data[0];
        long al = data[1];
        long sh = data[2];
        long sl = data[3];
        long x0 = data[4];
        long x1 = data[5];
        this.ah = ah;
        this.al = al | 1;
        this.sh = sh;
        this.sl = sl;
        this.x0 = x0;
        this.x1 = x1;
    }

    @Override // jdk.internal.util.random.RandomSupport.AbstractSplittableWithBrineGenerator
    public RandomGenerator.SplittableGenerator split(RandomGenerator.SplittableGenerator source, long brine) {
        return new L128X128MixRandom(source.nextLong(), brine << 1, source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong());
    }

    @Override // java.util.random.RandomGenerator
    public long nextLong() {
        long result = RandomSupport.mixLea64(this.sh + this.x0);
        long u = this.sl * ML;
        this.sh = (this.sh * ML) + Math.multiplyHigh(ML, this.sl) + ((-1) & this.sl) + (ML & (this.sl >> 63)) + this.sl + this.ah;
        this.sl = this.al + u;
        if (Long.compareUnsigned(this.sl, u) < 0) {
            this.sh++;
        }
        long q0 = this.x0;
        long q1 = this.x1 ^ q0;
        long q02 = (Long.rotateLeft(q0, 24) ^ q1) ^ (q1 << 16);
        long q12 = Long.rotateLeft(q1, 37);
        this.x0 = q02;
        this.x1 = q12;
        return result;
    }
}
