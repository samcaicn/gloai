package jdk.random;

import java.util.concurrent.atomic.AtomicLong;
import java.util.random.RandomGenerator;
import jdk.internal.util.random.RandomSupport;

@RandomSupport.RandomGeneratorProperties(equidistribution = 1, group = "LXM", i = 64, j = 1, k = 32, name = "L32X64MixRandom")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class L32X64MixRandom extends RandomSupport.AbstractSplittableWithBrineGenerator {
    private static final int M = -1380669139;
    private static final AtomicLong defaultGen = new AtomicLong(RandomSupport.initialSeed());
    private final int a;
    private int s;
    private int x0;
    private int x1;

    public L32X64MixRandom(int a, int s, int x0, int x1) {
        this.a = a | 1;
        this.s = s;
        this.x0 = x0;
        this.x1 = x1;
        if ((x0 | x1) == 0) {
            int v = s - 1640531527;
            this.x0 = RandomSupport.mixMurmur32(v);
            this.x1 = RandomSupport.mixMurmur32(RandomSupport.GOLDEN_RATIO_32 + v);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public L32X64MixRandom(long r5) {
        /*
            r4 = this;
            r0 = 7640891576956012809(0x6a09e667f3bcc909, double:6.344059688352416E202)
            long r0 = r0 ^ r5
            r5 = r0
            r2 = 32
            long r0 = r0 >>> r2
            int r0 = (int) r0
            int r0 = jdk.internal.util.random.RandomSupport.mixMurmur32(r0)
            int r1 = (int) r5
            int r1 = jdk.internal.util.random.RandomSupport.mixLea32(r1)
            int r2 = (int) r5
            r3 = -1640531527(0xffffffff9e3779b9, float:-9.713111E-21)
            int r2 = r2 + r3
            int r2 = jdk.internal.util.random.RandomSupport.mixLea32(r2)
            r3 = 1
            r4.<init>(r0, r3, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jdk.random.L32X64MixRandom.<init>(long):void");
    }

    public L32X64MixRandom() {
        this(defaultGen.getAndAdd(RandomSupport.GOLDEN_RATIO_64));
    }

    public L32X64MixRandom(byte[] seed) {
        int[] data = RandomSupport.convertSeedBytesToInts(seed, 4, 2);
        int a = data[0];
        int s = data[1];
        int x0 = data[2];
        int x1 = data[3];
        this.a = a | 1;
        this.s = s;
        this.x0 = x0;
        this.x1 = x1;
    }

    @Override // jdk.internal.util.random.RandomSupport.AbstractSplittableWithBrineGenerator
    public RandomGenerator.SplittableGenerator split(RandomGenerator.SplittableGenerator source, long brine) {
        return new L32X64MixRandom(((int) brine) << 1, source.nextInt(), source.nextInt(), source.nextInt());
    }

    @Override // java.util.random.RandomGenerator
    public int nextInt() {
        int result = RandomSupport.mixLea32(this.s + this.x0);
        this.s = (this.s * M) + this.a;
        int q0 = this.x0;
        int q1 = this.x1 ^ q0;
        int q02 = (Integer.rotateLeft(q0, 26) ^ q1) ^ (q1 << 9);
        int q12 = Integer.rotateLeft(q1, 13);
        this.x0 = q02;
        this.x1 = q12;
        return result;
    }

    @Override // java.util.random.RandomGenerator
    public long nextLong() {
        return (nextInt() << 32) ^ nextInt();
    }
}
