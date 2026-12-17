package com.android.org.bouncycastle.asn1.pkcs;

import com.android.org.bouncycastle.asn1.ASN1EncodableVector;
import com.android.org.bouncycastle.asn1.ASN1Integer;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1OctetString;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1Set;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import com.android.org.bouncycastle.asn1.DERBitString;
import com.android.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import com.android.org.bouncycastle.util.BigIntegers;
import java.util.Enumeration;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class PrivateKeyInfo extends ASN1Object {
    public ASN1Set attributes;
    public ASN1OctetString privateKey;
    public AlgorithmIdentifier privateKeyAlgorithm;
    public DERBitString publicKey;
    public ASN1Integer version = new ASN1Integer(BigIntegers.ZERO);

    public PrivateKeyInfo(AlgorithmIdentifier algorithmIdentifier, ASN1Primitive aSN1Primitive) {
        this.privateKeyAlgorithm = algorithmIdentifier;
        aSN1Primitive.getClass();
        this.privateKey = new ASN1OctetString(aSN1Primitive.getEncoded("DER"));
        this.attributes = null;
        this.publicKey = null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.asn1.pkcs.PrivateKeyInfo, java.lang.Object] */
    public static PrivateKeyInfo getInstance(Object obj) {
        if (obj instanceof PrivateKeyInfo) {
            return (PrivateKeyInfo) obj;
        }
        if (obj != null) {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(obj);
            var obj2 = new Object();
            Enumeration objects = aSN1Sequence.getObjects();
            ASN1Integer aSN1Integer = ASN1Integer.getInstance(objects.nextElement());
            obj2.version = aSN1Integer;
            int intValueExact = aSN1Integer.intValueExact();
            if (intValueExact >= 0 && intValueExact <= 1) {
                obj2.privateKeyAlgorithm = AlgorithmIdentifier.getInstance(objects.nextElement());
                obj2.privateKey = ASN1OctetString.getInstance(objects.nextElement());
                int i = -1;
                while (objects.hasMoreElements()) {
                    ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) objects.nextElement();
                    int i2 = aSN1TaggedObject.tagNo;
                    if (i2 > i) {
                        if (i2 != 0) {
                            if (i2 == 1) {
                                if (intValueExact >= 1) {
                                    obj2.publicKey = DERBitString.getInstance(aSN1TaggedObject);
                                } else {
                                    throw new IllegalArgumentException("'publicKey' requires version v2(1) or later");
                                }
                            } else {
                                throw new IllegalArgumentException("unknown optional field in private key info");
                            }
                        } else {
                            obj2.attributes = ASN1Set.getInstance(aSN1TaggedObject);
                        }
                        i = i2;
                    } else {
                        throw new IllegalArgumentException("invalid optional field in private key info");
                    }
                }
                return obj2;
            }
            throw new IllegalArgumentException("invalid version for private key info");
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(5);
        aSN1EncodableVector.add(this.version);
        aSN1EncodableVector.add(this.privateKeyAlgorithm);
        aSN1EncodableVector.add(this.privateKey);
        ASN1Set aSN1Set = this.attributes;
        if (aSN1Set != null) {
            aSN1EncodableVector.add(new ASN1TaggedObject(false, 0, aSN1Set));
        }
        DERBitString dERBitString = this.publicKey;
        if (dERBitString != null) {
            aSN1EncodableVector.add(new ASN1TaggedObject(false, 1, dERBitString));
        }
        var aSN1Sequence = new ASN1Sequence(aSN1EncodableVector);
        aSN1Sequence.bodyLength = -1;
        return aSN1Sequence;
    }
}
