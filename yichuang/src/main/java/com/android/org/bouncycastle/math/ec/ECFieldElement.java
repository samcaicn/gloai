package com.android.org.bouncycastle.math.ec;

import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.BigIntegers;
import com.android.org.bouncycastle.util.Integers;
import java.math.BigInteger;
import java.util.Random;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class ECFieldElement implements ECConstants {

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public abstract class AbstractFp extends ECFieldElement {
    }

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public final class Fp extends AbstractFp {
        public final BigInteger q;
        public final BigInteger r;
        public final BigInteger x;

        public Fp(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            if (bigInteger3 != null && bigInteger3.signum() >= 0 && bigInteger3.compareTo(bigInteger) < 0) {
                this.q = bigInteger;
                this.r = bigInteger2;
                this.x = bigInteger3;
                return;
            }
            throw new IllegalArgumentException("x value invalid in Fp field element");
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement add(ECFieldElement eCFieldElement) {
            BigInteger bigInteger = this.q;
            BigInteger bigInteger2 = this.r;
            BigInteger add = this.x.add(eCFieldElement.toBigInteger());
            if (add.compareTo(this.q) >= 0) {
                add = add.subtract(this.q);
            }
            return new Fp(bigInteger, bigInteger2, add);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement addOne() {
            BigInteger add = this.x.add(ECConstants.ONE);
            if (add.compareTo(this.q) == 0) {
                add = ECConstants.ZERO;
            }
            return new Fp(this.q, this.r, add);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement divide(ECFieldElement eCFieldElement) {
            return new Fp(this.q, this.r, modMult(this.x, BigIntegers.modOddInverse(this.q, eCFieldElement.toBigInteger())));
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Fp)) {
                return false;
            }
            Fp fp = (Fp) obj;
            if (this.q.equals(fp.q) && this.x.equals(fp.x)) {
                return true;
            }
            return false;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final int getFieldSize() {
            return this.q.bitLength();
        }

        public final int hashCode() {
            return this.x.hashCode() ^ this.q.hashCode();
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement invert() {
            BigInteger bigInteger = this.q;
            return new Fp(bigInteger, this.r, BigIntegers.modOddInverse(bigInteger, this.x));
        }

        public final BigInteger modMult(BigInteger bigInteger, BigInteger bigInteger2) {
            return modReduce(bigInteger.multiply(bigInteger2));
        }

        public final BigInteger modReduce(BigInteger bigInteger) {
            boolean z;
            if (this.r != null) {
                if (bigInteger.signum() < 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    bigInteger = bigInteger.abs();
                }
                int bitLength = this.q.bitLength();
                boolean equals = this.r.equals(ECConstants.ONE);
                while (bigInteger.bitLength() > bitLength + 1) {
                    BigInteger shiftRight = bigInteger.shiftRight(bitLength);
                    BigInteger subtract = bigInteger.subtract(shiftRight.shiftLeft(bitLength));
                    if (!equals) {
                        shiftRight = shiftRight.multiply(this.r);
                    }
                    bigInteger = shiftRight.add(subtract);
                }
                while (bigInteger.compareTo(this.q) >= 0) {
                    bigInteger = bigInteger.subtract(this.q);
                }
                if (z && bigInteger.signum() != 0) {
                    return this.q.subtract(bigInteger);
                }
                return bigInteger;
            }
            return bigInteger.mod(this.q);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement multiply(ECFieldElement eCFieldElement) {
            return new Fp(this.q, this.r, modMult(this.x, eCFieldElement.toBigInteger()));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            BigInteger bigInteger = this.x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            BigInteger bigInteger4 = eCFieldElement3.toBigInteger();
            return new Fp(this.q, this.r, modReduce(bigInteger.multiply(bigInteger2).subtract(bigInteger3.multiply(bigInteger4))));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            BigInteger bigInteger = this.x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            BigInteger bigInteger4 = eCFieldElement3.toBigInteger();
            return new Fp(this.q, this.r, modReduce(bigInteger.multiply(bigInteger2).add(bigInteger3.multiply(bigInteger4))));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement negate() {
            if (this.x.signum() != 0) {
                BigInteger bigInteger = this.q;
                return new Fp(bigInteger, this.r, bigInteger.subtract(this.x));
            }
            return this;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement sqrt() {
            BigInteger bigInteger;
            if (isZero() || isOne()) {
                return this;
            }
            if (this.q.testBit(0)) {
                int i = 1;
                if (this.q.testBit(1)) {
                    BigInteger add = this.q.shiftRight(2).add(ECConstants.ONE);
                    BigInteger bigInteger2 = this.q;
                    Fp fp = new Fp(bigInteger2, this.r, this.x.modPow(add, bigInteger2));
                    if (!fp.square().equals(this)) {
                        return null;
                    }
                    return fp;
                }
                if (this.q.testBit(2)) {
                    BigInteger modPow = this.x.modPow(this.q.shiftRight(3), this.q);
                    BigInteger modMult = modMult(modPow, this.x);
                    if (modMult(modMult, modPow).equals(ECConstants.ONE)) {
                        Fp fp2 = new Fp(this.q, this.r, modMult);
                        if (!fp2.square().equals(this)) {
                            return null;
                        }
                        return fp2;
                    }
                    Fp fp3 = new Fp(this.q, this.r, modReduce(modMult.multiply(ECConstants.TWO.modPow(this.q.shiftRight(2), this.q))));
                    if (!fp3.square().equals(this)) {
                        return null;
                    }
                    return fp3;
                }
                BigInteger shiftRight = this.q.shiftRight(1);
                BigInteger modPow2 = this.x.modPow(shiftRight, this.q);
                BigInteger bigInteger3 = ECConstants.ONE;
                if (!modPow2.equals(bigInteger3)) {
                    return null;
                }
                BigInteger bigInteger4 = this.x;
                BigInteger shiftLeft = bigInteger4.shiftLeft(1);
                if (shiftLeft.compareTo(this.q) >= 0) {
                    shiftLeft = shiftLeft.subtract(this.q);
                }
                BigInteger shiftLeft2 = shiftLeft.shiftLeft(1);
                if (shiftLeft2.compareTo(this.q) >= 0) {
                    shiftLeft2 = shiftLeft2.subtract(this.q);
                }
                BigInteger add2 = shiftRight.add(bigInteger3);
                BigInteger subtract = this.q.subtract(bigInteger3);
                Random random = new Random();
                while (true) {
                    BigInteger bigInteger5 = new BigInteger(this.q.bitLength(), random);
                    if (bigInteger5.compareTo(this.q) < 0 && modReduce(bigInteger5.multiply(bigInteger5).subtract(shiftLeft2)).modPow(shiftRight, this.q).equals(subtract)) {
                        int bitLength = add2.bitLength();
                        int lowestSetBit = add2.getLowestSetBit();
                        BigInteger bigInteger6 = ECConstants.ONE;
                        int i2 = bitLength - i;
                        BigInteger bigInteger7 = bigInteger5;
                        BigInteger bigInteger8 = bigInteger6;
                        BigInteger bigInteger9 = ECConstants.TWO;
                        BigInteger bigInteger10 = bigInteger8;
                        while (i2 >= lowestSetBit + 1) {
                            bigInteger6 = modMult(bigInteger6, bigInteger10);
                            if (add2.testBit(i2)) {
                                BigInteger modMult2 = modMult(bigInteger6, bigInteger4);
                                bigInteger8 = modMult(bigInteger8, bigInteger7);
                                bigInteger9 = modReduce(bigInteger7.multiply(bigInteger9).subtract(bigInteger5.multiply(bigInteger6)));
                                bigInteger = shiftRight;
                                bigInteger7 = modReduce(bigInteger7.multiply(bigInteger7).subtract(modMult2.shiftLeft(1)));
                                bigInteger10 = modMult2;
                            } else {
                                bigInteger = shiftRight;
                                BigInteger modReduce = modReduce(bigInteger8.multiply(bigInteger9).subtract(bigInteger6));
                                BigInteger modReduce2 = modReduce(bigInteger7.multiply(bigInteger9).subtract(bigInteger5.multiply(bigInteger6)));
                                bigInteger9 = modReduce(bigInteger9.multiply(bigInteger9).subtract(bigInteger6.shiftLeft(1)));
                                bigInteger8 = modReduce;
                                bigInteger7 = modReduce2;
                                bigInteger10 = bigInteger6;
                            }
                            i2--;
                            shiftRight = bigInteger;
                        }
                        BigInteger bigInteger11 = shiftRight;
                        BigInteger modMult3 = modMult(bigInteger6, bigInteger10);
                        BigInteger modMult4 = modMult(modMult3, bigInteger4);
                        BigInteger modReduce3 = modReduce(bigInteger8.multiply(bigInteger9).subtract(modMult3));
                        BigInteger modReduce4 = modReduce(bigInteger7.multiply(bigInteger9).subtract(bigInteger5.multiply(modMult3)));
                        BigInteger modReduce5 = modReduce(modMult3.multiply(modMult4));
                        for (int i3 = 1; i3 <= lowestSetBit; i3++) {
                            modReduce3 = modMult(modReduce3, modReduce4);
                            modReduce4 = modReduce(modReduce4.multiply(modReduce4).subtract(modReduce5.shiftLeft(1)));
                            modReduce5 = modReduce(modReduce5.multiply(modReduce5));
                        }
                        BigInteger[] bigIntegerArr = new BigInteger[2];
                        if (modMult(modReduce4, modReduce4).equals(shiftLeft2)) {
                            BigInteger bigInteger12 = this.q;
                            BigInteger bigInteger13 = this.r;
                            if (modReduce4.testBit(0)) {
                                modReduce4 = this.q.subtract(modReduce4);
                            }
                            return new Fp(bigInteger12, bigInteger13, modReduce4.shiftRight(1));
                        }
                        if (!modReduce3.equals(ECConstants.ONE) && !modReduce3.equals(subtract)) {
                            return null;
                        }
                        i = 1;
                        shiftRight = bigInteger11;
                    }
                }
            } else {
                throw new RuntimeException("not done yet");
            }
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement square() {
            BigInteger bigInteger = this.q;
            BigInteger bigInteger2 = this.r;
            BigInteger bigInteger3 = this.x;
            return new Fp(bigInteger, bigInteger2, modMult(bigInteger3, bigInteger3));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            BigInteger bigInteger = this.x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            return new Fp(this.q, this.r, modReduce(bigInteger.multiply(bigInteger).add(bigInteger2.multiply(bigInteger3))));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement subtract(ECFieldElement eCFieldElement) {
            BigInteger bigInteger = this.q;
            BigInteger bigInteger2 = this.r;
            BigInteger subtract = this.x.subtract(eCFieldElement.toBigInteger());
            if (subtract.signum() < 0) {
                subtract = subtract.add(this.q);
            }
            return new Fp(bigInteger, bigInteger2, subtract);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final BigInteger toBigInteger() {
            return this.x;
        }
    }

    public abstract ECFieldElement add(ECFieldElement eCFieldElement);

    public abstract ECFieldElement addOne();

    public int bitLength() {
        return toBigInteger().bitLength();
    }

    public abstract ECFieldElement divide(ECFieldElement eCFieldElement);

    public final byte[] getEncoded() {
        int fieldSize = (getFieldSize() + 7) / 8;
        BigInteger bigInteger = toBigInteger();
        BigInteger bigInteger2 = BigIntegers.ZERO;
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length != fieldSize) {
            int i = 0;
            if (byteArray[0] == 0 && byteArray.length != 1) {
                i = 1;
            }
            int length = byteArray.length - i;
            if (length <= fieldSize) {
                byte[] bArr = new byte[fieldSize];
                System.arraycopy(byteArray, i, bArr, fieldSize - length, length);
                return bArr;
            }
            throw new IllegalArgumentException("standard length exceeded for value");
        }
        return byteArray;
    }

    public abstract int getFieldSize();

    public abstract ECFieldElement invert();

    public boolean isOne() {
        if (bitLength() == 1) {
            return true;
        }
        return false;
    }

    public boolean isZero() {
        if (toBigInteger().signum() == 0) {
            return true;
        }
        return false;
    }

    public abstract ECFieldElement multiply(ECFieldElement eCFieldElement);

    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiply(eCFieldElement).subtract(eCFieldElement2.multiply(eCFieldElement3));
    }

    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiply(eCFieldElement).add(eCFieldElement2.multiply(eCFieldElement3));
    }

    public abstract ECFieldElement negate();

    public abstract ECFieldElement sqrt();

    public abstract ECFieldElement square();

    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return square().add(eCFieldElement.multiply(eCFieldElement2));
    }

    public ECFieldElement squarePow(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this = this.square();
        }
        return this;
    }

    public abstract ECFieldElement subtract(ECFieldElement eCFieldElement);

    public boolean testBitZero() {
        return toBigInteger().testBit(0);
    }

    public abstract BigInteger toBigInteger();

    public final String toString() {
        return toBigInteger().toString(16);
    }

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public final class F2m extends ECFieldElement {
        public int[] ks;
        public int m;
        public int representation;
        public LongArray x;

        public F2m(int i, int[] iArr, LongArray longArray) {
            int i2;
            this.m = i;
            if (iArr.length == 1) {
                i2 = 2;
            } else {
                i2 = 3;
            }
            this.representation = i2;
            this.ks = iArr;
            this.x = longArray;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement add(ECFieldElement eCFieldElement) {
            LongArray longArray = (LongArray) this.x.clone();
            longArray.addShiftedByWords(((F2m) eCFieldElement).x);
            return new F2m(this.m, this.ks, longArray);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement addOne() {
            LongArray longArray;
            LongArray longArray2 = this.x;
            if (longArray2.m_ints.length == 0) {
                longArray = new LongArray(new long[]{1});
            } else {
                int max = Math.max(1, longArray2.getUsedLength());
                long[] jArr = new long[max];
                long[] jArr2 = longArray2.m_ints;
                System.arraycopy(jArr2, 0, jArr, 0, Math.min(jArr2.length, max));
                jArr[0] = 1 ^ jArr[0];
                longArray = new LongArray(jArr);
            }
            return new F2m(this.m, this.ks, longArray);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final int bitLength() {
            return this.x.degree();
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement divide(ECFieldElement eCFieldElement) {
            return multiply(eCFieldElement.invert());
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof F2m)) {
                return false;
            }
            F2m f2m = (F2m) obj;
            if (this.m == f2m.m && this.representation == f2m.representation && Arrays.areEqual(this.ks, f2m.ks) && this.x.equals(f2m.x)) {
                return true;
            }
            return false;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final int getFieldSize() {
            return this.m;
        }

        public final int hashCode() {
            return Arrays.hashCode(this.ks) ^ (this.x.hashCode() ^ this.m);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement invert() {
            int i;
            LongArray longArray = this.x;
            int degree = longArray.degree();
            if (degree != 0) {
                int i2 = this.m;
                int[] iArr = this.ks;
                int i3 = 1;
                if (degree != 1) {
                    LongArray longArray2 = (LongArray) longArray.clone();
                    int i4 = (i2 + 63) >>> 6;
                    LongArray longArray3 = new LongArray(i4);
                    long[] jArr = longArray3.m_ints;
                    LongArray.flipBit(jArr, i2);
                    int length = iArr.length;
                    while (true) {
                        length--;
                        if (length < 0) {
                            break;
                        }
                        LongArray.flipBit(jArr, iArr[length]);
                    }
                    int i5 = 0;
                    LongArray.flipBit(jArr, 0);
                    LongArray longArray4 = new LongArray(i4);
                    longArray4.m_ints[0] = 1;
                    LongArray longArray5 = new LongArray(i4);
                    int[] iArr2 = new int[2];
                    iArr2[0] = degree;
                    iArr2[1] = i2 + 1;
                    LongArray[] longArrayArr = {longArray2, longArray3};
                    int[] iArr3 = new int[2];
                    iArr3[0] = 1;
                    iArr3[1] = 0;
                    LongArray[] longArrayArr2 = {longArray4, longArray5};
                    int i6 = iArr2[1];
                    int i7 = i6 - iArr2[0];
                    while (true) {
                        if (i7 < 0) {
                            i7 = -i7;
                            iArr2[i3] = i6;
                            iArr3[i3] = i5;
                            i3 = 1 - i3;
                            i6 = iArr2[i3];
                            i5 = iArr3[i3];
                        }
                        i = 1 - i3;
                        longArrayArr[i3].addShiftedByBitsSafe(longArrayArr[i], iArr2[i], i7);
                        int degreeFrom = longArrayArr[i3].degreeFrom(i6);
                        if (degreeFrom == 0) {
                            break;
                        }
                        int i8 = iArr3[i];
                        longArrayArr2[i3].addShiftedByBitsSafe(longArrayArr2[i], i8, i7);
                        int i9 = i8 + i7;
                        if (i9 > i5) {
                            i5 = i9;
                        } else if (i9 == i5) {
                            i5 = longArrayArr2[i3].degreeFrom(i5);
                        }
                        i7 += degreeFrom - i6;
                        i6 = degreeFrom;
                    }
                    longArray = longArrayArr2[i];
                }
                return new F2m(i2, iArr, longArray);
            }
            throw new IllegalStateException();
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final boolean isOne() {
            return this.x.isOne();
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final boolean isZero() {
            return this.x.isZero();
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement multiply(ECFieldElement eCFieldElement) {
            int i;
            long[] jArr;
            int i2;
            int[] iArr;
            int i3;
            LongArray longArray = ((F2m) eCFieldElement).x;
            LongArray longArray2 = this.x;
            int degree = longArray2.degree();
            int i4 = this.m;
            int[] iArr2 = this.ks;
            if (degree != 0) {
                int degree2 = longArray.degree();
                if (degree2 != 0) {
                    if (degree > degree2) {
                        longArray2 = longArray;
                        longArray = longArray2;
                        degree2 = degree;
                        degree = degree2;
                    }
                    int i5 = (degree + 63) >>> 6;
                    int i6 = (degree2 + 63) >>> 6;
                    int i7 = ((degree + degree2) + 62) >>> 6;
                    if (i5 == 1) {
                        long j = longArray2.m_ints[0];
                        if (j != 1) {
                            long[] jArr2 = new long[i7];
                            LongArray.multiplyWord(j, longArray.m_ints, i6, jArr2);
                            longArray = new LongArray(jArr2, LongArray.reduceInPlace(jArr2, i7, i4, iArr2));
                        }
                    } else {
                        int i8 = (degree2 + 70) >>> 6;
                        int i9 = 16;
                        int[] iArr3 = new int[16];
                        int i10 = i8 << 4;
                        long[] jArr3 = new long[i10];
                        iArr3[1] = i8;
                        System.arraycopy(longArray.m_ints, 0, jArr3, i8, i6);
                        int i11 = 2;
                        int i12 = i8;
                        while (i11 < i9) {
                            i12 += i8;
                            iArr3[i11] = i12;
                            if ((i11 & 1) == 0) {
                                jArr = jArr3;
                                i2 = i10;
                                iArr = iArr3;
                                i3 = i9;
                                LongArray.shiftUp(jArr3, i12 >>> 1, jArr, i12, i8, 1);
                            } else {
                                jArr = jArr3;
                                i2 = i10;
                                iArr = iArr3;
                                i3 = i9;
                                int i13 = i12 - i8;
                                for (int i14 = 0; i14 < i8; i14++) {
                                    jArr[i12 + i14] = jArr[i8 + i14] ^ jArr[i13 + i14];
                                }
                            }
                            i11++;
                            i10 = i2;
                            i9 = i3;
                            jArr3 = jArr;
                            iArr3 = iArr;
                        }
                        long[] jArr4 = jArr3;
                        int i15 = i10;
                        int[] iArr4 = iArr3;
                        long[] jArr5 = new long[i15];
                        LongArray.shiftUp(jArr4, 0, jArr5, 0, i15, 4);
                        long[] jArr6 = longArray2.m_ints;
                        int i16 = i7 << 3;
                        long[] jArr7 = new long[i16];
                        int i17 = 0;
                        while (i17 < i5) {
                            long j2 = jArr6[i17];
                            int i18 = i17;
                            while (true) {
                                i = i17;
                                int i19 = iArr4[((int) j2) & 15];
                                int i20 = iArr4[((int) (j2 >>> 4)) & 15];
                                for (int i21 = 0; i21 < i8; i21++) {
                                    int i22 = i18 + i21;
                                    jArr7[i22] = jArr7[i22] ^ (jArr4[i19 + i21] ^ jArr5[i20 + i21]);
                                }
                                j2 >>>= 8;
                                if (j2 == 0) {
                                    break;
                                }
                                i18 += i7;
                                i17 = i;
                            }
                            i17 = i + 1;
                        }
                        while (true) {
                            i16 -= i7;
                            if (i16 == 0) {
                                break;
                            }
                            LongArray.addShiftedUp(jArr7, i16 - i7, jArr7, i16, i7, 8);
                        }
                        longArray2 = new LongArray(jArr7, LongArray.reduceInPlace(jArr7, i7, i4, iArr2));
                    }
                }
                return new F2m(i4, iArr2, longArray);
            }
            longArray = longArray2;
            return new F2m(i4, iArr2, longArray);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            return multiplyPlusProduct(eCFieldElement, eCFieldElement2, eCFieldElement3);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            LongArray longArray = ((F2m) eCFieldElement).x;
            LongArray longArray2 = ((F2m) eCFieldElement2).x;
            LongArray longArray3 = ((F2m) eCFieldElement3).x;
            LongArray longArray4 = this.x;
            int i = this.m;
            int[] iArr = this.ks;
            LongArray multiply = longArray4.multiply(longArray);
            LongArray multiply2 = longArray2.multiply(longArray3);
            if (multiply == longArray4 || multiply == longArray) {
                multiply = (LongArray) multiply.clone();
            }
            multiply.addShiftedByWords(multiply2);
            long[] jArr = multiply.m_ints;
            int reduceInPlace = LongArray.reduceInPlace(jArr, jArr.length, i, iArr);
            if (reduceInPlace < jArr.length) {
                long[] jArr2 = new long[reduceInPlace];
                multiply.m_ints = jArr2;
                System.arraycopy(jArr, 0, jArr2, 0, reduceInPlace);
            }
            return new F2m(i, iArr, multiply);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement sqrt() {
            LongArray longArray = this.x;
            if (!longArray.isZero() && !longArray.isOne()) {
                return squarePow(this.m - 1);
            }
            return this;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement square() {
            LongArray longArray = this.x;
            int usedLength = longArray.getUsedLength();
            int i = this.m;
            int[] iArr = this.ks;
            if (usedLength != 0) {
                int i2 = usedLength << 1;
                long[] jArr = new long[i2];
                int i3 = 0;
                while (i3 < i2) {
                    long j = longArray.m_ints[i3 >>> 1];
                    int i4 = i3 + 1;
                    jArr[i3] = LongArray.interleave2_32to64((int) j);
                    i3 += 2;
                    jArr[i4] = LongArray.interleave2_32to64((int) (j >>> 32));
                }
                longArray = new LongArray(jArr, LongArray.reduceInPlace(jArr, i2, i, iArr));
            }
            return new F2m(i, iArr, longArray);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            LongArray longArray;
            LongArray longArray2 = ((F2m) eCFieldElement).x;
            LongArray longArray3 = ((F2m) eCFieldElement2).x;
            LongArray longArray4 = this.x;
            int usedLength = longArray4.getUsedLength();
            if (usedLength == 0) {
                longArray = longArray4;
            } else {
                int i = usedLength << 1;
                long[] jArr = new long[i];
                int i2 = 0;
                while (i2 < i) {
                    long j = longArray4.m_ints[i2 >>> 1];
                    int i3 = i2 + 1;
                    jArr[i2] = LongArray.interleave2_32to64((int) j);
                    i2 += 2;
                    jArr[i3] = LongArray.interleave2_32to64((int) (j >>> 32));
                }
                longArray = new LongArray(jArr, i);
            }
            int i4 = this.m;
            int[] iArr = this.ks;
            LongArray multiply = longArray2.multiply(longArray3);
            if (longArray == longArray4) {
                longArray = (LongArray) longArray.clone();
            }
            longArray.addShiftedByWords(multiply);
            long[] jArr2 = longArray.m_ints;
            int reduceInPlace = LongArray.reduceInPlace(jArr2, jArr2.length, i4, iArr);
            if (reduceInPlace < jArr2.length) {
                long[] jArr3 = new long[reduceInPlace];
                longArray.m_ints = jArr3;
                System.arraycopy(jArr2, 0, jArr3, 0, reduceInPlace);
            }
            return new F2m(i4, iArr, longArray);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement squarePow(int i) {
            if (i >= 1) {
                LongArray longArray = this.x;
                int usedLength = longArray.getUsedLength();
                int i2 = this.m;
                int[] iArr = this.ks;
                if (usedLength != 0) {
                    int i3 = ((i2 + 63) >>> 6) << 1;
                    long[] jArr = new long[i3];
                    System.arraycopy(longArray.m_ints, 0, jArr, 0, usedLength);
                    while (true) {
                        i--;
                        if (i < 0) {
                            break;
                        }
                        int i4 = usedLength << 1;
                        while (true) {
                            usedLength--;
                            if (usedLength >= 0) {
                                long j = jArr[usedLength];
                                jArr[i4 - 1] = LongArray.interleave2_32to64((int) (j >>> 32));
                                i4 -= 2;
                                jArr[i4] = LongArray.interleave2_32to64((int) j);
                            }
                        }
                        usedLength = LongArray.reduceInPlace(jArr, i3, i2, iArr);
                    }
                    longArray = new LongArray(jArr, usedLength);
                }
                return new F2m(i2, iArr, longArray);
            }
            return this;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement subtract(ECFieldElement eCFieldElement) {
            return add(eCFieldElement);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final boolean testBitZero() {
            long[] jArr = this.x.m_ints;
            if (jArr.length <= 0 || (jArr[0] & 1) == 0) {
                return false;
            }
            return true;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final BigInteger toBigInteger() {
            LongArray longArray = this.x;
            int usedLength = longArray.getUsedLength();
            if (usedLength == 0) {
                return ECConstants.ZERO;
            }
            int i = usedLength - 1;
            long j = longArray.m_ints[i];
            byte[] bArr = new byte[8];
            int i2 = 0;
            boolean z = false;
            for (int i3 = 7; i3 >= 0; i3--) {
                byte b = (byte) (j >>> (i3 * 8));
                if (z || b != 0) {
                    bArr[i2] = b;
                    i2++;
                    z = true;
                }
            }
            byte[] bArr2 = new byte[(i * 8) + i2];
            for (int i4 = 0; i4 < i2; i4++) {
                bArr2[i4] = bArr[i4];
            }
            for (int i5 = usedLength - 2; i5 >= 0; i5--) {
                long j2 = longArray.m_ints[i5];
                int i6 = 7;
                while (i6 >= 0) {
                    bArr2[i2] = (byte) (j2 >>> (i6 * 8));
                    i6--;
                    i2++;
                }
            }
            return new BigInteger(1, bArr2);
        }

        public final int trace() {
            int i = this.m;
            int numberOfLeadingZeros = 31 - Integers.numberOfLeadingZeros(i);
            ECFieldElement eCFieldElement = this;
            int i2 = 1;
            while (numberOfLeadingZeros > 0) {
                eCFieldElement = eCFieldElement.squarePow(i2).add(eCFieldElement);
                numberOfLeadingZeros--;
                i2 = i >>> numberOfLeadingZeros;
                if ((i2 & 1) != 0) {
                    eCFieldElement = eCFieldElement.square().add(this);
                }
            }
            if (eCFieldElement.isZero()) {
                return 0;
            }
            if (eCFieldElement.isOne()) {
                return 1;
            }
            throw new IllegalStateException("Internal error in trace calculation");
        }

        @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
        public final ECFieldElement negate() {
            return this;
        }
    }
}
