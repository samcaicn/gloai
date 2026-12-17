package com.android.org.bouncycastle.math.ec;

import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.math.ec.endo.ECEndomorphism;
import com.android.org.bouncycastle.math.ec.endo.GLVTypeBEndomorphism;
import com.android.org.bouncycastle.math.field.FiniteField;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.util.BigIntegers;
import com.android.org.bouncycastle.util.Integers;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Hashtable;
import java.util.Random;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class ECCurve {
    public static final int COORD_AFFINE = 0;
    public static final int COORD_HOMOGENEOUS = 1;
    public static final int COORD_JACOBIAN = 2;
    public static final int COORD_JACOBIAN_CHUDNOVSKY = 3;
    public static final int COORD_JACOBIAN_MODIFIED = 4;
    public static final int COORD_LAMBDA_AFFINE = 5;
    public static final int COORD_LAMBDA_PROJECTIVE = 6;
    public static final int COORD_SKEWED = 7;
    public ECFieldElement a;
    public ECFieldElement b;
    public BigInteger cofactor;
    public final FiniteField field;
    public BigInteger order;
    public int coord = 0;
    public ECEndomorphism endomorphism = null;
    public ECMultiplier multiplier = null;

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public abstract class AbstractFp extends ECCurve {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public AbstractFp(java.math.BigInteger r4) {
            /*
                r3 = this;
                com.android.org.bouncycastle.math.field.PrimeField r0 = com.android.org.bouncycastle.math.field.FiniteFields.GF_2
                int r0 = r4.bitLength()
                int r1 = r4.signum()
                if (r1 <= 0) goto L2b
                r1 = 2
                if (r0 < r1) goto L2b
                r2 = 3
                if (r0 >= r2) goto L21
                int r0 = r4.intValue()
                if (r0 == r1) goto L1e
                if (r0 == r2) goto L1b
                goto L21
            L1b:
                com.android.org.bouncycastle.math.field.PrimeField r4 = com.android.org.bouncycastle.math.field.FiniteFields.GF_3
                goto L27
            L1e:
                com.android.org.bouncycastle.math.field.PrimeField r4 = com.android.org.bouncycastle.math.field.FiniteFields.GF_2
                goto L27
            L21:
                com.android.org.bouncycastle.math.field.PrimeField r0 = new com.android.org.bouncycastle.math.field.PrimeField
                r0.<init>(r4)
                r4 = r0
            L27:
                r3.<init>(r4)
                return
            L2b:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "'characteristic' must be >= 2"
                r3.<init>(r4)
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.math.ec.ECCurve.AbstractFp.<init>(java.math.BigInteger):void");
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECPoint decompressPoint(int i, BigInteger bigInteger) {
            ECFieldElement fromBigInteger = fromBigInteger(bigInteger);
            ECFieldElement sqrt = fromBigInteger.square().add(this.a).multiply(fromBigInteger).add(this.b).sqrt();
            if (sqrt != null) {
                boolean testBitZero = sqrt.testBitZero();
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                if (testBitZero != z) {
                    sqrt = sqrt.negate();
                }
                return createRawPoint(fromBigInteger, sqrt);
            }
            throw new IllegalArgumentException("Invalid point compression");
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public boolean isValidFieldElement(BigInteger bigInteger) {
            if (bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(getField().getCharacteristic()) < 0) {
                return true;
            }
            return false;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public ECFieldElement randomFieldElement(SecureRandom secureRandom) {
            BigInteger createRandomBigInteger;
            BigInteger createRandomBigInteger2;
            BigInteger characteristic = getField().getCharacteristic();
            do {
                createRandomBigInteger = BigIntegers.createRandomBigInteger(characteristic.bitLength(), secureRandom);
            } while (createRandomBigInteger.compareTo(characteristic) >= 0);
            ECFieldElement fromBigInteger = fromBigInteger(createRandomBigInteger);
            do {
                createRandomBigInteger2 = BigIntegers.createRandomBigInteger(characteristic.bitLength(), secureRandom);
            } while (createRandomBigInteger2.compareTo(characteristic) >= 0);
            return fromBigInteger.multiply(fromBigInteger(createRandomBigInteger2));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public ECFieldElement randomFieldElementMult(SecureRandom secureRandom) {
            BigInteger createRandomBigInteger;
            BigInteger characteristic = getField().getCharacteristic();
            while (true) {
                createRandomBigInteger = BigIntegers.createRandomBigInteger(characteristic.bitLength(), secureRandom);
                if (createRandomBigInteger.signum() > 0 && createRandomBigInteger.compareTo(characteristic) < 0) {
                    break;
                }
            }
            ECFieldElement fromBigInteger = fromBigInteger(createRandomBigInteger);
            while (true) {
                BigInteger createRandomBigInteger2 = BigIntegers.createRandomBigInteger(characteristic.bitLength(), secureRandom);
                if (createRandomBigInteger2.signum() > 0 && createRandomBigInteger2.compareTo(characteristic) < 0) {
                    return fromBigInteger.multiply(fromBigInteger(createRandomBigInteger2));
                }
            }
        }
    }

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public class Config {
        public int coord;
        public ECEndomorphism endomorphism;
        public ECMultiplier multiplier;

        public Config(int i, ECEndomorphism eCEndomorphism, ECMultiplier eCMultiplier) {
            this.coord = i;
            this.endomorphism = eCEndomorphism;
            this.multiplier = eCMultiplier;
        }

        public ECCurve create() {
            if (ECCurve.this.supportsCoordinateSystem(this.coord)) {
                ECCurve cloneCurve = ECCurve.this.cloneCurve();
                if (cloneCurve != ECCurve.this) {
                    synchronized (cloneCurve) {
                        cloneCurve.coord = this.coord;
                        cloneCurve.endomorphism = this.endomorphism;
                        cloneCurve.multiplier = this.multiplier;
                    }
                    return cloneCurve;
                }
                throw new IllegalStateException("implementation returned current curve");
            }
            throw new IllegalStateException("unsupported coordinate system");
        }

        public Config setCoordinateSystem(int i) {
            this.coord = i;
            return this;
        }

        public Config setEndomorphism(ECEndomorphism eCEndomorphism) {
            this.endomorphism = eCEndomorphism;
            return this;
        }

        public Config setMultiplier(ECMultiplier eCMultiplier) {
            this.multiplier = eCMultiplier;
            return this;
        }
    }

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public class Fp extends AbstractFp {
        public ECPoint.Fp infinity;
        public BigInteger q;
        public BigInteger r;

        public Fp(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            this(bigInteger, bigInteger2, bigInteger3, null, null);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.android.org.bouncycastle.math.ec.ECCurve, com.android.org.bouncycastle.math.ec.ECCurve$AbstractFp, com.android.org.bouncycastle.math.ec.ECCurve$Fp] */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.android.org.bouncycastle.math.ec.ECPoint, com.android.org.bouncycastle.math.ec.ECPoint$Fp] */
        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECCurve cloneCurve() {
            BigInteger bigInteger = this.q;
            BigInteger bigInteger2 = this.r;
            ECFieldElement eCFieldElement = this.a;
            ECFieldElement eCFieldElement2 = this.b;
            BigInteger bigInteger3 = this.order;
            BigInteger bigInteger4 = this.cofactor;
            var abstractFp = new AbstractFp(bigInteger);
            abstractFp.q = bigInteger;
            abstractFp.r = bigInteger2;
            abstractFp.infinity = new ECPoint(abstractFp, null, null);
            abstractFp.a = eCFieldElement;
            abstractFp.b = eCFieldElement2;
            abstractFp.order = bigInteger3;
            abstractFp.cofactor = bigInteger4;
            abstractFp.coord = 4;
            return abstractFp;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            return new ECPoint(this, eCFieldElement, eCFieldElement2);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public ECFieldElement fromBigInteger(BigInteger bigInteger) {
            return new ECFieldElement.Fp(this.q, this.r, bigInteger);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public int getFieldSize() {
            return this.q.bitLength();
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public ECPoint getInfinity() {
            return this.infinity;
        }

        public BigInteger getQ() {
            return this.q;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public ECPoint importPoint(ECPoint eCPoint) {
            int coordinateSystem;
            if (this != eCPoint.getCurve() && getCoordinateSystem() == 2 && !eCPoint.isInfinity() && ((coordinateSystem = eCPoint.getCurve().getCoordinateSystem()) == 2 || coordinateSystem == 3 || coordinateSystem == 4)) {
                return new ECPoint(this, fromBigInteger(eCPoint.x.toBigInteger()), fromBigInteger(eCPoint.y.toBigInteger()), new ECFieldElement[]{fromBigInteger(eCPoint.zs[0].toBigInteger())});
            }
            return super.importPoint(eCPoint);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public boolean supportsCoordinateSystem(int i) {
            if (i == 0 || i == 1 || i == 2 || i == 4) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Type inference failed for: r8v3, types: [com.android.org.bouncycastle.math.ec.ECPoint, com.android.org.bouncycastle.math.ec.ECPoint$Fp] */
        public Fp(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
            super(bigInteger);
            this.q = bigInteger;
            int bitLength = bigInteger.bitLength();
            this.r = (bitLength < 96 || bigInteger.shiftRight(bitLength + (-64)).longValue() != -1) ? null : ECConstants.ONE.shiftLeft(bitLength).subtract(bigInteger);
            this.infinity = new ECPoint(this, null, null);
            this.a = fromBigInteger(bigInteger2);
            this.b = fromBigInteger(bigInteger3);
            this.order = bigInteger4;
            this.cofactor = bigInteger5;
            this.coord = 4;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr) {
            return new ECPoint(this, eCFieldElement, eCFieldElement2, eCFieldElementArr);
        }
    }

    public ECCurve(FiniteField finiteField) {
        this.field = finiteField;
    }

    public static int[] getAllCoordinateSystems() {
        return new int[]{0, 1, 2, 3, 4, 5, 6, 7};
    }

    public abstract ECCurve cloneCurve();

    public synchronized Config configure() {
        return new Config(this.coord, this.endomorphism, this.multiplier);
    }

    public ECLookupTable createCacheSafeLookupTable(ECPoint[] eCPointArr, int i, final int i2) {
        int i3;
        final int fieldSize = (getFieldSize() + 7) >>> 3;
        final byte[] bArr = new byte[i2 * fieldSize * 2];
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            ECPoint eCPoint = eCPointArr[i + i5];
            byte[] byteArray = eCPoint.getRawXCoord().toBigInteger().toByteArray();
            byte[] byteArray2 = eCPoint.getRawYCoord().toBigInteger().toByteArray();
            int i6 = 1;
            if (byteArray.length > fieldSize) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            int length = byteArray.length - i3;
            if (byteArray2.length <= fieldSize) {
                i6 = 0;
            }
            int length2 = byteArray2.length - i6;
            int i7 = i4 + fieldSize;
            System.arraycopy(byteArray, i3, bArr, i7 - length, length);
            i4 = i7 + fieldSize;
            System.arraycopy(byteArray2, i6, bArr, i4 - length2, length2);
        }
        return new AbstractECLookupTable() { // from class: com.android.org.bouncycastle.math.ec.ECCurve.1
            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final int getSize() {
                return i2;
            }

            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final ECPoint lookup(int i8) {
                int i9 = fieldSize;
                byte[] bArr2 = new byte[i9];
                byte[] bArr3 = new byte[i9];
                int i10 = 0;
                for (int i11 = 0; i11 < i2; i11++) {
                    int i12 = ((i11 ^ i8) - 1) >> 31;
                    for (int i13 = 0; i13 < i9; i13++) {
                        byte b = bArr2[i13];
                        byte[] bArr4 = bArr;
                        bArr2[i13] = (byte) (b ^ (bArr4[i10 + i13] & i12));
                        bArr3[i13] = (byte) (bArr3[i13] ^ (bArr4[(i10 + i9) + i13] & i12));
                    }
                    i10 += i9 * 2;
                }
                BigInteger bigInteger = new BigInteger(1, bArr2);
                ECCurve eCCurve = ECCurve.this;
                return eCCurve.createRawPoint(eCCurve.fromBigInteger(bigInteger), eCCurve.fromBigInteger(new BigInteger(1, bArr3)));
            }

            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final ECPoint lookupVar(int i8) {
                int i9 = fieldSize;
                byte[] bArr2 = new byte[i9];
                byte[] bArr3 = new byte[i9];
                int i10 = i8 * i9 * 2;
                for (int i11 = 0; i11 < i9; i11++) {
                    byte[] bArr4 = bArr;
                    bArr2[i11] = bArr4[i10 + i11];
                    bArr3[i11] = bArr4[i10 + i9 + i11];
                }
                BigInteger bigInteger = new BigInteger(1, bArr2);
                ECCurve eCCurve = ECCurve.this;
                return eCCurve.createRawPoint(eCCurve.fromBigInteger(bigInteger), eCCurve.fromBigInteger(new BigInteger(1, bArr3)));
            }
        };
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.android.org.bouncycastle.math.ec.AbstractECMultiplier, java.lang.Object] */
    public AbstractECMultiplier createDefaultMultiplier() {
        ECEndomorphism eCEndomorphism = this.endomorphism;
        if (eCEndomorphism instanceof GLVTypeBEndomorphism) {
            return new GLVMultiplier(this, (GLVTypeBEndomorphism) eCEndomorphism);
        }
        return new Object();
    }

    public ECPoint createPoint(BigInteger bigInteger, BigInteger bigInteger2) {
        return createRawPoint(fromBigInteger(bigInteger), fromBigInteger(bigInteger2));
    }

    public abstract ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2);

    public abstract ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr);

    public ECPoint decodePoint(byte[] bArr) {
        ECPoint infinity;
        int fieldSize = (getFieldSize() + 7) / 8;
        boolean z = false;
        byte b = bArr[0];
        if (b != 0) {
            if (b != 2 && b != 3) {
                if (b != 4) {
                    if (b != 6 && b != 7) {
                        throw new IllegalArgumentException("Invalid point encoding 0x" + Integer.toString(b, 16));
                    }
                    if (bArr.length == (fieldSize * 2) + 1) {
                        BigInteger fromUnsignedByteArray = BigIntegers.fromUnsignedByteArray(bArr, 1, fieldSize);
                        BigInteger fromUnsignedByteArray2 = BigIntegers.fromUnsignedByteArray(bArr, fieldSize + 1, fieldSize);
                        boolean testBit = fromUnsignedByteArray2.testBit(0);
                        if (b == 7) {
                            z = true;
                        }
                        if (testBit == z) {
                            infinity = validatePoint(fromUnsignedByteArray, fromUnsignedByteArray2);
                        } else {
                            throw new IllegalArgumentException("Inconsistent Y coordinate in hybrid encoding");
                        }
                    } else {
                        throw new IllegalArgumentException("Incorrect length for hybrid encoding");
                    }
                } else if (bArr.length == (fieldSize * 2) + 1) {
                    infinity = validatePoint(BigIntegers.fromUnsignedByteArray(bArr, 1, fieldSize), BigIntegers.fromUnsignedByteArray(bArr, fieldSize + 1, fieldSize));
                } else {
                    throw new IllegalArgumentException("Incorrect length for uncompressed encoding");
                }
            } else if (bArr.length == fieldSize + 1) {
                infinity = decompressPoint(b & 1, BigIntegers.fromUnsignedByteArray(bArr, 1, fieldSize));
                if (!infinity.implIsValid(true, true)) {
                    throw new IllegalArgumentException("Invalid point");
                }
            } else {
                throw new IllegalArgumentException("Incorrect length for compressed encoding");
            }
        } else if (bArr.length == 1) {
            infinity = getInfinity();
        } else {
            throw new IllegalArgumentException("Incorrect length for infinity encoding");
        }
        if (b != 0 && infinity.isInfinity()) {
            throw new IllegalArgumentException("Invalid infinity encoding");
        }
        return infinity;
    }

    public abstract ECPoint decompressPoint(int i, BigInteger bigInteger);

    public boolean equals(ECCurve eCCurve) {
        return this == eCCurve || (eCCurve != null && getField().equals(eCCurve.getField()) && getA().toBigInteger().equals(eCCurve.getA().toBigInteger()) && getB().toBigInteger().equals(eCCurve.getB().toBigInteger()));
    }

    public abstract ECFieldElement fromBigInteger(BigInteger bigInteger);

    public ECFieldElement getA() {
        return this.a;
    }

    public ECFieldElement getB() {
        return this.b;
    }

    public BigInteger getCofactor() {
        return this.cofactor;
    }

    public int getCoordinateSystem() {
        return this.coord;
    }

    public ECEndomorphism getEndomorphism() {
        return this.endomorphism;
    }

    public FiniteField getField() {
        return this.field;
    }

    public abstract int getFieldSize();

    public abstract ECPoint getInfinity();

    public ECMultiplier getMultiplier() {
        if (this.multiplier == null) {
            this.multiplier = createDefaultMultiplier();
        }
        return this.multiplier;
    }

    public BigInteger getOrder() {
        return this.order;
    }

    public PreCompInfo getPreCompInfo(ECPoint eCPoint, String str) {
        Hashtable hashtable;
        PreCompInfo preCompInfo;
        if (eCPoint != null && this == eCPoint.getCurve()) {
            synchronized (eCPoint) {
                hashtable = eCPoint.preCompTable;
            }
            if (hashtable == null) {
                return null;
            }
            synchronized (hashtable) {
                preCompInfo = (PreCompInfo) hashtable.get(str);
            }
            return preCompInfo;
        }
        throw new IllegalArgumentException("'point' must be non-null and on this curve");
    }

    public int hashCode() {
        return Integers.rotateLeft(getB().toBigInteger().hashCode(), 16) ^ (getField().hashCode() ^ Integers.rotateLeft(getA().toBigInteger().hashCode(), 8));
    }

    public ECPoint importPoint(ECPoint eCPoint) {
        if (this == eCPoint.getCurve()) {
            return eCPoint;
        }
        if (eCPoint.isInfinity()) {
            return getInfinity();
        }
        ECPoint normalize = eCPoint.normalize();
        return createPoint(normalize.getXCoord().toBigInteger(), normalize.getYCoord().toBigInteger());
    }

    public abstract boolean isValidFieldElement(BigInteger bigInteger);

    public void normalizeAll(ECPoint[] eCPointArr) {
        normalizeAll(eCPointArr, 0, eCPointArr.length, null);
    }

    public PreCompInfo precompute(ECPoint eCPoint, String str, PreCompCallback preCompCallback) {
        Hashtable hashtable;
        PreCompInfo precompute;
        if (eCPoint != null && this == eCPoint.getCurve()) {
            synchronized (eCPoint) {
                try {
                    hashtable = eCPoint.preCompTable;
                    if (hashtable == null) {
                        hashtable = new Hashtable(4);
                        eCPoint.preCompTable = hashtable;
                    }
                } finally {
                }
            }
            synchronized (hashtable) {
                try {
                    PreCompInfo preCompInfo = (PreCompInfo) hashtable.get(str);
                    precompute = preCompCallback.precompute(preCompInfo);
                    if (precompute != preCompInfo) {
                        hashtable.put(str, precompute);
                    }
                } finally {
                }
            }
            return precompute;
        }
        throw new IllegalArgumentException("'point' must be non-null and on this curve");
    }

    public abstract ECFieldElement randomFieldElement(SecureRandom secureRandom);

    public abstract ECFieldElement randomFieldElementMult(SecureRandom secureRandom);

    public boolean supportsCoordinateSystem(int i) {
        if (i == 0) {
            return true;
        }
        return false;
    }

    public ECPoint validatePoint(BigInteger bigInteger, BigInteger bigInteger2) {
        ECPoint createPoint = createPoint(bigInteger, bigInteger2);
        if (createPoint.isValid()) {
            return createPoint;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public final class F2m extends ECCurve {
        public ECPoint.F2m infinity;
        public int k1;
        public int k2;
        public int k3;
        public int m;
        public BigInteger[] si;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public F2m(int r2, int r3, int r4, int r5) {
            /*
                r1 = this;
                if (r3 == 0) goto L3b
                r0 = 0
                if (r4 != 0) goto L18
                if (r5 != 0) goto L10
                int[] r2 = new int[]{r0, r3, r2}
                com.android.org.bouncycastle.math.field.GenericPolynomialExtensionField r2 = com.android.org.bouncycastle.math.field.FiniteFields.getBinaryExtensionField(r2)
                goto L24
            L10:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "k3 must be 0 if k2 == 0"
                r1.<init>(r2)
                throw r1
            L18:
                if (r4 <= r3) goto L33
                if (r5 <= r4) goto L2b
                int[] r2 = new int[]{r0, r3, r4, r5, r2}
                com.android.org.bouncycastle.math.field.GenericPolynomialExtensionField r2 = com.android.org.bouncycastle.math.field.FiniteFields.getBinaryExtensionField(r2)
            L24:
                r1.<init>(r2)
                r2 = 0
                r1.si = r2
                return
            L2b:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "k3 must be > k2"
                r1.<init>(r2)
                throw r1
            L33:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "k2 must be > k1"
                r1.<init>(r2)
                throw r1
            L3b:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "k1 must be > 0"
                r1.<init>(r2)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.math.ec.ECCurve.F2m.<init>(int, int, int, int):void");
        }

        /* JADX WARN: Type inference failed for: r8v2, types: [com.android.org.bouncycastle.math.ec.ECPoint, com.android.org.bouncycastle.math.ec.ECPoint$F2m] */
        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECCurve cloneCurve() {
            ECFieldElement eCFieldElement = this.a;
            ECFieldElement eCFieldElement2 = this.b;
            BigInteger bigInteger = this.order;
            BigInteger bigInteger2 = this.cofactor;
            int i = this.m;
            int i2 = this.k1;
            int i3 = this.k2;
            int i4 = this.k3;
            F2m f2m = new F2m(i, i2, i3, i4);
            f2m.m = i;
            f2m.k1 = i2;
            f2m.k2 = i3;
            f2m.k3 = i4;
            f2m.order = bigInteger;
            f2m.cofactor = bigInteger2;
            f2m.infinity = new ECPoint(f2m, null, null);
            f2m.a = eCFieldElement;
            f2m.b = eCFieldElement2;
            f2m.coord = 6;
            return f2m;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECLookupTable createCacheSafeLookupTable(ECPoint[] eCPointArr, int i, final int i2) {
            int[] iArr;
            final int i3 = (this.m + 63) >>> 6;
            int i4 = this.k1;
            int i5 = this.k3;
            int i6 = this.k2;
            if (i6 == 0 && i5 == 0) {
                iArr = new int[]{i4};
            } else {
                iArr = new int[]{i4, i6, i5};
            }
            final long[] jArr = new long[i2 * i3 * 2];
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                ECPoint eCPoint = eCPointArr[i + i8];
                long[] jArr2 = ((ECFieldElement.F2m) eCPoint.getRawXCoord()).x.m_ints;
                System.arraycopy(jArr2, 0, jArr, i7, jArr2.length);
                int i9 = i7 + i3;
                long[] jArr3 = ((ECFieldElement.F2m) eCPoint.getRawYCoord()).x.m_ints;
                System.arraycopy(jArr3, 0, jArr, i9, jArr3.length);
                i7 = i9 + i3;
            }
            final int[] iArr2 = iArr;
            return new AbstractECLookupTable() { // from class: com.android.org.bouncycastle.math.ec.ECCurve.F2m.1
                /* JADX WARN: Type inference failed for: r4v2, types: [com.android.org.bouncycastle.math.ec.ECPoint, com.android.org.bouncycastle.math.ec.ECPoint$F2m] */
                public final ECPoint.F2m createPoint(long[] jArr4, long[] jArr5) {
                    F2m f2m = F2m.this;
                    int i10 = f2m.m;
                    LongArray longArray = new LongArray(jArr4);
                    int[] iArr3 = iArr2;
                    return new ECPoint(f2m, new ECFieldElement.F2m(i10, iArr3, longArray), new ECFieldElement.F2m(f2m.m, iArr3, new LongArray(jArr5)));
                }

                @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
                public final int getSize() {
                    return i2;
                }

                @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
                public final ECPoint lookup(int i10) {
                    int i11 = i3;
                    long[] create64 = Nat.create64(i11);
                    long[] create642 = Nat.create64(i11);
                    int i12 = 0;
                    for (int i13 = 0; i13 < i2; i13++) {
                        long j = ((i13 ^ i10) - 1) >> 31;
                        for (int i14 = 0; i14 < i11; i14++) {
                            long j2 = create64[i14];
                            long[] jArr4 = jArr;
                            create64[i14] = j2 ^ (jArr4[i12 + i14] & j);
                            create642[i14] = create642[i14] ^ (jArr4[(i12 + i11) + i14] & j);
                        }
                        i12 += i11 * 2;
                    }
                    return createPoint(create64, create642);
                }

                @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
                public final ECPoint lookupVar(int i10) {
                    int i11 = i3;
                    long[] create64 = Nat.create64(i11);
                    long[] create642 = Nat.create64(i11);
                    int i12 = i10 * i11 * 2;
                    for (int i13 = 0; i13 < i11; i13++) {
                        long[] jArr4 = jArr;
                        create64[i13] = jArr4[i12 + i13];
                        create642[i13] = jArr4[i12 + i11 + i13];
                    }
                    return createPoint(create64, create642);
                }
            };
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [com.android.org.bouncycastle.math.ec.AbstractECMultiplier, java.lang.Object] */
        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final AbstractECMultiplier createDefaultMultiplier() {
            if (isKoblitz()) {
                return new Object();
            }
            return super.createDefaultMultiplier();
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECPoint createPoint(BigInteger bigInteger, BigInteger bigInteger2) {
            ECFieldElement fromBigInteger = fromBigInteger(bigInteger);
            ECFieldElement fromBigInteger2 = fromBigInteger(bigInteger2);
            int coordinateSystem = getCoordinateSystem();
            if (coordinateSystem == 5 || coordinateSystem == 6) {
                if (((ECFieldElement.F2m) fromBigInteger).x.isZero()) {
                    if (!fromBigInteger2.square().equals(getB())) {
                        throw new IllegalArgumentException();
                    }
                } else {
                    fromBigInteger2 = ((ECFieldElement.F2m) fromBigInteger2).multiply(fromBigInteger.invert()).add(fromBigInteger);
                }
            }
            return new ECPoint(this, fromBigInteger, fromBigInteger2);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            return new ECPoint(this, eCFieldElement, eCFieldElement2);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECPoint decompressPoint(int i, BigInteger bigInteger) {
            ECFieldElement eCFieldElement;
            ECFieldElement fromBigInteger = fromBigInteger(bigInteger);
            if (((ECFieldElement.F2m) fromBigInteger).x.isZero()) {
                eCFieldElement = getB().sqrt();
            } else {
                ECFieldElement solveQuadraticEquation = solveQuadraticEquation(fromBigInteger.square().invert().multiply(getB()).add(getA()).add(fromBigInteger));
                if (solveQuadraticEquation != null) {
                    boolean testBitZero = solveQuadraticEquation.testBitZero();
                    boolean z = true;
                    if (i != 1) {
                        z = false;
                    }
                    if (testBitZero != z) {
                        solveQuadraticEquation = solveQuadraticEquation.addOne();
                    }
                    int coordinateSystem = getCoordinateSystem();
                    if (coordinateSystem != 5 && coordinateSystem != 6) {
                        eCFieldElement = solveQuadraticEquation.multiply(fromBigInteger);
                    } else {
                        eCFieldElement = solveQuadraticEquation.add(fromBigInteger);
                    }
                } else {
                    eCFieldElement = null;
                }
            }
            if (eCFieldElement != null) {
                return new ECPoint(this, fromBigInteger, eCFieldElement);
            }
            throw new IllegalArgumentException("Invalid point compression");
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, com.android.org.bouncycastle.math.ec.LongArray] */
        /* JADX WARN: Type inference failed for: r3v0, types: [com.android.org.bouncycastle.math.ec.ECFieldElement, com.android.org.bouncycastle.math.ec.ECFieldElement$F2m, java.lang.Object] */
        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECFieldElement fromBigInteger(BigInteger bigInteger) {
            int i;
            var obj = new Object();
            if (bigInteger != null && bigInteger.signum() >= 0) {
                int bitLength = bigInteger.bitLength();
                int i2 = this.m;
                if (bitLength <= i2) {
                    int i3 = this.k1;
                    int i4 = this.k2;
                    int i5 = this.k3;
                    if (i4 == 0 && i5 == 0) {
                        obj.representation = 2;
                        obj.ks = new int[]{i3};
                    } else if (i4 < i5) {
                        if (i4 > 0) {
                            obj.representation = 3;
                            obj.ks = new int[]{i3, i4, i5};
                        } else {
                            throw new IllegalArgumentException("k2 must be larger than 0");
                        }
                    } else {
                        throw new IllegalArgumentException("k2 must be smaller than k3");
                    }
                    obj.m = i2;
                    var obj2 = new Object();
                    if (bigInteger.signum() >= 0) {
                        if (bigInteger.signum() == 0) {
                            obj2.m_ints = new long[]{0};
                        } else {
                            byte[] byteArray = bigInteger.toByteArray();
                            int length = byteArray.length;
                            if (byteArray[0] == 0) {
                                length--;
                                i = 1;
                            } else {
                                i = 0;
                            }
                            int i6 = (length + 7) / 8;
                            obj2.m_ints = new long[i6];
                            int i7 = i6 - 1;
                            int i8 = (length % 8) + i;
                            if (i < i8) {
                                long j = 0;
                                while (i < i8) {
                                    j = (j << 8) | (byteArray[i] & 255);
                                    i++;
                                }
                                obj2.m_ints[i7] = j;
                                i7 = i6 - 2;
                            }
                            while (i7 >= 0) {
                                int i9 = 0;
                                long j2 = 0;
                                while (i9 < 8) {
                                    j2 = (j2 << 8) | (byteArray[i] & 255);
                                    i9++;
                                    i++;
                                }
                                obj2.m_ints[i7] = j2;
                                i7--;
                            }
                        }
                        obj.x = obj2;
                        return obj;
                    }
                    throw new IllegalArgumentException("invalid F2m field value");
                }
            }
            throw new IllegalArgumentException("x value invalid in F2m field element");
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final int getFieldSize() {
            return this.m;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECPoint getInfinity() {
            return this.infinity;
        }

        public final boolean isKoblitz() {
            if (this.order != null && this.cofactor != null && this.b.isOne() && (this.a.isZero() || this.a.isOne())) {
                return true;
            }
            return false;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final boolean isValidFieldElement(BigInteger bigInteger) {
            if (bigInteger != null && bigInteger.signum() >= 0 && bigInteger.bitLength() <= this.m) {
                return true;
            }
            return false;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECFieldElement randomFieldElement(SecureRandom secureRandom) {
            return fromBigInteger(BigIntegers.createRandomBigInteger(this.m, secureRandom));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECFieldElement randomFieldElementMult(SecureRandom secureRandom) {
            BigInteger createRandomBigInteger;
            BigInteger createRandomBigInteger2;
            int i = this.m;
            do {
                createRandomBigInteger = BigIntegers.createRandomBigInteger(i, secureRandom);
            } while (createRandomBigInteger.signum() <= 0);
            ECFieldElement fromBigInteger = fromBigInteger(createRandomBigInteger);
            do {
                createRandomBigInteger2 = BigIntegers.createRandomBigInteger(i, secureRandom);
            } while (createRandomBigInteger2.signum() <= 0);
            return fromBigInteger.multiply(fromBigInteger(createRandomBigInteger2));
        }

        public final ECFieldElement solveQuadraticEquation(ECFieldElement eCFieldElement) {
            ECFieldElement eCFieldElement2;
            ECFieldElement.F2m f2m = (ECFieldElement.F2m) eCFieldElement;
            f2m.getClass();
            int i = this.m;
            if ((i & 1) != 0) {
                int i2 = f2m.m;
                if ((i2 & 1) != 0) {
                    int i3 = (i2 + 1) >>> 1;
                    int numberOfLeadingZeros = 31 - Integers.numberOfLeadingZeros(i3);
                    ECFieldElement eCFieldElement3 = f2m;
                    int i4 = 1;
                    while (numberOfLeadingZeros > 0) {
                        eCFieldElement3 = eCFieldElement3.squarePow(i4 << 1).add(eCFieldElement3);
                        numberOfLeadingZeros--;
                        i4 = i3 >>> numberOfLeadingZeros;
                        if ((i4 & 1) != 0) {
                            eCFieldElement3 = eCFieldElement3.squarePow(2).add(f2m);
                        }
                    }
                    if (!eCFieldElement3.square().add(eCFieldElement3).add(eCFieldElement).isZero()) {
                        return null;
                    }
                    return eCFieldElement3;
                }
                throw new IllegalStateException("Half-trace only defined for odd m");
            }
            if (eCFieldElement.isZero()) {
                return eCFieldElement;
            }
            ECFieldElement fromBigInteger = fromBigInteger(ECConstants.ZERO);
            Random random = new Random();
            do {
                ECFieldElement fromBigInteger2 = fromBigInteger(new BigInteger(i, random));
                ECFieldElement eCFieldElement4 = eCFieldElement;
                eCFieldElement2 = fromBigInteger;
                for (int i5 = 1; i5 < i; i5++) {
                    ECFieldElement square = eCFieldElement4.square();
                    eCFieldElement2 = eCFieldElement2.square().add(square.multiply(fromBigInteger2));
                    eCFieldElement4 = square.add(eCFieldElement);
                }
                if (!eCFieldElement4.isZero()) {
                    return null;
                }
            } while (eCFieldElement2.square().add(eCFieldElement2).isZero());
            return eCFieldElement2;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final boolean supportsCoordinateSystem(int i) {
            if (i == 0 || i == 1 || i == 6) {
                return true;
            }
            return false;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECCurve
        public final ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr) {
            return new ECPoint(this, eCFieldElement, eCFieldElement2, eCFieldElementArr);
        }

        public F2m(int i, int i2, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            this(i, i2, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.android.org.bouncycastle.math.ec.ECPoint, com.android.org.bouncycastle.math.ec.ECPoint$F2m] */
        public F2m(int i, int i2, int i3, int i4, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            this(i, i2, i3, i4);
            this.m = i;
            this.k1 = i2;
            this.k2 = i3;
            this.k3 = i4;
            this.order = bigInteger3;
            this.cofactor = bigInteger4;
            this.infinity = new ECPoint(this, null, null);
            this.a = fromBigInteger(bigInteger);
            this.b = fromBigInteger(bigInteger2);
            this.coord = 6;
        }
    }

    public void normalizeAll(ECPoint[] eCPointArr, int i, int i2, ECFieldElement eCFieldElement) {
        if (eCPointArr != null) {
            if (i >= 0 && i2 >= 0 && i <= eCPointArr.length - i2) {
                for (int i3 = 0; i3 < i2; i3++) {
                    ECPoint eCPoint = eCPointArr[i + i3];
                    if (eCPoint != null && this != eCPoint.getCurve()) {
                        throw new IllegalArgumentException("'points' entries must be null or on this curve");
                    }
                }
                int coordinateSystem = getCoordinateSystem();
                if (coordinateSystem == 0 || coordinateSystem == 5) {
                    if (eCFieldElement != null) {
                        throw new IllegalArgumentException("'iso' not valid for affine coordinates");
                    }
                    return;
                }
                ECFieldElement[] eCFieldElementArr = new ECFieldElement[i2];
                int[] iArr = new int[i2];
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = i + i5;
                    ECPoint eCPoint2 = eCPointArr[i6];
                    if (eCPoint2 != null && (eCFieldElement != null || !eCPoint2.isNormalized())) {
                        eCFieldElementArr[i4] = eCPoint2.getZCoord(0);
                        iArr[i4] = i6;
                        i4++;
                    }
                }
                if (i4 == 0) {
                    return;
                }
                ECAlgorithms.montgomeryTrick(eCFieldElementArr, 0, i4, eCFieldElement);
                for (int i7 = 0; i7 < i4; i7++) {
                    int i8 = iArr[i7];
                    eCPointArr[i8] = eCPointArr[i8].normalize(eCFieldElementArr[i7]);
                }
                return;
            }
            throw new IllegalArgumentException("invalid range specified for 'points'");
        }
        throw new IllegalArgumentException("'points' cannot be null");
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ECCurve) && equals((ECCurve) obj));
    }
}
