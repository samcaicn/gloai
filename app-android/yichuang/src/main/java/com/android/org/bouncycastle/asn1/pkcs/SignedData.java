package com.android.org.bouncycastle.asn1.pkcs;

import com.android.org.bouncycastle.asn1.ASN1EncodableVector;
import com.android.org.bouncycastle.asn1.ASN1Integer;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1Set;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import java.util.Enumeration;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SignedData extends ASN1Object implements PKCSObjectIdentifiers {
    public ASN1Set certificates;
    public ContentInfo contentInfo;
    public ASN1Set crls;
    public ASN1Set digestAlgorithms;
    public ASN1Set signerInfos;
    public ASN1Integer version;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.asn1.pkcs.SignedData, java.lang.Object] */
    public static SignedData getInstance(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence instanceof SignedData) {
            return (SignedData) aSN1Sequence;
        }
        if (aSN1Sequence != 0) {
            ASN1Sequence aSN1Sequence2 = ASN1Sequence.getInstance(aSN1Sequence);
            var obj = new Object();
            Enumeration objects = aSN1Sequence2.getObjects();
            obj.version = (ASN1Integer) objects.nextElement();
            obj.digestAlgorithms = (ASN1Set) objects.nextElement();
            obj.contentInfo = ContentInfo.getInstance(objects.nextElement());
            while (objects.hasMoreElements()) {
                ASN1Primitive aSN1Primitive = (ASN1Primitive) objects.nextElement();
                if (aSN1Primitive instanceof ASN1TaggedObject) {
                    ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1Primitive;
                    int i = aSN1TaggedObject.tagNo;
                    if (i != 0) {
                        if (i == 1) {
                            obj.crls = ASN1Set.getInstance(aSN1TaggedObject);
                        } else {
                            throw new IllegalArgumentException("unknown tag value " + aSN1TaggedObject.tagNo);
                        }
                    } else {
                        obj.certificates = ASN1Set.getInstance(aSN1TaggedObject);
                    }
                } else {
                    obj.signerInfos = (ASN1Set) aSN1Primitive;
                }
            }
            return obj;
        }
        return null;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(6);
        aSN1EncodableVector.add(this.version);
        aSN1EncodableVector.add(this.digestAlgorithms);
        aSN1EncodableVector.add(this.contentInfo);
        ASN1Set aSN1Set = this.certificates;
        if (aSN1Set != null) {
            aSN1EncodableVector.add(new ASN1TaggedObject(false, 0, aSN1Set));
        }
        ASN1Set aSN1Set2 = this.crls;
        if (aSN1Set2 != null) {
            aSN1EncodableVector.add(new ASN1TaggedObject(false, 1, aSN1Set2));
        }
        aSN1EncodableVector.add(this.signerInfos);
        return new ASN1Sequence(aSN1EncodableVector);
    }
}
