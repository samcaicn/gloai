package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1EncodableVector;
import com.android.org.bouncycastle.asn1.ASN1Integer;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1OctetString;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.util.Enumeration;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class AuthorityKeyIdentifier extends ASN1Object {
    public GeneralNames certissuer;
    public ASN1Integer certserno;
    public ASN1OctetString keyidentifier;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.android.org.bouncycastle.asn1.x509.AuthorityKeyIdentifier, java.lang.Object] */
    public static AuthorityKeyIdentifier getInstance(Object obj) {
        if (obj instanceof AuthorityKeyIdentifier) {
            return (AuthorityKeyIdentifier) obj;
        }
        if (obj == null) {
            return null;
        }
        ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(obj);
        var obj2 = new Object();
        obj2.keyidentifier = null;
        obj2.certissuer = null;
        obj2.certserno = null;
        Enumeration objects = aSN1Sequence.getObjects();
        while (objects.hasMoreElements()) {
            ASN1TaggedObject aSN1TaggedObject = ASN1TaggedObject.getInstance(objects.nextElement());
            int i = aSN1TaggedObject.tagNo;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        obj2.certserno = ASN1Integer.getInstance(aSN1TaggedObject, false);
                    } else {
                        throw new IllegalArgumentException("illegal tag");
                    }
                } else {
                    obj2.certissuer = new GeneralNames(ASN1Sequence.getInstance(aSN1TaggedObject, false));
                }
            } else {
                obj2.keyidentifier = ASN1OctetString.getInstance(aSN1TaggedObject);
            }
        }
        return obj2;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(3);
        ASN1OctetString aSN1OctetString = this.keyidentifier;
        if (aSN1OctetString != null) {
            aSN1EncodableVector.add(new ASN1TaggedObject(false, 0, aSN1OctetString));
        }
        GeneralNames generalNames = this.certissuer;
        if (generalNames != null) {
            aSN1EncodableVector.add(new ASN1TaggedObject(false, 1, generalNames));
        }
        ASN1Integer aSN1Integer = this.certserno;
        if (aSN1Integer != null) {
            aSN1EncodableVector.add(new ASN1TaggedObject(false, 2, aSN1Integer));
        }
        var aSN1Sequence = new ASN1Sequence(aSN1EncodableVector);
        aSN1Sequence.bodyLength = -1;
        return aSN1Sequence;
    }

    public final String toString() {
        String str;
        ASN1OctetString aSN1OctetString = this.keyidentifier;
        if (aSN1OctetString != null) {
            str = Hex.toHexString(aSN1OctetString.string);
        } else {
            str = "null";
        }
        return "AuthorityKeyIdentifier: KeyID(" + str + ")";
    }
}
