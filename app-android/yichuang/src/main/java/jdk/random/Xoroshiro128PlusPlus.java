package jdk.random;

import java.util.concurrent.atomic.AtomicLong;
import java.util.random.RandomGenerator;
import jdk.internal.util.random.RandomSupport;

@RandomSupport.RandomGeneratorProperties(equidistribution = 1, group = Xoroshiro128PlusPlus.GROUP, i = 128, j = 1, k = 0, name = "Xoroshiro128PlusPlus")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class Xoroshiro128PlusPlus implements RandomGenerator.LeapableGenerator {
    private static final String GROUP = "Xoroshiro";
    private long x0;
    private long x1;
    private static final AtomicLong defaultGen = new AtomicLong(RandomSupport.initialSeed());
    private static final long[] JUMP_TABLE = {3159176899437800924L, 689838746718161413L};
    private static final long[] LEAP_TABLE = {3895567441539718553L, -7174682294107748637L};

    public Xoroshiro128PlusPlus(long x0, long x1) {
        this.x0 = x0;
        this.x1 = x1;
        if ((x0 | x1) == 0) {
            this.x0 = RandomSupport.GOLDEN_RATIO_64;
            this.x1 = RandomSupport.SILVER_RATIO_64;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Xoroshiro128PlusPlus(long r5) {
        /*
            r4 = this;
            r0 = 7640891576956012809(0x6a09e667f3bcc909, double:6.344059688352416E202)
            long r0 = r0 ^ r5
            r5 = r0
            long r0 = jdk.internal.util.random.RandomSupport.mixStafford13(r0)
            r2 = -7046029254386353131(0x9e3779b97f4a7c15, double:-4.0765893351549374E-163)
            long r2 = r2 + r5
            long r2 = jdk.internal.util.random.RandomSupport.mixStafford13(r2)
            r4.<init>(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jdk.random.Xoroshiro128PlusPlus.<init>(long):void");
    }

    public Xoroshiro128PlusPlus() {
        this(defaultGen.getAndAdd(RandomSupport.GOLDEN_RATIO_64));
    }

    public Xoroshiro128PlusPlus(byte[] seed) {
        long[] data = RandomSupport.convertSeedBytesToLongs(seed, 2, 2);
        long x0 = data[0];
        long x1 = data[1];
        this.x0 = x0;
        this.x1 = x1;
    }

    @Override // java.util.random.RandomGenerator.LeapableGenerator, java.util.random.RandomGenerator.JumpableGenerator
    public Xoroshiro128PlusPlus copy() {
        return new Xoroshiro128PlusPlus(this.x0, this.x1);
    }

    @Override // java.util.random.RandomGenerator
    public long nextLong() {
        long s0 = this.x0;
        long s1 = this.x1;
        long result = Long.rotateLeft(s0 + s1, 17) + s0;
        long s12 = s1 ^ s0;
        this.x0 = (Long.rotateLeft(s0, 49) ^ s12) ^ (s12 << 21);
        this.x1 = Long.rotateLeft(s12, 28);
        return result;
    }

    @Override // java.util.random.RandomGenerator.JumpableGenerator
    public double jumpDistance() {
        return 1.8446744073709552E19d;
    }

    @Override // java.util.random.RandomGenerator.LeapableGenerator
    public double leapDistance() {
        return 7.922816251426434E28d;
    }

    @Override // java.util.random.RandomGenerator.JumpableGenerator
    public void jump() {
        jumpAlgorithm(JUMP_TABLE);
    }

    @Override // java.util.random.RandomGenerator.LeapableGenerator
    public void leap() {
        jumpAlgorithm(LEAP_TABLE);
    }

    private void jumpAlgorithm(long[] table) {
        long s0 = 0;
        long s1 = 0;
        for (long j : table) {
            for (int b = 0; b < 64; b++) {
                if ((j & (1 << b)) != 0) {
                    s0 ^= this.x0;
                    s1 ^= this.x1;
                }
                nextLong();
            }
        }
        this.x0 = s0;
        this.x1 = s1;
    }
}
