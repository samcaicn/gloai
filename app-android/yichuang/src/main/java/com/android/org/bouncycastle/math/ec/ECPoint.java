package com.android.org.bouncycastle.math.ec;

import com.android.org.bouncycastle.crypto.CryptoServicesRegistrar;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECFieldElement;
import java.math.BigInteger;
import java.util.Hashtable;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class ECPoint {
    public static final ECFieldElement[] EMPTY_ZS = new ECFieldElement[0];
    public final ECCurve curve;
    public Hashtable preCompTable;
    public final ECFieldElement x;
    public final ECFieldElement y;
    public final ECFieldElement[] zs;

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public abstract class AbstractFp extends ECPoint {
        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final boolean getCompressionYTilde() {
            return getAffineYCoord().testBitZero();
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final boolean satisfiesCurveEquation() {
            ECCurve eCCurve = this.curve;
            ECFieldElement a = eCCurve.getA();
            ECFieldElement b = eCCurve.getB();
            ECFieldElement square = this.y.square();
            int curveCoordinateSystem = getCurveCoordinateSystem();
            if (curveCoordinateSystem != 0) {
                ECFieldElement[] eCFieldElementArr = this.zs;
                if (curveCoordinateSystem != 1) {
                    if (curveCoordinateSystem != 2 && curveCoordinateSystem != 3 && curveCoordinateSystem != 4) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    ECFieldElement eCFieldElement = eCFieldElementArr[0];
                    if (!eCFieldElement.isOne()) {
                        ECFieldElement square2 = eCFieldElement.square();
                        ECFieldElement square3 = square2.square();
                        ECFieldElement multiply = square2.multiply(square3);
                        a = a.multiply(square3);
                        b = b.multiply(multiply);
                    }
                } else {
                    ECFieldElement eCFieldElement2 = eCFieldElementArr[0];
                    if (!eCFieldElement2.isOne()) {
                        ECFieldElement square4 = eCFieldElement2.square();
                        ECFieldElement multiply2 = eCFieldElement2.multiply(square4);
                        square = square.multiply(eCFieldElement2);
                        a = a.multiply(square4);
                        b = b.multiply(multiply2);
                    }
                }
            }
            ECFieldElement eCFieldElement3 = this.x;
            return square.equals(eCFieldElement3.square().add(a).multiply(eCFieldElement3).add(b));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint subtract(ECPoint eCPoint) {
            if (eCPoint.isInfinity()) {
                return this;
            }
            return add(eCPoint.negate());
        }
    }

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public final class F2m extends ECPoint {
        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint add(ECPoint eCPoint) {
            ECFieldElement multiply;
            ECFieldElement multiply2;
            ECFieldElement eCFieldElement;
            ECFieldElement eCFieldElement2;
            ECFieldElement eCFieldElement3;
            ECFieldElement eCFieldElement4;
            ECFieldElement squarePlusProduct;
            ECFieldElement eCFieldElement5;
            ECFieldElement eCFieldElement6;
            if (isInfinity()) {
                return eCPoint;
            }
            if (eCPoint.isInfinity()) {
                return this;
            }
            ECCurve curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            ECFieldElement eCFieldElement7 = this.y;
            ECFieldElement eCFieldElement8 = eCPoint.y;
            ECFieldElement eCFieldElement9 = this.x;
            ECFieldElement eCFieldElement10 = eCPoint.x;
            if (coordinateSystem != 0) {
                ECFieldElement[] eCFieldElementArr = this.zs;
                ECFieldElement[] eCFieldElementArr2 = eCPoint.zs;
                if (coordinateSystem != 1) {
                    if (coordinateSystem == 6) {
                        if (eCFieldElement9.isZero()) {
                            if (eCFieldElement10.isZero()) {
                                return curve.getInfinity();
                            }
                            return eCPoint.add(this);
                        }
                        ECFieldElement eCFieldElement11 = eCFieldElementArr[0];
                        ECFieldElement eCFieldElement12 = eCFieldElementArr2[0];
                        boolean isOne = eCFieldElement11.isOne();
                        if (!isOne) {
                            eCFieldElement2 = eCFieldElement10.multiply(eCFieldElement11);
                            eCFieldElement = eCFieldElement8.multiply(eCFieldElement11);
                        } else {
                            eCFieldElement = eCFieldElement8;
                            eCFieldElement2 = eCFieldElement10;
                        }
                        boolean isOne2 = eCFieldElement12.isOne();
                        if (!isOne2) {
                            eCFieldElement9 = eCFieldElement9.multiply(eCFieldElement12);
                            eCFieldElement3 = eCFieldElement7.multiply(eCFieldElement12);
                        } else {
                            eCFieldElement3 = eCFieldElement7;
                        }
                        ECFieldElement add = eCFieldElement3.add(eCFieldElement);
                        ECFieldElement add2 = eCFieldElement9.add(eCFieldElement2);
                        if (add2.isZero()) {
                            if (add.isZero()) {
                                return twice();
                            }
                            return curve.getInfinity();
                        }
                        if (eCFieldElement10.isZero()) {
                            ECPoint normalize = normalize();
                            ECFieldElement xCoord = normalize.getXCoord();
                            ECFieldElement yCoord = normalize.getYCoord();
                            ECFieldElement divide = yCoord.add(eCFieldElement8).divide(xCoord);
                            eCFieldElement6 = divide.square().add(divide).add(xCoord).add(curve.getA());
                            if (eCFieldElement6.isZero()) {
                                return new ECPoint(curve, eCFieldElement6, curve.getB().sqrt());
                            }
                            squarePlusProduct = divide.multiply(xCoord.add(eCFieldElement6)).add(eCFieldElement6).add(yCoord).divide(eCFieldElement6).add(eCFieldElement6);
                            eCFieldElement5 = curve.fromBigInteger(ECConstants.ONE);
                        } else {
                            ECFieldElement square = add2.square();
                            ECFieldElement multiply3 = add.multiply(eCFieldElement9);
                            ECFieldElement multiply4 = add.multiply(eCFieldElement2);
                            ECFieldElement multiply5 = multiply3.multiply(multiply4);
                            if (multiply5.isZero()) {
                                return new ECPoint(curve, multiply5, curve.getB().sqrt());
                            }
                            ECFieldElement multiply6 = add.multiply(square);
                            if (!isOne2) {
                                eCFieldElement4 = multiply6.multiply(eCFieldElement12);
                            } else {
                                eCFieldElement4 = multiply6;
                            }
                            squarePlusProduct = multiply4.add(square).squarePlusProduct(eCFieldElement4, eCFieldElement7.add(eCFieldElement11));
                            if (!isOne) {
                                eCFieldElement5 = eCFieldElement4.multiply(eCFieldElement11);
                            } else {
                                eCFieldElement5 = eCFieldElement4;
                            }
                            eCFieldElement6 = multiply5;
                        }
                        return new ECPoint(curve, eCFieldElement6, squarePlusProduct, new ECFieldElement[]{eCFieldElement5});
                    }
                    throw new IllegalStateException("unsupported coordinate system");
                }
                ECFieldElement eCFieldElement13 = eCFieldElementArr[0];
                ECFieldElement eCFieldElement14 = eCFieldElementArr2[0];
                boolean isOne3 = eCFieldElement14.isOne();
                ECFieldElement multiply7 = eCFieldElement13.multiply(eCFieldElement8);
                if (isOne3) {
                    multiply = eCFieldElement7;
                } else {
                    multiply = eCFieldElement7.multiply(eCFieldElement14);
                }
                ECFieldElement add3 = multiply7.add(multiply);
                ECFieldElement multiply8 = eCFieldElement13.multiply(eCFieldElement10);
                if (isOne3) {
                    multiply2 = eCFieldElement9;
                } else {
                    multiply2 = eCFieldElement9.multiply(eCFieldElement14);
                }
                ECFieldElement add4 = multiply8.add(multiply2);
                if (add4.isZero()) {
                    if (add3.isZero()) {
                        return twice();
                    }
                    return curve.getInfinity();
                }
                ECFieldElement square2 = add4.square();
                ECFieldElement multiply9 = square2.multiply(add4);
                if (!isOne3) {
                    eCFieldElement13 = eCFieldElement13.multiply(eCFieldElement14);
                }
                ECFieldElement add5 = add3.add(add4);
                ECFieldElement add6 = add5.multiplyPlusProduct(add3, square2, curve.getA()).multiply(eCFieldElement13).add(multiply9);
                ECFieldElement multiply10 = add4.multiply(add6);
                if (!isOne3) {
                    square2 = square2.multiply(eCFieldElement14);
                }
                return new ECPoint(curve, multiply10, add3.multiplyPlusProduct(eCFieldElement9, add4, eCFieldElement7).multiplyPlusProduct(square2, add5, add6), new ECFieldElement[]{multiply9.multiply(eCFieldElement13)});
            }
            ECFieldElement add7 = eCFieldElement9.add(eCFieldElement10);
            ECFieldElement add8 = eCFieldElement7.add(eCFieldElement8);
            if (add7.isZero()) {
                if (add8.isZero()) {
                    return twice();
                }
                return curve.getInfinity();
            }
            ECFieldElement divide2 = add8.divide(add7);
            ECFieldElement add9 = divide2.square().add(divide2).add(add7).add(curve.getA());
            return new ECPoint(curve, add9, divide2.multiply(eCFieldElement9.add(add9)).add(add9).add(eCFieldElement7));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint detach() {
            return new ECPoint(null, getAffineXCoord(), getAffineYCoord());
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final boolean getCompressionYTilde() {
            ECFieldElement rawXCoord = getRawXCoord();
            if (rawXCoord.isZero()) {
                return false;
            }
            ECFieldElement rawYCoord = getRawYCoord();
            int curveCoordinateSystem = getCurveCoordinateSystem();
            if (curveCoordinateSystem != 5 && curveCoordinateSystem != 6) {
                return rawYCoord.divide(rawXCoord).testBitZero();
            }
            if (rawYCoord.testBitZero() == rawXCoord.testBitZero()) {
                return false;
            }
            return true;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECFieldElement getYCoord() {
            int curveCoordinateSystem = getCurveCoordinateSystem();
            ECFieldElement eCFieldElement = this.y;
            if (curveCoordinateSystem != 5 && curveCoordinateSystem != 6) {
                return eCFieldElement;
            }
            if (!isInfinity()) {
                ECFieldElement eCFieldElement2 = this.x;
                if (!eCFieldElement2.isZero()) {
                    ECFieldElement multiply = eCFieldElement.add(eCFieldElement2).multiply(eCFieldElement2);
                    if (6 == curveCoordinateSystem) {
                        ECFieldElement eCFieldElement3 = this.zs[0];
                        if (!eCFieldElement3.isOne()) {
                            return multiply.divide(eCFieldElement3);
                        }
                        return multiply;
                    }
                    return multiply;
                }
                return eCFieldElement;
            }
            return eCFieldElement;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint negate() {
            if (isInfinity()) {
                return this;
            }
            ECFieldElement eCFieldElement = this.x;
            if (eCFieldElement.isZero()) {
                return this;
            }
            int curveCoordinateSystem = getCurveCoordinateSystem();
            ECCurve eCCurve = this.curve;
            ECFieldElement eCFieldElement2 = this.y;
            if (curveCoordinateSystem != 0) {
                ECFieldElement[] eCFieldElementArr = this.zs;
                if (curveCoordinateSystem != 1) {
                    if (curveCoordinateSystem != 5) {
                        if (curveCoordinateSystem == 6) {
                            ECFieldElement eCFieldElement3 = eCFieldElementArr[0];
                            return new ECPoint(eCCurve, eCFieldElement, eCFieldElement2.add(eCFieldElement3), new ECFieldElement[]{eCFieldElement3});
                        }
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    return new ECPoint(eCCurve, eCFieldElement, eCFieldElement2.addOne());
                }
                return new ECPoint(eCCurve, eCFieldElement, eCFieldElement2.add(eCFieldElement), new ECFieldElement[]{eCFieldElementArr[0]});
            }
            return new ECPoint(eCCurve, eCFieldElement, eCFieldElement2.add(eCFieldElement));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final boolean satisfiesCurveEquation() {
            ECFieldElement multiplyPlusProduct;
            ECFieldElement squarePlusProduct;
            ECCurve curve = getCurve();
            ECFieldElement a = curve.getA();
            ECFieldElement b = curve.getB();
            int coordinateSystem = curve.getCoordinateSystem();
            ECFieldElement[] eCFieldElementArr = this.zs;
            ECFieldElement eCFieldElement = this.y;
            ECFieldElement eCFieldElement2 = this.x;
            if (coordinateSystem == 6) {
                ECFieldElement eCFieldElement3 = eCFieldElementArr[0];
                boolean isOne = eCFieldElement3.isOne();
                if (eCFieldElement2.isZero()) {
                    ECFieldElement square = eCFieldElement.square();
                    if (!isOne) {
                        b = b.multiply(eCFieldElement3.square());
                    }
                    return square.equals(b);
                }
                ECFieldElement square2 = eCFieldElement2.square();
                if (isOne) {
                    multiplyPlusProduct = eCFieldElement.square().add(eCFieldElement).add(a);
                    squarePlusProduct = square2.square().add(b);
                } else {
                    ECFieldElement square3 = eCFieldElement3.square();
                    ECFieldElement square4 = square3.square();
                    multiplyPlusProduct = eCFieldElement.add(eCFieldElement3).multiplyPlusProduct(eCFieldElement, a, square3);
                    squarePlusProduct = square2.squarePlusProduct(b, square4);
                }
                return multiplyPlusProduct.multiply(square2).equals(squarePlusProduct);
            }
            ECFieldElement multiply = eCFieldElement.add(eCFieldElement2).multiply(eCFieldElement);
            if (coordinateSystem != 0) {
                if (coordinateSystem == 1) {
                    ECFieldElement eCFieldElement4 = eCFieldElementArr[0];
                    if (!eCFieldElement4.isOne()) {
                        ECFieldElement multiply2 = eCFieldElement4.multiply(eCFieldElement4.square());
                        multiply = multiply.multiply(eCFieldElement4);
                        a = a.multiply(eCFieldElement4);
                        b = b.multiply(multiply2);
                    }
                } else {
                    throw new IllegalStateException("unsupported coordinate system");
                }
            }
            return multiply.equals(eCFieldElement2.add(a).multiply(eCFieldElement2.square()).add(b));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final boolean satisfiesOrder() {
            ECCurve eCCurve = this.curve;
            BigInteger cofactor = eCCurve.getCofactor();
            if (ECConstants.TWO.equals(cofactor)) {
                if (((ECFieldElement.F2m) normalize().getAffineXCoord()).trace() != 0) {
                    return true;
                }
                return false;
            }
            if (ECConstants.FOUR.equals(cofactor)) {
                ECPoint normalize = normalize();
                ECFieldElement affineXCoord = normalize.getAffineXCoord();
                ECFieldElement solveQuadraticEquation = ((ECCurve.F2m) eCCurve).solveQuadraticEquation(affineXCoord.add(eCCurve.getA()));
                if (solveQuadraticEquation == null) {
                    return false;
                }
                if (((ECFieldElement.F2m) affineXCoord.multiply(solveQuadraticEquation).add(normalize.getAffineYCoord())).trace() == 0) {
                    return true;
                }
                return false;
            }
            return super.satisfiesOrder();
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint scaleX(ECFieldElement eCFieldElement) {
            if (isInfinity()) {
                return this;
            }
            int curveCoordinateSystem = getCurveCoordinateSystem();
            ECFieldElement[] eCFieldElementArr = this.zs;
            if (curveCoordinateSystem != 5) {
                if (curveCoordinateSystem != 6) {
                    return super.scaleX(eCFieldElement);
                }
                ECFieldElement rawXCoord = getRawXCoord();
                ECFieldElement rawYCoord = getRawYCoord();
                ECFieldElement eCFieldElement2 = eCFieldElementArr[0];
                ECFieldElement multiply = rawXCoord.multiply(eCFieldElement.square());
                return getCurve().createRawPoint(multiply, rawYCoord.add(rawXCoord).add(multiply), new ECFieldElement[]{eCFieldElement2.multiply(eCFieldElement)});
            }
            ECFieldElement rawXCoord2 = getRawXCoord();
            ECFieldElement rawYCoord2 = getRawYCoord();
            return getCurve().createRawPoint(rawXCoord2, rawYCoord2.add(rawXCoord2).divide(eCFieldElement).add(rawXCoord2.multiply(eCFieldElement)), eCFieldElementArr);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint scaleXNegateY(ECFieldElement eCFieldElement) {
            return scaleX(eCFieldElement);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint scaleY(ECFieldElement eCFieldElement) {
            if (isInfinity()) {
                return this;
            }
            int curveCoordinateSystem = getCurveCoordinateSystem();
            if (curveCoordinateSystem != 5 && curveCoordinateSystem != 6) {
                return super.scaleY(eCFieldElement);
            }
            ECFieldElement rawXCoord = getRawXCoord();
            return getCurve().createRawPoint(rawXCoord, getRawYCoord().add(rawXCoord).multiply(eCFieldElement).add(rawXCoord), this.zs);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint scaleYNegateX(ECFieldElement eCFieldElement) {
            return scaleY(eCFieldElement);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint subtract(ECPoint eCPoint) {
            if (eCPoint.isInfinity()) {
                return this;
            }
            return add(eCPoint.negate());
        }

        public final F2m tauPow(int i) {
            if (isInfinity()) {
                return this;
            }
            ECCurve curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            ECFieldElement eCFieldElement = this.y;
            ECFieldElement eCFieldElement2 = this.x;
            if (coordinateSystem != 0) {
                if (coordinateSystem != 1) {
                    if (coordinateSystem != 5) {
                        if (coordinateSystem != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                    }
                }
                return (F2m) curve.createRawPoint(eCFieldElement2.squarePow(i), eCFieldElement.squarePow(i), new ECFieldElement[]{this.zs[0].squarePow(i)});
            }
            return (F2m) curve.createRawPoint(eCFieldElement2.squarePow(i), eCFieldElement.squarePow(i));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint twice() {
            ECFieldElement multiply;
            ECFieldElement multiply2;
            ECFieldElement square;
            ECFieldElement multiply3;
            ECFieldElement multiply4;
            ECFieldElement add;
            ECFieldElement squarePlusProduct;
            if (isInfinity()) {
                return this;
            }
            ECCurve curve = getCurve();
            ECFieldElement eCFieldElement = this.x;
            if (eCFieldElement.isZero()) {
                return curve.getInfinity();
            }
            int coordinateSystem = curve.getCoordinateSystem();
            ECFieldElement eCFieldElement2 = this.y;
            if (coordinateSystem != 0) {
                ECFieldElement[] eCFieldElementArr = this.zs;
                if (coordinateSystem != 1) {
                    if (coordinateSystem == 6) {
                        ECFieldElement eCFieldElement3 = eCFieldElementArr[0];
                        boolean isOne = eCFieldElement3.isOne();
                        if (isOne) {
                            multiply2 = eCFieldElement2;
                        } else {
                            multiply2 = eCFieldElement2.multiply(eCFieldElement3);
                        }
                        if (isOne) {
                            square = eCFieldElement3;
                        } else {
                            square = eCFieldElement3.square();
                        }
                        ECFieldElement a = curve.getA();
                        if (isOne) {
                            multiply3 = a;
                        } else {
                            multiply3 = a.multiply(square);
                        }
                        ECFieldElement add2 = eCFieldElement2.square().add(multiply2).add(multiply3);
                        if (add2.isZero()) {
                            return new ECPoint(curve, add2, curve.getB().sqrt());
                        }
                        ECFieldElement square2 = add2.square();
                        if (isOne) {
                            multiply4 = add2;
                        } else {
                            multiply4 = add2.multiply(square);
                        }
                        ECFieldElement b = curve.getB();
                        if (b.bitLength() < (curve.getFieldSize() >> 1)) {
                            ECFieldElement square3 = eCFieldElement2.add(eCFieldElement).square();
                            if (b.isOne()) {
                                squarePlusProduct = multiply3.add(square).square();
                            } else {
                                squarePlusProduct = multiply3.squarePlusProduct(b, square.square());
                            }
                            add = square3.add(add2).add(square).multiply(square3).add(squarePlusProduct).add(square2);
                            if (a.isZero()) {
                                add = add.add(multiply4);
                            } else if (!a.isOne()) {
                                add = add.add(a.addOne().multiply(multiply4));
                            }
                        } else {
                            if (!isOne) {
                                eCFieldElement = eCFieldElement.multiply(eCFieldElement3);
                            }
                            add = eCFieldElement.squarePlusProduct(add2, multiply2).add(square2).add(multiply4);
                        }
                        return new ECPoint(curve, square2, add, new ECFieldElement[]{multiply4});
                    }
                    throw new IllegalStateException("unsupported coordinate system");
                }
                ECFieldElement eCFieldElement4 = eCFieldElementArr[0];
                boolean isOne2 = eCFieldElement4.isOne();
                if (isOne2) {
                    multiply = eCFieldElement;
                } else {
                    multiply = eCFieldElement.multiply(eCFieldElement4);
                }
                if (!isOne2) {
                    eCFieldElement2 = eCFieldElement2.multiply(eCFieldElement4);
                }
                ECFieldElement square4 = eCFieldElement.square();
                ECFieldElement add3 = square4.add(eCFieldElement2);
                ECFieldElement square5 = multiply.square();
                ECFieldElement add4 = add3.add(multiply);
                ECFieldElement multiplyPlusProduct = add4.multiplyPlusProduct(add3, square5, curve.getA());
                return new ECPoint(curve, multiply.multiply(multiplyPlusProduct), square4.square().multiplyPlusProduct(multiply, multiplyPlusProduct, add4), new ECFieldElement[]{multiply.multiply(square5)});
            }
            ECFieldElement add5 = eCFieldElement2.divide(eCFieldElement).add(eCFieldElement);
            ECFieldElement add6 = add5.square().add(add5).add(curve.getA());
            return new ECPoint(curve, add6, eCFieldElement.squarePlusProduct(add6, add5.addOne()));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint twicePlus(ECPoint eCPoint) {
            if (isInfinity()) {
                return eCPoint;
            }
            if (eCPoint.isInfinity()) {
                return twice();
            }
            ECCurve curve = getCurve();
            ECFieldElement eCFieldElement = this.x;
            if (eCFieldElement.isZero()) {
                return eCPoint;
            }
            if (curve.getCoordinateSystem() != 6) {
                return twice().add(eCPoint);
            }
            ECFieldElement eCFieldElement2 = eCPoint.zs[0];
            ECFieldElement eCFieldElement3 = eCPoint.x;
            if (!eCFieldElement3.isZero() && eCFieldElement2.isOne()) {
                ECFieldElement eCFieldElement4 = this.zs[0];
                ECFieldElement square = eCFieldElement.square();
                ECFieldElement eCFieldElement5 = this.y;
                ECFieldElement square2 = eCFieldElement5.square();
                ECFieldElement square3 = eCFieldElement4.square();
                ECFieldElement add = curve.getA().multiply(square3).add(square2).add(eCFieldElement5.multiply(eCFieldElement4));
                ECFieldElement addOne = eCPoint.y.addOne();
                ECFieldElement multiplyPlusProduct = curve.getA().add(addOne).multiply(square3).add(square2).multiplyPlusProduct(add, square, square3);
                ECFieldElement multiply = eCFieldElement3.multiply(square3);
                ECFieldElement square4 = multiply.add(add).square();
                if (square4.isZero()) {
                    if (multiplyPlusProduct.isZero()) {
                        return eCPoint.twice();
                    }
                    return curve.getInfinity();
                }
                if (multiplyPlusProduct.isZero()) {
                    return new ECPoint(curve, multiplyPlusProduct, curve.getB().sqrt());
                }
                ECFieldElement multiply2 = multiplyPlusProduct.square().multiply(multiply);
                ECFieldElement multiply3 = multiplyPlusProduct.multiply(square4).multiply(square3);
                return new ECPoint(curve, multiply2, multiplyPlusProduct.add(square4).square().multiplyPlusProduct(add, addOne, multiply3), new ECFieldElement[]{multiply3});
            }
            return twice().add(eCPoint);
        }
    }

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public final class Fp extends AbstractFp {
        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
            */
        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final com.android.org.bouncycastle.math.ec.ECPoint add(com.android.org.bouncycastle.math.ec.ECPoint r17) {
            /*
                Method dump skipped, instructions count: 526
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.math.ec.ECPoint.Fp.add(com.android.org.bouncycastle.math.ec.ECPoint):com.android.org.bouncycastle.math.ec.ECPoint");
        }

        public final ECFieldElement calculateJacobianModifiedW(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            ECFieldElement a = getCurve().getA();
            if (!a.isZero() && !eCFieldElement.isOne()) {
                if (eCFieldElement2 == null) {
                    eCFieldElement2 = eCFieldElement.square();
                }
                ECFieldElement square = eCFieldElement2.square();
                ECFieldElement negate = a.negate();
                if (negate.bitLength() < a.bitLength()) {
                    return square.multiply(negate).negate();
                }
                return square.multiply(a);
            }
            return a;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint detach() {
            return new ECPoint(null, getAffineXCoord(), getAffineYCoord());
        }

        public final ECFieldElement getJacobianModifiedW() {
            ECFieldElement[] eCFieldElementArr = this.zs;
            ECFieldElement eCFieldElement = eCFieldElementArr[1];
            if (eCFieldElement == null) {
                ECFieldElement calculateJacobianModifiedW = calculateJacobianModifiedW(eCFieldElementArr[0], null);
                eCFieldElementArr[1] = calculateJacobianModifiedW;
                return calculateJacobianModifiedW;
            }
            return eCFieldElement;
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECFieldElement getZCoord(int i) {
            if (i == 1 && 4 == getCurveCoordinateSystem()) {
                return getJacobianModifiedW();
            }
            return super.getZCoord(i);
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint negate() {
            if (isInfinity()) {
                return this;
            }
            ECCurve curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            ECFieldElement eCFieldElement = this.y;
            ECFieldElement eCFieldElement2 = this.x;
            if (coordinateSystem != 0) {
                return new ECPoint(curve, eCFieldElement2, eCFieldElement.negate(), this.zs);
            }
            return new ECPoint(curve, eCFieldElement2, eCFieldElement.negate());
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint threeTimes() {
            if (isInfinity()) {
                return this;
            }
            ECFieldElement eCFieldElement = this.y;
            if (eCFieldElement.isZero()) {
                return this;
            }
            ECCurve curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            if (coordinateSystem != 0) {
                if (coordinateSystem != 4) {
                    return twice().add(this);
                }
                return twiceJacobianModified(false).add(this);
            }
            ECFieldElement add = eCFieldElement.add(eCFieldElement);
            ECFieldElement square = add.square();
            ECFieldElement eCFieldElement2 = this.x;
            ECFieldElement square2 = eCFieldElement2.square();
            ECFieldElement add2 = square2.add(square2).add(square2).add(getCurve().getA());
            ECFieldElement subtract = eCFieldElement2.add(eCFieldElement2).add(eCFieldElement2).multiply(square).subtract(add2.square());
            if (subtract.isZero()) {
                return getCurve().getInfinity();
            }
            ECFieldElement invert = subtract.multiply(add).invert();
            ECFieldElement multiply = subtract.multiply(invert).multiply(add2);
            ECFieldElement subtract2 = square.square().multiply(invert).subtract(multiply);
            ECFieldElement add3 = subtract2.subtract(multiply).multiply(multiply.add(subtract2)).add(eCFieldElement2);
            return new ECPoint(curve, add3, eCFieldElement2.subtract(add3).multiply(subtract2).subtract(eCFieldElement));
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint timesPow2(int i) {
            ECFieldElement eCFieldElement;
            if (i >= 0) {
                if (i != 0 && !isInfinity()) {
                    if (i == 1) {
                        return twice();
                    }
                    ECCurve curve = getCurve();
                    ECFieldElement eCFieldElement2 = this.y;
                    if (eCFieldElement2.isZero()) {
                        return curve.getInfinity();
                    }
                    int coordinateSystem = curve.getCoordinateSystem();
                    ECFieldElement a = curve.getA();
                    ECFieldElement[] eCFieldElementArr = this.zs;
                    int i2 = 0;
                    if (eCFieldElementArr.length < 1) {
                        eCFieldElement = curve.fromBigInteger(ECConstants.ONE);
                    } else {
                        eCFieldElement = eCFieldElementArr[0];
                    }
                    boolean isOne = eCFieldElement.isOne();
                    ECFieldElement eCFieldElement3 = this.x;
                    if (!isOne && coordinateSystem != 0) {
                        if (coordinateSystem != 1) {
                            if (coordinateSystem != 2) {
                                if (coordinateSystem == 4) {
                                    a = getJacobianModifiedW();
                                } else {
                                    throw new IllegalStateException("unsupported coordinate system");
                                }
                            } else {
                                a = calculateJacobianModifiedW(eCFieldElement, null);
                            }
                        } else {
                            ECFieldElement square = eCFieldElement.square();
                            eCFieldElement3 = eCFieldElement3.multiply(eCFieldElement);
                            eCFieldElement2 = eCFieldElement2.multiply(square);
                            a = calculateJacobianModifiedW(eCFieldElement, square);
                        }
                    }
                    while (i2 < i) {
                        if (eCFieldElement2.isZero()) {
                            return curve.getInfinity();
                        }
                        ECFieldElement square2 = eCFieldElement3.square();
                        ECFieldElement add = square2.add(square2).add(square2);
                        ECFieldElement add2 = eCFieldElement2.add(eCFieldElement2);
                        ECFieldElement multiply = add2.multiply(eCFieldElement2);
                        ECFieldElement multiply2 = eCFieldElement3.multiply(multiply);
                        ECFieldElement add3 = multiply2.add(multiply2);
                        ECFieldElement square3 = multiply.square();
                        ECFieldElement add4 = square3.add(square3);
                        if (!a.isZero()) {
                            add = add.add(a);
                            ECFieldElement multiply3 = add4.multiply(a);
                            a = multiply3.add(multiply3);
                        }
                        ECFieldElement subtract = add.square().subtract(add3.add(add3));
                        eCFieldElement2 = add.multiply(add3.subtract(subtract)).subtract(add4);
                        if (eCFieldElement.isOne()) {
                            eCFieldElement = add2;
                        } else {
                            eCFieldElement = add2.multiply(eCFieldElement);
                        }
                        i2++;
                        eCFieldElement3 = subtract;
                    }
                    if (coordinateSystem != 0) {
                        if (coordinateSystem != 1) {
                            if (coordinateSystem != 2) {
                                if (coordinateSystem == 4) {
                                    return new ECPoint(curve, eCFieldElement3, eCFieldElement2, new ECFieldElement[]{eCFieldElement, a});
                                }
                                throw new IllegalStateException("unsupported coordinate system");
                            }
                            return new ECPoint(curve, eCFieldElement3, eCFieldElement2, new ECFieldElement[]{eCFieldElement});
                        }
                        return new ECPoint(curve, eCFieldElement3.multiply(eCFieldElement), eCFieldElement2, new ECFieldElement[]{eCFieldElement.multiply(eCFieldElement.square())});
                    }
                    ECFieldElement invert = eCFieldElement.invert();
                    ECFieldElement square4 = invert.square();
                    return new ECPoint(curve, eCFieldElement3.multiply(square4), eCFieldElement2.multiply(square4.multiply(invert)));
                }
                return this;
            }
            throw new IllegalArgumentException("'e' cannot be negative");
        }

        @Override // com.android.org.bouncycastle.math.ec.ECPoint
        public final ECPoint twice() {
            ECFieldElement multiply;
            ECFieldElement multiply2;
            ECFieldElement square;
            ECFieldElement eCFieldElement;
            ECFieldElement add;
            ECFieldElement square2;
            if (isInfinity()) {
                return this;
            }
            ECCurve curve = getCurve();
            ECFieldElement eCFieldElement2 = this.y;
            if (eCFieldElement2.isZero()) {
                return curve.getInfinity();
            }
            int coordinateSystem = curve.getCoordinateSystem();
            ECFieldElement eCFieldElement3 = this.x;
            if (coordinateSystem != 0) {
                ECFieldElement[] eCFieldElementArr = this.zs;
                if (coordinateSystem != 1) {
                    if (coordinateSystem != 2) {
                        if (coordinateSystem == 4) {
                            return twiceJacobianModified(true);
                        }
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    ECFieldElement eCFieldElement4 = eCFieldElementArr[0];
                    boolean isOne = eCFieldElement4.isOne();
                    ECFieldElement square3 = eCFieldElement2.square();
                    ECFieldElement square4 = square3.square();
                    ECFieldElement a = curve.getA();
                    ECFieldElement negate = a.negate();
                    if (negate.toBigInteger().equals(BigInteger.valueOf(3L))) {
                        if (isOne) {
                            square2 = eCFieldElement4;
                        } else {
                            square2 = eCFieldElement4.square();
                        }
                        ECFieldElement multiply3 = eCFieldElement3.add(square2).multiply(eCFieldElement3.subtract(square2));
                        eCFieldElement = multiply3.add(multiply3).add(multiply3);
                        ECFieldElement multiply4 = square3.multiply(eCFieldElement3);
                        ECFieldElement add2 = multiply4.add(multiply4);
                        add = add2.add(add2);
                    } else {
                        ECFieldElement square5 = eCFieldElement3.square();
                        ECFieldElement add3 = square5.add(square5).add(square5);
                        if (isOne) {
                            eCFieldElement = add3.add(a);
                        } else if (!a.isZero()) {
                            ECFieldElement square6 = eCFieldElement4.square().square();
                            if (negate.bitLength() < a.bitLength()) {
                                eCFieldElement = add3.subtract(square6.multiply(negate));
                            } else {
                                eCFieldElement = add3.add(square6.multiply(a));
                            }
                        } else {
                            eCFieldElement = add3;
                        }
                        ECFieldElement multiply5 = eCFieldElement3.multiply(square3);
                        ECFieldElement add4 = multiply5.add(multiply5);
                        add = add4.add(add4);
                    }
                    ECFieldElement subtract = eCFieldElement.square().subtract(add.add(add));
                    ECFieldElement multiply6 = add.subtract(subtract).multiply(eCFieldElement);
                    ECFieldElement add5 = square4.add(square4);
                    ECFieldElement add6 = add5.add(add5);
                    ECFieldElement subtract2 = multiply6.subtract(add6.add(add6));
                    ECFieldElement add7 = eCFieldElement2.add(eCFieldElement2);
                    if (!isOne) {
                        add7 = add7.multiply(eCFieldElement4);
                    }
                    return new ECPoint(curve, subtract, subtract2, new ECFieldElement[]{add7});
                }
                ECFieldElement eCFieldElement5 = eCFieldElementArr[0];
                boolean isOne2 = eCFieldElement5.isOne();
                ECFieldElement a2 = curve.getA();
                if (!a2.isZero() && !isOne2) {
                    a2 = a2.multiply(eCFieldElement5.square());
                }
                ECFieldElement square7 = eCFieldElement3.square();
                ECFieldElement add8 = a2.add(square7.add(square7).add(square7));
                if (isOne2) {
                    multiply = eCFieldElement2;
                } else {
                    multiply = eCFieldElement2.multiply(eCFieldElement5);
                }
                if (isOne2) {
                    multiply2 = eCFieldElement2.square();
                } else {
                    multiply2 = multiply.multiply(eCFieldElement2);
                }
                ECFieldElement multiply7 = eCFieldElement3.multiply(multiply2);
                ECFieldElement add9 = multiply7.add(multiply7);
                ECFieldElement add10 = add9.add(add9);
                ECFieldElement subtract3 = add8.square().subtract(add10.add(add10));
                ECFieldElement add11 = multiply.add(multiply);
                ECFieldElement multiply8 = subtract3.multiply(add11);
                ECFieldElement add12 = multiply2.add(multiply2);
                ECFieldElement multiply9 = add10.subtract(subtract3).multiply(add8);
                ECFieldElement square8 = add12.square();
                ECFieldElement subtract4 = multiply9.subtract(square8.add(square8));
                if (isOne2) {
                    square = add12.add(add12);
                } else {
                    square = add11.square();
                }
                return new ECPoint(curve, multiply8, subtract4, new ECFieldElement[]{square.add(square).multiply(multiply)});
            }
            ECFieldElement square9 = eCFieldElement3.square();
            ECFieldElement divide = square9.add(square9).add(square9).add(getCurve().getA()).divide(eCFieldElement2.add(eCFieldElement2));
            ECFieldElement subtract5 = divide.square().subtract(eCFieldElement3.add(eCFieldElement3));
            return new ECPoint(curve, subtract5, divide.multiply(eCFieldElement3.subtract(subtract5)).subtract(eCFieldElement2));
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.android.org.bouncycastle.math.ec.ECPoint, com.android.org.bouncycastle.math.ec.ECPoint$Fp] */
        public final Fp twiceJacobianModified(boolean z) {
            ECFieldElement eCFieldElement;
            ECFieldElement eCFieldElement2 = this.zs[0];
            ECFieldElement jacobianModifiedW = getJacobianModifiedW();
            ECFieldElement eCFieldElement3 = this.x;
            ECFieldElement square = eCFieldElement3.square();
            ECFieldElement add = square.add(square).add(square).add(jacobianModifiedW);
            ECFieldElement eCFieldElement4 = this.y;
            ECFieldElement add2 = eCFieldElement4.add(eCFieldElement4);
            ECFieldElement multiply = add2.multiply(eCFieldElement4);
            ECFieldElement multiply2 = eCFieldElement3.multiply(multiply);
            ECFieldElement add3 = multiply2.add(multiply2);
            ECFieldElement subtract = add.square().subtract(add3.add(add3));
            ECFieldElement square2 = multiply.square();
            ECFieldElement add4 = square2.add(square2);
            ECFieldElement subtract2 = add.multiply(add3.subtract(subtract)).subtract(add4);
            if (z) {
                ECFieldElement multiply3 = add4.multiply(jacobianModifiedW);
                eCFieldElement = multiply3.add(multiply3);
            } else {
                eCFieldElement = null;
            }
            if (!eCFieldElement2.isOne()) {
                add2 = add2.multiply(eCFieldElement2);
            }
            return new ECPoint(getCurve(), subtract, subtract2, new ECFieldElement[]{add2, eCFieldElement});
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
            ECFieldElement eCFieldElement = this.y;
            if (eCFieldElement.isZero()) {
                return eCPoint;
            }
            ECCurve curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            if (coordinateSystem != 0) {
                if (coordinateSystem != 4) {
                    return twice().add(eCPoint);
                }
                return twiceJacobianModified(false).add(eCPoint);
            }
            ECFieldElement eCFieldElement2 = eCPoint.x;
            ECFieldElement eCFieldElement3 = this.x;
            ECFieldElement subtract = eCFieldElement2.subtract(eCFieldElement3);
            ECFieldElement subtract2 = eCPoint.y.subtract(eCFieldElement);
            if (subtract.isZero()) {
                if (subtract2.isZero()) {
                    return threeTimes();
                }
                return this;
            }
            ECFieldElement square = subtract.square();
            ECFieldElement subtract3 = square.multiply(eCFieldElement3.add(eCFieldElement3).add(eCFieldElement2)).subtract(subtract2.square());
            if (subtract3.isZero()) {
                return curve.getInfinity();
            }
            ECFieldElement invert = subtract3.multiply(subtract).invert();
            ECFieldElement multiply = subtract3.multiply(invert).multiply(subtract2);
            ECFieldElement subtract4 = eCFieldElement.add(eCFieldElement).multiply(square).multiply(subtract).multiply(invert).subtract(multiply);
            ECFieldElement add = subtract4.subtract(multiply).multiply(multiply.add(subtract4)).add(eCFieldElement2);
            return new ECPoint(curve, add, eCFieldElement3.subtract(add).multiply(subtract4).subtract(eCFieldElement));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ECPoint(com.android.org.bouncycastle.math.ec.ECCurve r4, com.android.org.bouncycastle.math.ec.ECFieldElement r5, com.android.org.bouncycastle.math.ec.ECFieldElement r6) {
        /*
            r3 = this;
            if (r4 != 0) goto L4
            r0 = 0
            goto L8
        L4:
            int r0 = r4.getCoordinateSystem()
        L8:
            if (r0 == 0) goto L3e
            r1 = 5
            if (r0 == r1) goto L3e
            java.math.BigInteger r1 = com.android.org.bouncycastle.math.ec.ECConstants.ONE
            com.android.org.bouncycastle.math.ec.ECFieldElement r1 = r4.fromBigInteger(r1)
            r2 = 1
            if (r0 == r2) goto L39
            r2 = 2
            if (r0 == r2) goto L39
            r2 = 3
            if (r0 == r2) goto L34
            r2 = 4
            if (r0 == r2) goto L2b
            r2 = 6
            if (r0 != r2) goto L23
            goto L39
        L23:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "unknown coordinate system"
            r3.<init>(r4)
            throw r3
        L2b:
            com.android.org.bouncycastle.math.ec.ECFieldElement r0 = r4.getA()
            com.android.org.bouncycastle.math.ec.ECFieldElement[] r0 = new com.android.org.bouncycastle.math.ec.ECFieldElement[]{r1, r0}
            goto L40
        L34:
            com.android.org.bouncycastle.math.ec.ECFieldElement[] r0 = new com.android.org.bouncycastle.math.ec.ECFieldElement[]{r1, r1, r1}
            goto L40
        L39:
            com.android.org.bouncycastle.math.ec.ECFieldElement[] r0 = new com.android.org.bouncycastle.math.ec.ECFieldElement[]{r1}
            goto L40
        L3e:
            com.android.org.bouncycastle.math.ec.ECFieldElement[] r0 = com.android.org.bouncycastle.math.ec.ECPoint.EMPTY_ZS
        L40:
            r3.<init>(r4, r5, r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.math.ec.ECPoint.<init>(com.android.org.bouncycastle.math.ec.ECCurve, com.android.org.bouncycastle.math.ec.ECFieldElement, com.android.org.bouncycastle.math.ec.ECFieldElement):void");
    }

    public abstract ECPoint add(ECPoint eCPoint);

    public abstract ECPoint detach();

    public boolean equals(ECPoint eCPoint) {
        if (eCPoint == null) {
            return false;
        }
        ECCurve curve = getCurve();
        ECCurve curve2 = eCPoint.getCurve();
        boolean z = curve == null;
        boolean z2 = curve2 == null;
        boolean isInfinity = isInfinity();
        boolean isInfinity2 = eCPoint.isInfinity();
        if (isInfinity || isInfinity2) {
            if (isInfinity && isInfinity2) {
                return z || z2 || curve.equals(curve2);
            }
            return false;
        }
        if (!z || !z2) {
            if (z) {
                eCPoint = eCPoint.normalize();
            } else if (z2) {
                this = normalize();
            } else {
                if (!curve.equals(curve2)) {
                    return false;
                }
                ECPoint[] eCPointArr = {this, curve.importPoint(eCPoint)};
                curve.normalizeAll(eCPointArr);
                ECPoint eCPoint2 = eCPointArr[0];
                eCPoint = eCPointArr[1];
                this = eCPoint2;
            }
        }
        return this.getXCoord().equals(eCPoint.getXCoord()) && this.getYCoord().equals(eCPoint.getYCoord());
    }

    public ECFieldElement getAffineXCoord() {
        if (isNormalized()) {
            return getXCoord();
        }
        throw new IllegalStateException("point not in normal form");
    }

    public ECFieldElement getAffineYCoord() {
        if (isNormalized()) {
            return getYCoord();
        }
        throw new IllegalStateException("point not in normal form");
    }

    public abstract boolean getCompressionYTilde();

    public ECCurve getCurve() {
        return this.curve;
    }

    public final int getCurveCoordinateSystem() {
        ECCurve eCCurve = this.curve;
        if (eCCurve == null) {
            return 0;
        }
        return eCCurve.getCoordinateSystem();
    }

    public final ECPoint getDetachedPoint() {
        return normalize().detach();
    }

    public byte[] getEncoded(boolean z) {
        int i;
        if (isInfinity()) {
            return new byte[1];
        }
        ECPoint normalize = normalize();
        byte[] encoded = normalize.getXCoord().getEncoded();
        if (z) {
            byte[] bArr = new byte[encoded.length + 1];
            if (normalize.getCompressionYTilde()) {
                i = 3;
            } else {
                i = 2;
            }
            bArr[0] = (byte) i;
            System.arraycopy(encoded, 0, bArr, 1, encoded.length);
            return bArr;
        }
        byte[] encoded2 = normalize.getYCoord().getEncoded();
        byte[] bArr2 = new byte[encoded.length + encoded2.length + 1];
        bArr2[0] = 4;
        System.arraycopy(encoded, 0, bArr2, 1, encoded.length);
        System.arraycopy(encoded2, 0, bArr2, encoded.length + 1, encoded2.length);
        return bArr2;
    }

    public final ECFieldElement getRawXCoord() {
        return this.x;
    }

    public final ECFieldElement getRawYCoord() {
        return this.y;
    }

    public ECFieldElement getXCoord() {
        return this.x;
    }

    public ECFieldElement getYCoord() {
        return this.y;
    }

    public ECFieldElement getZCoord(int i) {
        if (i >= 0) {
            ECFieldElement[] eCFieldElementArr = this.zs;
            if (i < eCFieldElementArr.length) {
                return eCFieldElementArr[i];
            }
        }
        return null;
    }

    public ECFieldElement[] getZCoords() {
        ECFieldElement[] eCFieldElementArr = this.zs;
        int length = eCFieldElementArr.length;
        if (length == 0) {
            return EMPTY_ZS;
        }
        ECFieldElement[] eCFieldElementArr2 = new ECFieldElement[length];
        System.arraycopy(eCFieldElementArr, 0, eCFieldElementArr2, 0, length);
        return eCFieldElementArr2;
    }

    public int hashCode() {
        int i;
        ECCurve curve = getCurve();
        if (curve == null) {
            i = 0;
        } else {
            i = ~curve.hashCode();
        }
        if (!isInfinity()) {
            ECPoint normalize = normalize();
            return (i ^ (normalize.getXCoord().hashCode() * 17)) ^ (normalize.getYCoord().hashCode() * 257);
        }
        return i;
    }

    public final boolean implIsValid(final boolean z, final boolean z2) {
        if (isInfinity()) {
            return true;
        }
        return !((ValidityPrecompInfo) getCurve().precompute(this, "bc_validity", new PreCompCallback() { // from class: com.android.org.bouncycastle.math.ec.ECPoint.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v1 */
            /* JADX WARN: Type inference failed for: r4v2 */
            /* JADX WARN: Type inference failed for: r4v3, types: [com.android.org.bouncycastle.math.ec.PreCompInfo, com.android.org.bouncycastle.math.ec.ValidityPrecompInfo] */
            /* JADX WARN: Type inference failed for: r4v4, types: [com.android.org.bouncycastle.math.ec.ValidityPrecompInfo, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v6 */
            @Override // com.android.org.bouncycastle.math.ec.PreCompCallback
            public final PreCompInfo precompute(PreCompInfo preCompInfo) {
                Object r4;
                if (preCompInfo instanceof ValidityPrecompInfo) {
                    r4 = (ValidityPrecompInfo) preCompInfo;
                } else {
                    r4 = 0;
                }
                if (r4 == 0) {
                    r4 = new Object();
                    r4.failed = false;
                    r4.curveEquationPassed = false;
                    r4.orderPassed = false;
                }
                if (r4.failed) {
                    return r4;
                }
                boolean z3 = r4.curveEquationPassed;
                ECPoint eCPoint = ECPoint.this;
                if (!z3) {
                    if (!z && !eCPoint.satisfiesCurveEquation()) {
                        r4.failed = true;
                        return r4;
                    }
                    r4.curveEquationPassed = true;
                }
                if (z2 && !r4.orderPassed) {
                    if (!eCPoint.satisfiesOrder()) {
                        r4.failed = true;
                        return r4;
                    }
                    r4.orderPassed = true;
                }
                return r4;
            }
        })).failed;
    }

    public boolean isInfinity() {
        if (this.x != null && this.y != null) {
            ECFieldElement[] eCFieldElementArr = this.zs;
            if (eCFieldElementArr.length <= 0 || !eCFieldElementArr[0].isZero()) {
                return false;
            }
        }
        return true;
    }

    public boolean isNormalized() {
        int curveCoordinateSystem = getCurveCoordinateSystem();
        if (curveCoordinateSystem != 0 && curveCoordinateSystem != 5 && !isInfinity() && !this.zs[0].isOne()) {
            return false;
        }
        return true;
    }

    public boolean isValid() {
        return implIsValid(false, true);
    }

    public ECPoint multiply(BigInteger bigInteger) {
        return getCurve().getMultiplier().multiply(this, bigInteger);
    }

    public abstract ECPoint negate();

    public ECPoint normalize() {
        int curveCoordinateSystem;
        if (isInfinity() || (curveCoordinateSystem = getCurveCoordinateSystem()) == 0 || curveCoordinateSystem == 5) {
            return this;
        }
        ECFieldElement zCoord = getZCoord(0);
        if (zCoord.isOne()) {
            return this;
        }
        ECCurve eCCurve = this.curve;
        if (eCCurve != null) {
            ECFieldElement randomFieldElementMult = eCCurve.randomFieldElementMult(CryptoServicesRegistrar.getSecureRandom());
            return normalize(zCoord.multiply(randomFieldElementMult).invert().multiply(randomFieldElementMult));
        }
        throw new IllegalStateException("Detached points must be in affine coordinates");
    }

    public abstract boolean satisfiesCurveEquation();

    public boolean satisfiesOrder() {
        BigInteger order;
        BigInteger bigInteger = ECConstants.ONE;
        ECCurve eCCurve = this.curve;
        if (bigInteger.equals(eCCurve.getCofactor()) || (order = eCCurve.getOrder()) == null || ECAlgorithms.referenceMultiply(this, order).isInfinity()) {
            return true;
        }
        return false;
    }

    public ECPoint scaleX(ECFieldElement eCFieldElement) {
        if (!isInfinity()) {
            return getCurve().createRawPoint(getRawXCoord().multiply(eCFieldElement), getRawYCoord(), this.zs);
        }
        return this;
    }

    public ECPoint scaleXNegateY(ECFieldElement eCFieldElement) {
        if (!isInfinity()) {
            return getCurve().createRawPoint(getRawXCoord().multiply(eCFieldElement), getRawYCoord().negate(), this.zs);
        }
        return this;
    }

    public ECPoint scaleY(ECFieldElement eCFieldElement) {
        if (!isInfinity()) {
            return getCurve().createRawPoint(getRawXCoord(), getRawYCoord().multiply(eCFieldElement), this.zs);
        }
        return this;
    }

    public ECPoint scaleYNegateX(ECFieldElement eCFieldElement) {
        if (!isInfinity()) {
            return getCurve().createRawPoint(getRawXCoord().negate(), getRawYCoord().multiply(eCFieldElement), this.zs);
        }
        return this;
    }

    public abstract ECPoint subtract(ECPoint eCPoint);

    public ECPoint threeTimes() {
        return twicePlus(this);
    }

    public ECPoint timesPow2(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("'e' cannot be negative");
        }
        while (true) {
            i--;
            if (i >= 0) {
                this = this.twice();
            } else {
                return this;
            }
        }
    }

    public String toString() {
        if (isInfinity()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer("(");
        stringBuffer.append(getRawXCoord());
        stringBuffer.append(',');
        stringBuffer.append(getRawYCoord());
        int i = 0;
        while (true) {
            ECFieldElement[] eCFieldElementArr = this.zs;
            if (i < eCFieldElementArr.length) {
                stringBuffer.append(',');
                stringBuffer.append(eCFieldElementArr[i]);
                i++;
            } else {
                stringBuffer.append(')');
                return stringBuffer.toString();
            }
        }
    }

    public abstract ECPoint twice();

    public ECPoint twicePlus(ECPoint eCPoint) {
        return twice().add(eCPoint);
    }

    public ECPoint(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr) {
        this.preCompTable = null;
        this.curve = eCCurve;
        this.x = eCFieldElement;
        this.y = eCFieldElement2;
        this.zs = eCFieldElementArr;
    }

    public final ECPoint normalize(ECFieldElement eCFieldElement) {
        int curveCoordinateSystem = getCurveCoordinateSystem();
        if (curveCoordinateSystem != 1) {
            if (curveCoordinateSystem == 2 || curveCoordinateSystem == 3 || curveCoordinateSystem == 4) {
                ECFieldElement square = eCFieldElement.square();
                return getCurve().createRawPoint(getRawXCoord().multiply(square), getRawYCoord().multiply(square.multiply(eCFieldElement)));
            }
            if (curveCoordinateSystem != 6) {
                throw new IllegalStateException("not a projective coordinate system");
            }
        }
        return getCurve().createRawPoint(getRawXCoord().multiply(eCFieldElement), getRawYCoord().multiply(eCFieldElement));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ECPoint) {
            return equals((ECPoint) obj);
        }
        return false;
    }
}
