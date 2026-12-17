package com.android.org.bouncycastle.asn1.pkcs;

import com.android.org.bouncycastle.asn1.ASN1EncodableVector;
import com.android.org.bouncycastle.asn1.ASN1Integer;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import com.android.org.bouncycastle.asn1.DERNull;
import com.android.org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import com.android.org.bouncycastle.asn1.x509.AlgorithmIdentifier;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class RSASSAPSSparams extends ASN1Object {
    public static final AlgorithmIdentifier DEFAULT_HASH_ALGORITHM;
    public static final AlgorithmIdentifier DEFAULT_MASK_GEN_FUNCTION;
    public static final ASN1Integer DEFAULT_SALT_LENGTH;
    public static final ASN1Integer DEFAULT_TRAILER_FIELD;
    public AlgorithmIdentifier hashAlgorithm;
    public AlgorithmIdentifier maskGenAlgorithm;
    public ASN1Integer saltLength;
    public ASN1Integer trailerField;

    static {
        AlgorithmIdentifier algorithmIdentifier = new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, DERNull.INSTANCE);
        DEFAULT_HASH_ALGORITHM = algorithmIdentifier;
        DEFAULT_MASK_GEN_FUNCTION = new AlgorithmIdentifier(PKCSObjectIdentifiers.id_mgf1, algorithmIdentifier);
        DEFAULT_SALT_LENGTH = new ASN1Integer(20L);
        DEFAULT_TRAILER_FIELD = new ASN1Integer(1L);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, com.android.org.bouncycastle.asn1.pkcs.RSASSAPSSparams] */
    public static RSASSAPSSparams getInstance(Object obj) {
        if (obj instanceof RSASSAPSSparams) {
            return (RSASSAPSSparams) obj;
        }
        if (obj != null) {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(obj);
            var obj2 = new Object();
            obj2.hashAlgorithm = DEFAULT_HASH_ALGORITHM;
            obj2.maskGenAlgorithm = DEFAULT_MASK_GEN_FUNCTION;
            obj2.saltLength = DEFAULT_SALT_LENGTH;
            obj2.trailerField = DEFAULT_TRAILER_FIELD;
            for (int i = 0; i != aSN1Sequence.size(); i++) {
                ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1Sequence.getObjectAt(i);
                int i2 = aSN1TaggedObject.tagNo;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                obj2.trailerField = ASN1Integer.getInstance(aSN1TaggedObject, true);
                            } else {
                                throw new IllegalArgumentException("unknown tag");
                            }
                        } else {
                            obj2.saltLength = ASN1Integer.getInstance(aSN1TaggedObject, true);
                        }
                    } else {
                        obj2.maskGenAlgorithm = AlgorithmIdentifier.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, true));
                    }
                } else {
                    obj2.hashAlgorithm = AlgorithmIdentifier.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, true));
                }
            }
            return obj2;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(4);
        AlgorithmIdentifier algorithmIdentifier = DEFAULT_HASH_ALGORITHM;
        AlgorithmIdentifier algorithmIdentifier2 = this.hashAlgorithm;
        if (!algorithmIdentifier2.equals(algorithmIdentifier)) {
            aSN1EncodableVector.add(new ASN1TaggedObject(true, 0, algorithmIdentifier2));
        }
        AlgorithmIdentifier algorithmIdentifier3 = DEFAULT_MASK_GEN_FUNCTION;
        AlgorithmIdentifier algorithmIdentifier4 = this.maskGenAlgorithm;
        if (!algorithmIdentifier4.equals(algorithmIdentifier3)) {
            aSN1EncodableVector.add(new ASN1TaggedObject(true, 1, algorithmIdentifier4));
        }
        ASN1Integer aSN1Integer = DEFAULT_SALT_LENGTH;
        ASN1Integer aSN1Integer2 = this.saltLength;
        if (!aSN1Integer2.equals((ASN1Primitive) aSN1Integer)) {
            aSN1EncodableVector.add(new ASN1TaggedObject(true, 2, aSN1Integer2));
        }
        ASN1Integer aSN1Integer3 = DEFAULT_TRAILER_FIELD;
        ASN1Integer aSN1Integer4 = this.trailerField;
        if (!aSN1Integer4.equals((ASN1Primitive) aSN1Integer3)) {
            aSN1EncodableVector.add(new ASN1TaggedObject(true, 3, aSN1Integer4));
        }
        var aSN1Sequence = new ASN1Sequence(aSN1EncodableVector);
        aSN1Sequence.bodyLength = -1;
        return aSN1Sequence;
    }
}
