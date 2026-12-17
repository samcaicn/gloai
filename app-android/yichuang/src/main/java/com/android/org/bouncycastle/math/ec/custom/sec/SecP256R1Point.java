package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat256;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP256R1Point extends ECPoint.AbstractFp {
    @Override // com.android.org.bouncycastle.math.ec.ECPoint
    public final ECPoint add(ECPoint eCPoint) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (isInfinity()) {
            return eCPoint;
        }
        if (eCPoint.isInfinity()) {
            return this;
        }
        if (this == eCPoint) {
            return twice();
        }
        ECCurve curve = getCurve();
        SecP256R1FieldElement secP256R1FieldElement = (SecP256R1FieldElement) this.x;
        SecP256R1FieldElement secP256R1FieldElement2 = (SecP256R1FieldElement) this.y;
        SecP256R1FieldElement secP256R1FieldElement3 = (SecP256R1FieldElement) eCPoint.getXCoord();
        SecP256R1FieldElement secP256R1FieldElement4 = (SecP256R1FieldElement) eCPoint.getYCoord();
        SecP256R1FieldElement secP256R1FieldElement5 = (SecP256R1FieldElement) this.zs[0];
        SecP256R1FieldElement secP256R1FieldElement6 = (SecP256R1FieldElement) eCPoint.getZCoord(0);
        int[] createExt = Nat256.createExt();
        int[] create = Nat256.create();
        int[] create2 = Nat256.create();
        int[] create3 = Nat256.create();
        boolean isOne = Nat256.isOne(secP256R1FieldElement5.x);
        int[] iArr5 = secP256R1FieldElement5.x;
        if (isOne) {
            iArr = secP256R1FieldElement3.x;
            iArr2 = secP256R1FieldElement4.x;
        } else {
            SecP256R1Field.square(iArr5, create2);
            SecP256R1Field.multiply(create2, secP256R1FieldElement3.x, create);
            SecP256R1Field.multiply(create2, iArr5, create2);
            SecP256R1Field.multiply(create2, secP256R1FieldElement4.x, create2);
            iArr = create;
            iArr2 = create2;
        }
        boolean isOne2 = Nat256.isOne(secP256R1FieldElement6.x);
        int[] iArr6 = secP256R1FieldElement6.x;
        if (isOne2) {
            iArr3 = secP256R1FieldElement.x;
            iArr4 = secP256R1FieldElement2.x;
        } else {
            SecP256R1Field.square(iArr6, create3);
            SecP256R1Field.multiply(create3, secP256R1FieldElement.x, createExt);
            SecP256R1Field.multiply(create3, iArr6, create3);
            SecP256R1Field.multiply(create3, secP256R1FieldElement2.x, create3);
            iArr3 = createExt;
            iArr4 = create3;
        }
        int[] create4 = Nat256.create();
        SecP256R1Field.subtract(iArr3, iArr, create4);
        SecP256R1Field.subtract(iArr4, iArr2, create);
        if (Nat256.isZero(create4)) {
            if (Nat256.isZero(create)) {
                return twice();
            }
            return curve.getInfinity();
        }
        SecP256R1Field.square(create4, create2);
        int[] create5 = Nat256.create();
        SecP256R1Field.multiply(create2, create4, create5);
        SecP256R1Field.multiply(create2, iArr3, create2);
        int isZero = SecP256R1Field.isZero(create5);
        int[] iArr7 = SecP256R1Field.P;
        if (isZero != 0) {
            Nat256.sub(iArr7, iArr7, create5);
        } else {
            Nat256.sub(iArr7, create5, create5);
        }
        Nat256.mul(iArr4, create5, createExt);
        SecP256R1Field.reduce32(Nat256.addBothTo(create2, create2, create5), create5);
        SecP256R1FieldElement secP256R1FieldElement7 = new SecP256R1FieldElement(create3);
        SecP256R1Field.square(create, create3);
        SecP256R1Field.subtract(create3, create5, create3);
        SecP256R1FieldElement secP256R1FieldElement8 = new SecP256R1FieldElement(create5);
        SecP256R1Field.subtract(create2, create3, create5);
        int mulAddTo = Nat256.mulAddTo(create5, create, createExt);
        int[] iArr8 = SecP256R1Field.PExt;
        if (mulAddTo != 0 || ((createExt[15] >>> 1) >= Integer.MAX_VALUE && Nat.gte(16, createExt, iArr8))) {
            Nat.subFrom(16, iArr8, createExt);
        }
        SecP256R1Field.reduce(createExt, create5);
        SecP256R1FieldElement secP256R1FieldElement9 = new SecP256R1FieldElement(create4);
        if (!isOne) {
            SecP256R1Field.multiply(create4, iArr5, create4);
        }
        if (!isOne2) {
            SecP256R1Field.multiply(create4, iArr6, create4);
        }
        return new ECPoint(curve, secP256R1FieldElement7, secP256R1FieldElement8, new ECFieldElement[]{secP256R1FieldElement9});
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
        SecP256R1FieldElement secP256R1FieldElement = (SecP256R1FieldElement) this.y;
        if (Nat256.isZero(secP256R1FieldElement.x)) {
            return curve.getInfinity();
        }
        SecP256R1FieldElement secP256R1FieldElement2 = (SecP256R1FieldElement) this.x;
        SecP256R1FieldElement secP256R1FieldElement3 = (SecP256R1FieldElement) this.zs[0];
        int[] create = Nat256.create();
        int[] create2 = Nat256.create();
        int[] create3 = Nat256.create();
        int[] iArr2 = secP256R1FieldElement.x;
        SecP256R1Field.square(iArr2, create3);
        int[] create4 = Nat256.create();
        SecP256R1Field.square(create3, create4);
        boolean isOne = Nat256.isOne(secP256R1FieldElement3.x);
        int[] iArr3 = secP256R1FieldElement3.x;
        if (!isOne) {
            SecP256R1Field.square(iArr3, create2);
            iArr = create2;
        } else {
            iArr = iArr3;
        }
        SecP256R1Field.subtract(secP256R1FieldElement2.x, iArr, create);
        int[] iArr4 = secP256R1FieldElement2.x;
        int add = Nat256.add(iArr4, iArr, create2);
        int[] iArr5 = SecP256R1Field.P;
        if (add != 0 || (create2[7] == -1 && Nat256.gte(create2, iArr5))) {
            SecP256R1Field.addPInvTo(create2);
        }
        SecP256R1Field.multiply(create2, create, create2);
        SecP256R1Field.reduce32(Nat256.addBothTo(create2, create2, create2), create2);
        SecP256R1Field.multiply(create3, iArr4, create3);
        SecP256R1Field.reduce32(Nat.shiftUpBits(8, create3, 2, 0), create3);
        SecP256R1Field.reduce32(Nat.shiftUpBits(8, create4, 3, 0, create), create);
        SecP256R1FieldElement secP256R1FieldElement4 = new SecP256R1FieldElement(create4);
        SecP256R1Field.square(create2, create4);
        SecP256R1Field.subtract(create4, create3, create4);
        SecP256R1Field.subtract(create4, create3, create4);
        SecP256R1FieldElement secP256R1FieldElement5 = new SecP256R1FieldElement(create3);
        SecP256R1Field.subtract(create3, create4, create3);
        SecP256R1Field.multiply(create3, create2, create3);
        SecP256R1Field.subtract(create3, create, create3);
        SecP256R1FieldElement secP256R1FieldElement6 = new SecP256R1FieldElement(create2);
        if (Nat.shiftUpBit(8, iArr2, 0, create2) != 0 || (create2[7] == -1 && Nat256.gte(create2, iArr5))) {
            SecP256R1Field.addPInvTo(create2);
        }
        if (!isOne) {
            SecP256R1Field.multiply(create2, iArr3, create2);
        }
        return new ECPoint(curve, secP256R1FieldElement4, secP256R1FieldElement5, new ECFieldElement[]{secP256R1FieldElement6});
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
