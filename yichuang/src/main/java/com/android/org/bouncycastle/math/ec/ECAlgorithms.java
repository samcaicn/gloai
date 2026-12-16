package com.android.org.bouncycastle.math.ec;

import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.FixedPointUtil;
import com.android.org.bouncycastle.math.ec.WNafUtil;
import com.android.org.bouncycastle.math.ec.endo.ECEndomorphism;
import com.android.org.bouncycastle.math.ec.endo.EndoPreCompInfo;
import com.android.org.bouncycastle.math.ec.endo.EndoUtil;
import com.android.org.bouncycastle.math.ec.endo.GLVTypeBEndomorphism;
import com.android.org.bouncycastle.math.field.FiniteField;
import com.android.org.bouncycastle.math.field.GenericPolynomialExtensionField;
import com.android.org.bouncycastle.math.raw.Nat;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class ECAlgorithms {
    public static ECPoint cleanPoint(ECCurve eCCurve, ECPoint eCPoint) {
        if (eCCurve.equals(eCPoint.getCurve())) {
            return eCCurve.decodePoint(eCPoint.getEncoded(false));
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    public static void implCheckResult(ECPoint eCPoint) {
        if (eCPoint.implIsValid(false, false)) {
        } else {
            throw new IllegalStateException("Invalid result");
        }
    }

    public static ECPoint implShamirsTrickWNaf(ECPoint[] eCPointArr, ECPoint[] eCPointArr2, byte[] bArr, ECPoint[] eCPointArr3, ECPoint[] eCPointArr4, byte[] bArr2) {
        byte b;
        byte b2;
        ECPoint eCPoint;
        ECPoint[] eCPointArr5;
        ECPoint[] eCPointArr6;
        int max = Math.max(bArr.length, bArr2.length);
        ECPoint infinity = eCPointArr[0].getCurve().getInfinity();
        int i = 0;
        ECPoint eCPoint2 = infinity;
        for (int i2 = max - 1; i2 >= 0; i2--) {
            if (i2 < bArr.length) {
                b = bArr[i2];
            } else {
                b = 0;
            }
            if (i2 < bArr2.length) {
                b2 = bArr2[i2];
            } else {
                b2 = 0;
            }
            if ((b | b2) == 0) {
                i++;
            } else {
                if (b != 0) {
                    int abs = Math.abs((int) b);
                    if (b < 0) {
                        eCPointArr6 = eCPointArr2;
                    } else {
                        eCPointArr6 = eCPointArr;
                    }
                    eCPoint = infinity.add(eCPointArr6[abs >>> 1]);
                } else {
                    eCPoint = infinity;
                }
                if (b2 != 0) {
                    int abs2 = Math.abs((int) b2);
                    if (b2 < 0) {
                        eCPointArr5 = eCPointArr4;
                    } else {
                        eCPointArr5 = eCPointArr3;
                    }
                    eCPoint = eCPoint.add(eCPointArr5[abs2 >>> 1]);
                }
                if (i > 0) {
                    eCPoint2 = eCPoint2.timesPow2(i);
                    i = 0;
                }
                eCPoint2 = eCPoint2.twicePlus(eCPoint);
            }
        }
        if (i > 0) {
            return eCPoint2.timesPow2(i);
        }
        return eCPoint2;
    }

    public static ECPoint implSumOfMultiplies(boolean[] zArr, WNafPreCompInfo[] wNafPreCompInfoArr, byte[][] bArr) {
        byte b;
        boolean z;
        ECPoint[] eCPointArr;
        int length = bArr.length;
        int i = 0;
        for (byte[] bArr2 : bArr) {
            i = Math.max(i, bArr2.length);
        }
        ECPoint infinity = wNafPreCompInfoArr[0].preComp[0].getCurve().getInfinity();
        int i2 = 0;
        ECPoint eCPoint = infinity;
        for (int i3 = i - 1; i3 >= 0; i3--) {
            ECPoint eCPoint2 = infinity;
            for (int i4 = 0; i4 < length; i4++) {
                byte[] bArr3 = bArr[i4];
                if (i3 < bArr3.length) {
                    b = bArr3[i3];
                } else {
                    b = 0;
                }
                if (b != 0) {
                    int abs = Math.abs((int) b);
                    WNafPreCompInfo wNafPreCompInfo = wNafPreCompInfoArr[i4];
                    if (b < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z == zArr[i4]) {
                        eCPointArr = wNafPreCompInfo.preComp;
                    } else {
                        eCPointArr = wNafPreCompInfo.preCompNeg;
                    }
                    eCPoint2 = eCPoint2.add(eCPointArr[abs >>> 1]);
                }
            }
            if (eCPoint2 == infinity) {
                i2++;
            } else {
                if (i2 > 0) {
                    eCPoint = eCPoint.timesPow2(i2);
                    i2 = 0;
                }
                eCPoint = eCPoint.twicePlus(eCPoint2);
            }
        }
        if (i2 > 0) {
            return eCPoint.timesPow2(i2);
        }
        return eCPoint;
    }

    public static ECPoint implSumOfMultipliesGLV(ECPoint[] eCPointArr, BigInteger[] bigIntegerArr, GLVTypeBEndomorphism gLVTypeBEndomorphism) {
        boolean z;
        boolean z2;
        boolean z3;
        ECPoint[] eCPointArr2 = eCPointArr;
        boolean z4 = false;
        BigInteger order = eCPointArr2[0].getCurve().getOrder();
        int length = eCPointArr2.length;
        BigInteger[] bigIntegerArr2 = new BigInteger[length << 1];
        int i = 0;
        int i2 = 0;
        while (true) {
            z = true;
            if (i >= length) {
                break;
            }
            BigInteger[] decomposeScalar = gLVTypeBEndomorphism.decomposeScalar(bigIntegerArr[i].mod(order));
            int i3 = i2 + 1;
            bigIntegerArr2[i2] = decomposeScalar[0];
            i2 += 2;
            bigIntegerArr2[i3] = decomposeScalar[1];
            i++;
        }
        gLVTypeBEndomorphism.getClass();
        int length2 = eCPointArr2.length;
        int i4 = length2 << 1;
        boolean[] zArr = new boolean[i4];
        WNafPreCompInfo[] wNafPreCompInfoArr = new WNafPreCompInfo[i4];
        byte[][] bArr = new byte[i4];
        int i5 = 0;
        while (i5 < length2) {
            int i6 = i5 << 1;
            int i7 = i6 + 1;
            BigInteger bigInteger = bigIntegerArr2[i6];
            if (bigInteger.signum() < 0) {
                z2 = z;
            } else {
                z2 = z4;
            }
            zArr[i6] = z2;
            BigInteger abs = bigInteger.abs();
            BigInteger bigInteger2 = bigIntegerArr2[i7];
            if (bigInteger2.signum() < 0) {
                z3 = z;
            } else {
                z3 = z4;
            }
            zArr[i7] = z3;
            BigInteger abs2 = bigInteger2.abs();
            int windowSize = WNafUtil.getWindowSize(Math.max(abs.bitLength(), abs2.bitLength()), 8, WNafUtil.DEFAULT_WINDOW_SIZE_CUTOFFS);
            ECPoint eCPoint = eCPointArr2[i5];
            WNafPreCompInfo precompute = WNafUtil.precompute(eCPoint, windowSize);
            ECPoint eCPoint2 = ((EndoPreCompInfo) eCPoint.getCurve().precompute(eCPoint, "bc_endo", new EndoUtil.AnonymousClass1(gLVTypeBEndomorphism, eCPoint))).mappedPoint;
            WNafPreCompInfo wNafPreCompInfo = (WNafPreCompInfo) eCPoint2.getCurve().precompute(eCPoint2, "bc_wnaf", new WNafUtil.AnonymousClass3(precompute, gLVTypeBEndomorphism.pointMap));
            int min = Math.min(8, precompute.width);
            int min2 = Math.min(8, wNafPreCompInfo.width);
            wNafPreCompInfoArr[i6] = precompute;
            wNafPreCompInfoArr[i7] = wNafPreCompInfo;
            bArr[i6] = WNafUtil.generateWindowNaf(min, abs);
            bArr[i7] = WNafUtil.generateWindowNaf(min2, abs2);
            i5++;
            z4 = false;
            z = true;
            eCPointArr2 = eCPointArr;
        }
        return implSumOfMultiplies(zArr, wNafPreCompInfoArr, bArr);
    }

    public static ECPoint importPoint(ECCurve eCCurve, ECPoint eCPoint) {
        if (eCCurve.equals(eCPoint.getCurve())) {
            return eCCurve.importPoint(eCPoint);
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    public static boolean isF2mCurve(ECCurve eCCurve) {
        return isF2mField(eCCurve.getField());
    }

    public static boolean isF2mField(FiniteField finiteField) {
        if (finiteField.getDimension() > 1 && finiteField.getCharacteristic().equals(ECConstants.TWO) && (finiteField instanceof GenericPolynomialExtensionField)) {
            return true;
        }
        return false;
    }

    public static boolean isFpCurve(ECCurve eCCurve) {
        return isFpField(eCCurve.getField());
    }

    public static boolean isFpField(FiniteField finiteField) {
        if (finiteField.getDimension() == 1) {
            return true;
        }
        return false;
    }

    public static void montgomeryTrick(ECFieldElement[] eCFieldElementArr, int i, int i2) {
        montgomeryTrick(eCFieldElementArr, i, i2, null);
    }

    public static ECPoint referenceMultiply(ECPoint eCPoint, BigInteger bigInteger) {
        BigInteger abs = bigInteger.abs();
        ECPoint infinity = eCPoint.getCurve().getInfinity();
        int bitLength = abs.bitLength();
        if (bitLength > 0) {
            if (abs.testBit(0)) {
                infinity = eCPoint;
            }
            for (int i = 1; i < bitLength; i++) {
                eCPoint = eCPoint.twice();
                if (abs.testBit(i)) {
                    infinity = infinity.add(eCPoint);
                }
            }
        }
        if (bigInteger.signum() < 0) {
            return infinity.negate();
        }
        return infinity;
    }

    public static ECPoint shamirsTrick(ECPoint eCPoint, BigInteger bigInteger, ECPoint eCPoint2, BigInteger bigInteger2) {
        ECPoint importPoint = importPoint(eCPoint.getCurve(), eCPoint2);
        ECCurve curve = eCPoint.getCurve();
        ECPoint infinity = curve.getInfinity();
        ECPoint[] eCPointArr = {importPoint, eCPoint.subtract(importPoint), eCPoint, eCPoint.add(importPoint)};
        curve.normalizeAll(eCPointArr);
        int i = 3;
        ECPoint[] eCPointArr2 = {eCPointArr[3].negate(), eCPointArr[2].negate(), eCPointArr[1].negate(), eCPointArr[0].negate(), infinity, eCPointArr[0], eCPointArr[1], eCPointArr[2], eCPointArr[3]};
        int max = Math.max(bigInteger.bitLength(), bigInteger2.bitLength()) + 1;
        byte[] bArr = new byte[max];
        BigInteger bigInteger3 = bigInteger;
        BigInteger bigInteger4 = bigInteger2;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if ((i2 | i3) == 0 && bigInteger3.bitLength() <= i4 && bigInteger4.bitLength() <= i4) {
                break;
            }
            int intValue = (bigInteger3.intValue() >>> i4) + i2;
            int i6 = intValue & 7;
            int intValue2 = (bigInteger4.intValue() >>> i4) + i3;
            int i7 = intValue2 & 7;
            int i8 = intValue & 1;
            if (i8 != 0) {
                int i9 = i8 - (intValue & 2);
                if (i6 + i9 == 4 && (intValue2 & 3) == 2) {
                    i9 = -i9;
                }
                i8 = i9;
            }
            int i10 = intValue2 & 1;
            if (i10 != 0) {
                i10 -= intValue2 & 2;
                if (i7 + i10 == 4 && (intValue & 3) == 2) {
                    i10 = -i10;
                }
            }
            if ((i2 << 1) == i8 + 1) {
                i2 ^= 1;
            }
            if ((i3 << 1) == i10 + 1) {
                i3 ^= 1;
            }
            i4++;
            if (i4 == 30) {
                bigInteger3 = bigInteger3.shiftRight(30);
                bigInteger4 = bigInteger4.shiftRight(30);
                i4 = 0;
            }
            bArr[i5] = (byte) ((i10 & 15) | (i8 << 4));
            i5++;
            i = 3;
        }
        if (max > i5) {
            byte[] bArr2 = new byte[i5];
            System.arraycopy(bArr, 0, bArr2, 0, i5);
            bArr = bArr2;
        }
        int length = bArr.length;
        while (true) {
            length--;
            if (length >= 0) {
                byte b = bArr[length];
                infinity = infinity.twicePlus(eCPointArr2[(((b << 24) >> 28) * i) + 4 + ((b << 28) >> 28)]);
            } else {
                implCheckResult(infinity);
                return infinity;
            }
        }
    }

    public static ECPoint sumOfMultiplies(ECPoint[] eCPointArr, BigInteger[] bigIntegerArr) {
        boolean z;
        if (eCPointArr != null && bigIntegerArr != null && eCPointArr.length == bigIntegerArr.length && eCPointArr.length >= 1) {
            int length = eCPointArr.length;
            if (length != 1) {
                if (length != 2) {
                    ECPoint eCPoint = eCPointArr[0];
                    ECCurve curve = eCPoint.getCurve();
                    ECPoint[] eCPointArr2 = new ECPoint[length];
                    eCPointArr2[0] = eCPoint;
                    for (int i = 1; i < length; i++) {
                        eCPointArr2[i] = importPoint(curve, eCPointArr[i]);
                    }
                    ECEndomorphism endomorphism = curve.getEndomorphism();
                    if (endomorphism instanceof GLVTypeBEndomorphism) {
                        ECPoint implSumOfMultipliesGLV = implSumOfMultipliesGLV(eCPointArr2, bigIntegerArr, (GLVTypeBEndomorphism) endomorphism);
                        implCheckResult(implSumOfMultipliesGLV);
                        return implSumOfMultipliesGLV;
                    }
                    boolean[] zArr = new boolean[length];
                    WNafPreCompInfo[] wNafPreCompInfoArr = new WNafPreCompInfo[length];
                    byte[][] bArr = new byte[length];
                    for (int i2 = 0; i2 < length; i2++) {
                        BigInteger bigInteger = bigIntegerArr[i2];
                        if (bigInteger.signum() < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zArr[i2] = z;
                        BigInteger abs = bigInteger.abs();
                        WNafPreCompInfo precompute = WNafUtil.precompute(eCPointArr2[i2], WNafUtil.getWindowSize(abs.bitLength(), 8, WNafUtil.DEFAULT_WINDOW_SIZE_CUTOFFS));
                        int min = Math.min(8, precompute.width);
                        wNafPreCompInfoArr[i2] = precompute;
                        bArr[i2] = WNafUtil.generateWindowNaf(min, abs);
                    }
                    ECPoint implSumOfMultiplies = implSumOfMultiplies(zArr, wNafPreCompInfoArr, bArr);
                    implCheckResult(implSumOfMultiplies);
                    return implSumOfMultiplies;
                }
                return sumOfTwoMultiplies(eCPointArr[0], bigIntegerArr[0], eCPointArr[1], bigIntegerArr[1]);
            }
            return eCPointArr[0].multiply(bigIntegerArr[0]);
        }
        throw new IllegalArgumentException("point and scalar arrays should be non-null, and of equal, non-zero, length");
    }

    public static ECPoint sumOfTwoMultiplies(ECPoint eCPoint, BigInteger bigInteger, ECPoint eCPoint2, BigInteger bigInteger2) {
        boolean z;
        boolean z2;
        ECPoint[] eCPointArr;
        ECPoint[] eCPointArr2;
        ECPoint[] eCPointArr3;
        ECPoint[] eCPointArr4;
        ECPoint implShamirsTrickWNaf;
        ECCurve curve = eCPoint.getCurve();
        ECPoint importPoint = importPoint(curve, eCPoint2);
        if ((curve instanceof ECCurve.F2m) && ((ECCurve.F2m) curve).isKoblitz()) {
            ECPoint add = eCPoint.multiply(bigInteger).add(importPoint.multiply(bigInteger2));
            implCheckResult(add);
            return add;
        }
        ECEndomorphism endomorphism = curve.getEndomorphism();
        if (endomorphism instanceof GLVTypeBEndomorphism) {
            ECPoint implSumOfMultipliesGLV = implSumOfMultipliesGLV(new ECPoint[]{eCPoint, importPoint}, new BigInteger[]{bigInteger, bigInteger2}, (GLVTypeBEndomorphism) endomorphism);
            implCheckResult(implSumOfMultipliesGLV);
            return implSumOfMultipliesGLV;
        }
        if (bigInteger.signum() < 0) {
            z = true;
        } else {
            z = false;
        }
        if (bigInteger2.signum() < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        BigInteger abs = bigInteger.abs();
        BigInteger abs2 = bigInteger2.abs();
        int bitLength = abs.bitLength();
        int[] iArr = WNafUtil.DEFAULT_WINDOW_SIZE_CUTOFFS;
        int windowSize = WNafUtil.getWindowSize(bitLength, 8, iArr);
        int windowSize2 = WNafUtil.getWindowSize(abs2.bitLength(), 8, iArr);
        WNafPreCompInfo precompute = WNafUtil.precompute(eCPoint, windowSize);
        WNafPreCompInfo precompute2 = WNafUtil.precompute(importPoint, windowSize2);
        int combSize = FixedPointUtil.getCombSize(eCPoint.getCurve());
        if (!z && !z2 && bigInteger.bitLength() <= combSize && bigInteger2.bitLength() <= combSize && precompute.promotionCountdown <= 0 && precompute2.promotionCountdown <= 0) {
            ECCurve curve2 = eCPoint.getCurve();
            int combSize2 = FixedPointUtil.getCombSize(curve2);
            if (bigInteger.bitLength() <= combSize2 && bigInteger2.bitLength() <= combSize2) {
                ECCurve curve3 = eCPoint.getCurve();
                FixedPointPreCompInfo fixedPointPreCompInfo = (FixedPointPreCompInfo) curve3.precompute(eCPoint, "bc_fixed_point", new FixedPointUtil.AnonymousClass1(curve3, eCPoint));
                ECCurve curve4 = importPoint.getCurve();
                FixedPointPreCompInfo fixedPointPreCompInfo2 = (FixedPointPreCompInfo) curve4.precompute(importPoint, "bc_fixed_point", new FixedPointUtil.AnonymousClass1(curve4, importPoint));
                ECLookupTable eCLookupTable = fixedPointPreCompInfo.lookupTable;
                ECLookupTable eCLookupTable2 = fixedPointPreCompInfo2.lookupTable;
                int i = fixedPointPreCompInfo.width;
                if (i != fixedPointPreCompInfo2.width) {
                    FixedPointCombMultiplier fixedPointCombMultiplier = new FixedPointCombMultiplier();
                    implShamirsTrickWNaf = fixedPointCombMultiplier.multiply(eCPoint, bigInteger).add(fixedPointCombMultiplier.multiply(importPoint, bigInteger2));
                } else {
                    int i2 = ((combSize2 + i) - 1) / i;
                    ECPoint infinity = curve2.getInfinity();
                    int i3 = i * i2;
                    int[] fromBigInteger = Nat.fromBigInteger(i3, bigInteger);
                    int[] fromBigInteger2 = Nat.fromBigInteger(i3, bigInteger2);
                    int i4 = i3 - 1;
                    for (int i5 = 0; i5 < i2; i5++) {
                        int i6 = 0;
                        int i7 = 0;
                        for (int i8 = i4 - i5; i8 >= 0; i8 -= i2) {
                            int i9 = i8 >>> 5;
                            int i10 = i8 & 31;
                            int i11 = fromBigInteger[i9] >>> i10;
                            i6 = ((i6 ^ (i11 >>> 1)) << 1) ^ i11;
                            int i12 = fromBigInteger2[i9] >>> i10;
                            i7 = ((i7 ^ (i12 >>> 1)) << 1) ^ i12;
                        }
                        infinity = infinity.twicePlus(eCLookupTable.lookupVar(i6).add(eCLookupTable2.lookupVar(i7)));
                    }
                    implShamirsTrickWNaf = infinity.add(fixedPointPreCompInfo.offset).add(fixedPointPreCompInfo2.offset);
                }
            } else {
                throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
            }
        } else {
            int min = Math.min(8, precompute.width);
            int min2 = Math.min(8, precompute2.width);
            if (z) {
                eCPointArr = precompute.preCompNeg;
            } else {
                eCPointArr = precompute.preComp;
            }
            ECPoint[] eCPointArr5 = eCPointArr;
            if (z2) {
                eCPointArr2 = precompute2.preCompNeg;
            } else {
                eCPointArr2 = precompute2.preComp;
            }
            ECPoint[] eCPointArr6 = eCPointArr2;
            if (z) {
                eCPointArr3 = precompute.preComp;
            } else {
                eCPointArr3 = precompute.preCompNeg;
            }
            ECPoint[] eCPointArr7 = eCPointArr3;
            if (z2) {
                eCPointArr4 = precompute2.preComp;
            } else {
                eCPointArr4 = precompute2.preCompNeg;
            }
            implShamirsTrickWNaf = implShamirsTrickWNaf(eCPointArr5, eCPointArr7, WNafUtil.generateWindowNaf(min, abs), eCPointArr6, eCPointArr4, WNafUtil.generateWindowNaf(min2, abs2));
        }
        implCheckResult(implShamirsTrickWNaf);
        return implShamirsTrickWNaf;
    }

    public static ECPoint validatePoint(ECPoint eCPoint) {
        if (eCPoint.isValid()) {
            return eCPoint;
        }
        throw new IllegalStateException("Invalid point");
    }

    public static void montgomeryTrick(ECFieldElement[] eCFieldElementArr, int i, int i2, ECFieldElement eCFieldElement) {
        ECFieldElement[] eCFieldElementArr2 = new ECFieldElement[i2];
        int i3 = 0;
        eCFieldElementArr2[0] = eCFieldElementArr[i];
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2) {
                break;
            }
            eCFieldElementArr2[i4] = eCFieldElementArr2[i3].multiply(eCFieldElementArr[i + i4]);
            i3 = i4;
        }
        if (eCFieldElement != null) {
            eCFieldElementArr2[i3] = eCFieldElementArr2[i3].multiply(eCFieldElement);
        }
        ECFieldElement invert = eCFieldElementArr2[i3].invert();
        while (i3 > 0) {
            int i5 = i3 - 1;
            int i6 = i3 + i;
            ECFieldElement eCFieldElement2 = eCFieldElementArr[i6];
            eCFieldElementArr[i6] = eCFieldElementArr2[i5].multiply(invert);
            invert = invert.multiply(eCFieldElement2);
            i3 = i5;
        }
        eCFieldElementArr[i] = invert;
    }
}
