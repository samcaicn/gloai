package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1EncodableVector;
import com.android.org.bouncycastle.asn1.ASN1GeneralizedTime;
import com.android.org.bouncycastle.asn1.ASN1Integer;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import com.android.org.bouncycastle.asn1.ASN1UTCTime;
import com.android.org.bouncycastle.asn1.DERBitString;
import com.android.org.bouncycastle.asn1.x500.X500Name;
import com.android.org.bouncycastle.asn1.x509.TBSCertList;
import java.util.Enumeration;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class CertificateList extends ASN1Object {
    public int hashCodeValue;
    public boolean isHashCodeSet;
    public DERBitString sig;
    public AlgorithmIdentifier sigAlgId;
    public TBSCertList tbsCertList;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, com.android.org.bouncycastle.asn1.x509.CertificateList] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, com.android.org.bouncycastle.asn1.x509.TBSCertList] */
    public static CertificateList getInstance(Object obj) {
        if (obj instanceof CertificateList) {
            return (CertificateList) obj;
        }
        TBSCertList tBSCertList = null;
        if (obj == null) {
            return null;
        }
        ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(obj);
        var obj2 = new Object();
        int i = 0;
        obj2.isHashCodeSet = false;
        if (aSN1Sequence.size() == 3) {
            ASN1Encodable objectAt = aSN1Sequence.getObjectAt(0);
            if (objectAt instanceof TBSCertList) {
                tBSCertList = (TBSCertList) objectAt;
            } else if (objectAt != null) {
                ASN1Sequence aSN1Sequence2 = ASN1Sequence.getInstance(objectAt);
                var obj3 = new Object();
                if (aSN1Sequence2.size() >= 3 && aSN1Sequence2.size() <= 7) {
                    if (aSN1Sequence2.getObjectAt(0) instanceof ASN1Integer) {
                        obj3.version = ASN1Integer.getInstance(aSN1Sequence2.getObjectAt(0));
                        i = 1;
                    } else {
                        obj3.version = null;
                    }
                    obj3.signature = AlgorithmIdentifier.getInstance(aSN1Sequence2.getObjectAt(i));
                    obj3.issuer = X500Name.getInstance(aSN1Sequence2.getObjectAt(i + 1));
                    int i2 = i + 3;
                    obj3.thisUpdate = Time.getInstance(aSN1Sequence2.getObjectAt(i + 2));
                    if (i2 < aSN1Sequence2.size() && ((aSN1Sequence2.getObjectAt(i2) instanceof ASN1UTCTime) || (aSN1Sequence2.getObjectAt(i2) instanceof ASN1GeneralizedTime) || (aSN1Sequence2.getObjectAt(i2) instanceof Time))) {
                        obj3.nextUpdate = Time.getInstance(aSN1Sequence2.getObjectAt(i2));
                        i2 = i + 4;
                    }
                    if (i2 < aSN1Sequence2.size() && !(aSN1Sequence2.getObjectAt(i2) instanceof ASN1TaggedObject)) {
                        obj3.revokedCertificates = ASN1Sequence.getInstance(aSN1Sequence2.getObjectAt(i2));
                        i2++;
                    }
                    if (i2 < aSN1Sequence2.size() && (aSN1Sequence2.getObjectAt(i2) instanceof ASN1TaggedObject)) {
                        obj3.crlExtensions = Extensions.getInstance(ASN1Sequence.getInstance((ASN1TaggedObject) aSN1Sequence2.getObjectAt(i2), true));
                    }
                    tBSCertList = obj3;
                } else {
                    throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence2.size());
                }
            }
            obj2.tbsCertList = tBSCertList;
            obj2.sigAlgId = AlgorithmIdentifier.getInstance(aSN1Sequence.getObjectAt(1));
            obj2.sig = DERBitString.getInstance(aSN1Sequence.getObjectAt(2));
            return obj2;
        }
        throw new IllegalArgumentException("sequence wrong size for CertificateList");
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.Enumeration, java.lang.Object] */
    public final Enumeration getRevokedCertificateEnumeration() {
        ASN1Sequence aSN1Sequence = this.tbsCertList.revokedCertificates;
        if (aSN1Sequence == null) {
            return new Object();
        }
        return new TBSCertList.RevokedCertificatesEnumeration(aSN1Sequence.getObjects());
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Object
    public final int hashCode() {
        if (!this.isHashCodeSet) {
            this.hashCodeValue = super.hashCode();
            this.isHashCodeSet = true;
        }
        return this.hashCodeValue;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(3);
        aSN1EncodableVector.add(this.tbsCertList);
        aSN1EncodableVector.add(this.sigAlgId);
        aSN1EncodableVector.add(this.sig);
        var aSN1Sequence = new ASN1Sequence(aSN1EncodableVector);
        aSN1Sequence.bodyLength = -1;
        return aSN1Sequence;
    }
}
