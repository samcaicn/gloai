package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1EncodableVector;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.DERBitString;
import java.util.Enumeration;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SubjectPublicKeyInfo extends ASN1Object {
    public AlgorithmIdentifier algId;
    public DERBitString keyData;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, com.android.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo] */
    public static SubjectPublicKeyInfo getInstance(Object obj) {
        if (obj instanceof SubjectPublicKeyInfo) {
            return (SubjectPublicKeyInfo) obj;
        }
        if (obj != null) {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(obj);
            var obj2 = new Object();
            if (aSN1Sequence.size() == 2) {
                Enumeration objects = aSN1Sequence.getObjects();
                obj2.algId = AlgorithmIdentifier.getInstance(objects.nextElement());
                obj2.keyData = DERBitString.getInstance(objects.nextElement());
                return obj2;
            }
            throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence.size());
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(2);
        aSN1EncodableVector.add(this.algId);
        aSN1EncodableVector.add(this.keyData);
        var aSN1Sequence = new ASN1Sequence(aSN1EncodableVector);
        aSN1Sequence.bodyLength = -1;
        return aSN1Sequence;
    }
}
