package jdk.random;

import java.util.concurrent.atomic.AtomicLong;
import java.util.random.RandomGenerator;
import jdk.internal.util.random.RandomSupport;

@RandomSupport.RandomGeneratorProperties(equidistribution = 3, group = "Xoshiro", i = 256, j = 1, k = 0, name = "Xoshiro256PlusPlus")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class Xoshiro256PlusPlus implements RandomGenerator.LeapableGenerator {
    private static final AtomicLong DEFAULT_GEN = new AtomicLong(RandomSupport.initialSeed());
    private static final long[] JUMP_TABLE = {1733541517147835066L, -3051731464161248980L, -6244198995065845334L, 4155657270789760540L};
    private static final long[] LEAP_TABLE = {8566230491382795199L, -4251311993797857357L, 8606660816089834049L, 4111957640723818037L};
    private long x0;
    private long x1;
    private long x2;
    private long x3;

    public Xoshiro256PlusPlus(long x0, long x1, long x2, long x3) {
        this.x0 = x0;
        this.x1 = x1;
        this.x2 = x2;
        this.x3 = x3;
        if ((x0 | x1 | x2 | x3) == 0) {
            long x02 = x0 + RandomSupport.GOLDEN_RATIO_64;
            this.x0 = RandomSupport.mixStafford13(x02);
            long x03 = x02 + RandomSupport.GOLDEN_RATIO_64;
            this.x1 = x03;
            long x04 = x03 + RandomSupport.GOLDEN_RATIO_64;
            this.x2 = x04;
            this.x3 = RandomSupport.GOLDEN_RATIO_64 + x04;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Xoshiro256PlusPlus(long r12) {
        /*
            r11 = this;
            r0 = 7640891576956012809(0x6a09e667f3bcc909, double:6.344059688352416E202)
            long r0 = r0 ^ r12
            r12 = r0
            long r3 = jdk.internal.util.random.RandomSupport.mixStafford13(r0)
            r0 = -7046029254386353131(0x9e3779b97f4a7c15, double:-4.0765893351549374E-163)
            long r5 = r12 + r0
            r12 = r5
            long r5 = jdk.internal.util.random.RandomSupport.mixStafford13(r5)
            long r7 = r12 + r0
            r12 = r7
            long r7 = jdk.internal.util.random.RandomSupport.mixStafford13(r7)
            long r0 = r0 + r12
            long r9 = jdk.internal.util.random.RandomSupport.mixStafford13(r0)
            r2 = r11
            r2.<init>(r3, r5, r7, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jdk.random.Xoshiro256PlusPlus.<init>(long):void");
    }

    public Xoshiro256PlusPlus() {
        this(DEFAULT_GEN.getAndAdd(RandomSupport.GOLDEN_RATIO_64));
    }

    public Xoshiro256PlusPlus(byte[] seed) {
        long[] data = RandomSupport.convertSeedBytesToLongs(seed, 4, 4);
        long x0 = data[0];
        long x1 = data[1];
        long x2 = data[2];
        long x3 = data[3];
        this.x0 = x0;
        this.x1 = x1;
        this.x2 = x2;
        this.x3 = x3;
    }

    @Override // java.util.random.RandomGenerator.LeapableGenerator, java.util.random.RandomGenerator.JumpableGenerator
    public Xoshiro256PlusPlus copy() {
        return new Xoshiro256PlusPlus(this.x0, this.x1, this.x2, this.x3);
    }

    @Override // java.util.random.RandomGenerator
    public long nextLong() {
        long result = Long.rotateLeft(this.x0 + this.x3, 23) + this.x0;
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

    @Override // java.util.random.RandomGenerator.JumpableGenerator
    public double jumpDistance() {
        return 3.4028236692093846E38d;
    }

    @Override // java.util.random.RandomGenerator.LeapableGenerator
    public double leapDistance() {
        return 6.277101735386681E57d;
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
        long s2 = 0;
        long s3 = 0;
        for (long j : table) {
            for (int b = 0; b < 64; b++) {
                if ((j & (1 << b)) != 0) {
                    s0 ^= this.x0;
                    s1 ^= this.x1;
                    s2 ^= this.x2;
                    s3 ^= this.x3;
                }
                nextLong();
            }
        }
        this.x0 = s0;
        this.x1 = s1;
        this.x2 = s2;
        this.x3 = s3;
    }
}
