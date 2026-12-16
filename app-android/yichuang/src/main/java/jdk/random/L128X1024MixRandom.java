package jdk.random;

import java.util.concurrent.atomic.AtomicLong;
import java.util.random.RandomGenerator;
import jdk.internal.util.random.RandomSupport;

@RandomSupport.RandomGeneratorProperties(equidistribution = 1, group = "LXM", i = 1024, j = 1, k = 128, name = "L128X1024MixRandom")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class L128X1024MixRandom extends RandomSupport.AbstractSplittableWithBrineGenerator {
    private static final long ML = -3024805186288043011L;
    private static final int N = 16;
    private static final AtomicLong defaultGen = new AtomicLong(RandomSupport.initialSeed());
    private final long ah;
    private final long al;
    private int p;
    private long sh;
    private long sl;
    private final long[] x;

    public L128X1024MixRandom(long ah, long al, long sh, long sl, long x0, long x1, long x2, long x3, long x4, long x5, long x6, long x7, long x8, long x9, long x10, long x11, long x12, long x13, long x14, long x15) {
        this.p = 15;
        this.ah = ah;
        this.al = al | 1;
        this.sh = sh;
        this.sl = sl;
        this.x = new long[16];
        this.x[0] = x0;
        this.x[1] = x1;
        this.x[2] = x2;
        this.x[3] = x3;
        this.x[4] = x4;
        this.x[5] = x5;
        this.x[6] = x6;
        this.x[7] = x7;
        this.x[8] = x8;
        this.x[9] = x9;
        this.x[10] = x10;
        this.x[11] = x11;
        this.x[12] = x12;
        this.x[13] = x13;
        this.x[14] = x14;
        this.x[15] = x15;
        if ((x0 | x1 | x2 | x3 | x4 | x5 | x6 | x7 | x8 | x9 | x10 | x11 | x12 | x13 | x14 | x15) == 0) {
            long v = sh;
            for (int j = 0; j < 16; j++) {
                long[] jArr = this.x;
                long j2 = RandomSupport.GOLDEN_RATIO_64 + v;
                v = j2;
                jArr[j] = RandomSupport.mixStafford13(j2);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public L128X1024MixRandom(long r44) {
        /*
            r43 = this;
            r0 = r43
            r1 = 7640891576956012809(0x6a09e667f3bcc909, double:6.344059688352416E202)
            long r1 = r44 ^ r1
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
            r15 = r7
            long r13 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r15 + r5
            r17 = r7
            long r15 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r17 + r5
            r19 = r7
            long r17 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r19 + r5
            r21 = r7
            long r19 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r21 + r5
            r23 = r7
            long r21 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r23 + r5
            r25 = r7
            long r23 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r25 + r5
            r27 = r7
            long r25 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r27 + r5
            r29 = r7
            long r27 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r29 + r5
            r31 = r7
            long r29 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r31 + r5
            r33 = r7
            long r31 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r33 + r5
            r35 = r7
            long r33 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r35 + r5
            r37 = r7
            long r35 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r7 = r37 + r5
            r41 = r7
            long r37 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r5 = r41 + r5
            long r39 = jdk.internal.util.random.RandomSupport.mixStafford13(r5)
            r5 = 0
            r7 = 1
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jdk.random.L128X1024MixRandom.<init>(long):void");
    }

    public L128X1024MixRandom() {
        this(defaultGen.getAndAdd(RandomSupport.GOLDEN_RATIO_64));
    }

    public L128X1024MixRandom(byte[] seed) {
        this.p = 15;
        long[] data = RandomSupport.convertSeedBytesToLongs(seed, 20, 16);
        long ah = data[0];
        long al = data[1];
        long sh = data[2];
        long sl = data[3];
        this.ah = ah;
        this.al = 1 | al;
        this.sh = sh;
        this.sl = sl;
        this.x = new long[16];
        for (int j = 0; j < 16; j++) {
            this.x[j] = data[j + 4];
        }
    }

    @Override // jdk.internal.util.random.RandomSupport.AbstractSplittableWithBrineGenerator
    public RandomGenerator.SplittableGenerator split(RandomGenerator.SplittableGenerator source, long brine) {
        return new L128X1024MixRandom(source.nextLong(), brine << 1, source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong(), source.nextLong());
    }

    @Override // java.util.random.RandomGenerator
    public long nextLong() {
        int q = this.p;
        long[] jArr = this.x;
        int i = (this.p + 1) & 15;
        this.p = i;
        long s0 = jArr[i];
        long s15 = this.x[q];
        long result = RandomSupport.mixLea64(this.sh + s0);
        long u = this.sl * ML;
        this.sh = (this.sh * ML) + Math.multiplyHigh(ML, this.sl) + (this.sl & (-1)) + ((this.sl >> 63) & ML) + this.sl + this.ah;
        this.sl = this.al + u;
        if (Long.compareUnsigned(this.sl, u) < 0) {
            this.sh++;
        }
        long s152 = s15 ^ s0;
        this.x[q] = (Long.rotateLeft(s0, 25) ^ s152) ^ (s152 << 27);
        this.x[this.p] = Long.rotateLeft(s152, 36);
        return result;
    }
}
