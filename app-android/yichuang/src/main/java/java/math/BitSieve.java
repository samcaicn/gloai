package java.math;

import java.util.Random;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class BitSieve {
    private static BitSieve smallSieve = new BitSieve();
    private long[] bits;
    private int length;

    private BitSieve() {
        this.length = 9600;
        this.bits = new long[unitIndex(this.length - 1) + 1];
        set(0);
        int nextIndex = 1;
        int nextPrime = 3;
        do {
            sieveSingle(this.length, nextIndex + nextPrime, nextPrime);
            nextIndex = sieveSearch(this.length, nextIndex + 1);
            nextPrime = (nextIndex * 2) + 1;
            if (nextIndex <= 0) {
                return;
            }
        } while (nextPrime < this.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BitSieve(BigInteger base, int searchLen) {
        this.bits = new long[unitIndex(searchLen - 1) + 1];
        this.length = searchLen;
        int step = smallSieve.sieveSearch(smallSieve.length, 0);
        int convertedStep = (step * 2) + 1;
        MutableBigInteger b = new MutableBigInteger(base);
        MutableBigInteger q = new MutableBigInteger();
        do {
            int start = convertedStep - b.divideOneWord(convertedStep, q);
            sieveSingle(searchLen, ((start % 2 == 0 ? start + convertedStep : start) - 1) / 2, convertedStep);
            step = smallSieve.sieveSearch(smallSieve.length, step + 1);
            convertedStep = (step * 2) + 1;
        } while (step > 0);
    }

    private static int unitIndex(int bitIndex) {
        return bitIndex >>> 6;
    }

    private static long bit(int bitIndex) {
        return 1 << (bitIndex & 63);
    }

    private boolean get(int bitIndex) {
        int unitIndex = unitIndex(bitIndex);
        return (this.bits[unitIndex] & bit(bitIndex)) != 0;
    }

    private void set(int bitIndex) {
        int unitIndex = unitIndex(bitIndex);
        long[] jArr = this.bits;
        jArr[unitIndex] = jArr[unitIndex] | bit(bitIndex);
    }

    private int sieveSearch(int limit, int start) {
        if (start >= limit) {
            return -1;
        }
        int index = start;
        while (get(index)) {
            index++;
            if (index >= limit - 1) {
                return -1;
            }
        }
        return index;
    }

    private void sieveSingle(int limit, int start, int step) {
        while (start < limit) {
            set(start);
            start += step;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BigInteger retrieve(BigInteger initValue, int certainty, Random random) {
        int offset = 1;
        for (int i = 0; i < this.bits.length; i++) {
            long nextLong = ~this.bits[i];
            for (int j = 0; j < 64; j++) {
                if ((nextLong & 1) == 1) {
                    BigInteger candidate = initValue.add(BigInteger.valueOf(offset));
                    if (candidate.primeToCertainty(certainty, random)) {
                        return candidate;
                    }
                }
                nextLong >>>= 1;
                offset += 2;
            }
        }
        return null;
    }
}
