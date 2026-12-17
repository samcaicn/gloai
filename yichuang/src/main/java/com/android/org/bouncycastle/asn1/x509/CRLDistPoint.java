package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import com.android.org.bouncycastle.asn1.DERBitString;
import com.android.org.bouncycastle.util.Strings;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class CRLDistPoint extends ASN1Object {
    public ASN1Sequence seq;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, com.android.org.bouncycastle.asn1.x509.CRLDistPoint] */
    public static CRLDistPoint getInstance(Object obj) {
        if (obj instanceof CRLDistPoint) {
            return (CRLDistPoint) obj;
        }
        if (obj != null) {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(obj);
            var obj2 = new Object();
            obj2.seq = aSN1Sequence;
            return obj2;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.asn1.x509.DistributionPoint[]] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.android.org.bouncycastle.asn1.x509.DistributionPoint] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.android.org.bouncycastle.asn1.x509.DistributionPoint, java.lang.Object] */
    public final DistributionPoint[] getDistributionPoints() {
        Object r4;
        ASN1Sequence aSN1Sequence = this.seq;
        var r0 = new DistributionPoint[aSN1Sequence.size()];
        for (int i = 0; i != aSN1Sequence.size(); i++) {
            ASN1Encodable objectAt = aSN1Sequence.getObjectAt(i);
            if (objectAt != null && !(objectAt instanceof DistributionPoint)) {
                if (objectAt instanceof ASN1Sequence) {
                    ASN1Sequence aSN1Sequence2 = (ASN1Sequence) objectAt;
                    r4 = new Object();
                    for (int i2 = 0; i2 != aSN1Sequence2.size(); i2++) {
                        ASN1TaggedObject aSN1TaggedObject = ASN1TaggedObject.getInstance(aSN1Sequence2.getObjectAt(i2));
                        int i3 = aSN1TaggedObject.tagNo;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    r4.cRLIssuer = new GeneralNames(ASN1Sequence.getInstance(aSN1TaggedObject, false));
                                } else {
                                    throw new IllegalArgumentException("Unknown tag encountered in structure: " + aSN1TaggedObject.tagNo);
                                }
                            } else {
                                r4.reasons = new ReasonFlags(DERBitString.getInstance(aSN1TaggedObject));
                            }
                        } else {
                            r4.distributionPoint = DistributionPointName.getInstance(aSN1TaggedObject);
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Invalid DistributionPoint: ".concat(objectAt.getClass().getName()));
                }
            } else {
                r4 = (DistributionPoint) objectAt;
            }
            r0[i] = r4;
        }
        return r0;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        return this.seq;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("CRLDistPoint:");
        String str = Strings.LINE_SEPARATOR;
        stringBuffer.append(str);
        DistributionPoint[] distributionPoints = getDistributionPoints();
        for (int i = 0; i != distributionPoints.length; i++) {
            stringBuffer.append("    ");
            stringBuffer.append(distributionPoints[i]);
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }
}
