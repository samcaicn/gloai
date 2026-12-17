package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1EncodableVector;
import com.android.org.bouncycastle.asn1.ASN1Integer;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import com.android.org.bouncycastle.asn1.DERBitString;
import com.android.org.bouncycastle.asn1.x500.X500Name;
import com.android.org.bouncycastle.util.BigIntegers;
import com.android.org.bouncycastle.util.Properties;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class TBSCertificate extends ASN1Object {
    public Time endDate;
    public Extensions extensions;
    public X500Name issuer;
    public DERBitString issuerUniqueId;
    public ASN1Sequence seq;
    public ASN1Integer serialNumber;
    public AlgorithmIdentifier signature;
    public Time startDate;
    public X500Name subject;
    public SubjectPublicKeyInfo subjectPublicKeyInfo;
    public DERBitString subjectUniqueId;
    public ASN1Integer version;

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.asn1.x509.TBSCertificate, java.lang.Object] */
    public static TBSCertificate getInstance(Object obj) {
        int i;
        boolean z;
        boolean z2;
        if (obj instanceof TBSCertificate) {
            return (TBSCertificate) obj;
        }
        if (obj != null) {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(obj);
            var obj2 = new Object();
            obj2.seq = aSN1Sequence;
            if (aSN1Sequence.getObjectAt(0) instanceof ASN1TaggedObject) {
                obj2.version = ASN1Integer.getInstance((ASN1TaggedObject) aSN1Sequence.getObjectAt(0), true);
                i = 0;
            } else {
                obj2.version = new ASN1Integer(0L);
                i = -1;
            }
            if (obj2.version.hasValue(BigInteger.valueOf(0L))) {
                z2 = false;
                z = true;
            } else if (obj2.version.hasValue(BigInteger.valueOf(1L))) {
                z = false;
                z2 = true;
            } else if (obj2.version.hasValue(BigInteger.valueOf(2L))) {
                z = false;
                z2 = false;
            } else {
                throw new IllegalArgumentException("version number not recognised");
            }
            obj2.serialNumber = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(i + 1));
            obj2.signature = AlgorithmIdentifier.getInstance(aSN1Sequence.getObjectAt(i + 2));
            obj2.issuer = X500Name.getInstance(aSN1Sequence.getObjectAt(i + 3));
            ASN1Sequence aSN1Sequence2 = (ASN1Sequence) aSN1Sequence.getObjectAt(i + 4);
            obj2.startDate = Time.getInstance(aSN1Sequence2.getObjectAt(0));
            obj2.endDate = Time.getInstance(aSN1Sequence2.getObjectAt(1));
            obj2.subject = X500Name.getInstance(aSN1Sequence.getObjectAt(i + 5));
            int i2 = i + 6;
            obj2.subjectPublicKeyInfo = SubjectPublicKeyInfo.getInstance(aSN1Sequence.getObjectAt(i2));
            int size = (aSN1Sequence.size() - i2) - 1;
            if (size != 0 && z) {
                throw new IllegalArgumentException("version 1 certificate contains extra data");
            }
            while (size > 0) {
                ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1Sequence.getObjectAt(i2 + size);
                int i3 = aSN1TaggedObject.tagNo;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            if (!z2) {
                                obj2.extensions = Extensions.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, true));
                            } else {
                                throw new IllegalArgumentException("version 2 certificate cannot contain extensions");
                            }
                        } else {
                            throw new IllegalArgumentException("Unknown tag encountered in structure: " + aSN1TaggedObject.tagNo);
                        }
                    } else {
                        obj2.subjectUniqueId = DERBitString.getInstance(aSN1TaggedObject);
                    }
                } else {
                    obj2.issuerUniqueId = DERBitString.getInstance(aSN1TaggedObject);
                }
                size--;
            }
            return obj2;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Encodable] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Encodable] */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        String propertyValue = Properties.getPropertyValue("com.android.org.bouncycastle.x509.allow_non-der_tbscert");
        ASN1Sequence aSN1Sequence = this.seq;
        if (propertyValue != null) {
            if (Properties.isOverrideSet("com.android.org.bouncycastle.x509.allow_non-der_tbscert")) {
                return aSN1Sequence;
            }
            ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
            BigInteger bigInteger = BigIntegers.ZERO;
            ASN1Integer aSN1Integer = this.version;
            if (!aSN1Integer.hasValue(bigInteger)) {
                aSN1EncodableVector.add(new ASN1TaggedObject(true, 0, aSN1Integer));
            }
            aSN1EncodableVector.add(this.serialNumber);
            aSN1EncodableVector.add(this.signature);
            aSN1EncodableVector.add(this.issuer);
            ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector(2);
            aSN1EncodableVector2.add(this.startDate);
            aSN1EncodableVector2.add(this.endDate);
            var aSN1Sequence2 = new ASN1Sequence(aSN1EncodableVector2);
            aSN1Sequence2.bodyLength = -1;
            aSN1EncodableVector.add(aSN1Sequence2);
            X500Name x500Name = this.subject;
            if (x500Name != null) {
                aSN1EncodableVector.add(x500Name);
            } else {
                var aSN1Sequence3 = new ASN1Sequence();
                aSN1Sequence3.bodyLength = -1;
                aSN1EncodableVector.add(aSN1Sequence3);
            }
            aSN1EncodableVector.add(this.subjectPublicKeyInfo);
            DERBitString dERBitString = this.issuerUniqueId;
            if (dERBitString != null) {
                aSN1EncodableVector.add(new ASN1TaggedObject(false, 1, dERBitString));
            }
            DERBitString dERBitString2 = this.subjectUniqueId;
            if (dERBitString2 != null) {
                aSN1EncodableVector.add(new ASN1TaggedObject(false, 2, dERBitString2));
            }
            Extensions extensions = this.extensions;
            if (extensions != null) {
                aSN1EncodableVector.add(new ASN1TaggedObject(true, 3, extensions));
            }
            var aSN1Sequence4 = new ASN1Sequence(aSN1EncodableVector);
            aSN1Sequence4.bodyLength = -1;
            return aSN1Sequence4;
        }
        return aSN1Sequence;
    }
}
