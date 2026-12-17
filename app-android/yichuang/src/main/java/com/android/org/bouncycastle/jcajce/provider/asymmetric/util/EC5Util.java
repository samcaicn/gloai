package com.android.org.bouncycastle.jcajce.provider.asymmetric.util;

import com.android.org.bouncycastle.asn1.x9.ECNamedCurveTable;
import com.android.org.bouncycastle.asn1.x9.X9ECParameters;
import com.android.org.bouncycastle.crypto.ec.CustomNamedCurves;
import com.android.org.bouncycastle.jce.spec.ECParameterSpec;
import com.android.org.bouncycastle.math.ec.ECCurve;
import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class EC5Util {
    public static final Map customCurves = new HashMap();

    static {
        Enumeration names = CustomNamedCurves.getNames();
        while (names.hasMoreElements()) {
            String str = (String) names.nextElement();
            X9ECParameters byName = ECNamedCurveTable.getByName(str);
            if (byName != null) {
                customCurves.put(byName.getCurve(), CustomNamedCurves.getByName(str).getCurve());
            }
        }
    }

    public static ECParameterSpec convertSpec(java.security.spec.ECParameterSpec eCParameterSpec) {
        int i;
        ECCurve f2m;
        EllipticCurve curve = eCParameterSpec.getCurve();
        ECField field = curve.getField();
        BigInteger a = curve.getA();
        BigInteger b = curve.getB();
        if (field instanceof ECFieldFp) {
            f2m = new ECCurve.Fp(((ECFieldFp) field).getP(), a, b);
            HashMap hashMap = (HashMap) customCurves;
            if (hashMap.containsKey(f2m)) {
                f2m = (ECCurve) hashMap.get(f2m);
            }
        } else {
            ECFieldF2m eCFieldF2m = (ECFieldF2m) field;
            int m = eCFieldF2m.getM();
            int[] midTermsOfReductionPolynomial = eCFieldF2m.getMidTermsOfReductionPolynomial();
            int[] iArr = new int[3];
            if (midTermsOfReductionPolynomial.length == 1) {
                iArr[0] = midTermsOfReductionPolynomial[0];
            } else if (midTermsOfReductionPolynomial.length == 3) {
                int i2 = midTermsOfReductionPolynomial[0];
                int i3 = midTermsOfReductionPolynomial[1];
                if (i2 < i3 && i2 < (i = midTermsOfReductionPolynomial[2])) {
                    iArr[0] = i2;
                    if (i3 < i) {
                        iArr[1] = i3;
                        iArr[2] = i;
                    } else {
                        iArr[1] = i;
                        iArr[2] = midTermsOfReductionPolynomial[1];
                    }
                } else {
                    int i4 = midTermsOfReductionPolynomial[2];
                    if (i3 < i4) {
                        iArr[0] = i3;
                        int i5 = midTermsOfReductionPolynomial[0];
                        if (i5 < i4) {
                            iArr[1] = i5;
                            iArr[2] = i4;
                        } else {
                            iArr[1] = i4;
                            iArr[2] = i5;
                        }
                    } else {
                        iArr[0] = i4;
                        int i6 = midTermsOfReductionPolynomial[0];
                        if (i6 < i3) {
                            iArr[1] = i6;
                            iArr[2] = midTermsOfReductionPolynomial[1];
                        } else {
                            iArr[1] = i3;
                            iArr[2] = i6;
                        }
                    }
                }
            } else {
                throw new IllegalArgumentException("Only Trinomials and pentanomials supported");
            }
            f2m = new ECCurve.F2m(m, iArr[0], iArr[1], iArr[2], a, b, null, null);
        }
        ECPoint generator = eCParameterSpec.getGenerator();
        com.android.org.bouncycastle.math.ec.ECPoint createPoint = f2m.createPoint(generator.getAffineX(), generator.getAffineY());
        eCParameterSpec.getOrder();
        BigInteger.valueOf(eCParameterSpec.getCofactor());
        eCParameterSpec.getCurve().getSeed();
        return new ECParameterSpec(f2m, createPoint);
    }
}
