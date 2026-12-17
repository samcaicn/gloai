package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.AbstractECLookupTable;
import com.android.org.bouncycastle.math.ec.ECConstants;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.ec.ECLookupTable;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat224;
import com.android.org.bouncycastle.util.Pack;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;
import java.security.SecureRandom;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP224R1Curve extends ECCurve.AbstractFp {
    public final SecP224R1Point infinity;
    public static final BigInteger q = SecP224R1FieldElement.Q;
    public static final ECFieldElement[] SECP224R1_AFFINE_ZS = {new SecP224R1FieldElement(ECConstants.ONE)};

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.math.ec.ECPoint, com.android.org.bouncycastle.math.ec.custom.sec.SecP224R1Point] */
    public SecP224R1Curve() {
        super(q);
        this.infinity = new ECPoint(this, null, null);
        this.a = new SecP224R1FieldElement(new BigInteger(1, Hex.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFE")));
        this.b = new SecP224R1FieldElement(new BigInteger(1, Hex.decodeStrict("B4050A850C04B3ABF54132565044B0B7D7BFD8BA270B39432355FFB4")));
        this.order = new BigInteger(1, Hex.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFF16A2E0B8F03E13DD29455C5C2A3D"));
        this.cofactor = BigInteger.valueOf(1L);
        this.coord = 2;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECCurve cloneCurve() {
        return new SecP224R1Curve();
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECLookupTable createCacheSafeLookupTable(ECPoint[] eCPointArr, int i, final int i2) {
        final int[] iArr = new int[i2 * 14];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            ECPoint eCPoint = eCPointArr[i + i4];
            Nat224.copy(i3, ((SecP224R1FieldElement) eCPoint.getRawXCoord()).x, iArr);
            Nat224.copy(i3 + 7, ((SecP224R1FieldElement) eCPoint.getRawYCoord()).x, iArr);
            i3 += 14;
        }
        return new AbstractECLookupTable() { // from class: com.android.org.bouncycastle.math.ec.custom.sec.SecP224R1Curve.1
            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final int getSize() {
                return i2;
            }

            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final ECPoint lookup(int i5) {
                int[] iArr2 = new int[7];
                int[] iArr3 = new int[7];
                int i6 = 0;
                for (int i7 = 0; i7 < i2; i7++) {
                    int i8 = ((i7 ^ i5) - 1) >> 31;
                    for (int i9 = 0; i9 < 7; i9++) {
                        int i10 = iArr2[i9];
                        int[] iArr4 = iArr;
                        iArr2[i9] = i10 ^ (iArr4[i6 + i9] & i8);
                        iArr3[i9] = iArr3[i9] ^ (iArr4[(i6 + 7) + i9] & i8);
                    }
                    i6 += 14;
                }
                SecP224R1FieldElement secP224R1FieldElement = new SecP224R1FieldElement(iArr2);
                SecP224R1FieldElement secP224R1FieldElement2 = new SecP224R1FieldElement(iArr3);
                ECFieldElement[] eCFieldElementArr = SecP224R1Curve.SECP224R1_AFFINE_ZS;
                SecP224R1Curve secP224R1Curve = SecP224R1Curve.this;
                secP224R1Curve.getClass();
                return new ECPoint(secP224R1Curve, secP224R1FieldElement, secP224R1FieldElement2, eCFieldElementArr);
            }

            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final ECPoint lookupVar(int i5) {
                int[] iArr2 = new int[7];
                int[] iArr3 = new int[7];
                int i6 = i5 * 14;
                for (int i7 = 0; i7 < 7; i7++) {
                    int[] iArr4 = iArr;
                    iArr2[i7] = iArr4[i6 + i7];
                    iArr3[i7] = iArr4[i6 + 7 + i7];
                }
                SecP224R1FieldElement secP224R1FieldElement = new SecP224R1FieldElement(iArr2);
                SecP224R1FieldElement secP224R1FieldElement2 = new SecP224R1FieldElement(iArr3);
                ECFieldElement[] eCFieldElementArr = SecP224R1Curve.SECP224R1_AFFINE_ZS;
                SecP224R1Curve secP224R1Curve = SecP224R1Curve.this;
                secP224R1Curve.getClass();
                return new ECPoint(secP224R1Curve, secP224R1FieldElement, secP224R1FieldElement2, eCFieldElementArr);
            }
        };
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return new ECPoint(this, eCFieldElement, eCFieldElement2);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECFieldElement fromBigInteger(BigInteger bigInteger) {
        return new SecP224R1FieldElement(bigInteger);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final int getFieldSize() {
        return q.bitLength();
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECPoint getInfinity() {
        return this.infinity;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve.AbstractFp, com.android.org.bouncycastle.math.ec.ECCurve
    public final ECFieldElement randomFieldElement(SecureRandom secureRandom) {
        int[] iArr = new int[7];
        byte[] bArr = new byte[28];
        do {
            secureRandom.nextBytes(bArr);
            Pack.littleEndianToInt(bArr, iArr, 7);
        } while (Nat.lessThan(7, iArr, SecP224R1Field.P) == 0);
        return new SecP224R1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve.AbstractFp, com.android.org.bouncycastle.math.ec.ECCurve
    public final ECFieldElement randomFieldElementMult(SecureRandom secureRandom) {
        int[] iArr = new int[7];
        do {
            byte[] bArr = new byte[28];
            do {
                secureRandom.nextBytes(bArr);
                Pack.littleEndianToInt(bArr, iArr, 7);
            } while (Nat.lessThan(7, iArr, SecP224R1Field.P) == 0);
        } while (SecP224R1Field.isZero(iArr) != 0);
        return new SecP224R1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final boolean supportsCoordinateSystem(int i) {
        if (i != 2) {
            return false;
        }
        return true;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr) {
        return new ECPoint(this, eCFieldElement, eCFieldElement2, eCFieldElementArr);
    }
}
