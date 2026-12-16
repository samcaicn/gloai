package jdk.random;

import java.util.concurrent.atomic.AtomicLong;
import java.util.random.RandomGenerator;
import jdk.internal.util.random.RandomSupport;

@RandomSupport.RandomGeneratorProperties(equidistribution = 1, group = "LXM", i = 256, j = 1, k = 128, name = "L128X256MixRandom")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class L128X256MixRandom extends RandomSupport.AbstractSplittableWithBrineGenerator {
    private static final int EQUIDISTRIBUTION = 1;
    private static final long ML = -3024805186288043011L;
    private static final AtomicLong defaultGen = new AtomicLong(RandomSupport.initialSeed());
    private final long ah;
    private final long al;
    private long sh;
    private long sl;
    private long x0;
    private long x1;
    private long x2;
    private long x3;

    public L128X256MixRandom(long ah, long al, long sh, long sl, long x0, long x1, long x2, long x3) {
        this.ah = ah;
        this.al = al | 1;
        this.sh = sh;
        this.sl = sl;
        this.x0 = x0;
        this.x1 = x1;
        this.x2 = x2;
        this.x3 = x3;
        if ((x0 | x1 | x2 | x3) == 0) {
            long v = sh + RandomSupport.GOLDEN_RATIO_64;
            this.x0 = RandomSupport.mixStafford13(v);
            long v2 = v + RandomSupport.GOLDEN_RATIO_64;
            this.x1 = RandomSupport.mixStafford13(v2);
            long v3 = v2 + RandomSupport.GOLDEN_RATIO_64;
            this.x2 = RandomSupport.mixStafford13(v3);
            this.x3 = RandomSupport.mixStafford13(v3 + RandomSupport.GOLDEN_RATIO_64);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public L128X256MixRandom(long r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = 7640891576956012809(0x6a09e667f3bcc909, double:6.344059688352416E202)
            long r1 = r20 ^ r1
            r3 = r1
            long r1 = jdk.internal.util.random.RandomSupport.mixMurmur64(r1)
            r5 = -7046029254386353131(0x9e3779b97f4a7c15, double:-4.0765893351549374E-163)
            long r7 = r3 + r5
            r11 = r7
            long r3 = jdk.internal.util.random.RandomSupport.mixMurmur64(r7)
            long r9 = jdk.internal.util.random.RandomSupport.mixStafford13(r11)
            long r7 = r11 + r5
            r13 = r7
            long r11 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r13 + r5
            r17 = r7
            long r13 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r5 = r17 + r5
            long r15 = jdk.internal.util.random.RandomSupport.mixStafford13(r5)
            r5 = 0
            r7 = 1
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jdk.random.L128X256MixRandom.<init>(long):void");
    }

    public L128X256MixRandom() {
        this(defaultGen.getAndAdd(RandomSupport.GOLDEN_RATIO_64));
    }

    public L128X256MixRandom(byte[] seed) {
        long[] data = RandomSupport.convertSeedBytesToLongs(seed, 8, 4);
        long ah = data[0];
        long al = data[1];
        long sh = data[2];
        long sl = data[3];
        long x0 = data[4];
        long x1 = data[5];
        long x2 = data[6];
        long x22 = data[7];
        this.ah = ah;
        long ah2 = al | 1;
        this.al = ah2;
        this.sh = sh;
        this.sl = sl;
        this.x0 = x0;
        this.x1 = x1;
        this.x2 = x2;
        this.x3 = x22;
    }

    @Override // jdk.internal.util.random.RandomSupport.AbstractSplittableWithBrineGenerator
    public RandomGenerator.SplittableGenerator split(RandomGenerator.SplittableGenerator source, long brine) {
        return new L128X256MixRandom(source.nextLong(), brine << 1, source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong());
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
