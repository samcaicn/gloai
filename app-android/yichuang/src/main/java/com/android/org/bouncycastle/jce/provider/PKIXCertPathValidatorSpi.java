package com.android.org.bouncycastle.jce.provider;

import com.android.org.bouncycastle.asn1.x509.TBSCertificate;
import com.android.org.bouncycastle.jcajce.util.BCJcaJceHelper;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class PKIXCertPathValidatorSpi extends CertPathValidatorSpi {
    public final BCJcaJceHelper helper;
    public final boolean isForCRLCheck;

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public abstract class NoPreloadHolder {
        public static final CertBlocklist blocklist = new CertBlocklist();
    }

    public PKIXCertPathValidatorSpi() {
        this(false);
    }

    public static void checkCertificate(X509Certificate x509Certificate) {
        try {
            TBSCertificate.getInstance(x509Certificate.getTBSCertificate());
        } catch (IllegalArgumentException e) {
            throw new AnnotatedException(e.getMessage());
        } catch (CertificateEncodingException e2) {
            throw new AnnotatedException("unable to process TBSCertificate", e2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:257:0x081c, code lost:
    
        r18 = r1;
        r1 = r14[r4].iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0828, code lost:
    
        if (r1.hasNext() == false) goto L645;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x082a, code lost:
    
        r12 = (com.android.org.bouncycastle.jce.provider.PKIXPolicyNode) r1.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0836, code lost:
    
        if ("2.5.29.32.0".equals(r12.validPolicy) == false) goto L652;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x083e, code lost:
    
        r1 = ((com.android.org.bouncycastle.asn1.ASN1Sequence) com.android.org.bouncycastle.jce.provider.CertPathValidatorUtilities.getExtensionValue(r5, r2)).getObjects();
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0846, code lost:
    
        if (r1.hasMoreElements() == false) goto L653;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0848, code lost:
    
        r15 = com.android.org.bouncycastle.asn1.x509.PolicyInformation.getInstance(r1.nextElement());
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0850, code lost:
    
        r19 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x085a, code lost:
    
        if ("2.5.29.32.0".equals(r15.policyIdentifier.identifier) == false) goto L349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x086e, code lost:
    
        r1 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0862, code lost:
    
        r37 = com.android.org.bouncycastle.jce.provider.CertPathValidatorUtilities.getQualifierSet(r15.policyQualifiers);
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0880, code lost:
    
        if (r5.getCriticalExtensionOIDs() == null) goto L357;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0882, code lost:
    
        r39 = r5.getCriticalExtensionOIDs().contains(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x088f, code lost:
    
        r1 = (com.android.org.bouncycastle.jce.provider.PKIXPolicyNode) r12.parent;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0899, code lost:
    
        if ("2.5.29.32.0".equals(r1.validPolicy) == false) goto L646;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x089b, code lost:
    
        r12 = new com.android.org.bouncycastle.jce.provider.PKIXPolicyNode(new java.util.ArrayList(), r4, (java.util.Set) r13.get(r6), r1, r37, r6, r39);
        r1.children.add(r12);
        r12.parent = r1;
        r14[r4].add(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x088d, code lost:
    
        r39 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0865, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x086d, code lost:
    
        throw new com.android.org.bouncycastle.jce.exception.ExtCertPathValidatorException("Policy qualifier info set could not be decoded.", r0, r52, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0871, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0879, code lost:
    
        throw new java.security.cert.CertPathValidatorException("Policy information could not be decoded.", r0, r52, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x087a, code lost:
    
        r37 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x08c3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x08cb, code lost:
    
        throw new com.android.org.bouncycastle.jce.exception.ExtCertPathValidatorException("Certificate policies extension could not be decoded.", r0, r52, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0943, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v23, types: [com.android.org.bouncycastle.asn1.x509.GeneralName, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.android.org.bouncycastle.asn1.x509.PKIXNameConstraintValidator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object, com.android.org.bouncycastle.jce.provider.PKIXNameConstraintValidator] */
    @Override // java.security.cert.CertPathValidatorSpi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.security.cert.CertPathValidatorResult engineValidate(java.security.cert.CertPath r52, java.security.cert.CertPathParameters r53) throws java.security.cert.CertPathValidatorException, java.security.InvalidAlgorithmParameterException {
        /*
            Method dump skipped, instructions count: 3325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi.engineValidate(java.security.cert.CertPath, java.security.cert.CertPathParameters):java.security.cert.CertPathValidatorResult");
    }

    public PKIXCertPathValidatorSpi(boolean z) {
        this.helper = new BCJcaJceHelper();
        this.isForCRLCheck = z;
    }
}
