package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.DERBitString;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class Certificate extends ASN1Object {
    public ASN1Sequence seq;
    public DERBitString sig;
    public AlgorithmIdentifier sigAlgId;
    public TBSCertificate tbsCert;

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.asn1.x509.Certificate, java.lang.Object] */
    public static Certificate getInstance(Object obj) {
        if (obj instanceof Certificate) {
            return (Certificate) obj;
        }
        if (obj != null) {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(obj);
            var obj2 = new Object();
            obj2.seq = aSN1Sequence;
            if (aSN1Sequence.size() == 3) {
                obj2.tbsCert = TBSCertificate.getInstance(aSN1Sequence.getObjectAt(0));
                obj2.sigAlgId = AlgorithmIdentifier.getInstance(aSN1Sequence.getObjectAt(1));
                obj2.sig = DERBitString.getInstance(aSN1Sequence.getObjectAt(2));
                return obj2;
            }
            throw new IllegalArgumentException("sequence wrong size for a certificate");
        }
        return null;
    }

    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        return this.seq;
    }
}
