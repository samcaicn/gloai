package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1Boolean;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import com.android.org.bouncycastle.asn1.DERBitString;
import com.android.org.bouncycastle.util.Strings;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class IssuingDistributionPoint extends ASN1Object {
    public DistributionPointName distributionPoint;
    public boolean indirectCRL;
    public boolean onlyContainsAttributeCerts;
    public boolean onlyContainsCACerts;
    public boolean onlyContainsUserCerts;
    public ReasonFlags onlySomeReasons;
    public ASN1Sequence seq;

    public static void appendObject$2(StringBuffer stringBuffer, String str, String str2, String str3) {
        stringBuffer.append("    ");
        stringBuffer.append(str2);
        stringBuffer.append(":");
        stringBuffer.append(str);
        stringBuffer.append("    ");
        stringBuffer.append("    ");
        stringBuffer.append(str3);
        stringBuffer.append(str);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.asn1.x509.IssuingDistributionPoint, java.lang.Object] */
    public static IssuingDistributionPoint getInstance(Object obj) {
        if (obj instanceof IssuingDistributionPoint) {
            return (IssuingDistributionPoint) obj;
        }
        if (obj != null) {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(obj);
            var obj2 = new Object();
            obj2.seq = aSN1Sequence;
            for (int i = 0; i != aSN1Sequence.size(); i++) {
                ASN1TaggedObject aSN1TaggedObject = ASN1TaggedObject.getInstance(aSN1Sequence.getObjectAt(i));
                int i2 = aSN1TaggedObject.tagNo;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 == 5) {
                                        obj2.onlyContainsAttributeCerts = ASN1Boolean.getInstance(aSN1TaggedObject).isTrue();
                                    } else {
                                        throw new IllegalArgumentException("unknown tag in IssuingDistributionPoint");
                                    }
                                } else {
                                    obj2.indirectCRL = ASN1Boolean.getInstance(aSN1TaggedObject).isTrue();
                                }
                            } else {
                                obj2.onlySomeReasons = new ReasonFlags(DERBitString.getInstance(aSN1TaggedObject));
                            }
                        } else {
                            obj2.onlyContainsCACerts = ASN1Boolean.getInstance(aSN1TaggedObject).isTrue();
                        }
                    } else {
                        obj2.onlyContainsUserCerts = ASN1Boolean.getInstance(aSN1TaggedObject).isTrue();
                    }
                } else {
                    obj2.distributionPoint = DistributionPointName.getInstance(aSN1TaggedObject);
                }
            }
            return obj2;
        }
        return null;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        return this.seq;
    }

    public final String toString() {
        String str;
        String str2;
        String str3;
        String str4 = Strings.LINE_SEPARATOR;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("IssuingDistributionPoint: [");
        stringBuffer.append(str4);
        DistributionPointName distributionPointName = this.distributionPoint;
        if (distributionPointName != null) {
            appendObject$2(stringBuffer, str4, "distributionPoint", distributionPointName.toString());
        }
        boolean z = this.onlyContainsUserCerts;
        String str5 = "false";
        if (z) {
            if (!z) {
                str3 = "false";
            } else {
                str3 = "true";
            }
            appendObject$2(stringBuffer, str4, "onlyContainsUserCerts", str3);
        }
        boolean z2 = this.onlyContainsCACerts;
        if (z2) {
            if (!z2) {
                str2 = "false";
            } else {
                str2 = "true";
            }
            appendObject$2(stringBuffer, str4, "onlyContainsCACerts", str2);
        }
        ReasonFlags reasonFlags = this.onlySomeReasons;
        if (reasonFlags != null) {
            appendObject$2(stringBuffer, str4, "onlySomeReasons", reasonFlags.getString());
        }
        boolean z3 = this.onlyContainsAttributeCerts;
        if (z3) {
            if (!z3) {
                str = "false";
            } else {
                str = "true";
            }
            appendObject$2(stringBuffer, str4, "onlyContainsAttributeCerts", str);
        }
        boolean z4 = this.indirectCRL;
        if (z4) {
            if (z4) {
                str5 = "true";
            }
            appendObject$2(stringBuffer, str4, "indirectCRL", str5);
        }
        stringBuffer.append("]");
        stringBuffer.append(str4);
        return stringBuffer.toString();
    }
}
