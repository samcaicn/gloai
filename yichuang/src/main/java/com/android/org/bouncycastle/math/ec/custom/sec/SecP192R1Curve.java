package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.AbstractECLookupTable;
import com.android.org.bouncycastle.math.ec.ECConstants;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.ec.ECLookupTable;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat192;
import com.android.org.bouncycastle.util.Pack;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;
import java.security.SecureRandom;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP192R1Curve extends ECCurve.AbstractFp {
    public final SecP192R1Point infinity;
    public static final BigInteger q = SecP192R1FieldElement.Q;
    public static final ECFieldElement[] SECP192R1_AFFINE_ZS = {new SecP192R1FieldElement(ECConstants.ONE)};

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.math.ec.ECPoint, com.android.org.bouncycastle.math.ec.custom.sec.SecP192R1Point] */
    public SecP192R1Curve() {
        super(q);
        this.infinity = new ECPoint(this, null, null);
        this.a = new SecP192R1FieldElement(new BigInteger(1, Hex.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFC")));
        this.b = new SecP192R1FieldElement(new BigInteger(1, Hex.decodeStrict("64210519E59C80E70FA7E9AB72243049FEB8DEECC146B9B1")));
        this.order = new BigInteger(1, Hex.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFF99DEF836146BC9B1B4D22831"));
        this.cofactor = BigInteger.valueOf(1L);
        this.coord = 2;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECCurve cloneCurve() {
        return new SecP192R1Curve();
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECLookupTable createCacheSafeLookupTable(ECPoint[] eCPointArr, int i, final int i2) {
        final int[] iArr = new int[i2 * 12];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            ECPoint eCPoint = eCPointArr[i + i4];
            Nat192.copy(i3, ((SecP192R1FieldElement) eCPoint.getRawXCoord()).x, iArr);
            Nat192.copy(i3 + 6, ((SecP192R1FieldElement) eCPoint.getRawYCoord()).x, iArr);
            i3 += 12;
        }
        return new AbstractECLookupTable() { // from class: com.android.org.bouncycastle.math.ec.custom.sec.SecP192R1Curve.1
            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final int getSize() {
                return i2;
            }

            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final ECPoint lookup(int i5) {
                int[] iArr2 = new int[6];
                int[] iArr3 = new int[6];
                int i6 = 0;
                for (int i7 = 0; i7 < i2; i7++) {
                    int i8 = ((i7 ^ i5) - 1) >> 31;
                    for (int i9 = 0; i9 < 6; i9++) {
                        int i10 = iArr2[i9];
                        int[] iArr4 = iArr;
                        iArr2[i9] = i10 ^ (iArr4[i6 + i9] & i8);
                        iArr3[i9] = iArr3[i9] ^ (iArr4[(i6 + 6) + i9] & i8);
                    }
                    i6 += 12;
                }
                SecP192R1FieldElement secP192R1FieldElement = new SecP192R1FieldElement(iArr2);
                SecP192R1FieldElement secP192R1FieldElement2 = new SecP192R1FieldElement(iArr3);
                ECFieldElement[] eCFieldElementArr = SecP192R1Curve.SECP192R1_AFFINE_ZS;
                SecP192R1Curve secP192R1Curve = SecP192R1Curve.this;
                secP192R1Curve.getClass();
                return new ECPoint(secP192R1Curve, secP192R1FieldElement, secP192R1FieldElement2, eCFieldElementArr);
            }

            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final ECPoint lookupVar(int i5) {
                int[] iArr2 = new int[6];
                int[] iArr3 = new int[6];
                int i6 = i5 * 12;
                for (int i7 = 0; i7 < 6; i7++) {
                    int[] iArr4 = iArr;
                    iArr2[i7] = iArr4[i6 + i7];
                    iArr3[i7] = iArr4[i6 + 6 + i7];
                }
                SecP192R1FieldElement secP192R1FieldElement = new SecP192R1FieldElement(iArr2);
                SecP192R1FieldElement secP192R1FieldElement2 = new SecP192R1FieldElement(iArr3);
                ECFieldElement[] eCFieldElementArr = SecP192R1Curve.SECP192R1_AFFINE_ZS;
                SecP192R1Curve secP192R1Curve = SecP192R1Curve.this;
                secP192R1Curve.getClass();
                return new ECPoint(secP192R1Curve, secP192R1FieldElement, secP192R1FieldElement2, eCFieldElementArr);
            }
        };
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return new ECPoint(this, eCFieldElement, eCFieldElement2);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECFieldElement fromBigInteger(BigInteger bigInteger) {
        return new SecP192R1FieldElement(bigInteger);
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
        int[] iArr = new int[6];
        byte[] bArr = new byte[24];
        do {
            secureRandom.nextBytes(bArr);
            Pack.littleEndianToInt(bArr, iArr, 6);
        } while (Nat.lessThan(6, iArr, SecP192R1Field.P) == 0);
        return new SecP192R1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve.AbstractFp, com.android.org.bouncycastle.math.ec.ECCurve
    public final ECFieldElement randomFieldElementMult(SecureRandom secureRandom) {
        int[] iArr = new int[6];
        do {
            byte[] bArr = new byte[24];
            do {
                secureRandom.nextBytes(bArr);
                Pack.littleEndianToInt(bArr, iArr, 6);
            } while (Nat.lessThan(6, iArr, SecP192R1Field.P) == 0);
        } while (SecP192R1Field.isZero(iArr) != 0);
        return new SecP192R1FieldElement(iArr);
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
