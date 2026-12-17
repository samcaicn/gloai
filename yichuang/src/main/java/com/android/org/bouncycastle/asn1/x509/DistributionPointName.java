package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1Choice;
import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1Set;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import com.android.org.bouncycastle.util.Strings;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class DistributionPointName extends ASN1Object implements ASN1Choice {
    public ASN1Encodable name;
    public int type;

    public static void appendObject$1(StringBuffer stringBuffer, String str, String str2, String str3) {
        stringBuffer.append("    ");
        stringBuffer.append(str2);
        stringBuffer.append(":");
        stringBuffer.append(str);
        stringBuffer.append("    ");
        stringBuffer.append("    ");
        stringBuffer.append(str3);
        stringBuffer.append(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, com.android.org.bouncycastle.asn1.x509.DistributionPointName] */
    public static DistributionPointName getInstance(ASN1TaggedObject aSN1TaggedObject) {
        ASN1TaggedObject aSN1TaggedObject2 = ASN1TaggedObject.getInstance(aSN1TaggedObject.obj.toASN1Primitive());
        if (aSN1TaggedObject2 != 0 && !(aSN1TaggedObject2 instanceof DistributionPointName)) {
            var obj = new Object();
            int i = aSN1TaggedObject2.tagNo;
            obj.type = i;
            if (i == 0) {
                obj.name = new GeneralNames(ASN1Sequence.getInstance(aSN1TaggedObject2, false));
                return obj;
            }
            obj.name = ASN1Set.getInstance(aSN1TaggedObject2);
            return obj;
        }
        return (DistributionPointName) aSN1TaggedObject2;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        return new ASN1TaggedObject(false, this.type, this.name);
    }

    public final String toString() {
        String str = Strings.LINE_SEPARATOR;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DistributionPointName: [");
        stringBuffer.append(str);
        int i = this.type;
        ASN1Encodable aSN1Encodable = this.name;
        if (i == 0) {
            appendObject$1(stringBuffer, str, "fullName", aSN1Encodable.toString());
        } else {
            appendObject$1(stringBuffer, str, "nameRelativeToCRLIssuer", aSN1Encodable.toString());
        }
        stringBuffer.append("]");
        stringBuffer.append(str);
        return stringBuffer.toString();
    }
}
