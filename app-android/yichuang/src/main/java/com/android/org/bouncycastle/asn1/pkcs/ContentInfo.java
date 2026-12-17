package com.android.org.bouncycastle.asn1.pkcs;

import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1EncodableVector;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import com.android.org.bouncycastle.asn1.BERSequence;
import java.util.Enumeration;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class ContentInfo extends ASN1Object implements PKCSObjectIdentifiers {
    public ASN1Encodable content;
    public ASN1ObjectIdentifier contentType;
    public boolean isBer = true;

    public ContentInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1Object aSN1Object) {
        this.contentType = aSN1ObjectIdentifier;
        this.content = aSN1Object;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, com.android.org.bouncycastle.asn1.pkcs.ContentInfo] */
    public static ContentInfo getInstance(Object obj) {
        if (obj instanceof ContentInfo) {
            return (ContentInfo) obj;
        }
        if (obj != null) {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(obj);
            var obj2 = new Object();
            obj2.isBer = true;
            Enumeration objects = aSN1Sequence.getObjects();
            obj2.contentType = (ASN1ObjectIdentifier) objects.nextElement();
            if (objects.hasMoreElements()) {
                obj2.content = ((ASN1TaggedObject) objects.nextElement()).obj.toASN1Primitive();
            }
            obj2.isBer = aSN1Sequence instanceof BERSequence;
            return obj2;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.ASN1Primitive, com.android.org.bouncycastle.asn1.DLSequence] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(2);
        aSN1EncodableVector.add(this.contentType);
        ASN1Encodable aSN1Encodable = this.content;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new ASN1TaggedObject(true, 0, aSN1Encodable));
        }
        if (this.isBer) {
            return new ASN1Sequence(aSN1EncodableVector);
        }
        var aSN1Sequence = new ASN1Sequence(aSN1EncodableVector);
        aSN1Sequence.bodyLength = -1;
        return aSN1Sequence;
    }
}
