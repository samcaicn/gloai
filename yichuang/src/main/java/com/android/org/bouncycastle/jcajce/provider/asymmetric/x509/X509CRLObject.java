package com.android.org.bouncycastle.jcajce.provider.asymmetric.x509;

import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.DERBitString;
import java.security.cert.CRLException;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class X509CRLObject extends X509CRLImpl {
    public final Object cacheLock;
    public volatile int hashValue;
    public volatile boolean hashValueSet;
    public X509CRLInternal internalCRLValue;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Throwable, com.android.org.bouncycastle.jcajce.provider.asymmetric.x509.ExtCRLException, java.security.cert.CRLException] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X509CRLObject(com.android.org.bouncycastle.jcajce.util.JcaJceHelper r9, com.android.org.bouncycastle.asn1.x509.CertificateList r10) {
        /*
            r8 = this;
            java.lang.String r0 = "CRL contents invalid: "
            com.android.org.bouncycastle.asn1.x509.AlgorithmIdentifier r1 = r10.sigAlgId     // Catch: java.lang.Exception -> L71
            java.lang.String r5 = com.android.org.bouncycastle.jcajce.provider.asymmetric.x509.X509SignatureUtil.getSignatureName(r1)     // Catch: java.lang.Exception -> L71
            com.android.org.bouncycastle.asn1.x509.AlgorithmIdentifier r1 = r10.sigAlgId     // Catch: java.lang.Exception -> L5e
            com.android.org.bouncycastle.asn1.ASN1Encodable r1 = r1.parameters     // Catch: java.lang.Exception -> L5e
            r2 = 0
            if (r1 != 0) goto L11
            r6 = r2
            goto L1c
        L11:
            com.android.org.bouncycastle.asn1.ASN1Primitive r1 = r1.toASN1Primitive()     // Catch: java.lang.Exception -> L5e
            java.lang.String r3 = "DER"
            byte[] r0 = r1.getEncoded(r3)     // Catch: java.lang.Exception -> L5e
            r6 = r0
        L1c:
            com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = com.android.org.bouncycastle.asn1.x509.Extension.issuingDistributionPoint     // Catch: java.lang.Exception -> L53
            java.lang.String r0 = r0.identifier     // Catch: java.lang.Exception -> L53
            com.android.org.bouncycastle.asn1.x509.TBSCertList r1 = r10.tbsCertList     // Catch: java.lang.Exception -> L53
            com.android.org.bouncycastle.asn1.x509.Extensions r1 = r1.crlExtensions     // Catch: java.lang.Exception -> L53
            if (r1 == 0) goto L34
            com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier r3 = new com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier     // Catch: java.lang.Exception -> L53
            r3.<init>(r0)     // Catch: java.lang.Exception -> L53
            com.android.org.bouncycastle.asn1.x509.Extension r0 = r1.getExtension(r3)     // Catch: java.lang.Exception -> L53
            if (r0 == 0) goto L34
            com.android.org.bouncycastle.asn1.ASN1OctetString r0 = r0.value     // Catch: java.lang.Exception -> L53
            goto L35
        L34:
            r0 = r2
        L35:
            if (r0 == 0) goto L39
            byte[] r2 = r0.string     // Catch: java.lang.Exception -> L53
        L39:
            if (r2 != 0) goto L3e
            r0 = 0
        L3c:
            r7 = r0
            goto L45
        L3e:
            com.android.org.bouncycastle.asn1.x509.IssuingDistributionPoint r0 = com.android.org.bouncycastle.asn1.x509.IssuingDistributionPoint.getInstance(r2)     // Catch: java.lang.Exception -> L53
            boolean r0 = r0.indirectCRL     // Catch: java.lang.Exception -> L53
            goto L3c
        L45:
            r2 = r8
            r3 = r9
            r4 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            java.lang.Object r9 = new java.lang.Object
            r9.<init>()
            r8.cacheLock = r9
            return
        L53:
            r8 = move-exception
            com.android.org.bouncycastle.jcajce.provider.asymmetric.x509.ExtCRLException r9 = new com.android.org.bouncycastle.jcajce.provider.asymmetric.x509.ExtCRLException
            java.lang.String r10 = "Exception reading IssuingDistributionPoint"
            r9.<init>(r10)
            r9.cause = r8
            throw r9
        L5e:
            r8 = move-exception
            java.security.cert.CRLException r9 = new java.security.cert.CRLException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r0)
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            r9.<init>(r8)
            throw r9
        L71:
            r8 = move-exception
            java.security.cert.CRLException r9 = new java.security.cert.CRLException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r0)
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            r9.<init>(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLObject.<init>(com.android.org.bouncycastle.jcajce.util.JcaJceHelper, com.android.org.bouncycastle.asn1.x509.CertificateList):void");
    }

    @Override // java.security.cert.X509CRL
    public final boolean equals(Object obj) {
        DERBitString dERBitString;
        if (this == obj) {
            return true;
        }
        if (obj instanceof X509CRLObject) {
            X509CRLObject x509CRLObject = (X509CRLObject) obj;
            if (this.hashValueSet && x509CRLObject.hashValueSet) {
                if (this.hashValue != x509CRLObject.hashValue) {
                    return false;
                }
            } else if ((this.internalCRLValue == null || x509CRLObject.internalCRLValue == null) && (dERBitString = this.c.sig) != null && !dERBitString.equals((ASN1Primitive) x509CRLObject.c.sig)) {
                return false;
            }
        }
        return getInternalCRL().equals(obj);
    }

    public final X509CRLInternal getInternalCRL() {
        byte[] bArr;
        X509CRLInternal x509CRLInternal;
        synchronized (this.cacheLock) {
            try {
                X509CRLInternal x509CRLInternal2 = this.internalCRLValue;
                if (x509CRLInternal2 != null) {
                    return x509CRLInternal2;
                }
                try {
                    bArr = getEncoded();
                } catch (CRLException unused) {
                    bArr = null;
                }
                X509CRLInternal x509CRLInternal3 = new X509CRLInternal(this.bcHelper, this.c, this.sigAlgName, this.sigAlgParams, this.isIndirect, bArr);
                synchronized (this.cacheLock) {
                    try {
                        if (this.internalCRLValue == null) {
                            this.internalCRLValue = x509CRLInternal3;
                        }
                        x509CRLInternal = this.internalCRLValue;
                    } finally {
                    }
                }
                return x509CRLInternal;
            } finally {
            }
        }
    }

    @Override // java.security.cert.X509CRL
    public final int hashCode() {
        if (!this.hashValueSet) {
            this.hashValue = getInternalCRL().hashCode();
            this.hashValueSet = true;
        }
        return this.hashValue;
    }
}
