package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat192;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP192R1Point extends ECPoint.AbstractFp {
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f5, code lost:
    
        if (com.android.org.bouncycastle.math.raw.Nat.gte(12, r10, com.android.org.bouncycastle.math.ec.custom.sec.SecP192R1Field.PExt) != false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0116  */
    @Override // com.android.org.bouncycastle.math.ec.ECPoint
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.org.bouncycastle.math.ec.ECPoint add(com.android.org.bouncycastle.math.ec.ECPoint r17) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.math.ec.custom.sec.SecP192R1Point.add(com.android.org.bouncycastle.math.ec.ECPoint):com.android.org.bouncycastle.math.ec.ECPoint");
    }

    @Override // com.android.org.bouncycastle.math.ec.ECPoint
    public final ECPoint detach() {
        return new ECPoint(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // com.android.org.bouncycastle.math.ec.ECPoint
    public final ECPoint negate() {
        if (isInfinity()) {
            return this;
        }
        return new ECPoint(this.curve, this.x, this.y.negate(), this.zs);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECPoint
    public final ECPoint threeTimes() {
        if (!isInfinity() && !this.y.isZero()) {
            return twice().add(this);
        }
        return this;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECPoint
    public final ECPoint twice() {
        int[] iArr;
        if (isInfinity()) {
            return this;
        }
        ECCurve curve = getCurve();
        SecP192R1FieldElement secP192R1FieldElement = (SecP192R1FieldElement) this.y;
        if (Nat192.isZero(secP192R1FieldElement.x)) {
            return curve.getInfinity();
        }
        SecP192R1FieldElement secP192R1FieldElement2 = (SecP192R1FieldElement) this.x;
        SecP192R1FieldElement secP192R1FieldElement3 = (SecP192R1FieldElement) this.zs[0];
        int[] iArr2 = new int[6];
        int[] iArr3 = new int[6];
        int[] iArr4 = new int[6];
        int[] iArr5 = secP192R1FieldElement.x;
        SecP192R1Field.square(iArr5, iArr4);
        int[] iArr6 = new int[6];
        SecP192R1Field.square(iArr4, iArr6);
        boolean isOne = Nat192.isOne(secP192R1FieldElement3.x);
        int[] iArr7 = secP192R1FieldElement3.x;
        if (!isOne) {
            SecP192R1Field.square(iArr7, iArr3);
            iArr = iArr3;
        } else {
            iArr = iArr7;
        }
        SecP192R1Field.subtract(secP192R1FieldElement2.x, iArr, iArr2);
        int[] iArr8 = secP192R1FieldElement2.x;
        int add = Nat192.add(iArr8, iArr, iArr3);
        int[] iArr9 = SecP192R1Field.P;
        if (add != 0 || (iArr3[5] == -1 && Nat192.gte(iArr3, iArr9))) {
            SecP192R1Field.addPInvTo(iArr3);
        }
        SecP192R1Field.multiply(iArr3, iArr2, iArr3);
        SecP192R1Field.reduce32(Nat192.addBothTo(iArr3, iArr3, iArr3), iArr3);
        SecP192R1Field.multiply(iArr4, iArr8, iArr4);
        SecP192R1Field.reduce32(Nat.shiftUpBits(6, iArr4, 2, 0), iArr4);
        SecP192R1Field.reduce32(Nat.shiftUpBits(6, iArr6, 3, 0, iArr2), iArr2);
        SecP192R1FieldElement secP192R1FieldElement4 = new SecP192R1FieldElement(iArr6);
        SecP192R1Field.square(iArr3, iArr6);
        SecP192R1Field.subtract(iArr6, iArr4, iArr6);
        SecP192R1Field.subtract(iArr6, iArr4, iArr6);
        SecP192R1FieldElement secP192R1FieldElement5 = new SecP192R1FieldElement(iArr4);
        SecP192R1Field.subtract(iArr4, iArr6, iArr4);
        SecP192R1Field.multiply(iArr4, iArr3, iArr4);
        SecP192R1Field.subtract(iArr4, iArr2, iArr4);
        SecP192R1FieldElement secP192R1FieldElement6 = new SecP192R1FieldElement(iArr3);
        if (Nat.shiftUpBit(6, iArr5, 0, iArr3) != 0 || (iArr3[5] == -1 && Nat192.gte(iArr3, iArr9))) {
            SecP192R1Field.addPInvTo(iArr3);
        }
        if (!isOne) {
            SecP192R1Field.multiply(iArr3, iArr7, iArr3);
        }
        return new ECPoint(curve, secP192R1FieldElement4, secP192R1FieldElement5, new ECFieldElement[]{secP192R1FieldElement6});
    }

    @Override // com.android.org.bouncycastle.math.ec.ECPoint
    public final ECPoint twicePlus(ECPoint eCPoint) {
        if (this == eCPoint) {
            return threeTimes();
        }
        if (isInfinity()) {
            return eCPoint;
        }
        if (eCPoint.isInfinity()) {
            return twice();
        }
        if (this.y.isZero()) {
            return eCPoint;
        }
        return twice().add(eCPoint);
    }
}
