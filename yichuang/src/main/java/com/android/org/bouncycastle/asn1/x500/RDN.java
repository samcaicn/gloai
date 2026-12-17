package com.android.org.bouncycastle.asn1.x500;

import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Set;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class RDN extends ASN1Object {
    public ASN1Set values;

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.asn1.x500.RDN, java.lang.Object] */
    public static RDN getInstance(Object obj) {
        if (obj instanceof RDN) {
            return (RDN) obj;
        }
        if (obj != null) {
            ASN1Set aSN1Set = ASN1Set.getInstance(obj);
            var obj2 = new Object();
            obj2.values = aSN1Set;
            return obj2;
        }
        return null;
    }

    public final AttributeTypeAndValue getFirst() {
        ASN1Encodable[] aSN1EncodableArr = this.values.elements;
        if (aSN1EncodableArr.length == 0) {
            return null;
        }
        return AttributeTypeAndValue.getInstance(aSN1EncodableArr[0]);
    }

    public final AttributeTypeAndValue[] getTypesAndValues() {
        ASN1Set aSN1Set = this.values;
        int length = aSN1Set.elements.length;
        AttributeTypeAndValue[] attributeTypeAndValueArr = new AttributeTypeAndValue[length];
        for (int i = 0; i != length; i++) {
            attributeTypeAndValueArr[i] = AttributeTypeAndValue.getInstance(aSN1Set.elements[i]);
        }
        return attributeTypeAndValueArr;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        return this.values;
    }
}
