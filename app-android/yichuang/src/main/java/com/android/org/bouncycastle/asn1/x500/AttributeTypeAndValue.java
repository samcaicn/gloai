package com.android.org.bouncycastle.asn1.x500;

import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1EncodableVector;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class AttributeTypeAndValue extends ASN1Object {
    public ASN1ObjectIdentifier type;
    public ASN1Encodable value;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.android.org.bouncycastle.asn1.x500.AttributeTypeAndValue, java.lang.Object] */
    public static AttributeTypeAndValue getInstance(ASN1Encodable aSN1Encodable) {
        if (aSN1Encodable instanceof AttributeTypeAndValue) {
            return (AttributeTypeAndValue) aSN1Encodable;
        }
        if (aSN1Encodable != null) {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(aSN1Encodable);
            var obj = new Object();
            obj.type = (ASN1ObjectIdentifier) aSN1Sequence.getObjectAt(0);
            obj.value = aSN1Sequence.getObjectAt(1);
            return obj;
        }
        throw new IllegalArgumentException("null value in getInstance()");
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(2);
        aSN1EncodableVector.add(this.type);
        aSN1EncodableVector.add(this.value);
        var aSN1Sequence = new ASN1Sequence(aSN1EncodableVector);
        aSN1Sequence.bodyLength = -1;
        return aSN1Sequence;
    }
}
