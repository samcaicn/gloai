package com.android.org.bouncycastle.jce.provider;

import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1EncodableVector;
import com.android.org.bouncycastle.asn1.ASN1Integer;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import com.android.org.bouncycastle.asn1.x500.X500Name;
import com.android.org.bouncycastle.asn1.x509.BasicConstraints;
import com.android.org.bouncycastle.asn1.x509.DistributionPoint;
import com.android.org.bouncycastle.asn1.x509.DistributionPointName;
import com.android.org.bouncycastle.asn1.x509.Extension;
import com.android.org.bouncycastle.asn1.x509.GeneralName;
import com.android.org.bouncycastle.asn1.x509.GeneralNames;
import com.android.org.bouncycastle.asn1.x509.IssuingDistributionPoint;
import com.android.org.bouncycastle.asn1.x509.ReasonFlags;
import com.android.org.bouncycastle.jcajce.PKIXCertStoreSelector;
import com.android.org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import com.android.org.bouncycastle.jcajce.PKIXExtendedParameters;
import com.android.org.bouncycastle.jcajce.provider.symmetric.util.ClassUtil;
import com.android.org.bouncycastle.jcajce.util.BCJcaJceHelper;
import com.android.org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import com.android.org.bouncycastle.util.Arrays;
import java.io.IOException;
import java.math.BigInteger;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertSelector;
import java.security.cert.Certificate;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.X509CRL;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class RFC3280CertPathUtilities {
    public static final String AUTHORITY_KEY_IDENTIFIER;
    public static final String BASIC_CONSTRAINTS;
    public static final String CERTIFICATE_POLICIES;
    public static final String CRL_DISTRIBUTION_POINTS;
    public static final String DELTA_CRL_INDICATOR;
    public static final String INHIBIT_ANY_POLICY;
    public static final String ISSUING_DISTRIBUTION_POINT;
    public static final String KEY_USAGE;
    public static final String NAME_CONSTRAINTS;
    public static final String POLICY_CONSTRAINTS;
    public static final String POLICY_MAPPINGS;
    public static final String SUBJECT_ALTERNATIVE_NAME;
    public static final String[] crlReasons;

    static {
        ClassUtil.loadClass(RFC3280CertPathUtilities.class, "java.security.cert.PKIXRevocationChecker");
        CERTIFICATE_POLICIES = Extension.certificatePolicies.identifier;
        POLICY_MAPPINGS = Extension.policyMappings.identifier;
        INHIBIT_ANY_POLICY = Extension.inhibitAnyPolicy.identifier;
        ISSUING_DISTRIBUTION_POINT = Extension.issuingDistributionPoint.identifier;
        Extension.freshestCRL.getClass();
        DELTA_CRL_INDICATOR = Extension.deltaCRLIndicator.identifier;
        POLICY_CONSTRAINTS = Extension.policyConstraints.identifier;
        BASIC_CONSTRAINTS = Extension.basicConstraints.identifier;
        CRL_DISTRIBUTION_POINTS = Extension.cRLDistributionPoints.identifier;
        SUBJECT_ALTERNATIVE_NAME = Extension.subjectAlternativeName.identifier;
        NAME_CONSTRAINTS = Extension.nameConstraints.identifier;
        AUTHORITY_KEY_IDENTIFIER = Extension.authorityKeyIdentifier.identifier;
        KEY_USAGE = Extension.keyUsage.identifier;
        Extension.cRLNumber.getClass();
        crlReasons = new String[]{"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x01c4, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void checkCRL(com.android.org.bouncycastle.jcajce.PKIXCertRevocationCheckerParameters r20, com.android.org.bouncycastle.asn1.x509.DistributionPoint r21, com.android.org.bouncycastle.jcajce.PKIXExtendedParameters r22, java.util.Date r23, java.util.Date r24, java.security.cert.X509Certificate r25, java.security.cert.X509Certificate r26, java.security.PublicKey r27, com.android.org.bouncycastle.jce.provider.CertStatus r28, com.android.org.bouncycastle.jce.provider.ReasonsMask r29, java.util.List r30, com.android.org.bouncycastle.jcajce.util.BCJcaJceHelper r31) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.jce.provider.RFC3280CertPathUtilities.checkCRL(com.android.org.bouncycastle.jcajce.PKIXCertRevocationCheckerParameters, com.android.org.bouncycastle.asn1.x509.DistributionPoint, com.android.org.bouncycastle.jcajce.PKIXExtendedParameters, java.util.Date, java.util.Date, java.security.cert.X509Certificate, java.security.cert.X509Certificate, java.security.PublicKey, com.android.org.bouncycastle.jce.provider.CertStatus, com.android.org.bouncycastle.jce.provider.ReasonsMask, java.util.List, com.android.org.bouncycastle.jcajce.util.BCJcaJceHelper):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x013c  */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.android.org.bouncycastle.jce.provider.CertStatus, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.android.org.bouncycastle.asn1.x509.GeneralNames, com.android.org.bouncycastle.asn1.x509.ReasonFlags] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.android.org.bouncycastle.asn1.x509.DistributionPoint, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, com.android.org.bouncycastle.asn1.x509.DistributionPointName] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void checkCRLs(com.android.org.bouncycastle.jcajce.PKIXCertRevocationCheckerParameters r22, com.android.org.bouncycastle.jcajce.PKIXExtendedParameters r23, java.util.Date r24, java.util.Date r25, java.security.cert.X509Certificate r26, java.security.cert.X509Certificate r27, java.security.PublicKey r28, java.util.List r29, com.android.org.bouncycastle.jcajce.util.BCJcaJceHelper r30) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.jce.provider.RFC3280CertPathUtilities.checkCRLs(com.android.org.bouncycastle.jcajce.PKIXCertRevocationCheckerParameters, com.android.org.bouncycastle.jcajce.PKIXExtendedParameters, java.util.Date, java.util.Date, java.security.cert.X509Certificate, java.security.cert.X509Certificate, java.security.PublicKey, java.util.List, com.android.org.bouncycastle.jcajce.util.BCJcaJceHelper):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        r3 = com.android.org.bouncycastle.asn1.ASN1Integer.getInstance(r1, false).intValueExact();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (r3 >= r5) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int prepareNextCertI1(java.security.cert.CertPath r3, int r4, int r5) {
        /*
            java.util.List r0 = r3.getCertificates()
            java.lang.Object r0 = r0.get(r4)
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
            java.lang.String r1 = com.android.org.bouncycastle.jce.provider.RFC3280CertPathUtilities.POLICY_CONSTRAINTS     // Catch: java.lang.Exception -> L42
            com.android.org.bouncycastle.asn1.ASN1Primitive r0 = com.android.org.bouncycastle.jce.provider.CertPathValidatorUtilities.getExtensionValue(r0, r1)     // Catch: java.lang.Exception -> L42
            com.android.org.bouncycastle.asn1.ASN1Sequence r0 = com.android.org.bouncycastle.asn1.ASN1Sequence.getInstance(r0)     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L41
            java.util.Enumeration r0 = r0.getObjects()
        L1a:
            boolean r1 = r0.hasMoreElements()
            if (r1 == 0) goto L41
            java.lang.Object r1 = r0.nextElement()     // Catch: java.lang.IllegalArgumentException -> L38
            com.android.org.bouncycastle.asn1.ASN1TaggedObject r1 = com.android.org.bouncycastle.asn1.ASN1TaggedObject.getInstance(r1)     // Catch: java.lang.IllegalArgumentException -> L38
            int r2 = r1.tagNo     // Catch: java.lang.IllegalArgumentException -> L38
            if (r2 != 0) goto L1a
            r0 = 0
            com.android.org.bouncycastle.asn1.ASN1Integer r0 = com.android.org.bouncycastle.asn1.ASN1Integer.getInstance(r1, r0)     // Catch: java.lang.IllegalArgumentException -> L38
            int r3 = r0.intValueExact()     // Catch: java.lang.IllegalArgumentException -> L38
            if (r3 >= r5) goto L41
            return r3
        L38:
            r5 = move-exception
            com.android.org.bouncycastle.jce.exception.ExtCertPathValidatorException r0 = new com.android.org.bouncycastle.jce.exception.ExtCertPathValidatorException
            java.lang.String r1 = "Policy constraints extension contents cannot be decoded."
            r0.<init>(r1, r5, r3, r4)
            throw r0
        L41:
            return r5
        L42:
            r5 = move-exception
            com.android.org.bouncycastle.jce.exception.ExtCertPathValidatorException r0 = new com.android.org.bouncycastle.jce.exception.ExtCertPathValidatorException
            java.lang.String r1 = "Policy constraints extension cannot be decoded."
            r0.<init>(r1, r5, r3, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.jce.provider.RFC3280CertPathUtilities.prepareNextCertI1(java.security.cert.CertPath, int, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        r4 = com.android.org.bouncycastle.asn1.ASN1Integer.getInstance(r1, false).intValueExact();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r4 >= r6) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int prepareNextCertI2(java.security.cert.CertPath r4, int r5, int r6) {
        /*
            java.util.List r0 = r4.getCertificates()
            java.lang.Object r0 = r0.get(r5)
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
            java.lang.String r1 = com.android.org.bouncycastle.jce.provider.RFC3280CertPathUtilities.POLICY_CONSTRAINTS     // Catch: java.lang.Exception -> L43
            com.android.org.bouncycastle.asn1.ASN1Primitive r0 = com.android.org.bouncycastle.jce.provider.CertPathValidatorUtilities.getExtensionValue(r0, r1)     // Catch: java.lang.Exception -> L43
            com.android.org.bouncycastle.asn1.ASN1Sequence r0 = com.android.org.bouncycastle.asn1.ASN1Sequence.getInstance(r0)     // Catch: java.lang.Exception -> L43
            if (r0 == 0) goto L42
            java.util.Enumeration r0 = r0.getObjects()
        L1a:
            boolean r1 = r0.hasMoreElements()
            if (r1 == 0) goto L42
            java.lang.Object r1 = r0.nextElement()     // Catch: java.lang.IllegalArgumentException -> L39
            com.android.org.bouncycastle.asn1.ASN1TaggedObject r1 = com.android.org.bouncycastle.asn1.ASN1TaggedObject.getInstance(r1)     // Catch: java.lang.IllegalArgumentException -> L39
            int r2 = r1.tagNo     // Catch: java.lang.IllegalArgumentException -> L39
            r3 = 1
            if (r2 != r3) goto L1a
            r0 = 0
            com.android.org.bouncycastle.asn1.ASN1Integer r0 = com.android.org.bouncycastle.asn1.ASN1Integer.getInstance(r1, r0)     // Catch: java.lang.IllegalArgumentException -> L39
            int r4 = r0.intValueExact()     // Catch: java.lang.IllegalArgumentException -> L39
            if (r4 >= r6) goto L42
            return r4
        L39:
            r6 = move-exception
            com.android.org.bouncycastle.jce.exception.ExtCertPathValidatorException r0 = new com.android.org.bouncycastle.jce.exception.ExtCertPathValidatorException
            java.lang.String r1 = "Policy constraints extension contents cannot be decoded."
            r0.<init>(r1, r6, r4, r5)
            throw r0
        L42:
            return r6
        L43:
            r6 = move-exception
            com.android.org.bouncycastle.jce.exception.ExtCertPathValidatorException r0 = new com.android.org.bouncycastle.jce.exception.ExtCertPathValidatorException
            java.lang.String r1 = "Policy constraints extension cannot be decoded."
            r0.<init>(r1, r6, r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.jce.provider.RFC3280CertPathUtilities.prepareNextCertI2(java.security.cert.CertPath, int, int):int");
    }

    public static void prepareNextCertK(CertPath certPath, int i) {
        try {
            BasicConstraints basicConstraints = BasicConstraints.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i), BASIC_CONSTRAINTS));
            if (basicConstraints != null) {
                if (basicConstraints.isCA()) {
                    return;
                } else {
                    throw new CertPathValidatorException("Not a CA certificate", null, certPath, i);
                }
            }
            throw new CertPathValidatorException("Intermediate certificate lacks BasicConstraints", null, certPath, i);
        } catch (Exception e) {
            throw new ExtCertPathValidatorException("Basic constraints extension cannot be decoded.", e, certPath, i);
        }
    }

    public static int prepareNextCertL(CertPath certPath, int i, int i2) {
        if (!CertPathValidatorUtilities.isSelfIssued((X509Certificate) certPath.getCertificates().get(i))) {
            if (i2 > 0) {
                return i2 - 1;
            }
            throw new ExtCertPathValidatorException("Max path length not greater than zero", null, certPath, i);
        }
        return i2;
    }

    public static int prepareNextCertM(CertPath certPath, int i, int i2) {
        BigInteger bigInteger;
        int intValue;
        try {
            BasicConstraints basicConstraints = BasicConstraints.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i), BASIC_CONSTRAINTS));
            if (basicConstraints != null) {
                ASN1Integer aSN1Integer = basicConstraints.pathLenConstraint;
                if (aSN1Integer != null) {
                    bigInteger = aSN1Integer.getValue();
                } else {
                    bigInteger = null;
                }
                if (bigInteger != null && (intValue = bigInteger.intValue()) < i2) {
                    return intValue;
                }
            }
            return i2;
        } catch (Exception e) {
            throw new ExtCertPathValidatorException("Basic constraints extension cannot be decoded.", e, certPath, i);
        }
    }

    public static void prepareNextCertN(CertPath certPath, int i) {
        boolean[] keyUsage = ((X509Certificate) certPath.getCertificates().get(i)).getKeyUsage();
        if (keyUsage != null) {
            if (keyUsage.length <= 5 || !keyUsage[5]) {
                throw new ExtCertPathValidatorException("Issuer certificate keyusage extension is critical and does not permit key signing.", null, certPath, i);
            }
        }
    }

    public static void prepareNextCertO(int i, CertPath certPath, List list, Set set) {
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((PKIXCertPathChecker) it.next()).check(x509Certificate, set);
            } catch (CertPathValidatorException e) {
                throw new CertPathValidatorException(e.getMessage(), e.getCause(), certPath, i);
            }
        }
        if (set.isEmpty()) {
            return;
        }
        throw new ExtCertPathValidatorException("Certificate has unsupported critical extension: " + set, null, certPath, i);
    }

    public static void processCRLB1(DistributionPoint distributionPoint, Object obj, X509CRL x509crl) {
        boolean z;
        ASN1Primitive extensionValue = CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT);
        boolean z2 = true;
        if (extensionValue != null && IssuingDistributionPoint.getInstance(extensionValue).indirectCRL) {
            z = true;
        } else {
            z = false;
        }
        try {
            byte[] encoded = PrincipalUtils.getIssuerPrincipal(x509crl).getEncoded();
            GeneralNames generalNames = distributionPoint.cRLIssuer;
            if (generalNames != null) {
                boolean z3 = false;
                for (GeneralName generalName : generalNames.getNames()) {
                    if (generalName.tag == 4) {
                        try {
                            if (Arrays.areEqual(generalName.obj.toASN1Primitive().getEncoded(), encoded)) {
                                z3 = true;
                            }
                        } catch (IOException e) {
                            throw new AnnotatedException("CRL issuer information from distribution point cannot be decoded.", e);
                        }
                    }
                }
                if (z3 && !z) {
                    throw new AnnotatedException("Distribution point contains cRLIssuer field but CRL is not indirect.");
                }
                if (z3) {
                    z2 = z3;
                } else {
                    throw new AnnotatedException("CRL issuer of CRL does not match CRL issuer of distribution point.");
                }
            } else if (!PrincipalUtils.getIssuerPrincipal(x509crl).equals(PrincipalUtils.getEncodedIssuerPrincipal(obj))) {
                z2 = false;
            }
            if (!z2) {
                throw new AnnotatedException("Cannot find matching CRL issuer for certificate.");
            }
        } catch (IOException e2) {
            throw new AnnotatedException("Exception encoding CRL issuer: " + e2.getMessage(), e2);
        }
    }

    /* JADX WARN: Type inference failed for: r4v8, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, java.lang.Object] */
    public static void processCRLB2(DistributionPoint distributionPoint, Object obj, X509CRL x509crl) {
        GeneralName[] generalNameArr;
        GeneralName[] generalNameArr2;
        try {
            IssuingDistributionPoint issuingDistributionPoint = IssuingDistributionPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT));
            if (issuingDistributionPoint != null) {
                if (issuingDistributionPoint.distributionPoint != null) {
                    DistributionPointName distributionPointName = IssuingDistributionPoint.getInstance(issuingDistributionPoint).distributionPoint;
                    ArrayList arrayList = new ArrayList();
                    int i = distributionPointName.type;
                    ASN1Encodable aSN1Encodable = distributionPointName.name;
                    int i2 = 0;
                    if (i == 0) {
                        for (GeneralName generalName : GeneralNames.getInstance(aSN1Encodable).getNames()) {
                            arrayList.add(generalName);
                        }
                    }
                    if (distributionPointName.type == 1) {
                        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
                        try {
                            Enumeration objects = ASN1Sequence.getInstance(PrincipalUtils.getIssuerPrincipal(x509crl)).getObjects();
                            while (objects.hasMoreElements()) {
                                aSN1EncodableVector.add((ASN1Encodable) objects.nextElement());
                            }
                            aSN1EncodableVector.add(aSN1Encodable);
                            var aSN1Sequence = new ASN1Sequence(aSN1EncodableVector);
                            aSN1Sequence.bodyLength = -1;
                            arrayList.add(new GeneralName(X500Name.getInstance(aSN1Sequence)));
                        } catch (Exception e) {
                            throw new AnnotatedException("Could not read CRL issuer.", e);
                        }
                    }
                    DistributionPointName distributionPointName2 = distributionPoint.distributionPoint;
                    GeneralNames generalNames = distributionPoint.cRLIssuer;
                    if (distributionPointName2 != null) {
                        int i3 = distributionPointName2.type;
                        ASN1Encodable aSN1Encodable2 = distributionPointName2.name;
                        if (i3 == 0) {
                            generalNameArr = GeneralNames.getInstance(aSN1Encodable2).getNames();
                        } else {
                            generalNameArr = null;
                        }
                        if (distributionPointName2.type == 1) {
                            if (generalNames != null) {
                                generalNameArr2 = generalNames.getNames();
                            } else {
                                generalNameArr2 = new GeneralName[1];
                                try {
                                    generalNameArr2[0] = new GeneralName(PrincipalUtils.getEncodedIssuerPrincipal(obj));
                                } catch (Exception e2) {
                                    throw new AnnotatedException("Could not read certificate issuer.", e2);
                                }
                            }
                            generalNameArr = generalNameArr2;
                            for (int i4 = 0; i4 < generalNameArr.length; i4++) {
                                Enumeration objects2 = ASN1Sequence.getInstance(generalNameArr[i4].obj.toASN1Primitive()).getObjects();
                                ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
                                while (objects2.hasMoreElements()) {
                                    aSN1EncodableVector2.add((ASN1Encodable) objects2.nextElement());
                                }
                                aSN1EncodableVector2.add(aSN1Encodable2);
                                var aSN1Sequence2 = new ASN1Sequence(aSN1EncodableVector2);
                                aSN1Sequence2.bodyLength = -1;
                                generalNameArr[i4] = new GeneralName(X500Name.getInstance(aSN1Sequence2));
                            }
                        }
                        if (generalNameArr != null) {
                            while (i2 < generalNameArr.length) {
                                if (!arrayList.contains(generalNameArr[i2])) {
                                    i2++;
                                }
                            }
                        }
                        throw new AnnotatedException("No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point.");
                    }
                    if (generalNames != null) {
                        GeneralName[] names = generalNames.getNames();
                        while (i2 < names.length) {
                            if (!arrayList.contains(names[i2])) {
                                i2++;
                            }
                        }
                        throw new AnnotatedException("No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point.");
                    }
                    throw new AnnotatedException("Either the cRLIssuer or the distributionPoint field must be contained in DistributionPoint.");
                }
                try {
                    BasicConstraints basicConstraints = BasicConstraints.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Extension) obj, BASIC_CONSTRAINTS));
                    if (obj instanceof X509Certificate) {
                        if (issuingDistributionPoint.onlyContainsUserCerts && basicConstraints != null && basicConstraints.isCA()) {
                            throw new AnnotatedException("CA Cert CRL only contains user certificates.");
                        }
                        if (issuingDistributionPoint.onlyContainsCACerts && (basicConstraints == null || !basicConstraints.isCA())) {
                            throw new AnnotatedException("End CRL only contains CA certificates.");
                        }
                    }
                    if (issuingDistributionPoint.onlyContainsAttributeCerts) {
                        throw new AnnotatedException("onlyContainsAttributeCerts boolean is asserted.");
                    }
                } catch (Exception e3) {
                    throw new AnnotatedException("Basic constraints extension could not be decoded.", e3);
                }
            }
        } catch (Exception e4) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e4);
        }
    }

    public static void processCRLC(X509CRL x509crl, X509CRL x509crl2, PKIXExtendedParameters pKIXExtendedParameters) {
        if (x509crl == null) {
            return;
        }
        if (!x509crl.hasUnsupportedCriticalExtension()) {
            try {
                String str = ISSUING_DISTRIBUTION_POINT;
                IssuingDistributionPoint issuingDistributionPoint = IssuingDistributionPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crl2, str));
                if (pKIXExtendedParameters.useDeltas) {
                    if (PrincipalUtils.getIssuerPrincipal(x509crl).equals(PrincipalUtils.getIssuerPrincipal(x509crl2))) {
                        try {
                            IssuingDistributionPoint issuingDistributionPoint2 = IssuingDistributionPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crl, str));
                            if (issuingDistributionPoint != null ? issuingDistributionPoint.equals(issuingDistributionPoint2) : issuingDistributionPoint2 == null) {
                                try {
                                    String str2 = AUTHORITY_KEY_IDENTIFIER;
                                    ASN1Primitive extensionValue = CertPathValidatorUtilities.getExtensionValue(x509crl2, str2);
                                    try {
                                        ASN1Primitive extensionValue2 = CertPathValidatorUtilities.getExtensionValue(x509crl, str2);
                                        if (extensionValue != null) {
                                            if (extensionValue2 != null) {
                                                if (!extensionValue.equals(extensionValue2)) {
                                                    throw new AnnotatedException("Delta CRL authority key identifier does not match complete CRL authority key identifier.");
                                                }
                                                return;
                                            }
                                            throw new AnnotatedException("Delta CRL authority key identifier is null.");
                                        }
                                        throw new AnnotatedException("CRL authority key identifier is null.");
                                    } catch (AnnotatedException e) {
                                        throw new AnnotatedException("Authority key identifier extension could not be extracted from delta CRL.", e);
                                    }
                                } catch (AnnotatedException e2) {
                                    throw new AnnotatedException("Authority key identifier extension could not be extracted from complete CRL.", e2);
                                }
                            }
                            throw new AnnotatedException("Issuing distribution point extension from delta CRL and complete CRL does not match.");
                        } catch (Exception e3) {
                            throw new AnnotatedException("Issuing distribution point extension from delta CRL could not be decoded.", e3);
                        }
                    }
                    throw new AnnotatedException("Complete CRL issuer does not match delta CRL issuer.");
                }
                return;
            } catch (Exception e4) {
                throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e4);
            }
        }
        throw new AnnotatedException("delta CRL has unsupported critical extensions");
    }

    public static ReasonsMask processCRLD(X509CRL x509crl, DistributionPoint distributionPoint) {
        ReasonsMask reasonsMask;
        ReasonFlags reasonFlags;
        ReasonFlags reasonFlags2;
        try {
            IssuingDistributionPoint issuingDistributionPoint = IssuingDistributionPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT));
            if (issuingDistributionPoint != null && (reasonFlags = issuingDistributionPoint.onlySomeReasons) != null && (reasonFlags2 = distributionPoint.reasons) != null) {
                ReasonsMask reasonsMask2 = new ReasonsMask(reasonFlags2);
                ReasonsMask reasonsMask3 = new ReasonsMask(reasonFlags);
                ReasonsMask reasonsMask4 = new ReasonsMask(0);
                reasonsMask4._reasons = reasonsMask2._reasons & reasonsMask3._reasons;
                return reasonsMask4;
            }
            ReasonsMask reasonsMask5 = ReasonsMask.allReasons;
            if ((issuingDistributionPoint == null || issuingDistributionPoint.onlySomeReasons == null) && distributionPoint.reasons == null) {
                return reasonsMask5;
            }
            ReasonFlags reasonFlags3 = distributionPoint.reasons;
            if (reasonFlags3 == null) {
                reasonsMask = reasonsMask5;
            } else {
                reasonsMask = new ReasonsMask(reasonFlags3);
            }
            if (issuingDistributionPoint != null) {
                reasonsMask5 = new ReasonsMask(issuingDistributionPoint.onlySomeReasons);
            }
            ReasonsMask reasonsMask6 = new ReasonsMask(0);
            reasonsMask6._reasons = reasonsMask._reasons & reasonsMask5._reasons;
            return reasonsMask6;
        } catch (Exception e) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e);
        }
    }

    public static Set processCRLF(X509CRL x509crl, X509Certificate x509Certificate, PublicKey publicKey, PKIXExtendedParameters pKIXExtendedParameters, List list, BCJcaJceHelper bCJcaJceHelper) {
        int i;
        X509CertSelector x509CertSelector = new X509CertSelector();
        try {
            x509CertSelector.setSubject(PrincipalUtils.getIssuerPrincipal(x509crl).getEncoded());
            PKIXCertStoreSelector pKIXCertStoreSelector = new PKIXCertStoreSelector((CertSelector) x509CertSelector.clone());
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            try {
                CertPathValidatorUtilities.findCertificates(linkedHashSet, pKIXCertStoreSelector, pKIXExtendedParameters.extraCertStores);
                CertPathValidatorUtilities.findCertificates(linkedHashSet, pKIXCertStoreSelector, pKIXExtendedParameters.baseParameters.getCertStores());
                linkedHashSet.add(x509Certificate);
                Iterator it = linkedHashSet.iterator();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    X509Certificate x509Certificate2 = (X509Certificate) it.next();
                    if (x509Certificate2.equals(x509Certificate)) {
                        arrayList.add(x509Certificate2);
                        arrayList2.add(publicKey);
                    } else {
                        try {
                            PKIXCertPathBuilderSpi pKIXCertPathBuilderSpi = new PKIXCertPathBuilderSpi(true);
                            X509CertSelector x509CertSelector2 = new X509CertSelector();
                            x509CertSelector2.setCertificate(x509Certificate2);
                            PKIXExtendedParameters.Builder builder = new PKIXExtendedParameters.Builder(pKIXExtendedParameters);
                            builder.targetConstraints = new PKIXCertStoreSelector((CertSelector) x509CertSelector2.clone());
                            if (list.contains(x509Certificate2)) {
                                builder.revocationEnabled = false;
                            } else {
                                builder.revocationEnabled = true;
                            }
                            List<? extends Certificate> certificates = pKIXCertPathBuilderSpi.engineBuild(new PKIXExtendedBuilderParameters(new PKIXExtendedBuilderParameters.Builder(new PKIXExtendedParameters(builder)))).getCertPath().getCertificates();
                            arrayList.add(x509Certificate2);
                            arrayList2.add(CertPathValidatorUtilities.getNextWorkingKey(certificates, 0, bCJcaJceHelper));
                        } catch (CertPathBuilderException e) {
                            throw new AnnotatedException("CertPath for CRL signer failed to validate.", e);
                        } catch (CertPathValidatorException e2) {
                            throw new AnnotatedException("Public key of issuer certificate of CRL could not be retrieved.", e2);
                        } catch (Exception e3) {
                            throw new AnnotatedException(e3.getMessage());
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                AnnotatedException annotatedException = null;
                for (i = 0; i < arrayList.size(); i++) {
                    boolean[] keyUsage = ((X509Certificate) arrayList.get(i)).getKeyUsage();
                    if (keyUsage != null && (keyUsage.length <= 6 || !keyUsage[6])) {
                        annotatedException = new AnnotatedException("Issuer certificate key usage extension does not permit CRL signing.");
                    } else {
                        hashSet.add(arrayList2.get(i));
                    }
                }
                if (hashSet.isEmpty() && annotatedException == null) {
                    throw new AnnotatedException("Cannot find a valid issuer certificate.");
                }
                if (!hashSet.isEmpty() || annotatedException == null) {
                    return hashSet;
                }
                throw annotatedException;
            } catch (AnnotatedException e4) {
                throw new AnnotatedException("Issuer certificate for CRL cannot be searched.", e4);
            }
        } catch (IOException e5) {
            throw new AnnotatedException("Subject criteria for certificate selector to find issuer certificate for CRL could not be set.", e5);
        }
    }

    public static int wrapupCertA(int i, X509Certificate x509Certificate) {
        if (!CertPathValidatorUtilities.isSelfIssued(x509Certificate) && i != 0) {
            return i - 1;
        }
        return i;
    }

    public static int wrapupCertB(CertPath certPath, int i, int i2) {
        try {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i), POLICY_CONSTRAINTS));
            if (aSN1Sequence != null) {
                Enumeration objects = aSN1Sequence.getObjects();
                while (objects.hasMoreElements()) {
                    ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) objects.nextElement();
                    if (aSN1TaggedObject.tagNo == 0) {
                        try {
                            if (ASN1Integer.getInstance(aSN1TaggedObject, false).intValueExact() == 0) {
                                return 0;
                            }
                        } catch (Exception e) {
                            throw new ExtCertPathValidatorException("Policy constraints requireExplicitPolicy field could not be decoded.", e, certPath, i);
                        }
                    }
                }
            }
            return i2;
        } catch (AnnotatedException e2) {
            throw new ExtCertPathValidatorException("Policy constraints could not be decoded.", e2, certPath, i);
        }
    }

    public static void wrapupCertF(int i, CertPath certPath, List list, Set set) {
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((PKIXCertPathChecker) it.next()).check(x509Certificate, set);
            } catch (CertPathValidatorException e) {
                throw new ExtCertPathValidatorException(e.getMessage(), e, certPath, i);
            } catch (Exception e2) {
                throw new CertPathValidatorException("Additional certificate path checker failed.", e2, certPath, i);
            }
        }
        if (set.isEmpty()) {
            return;
        }
        throw new ExtCertPathValidatorException("Certificate has unsupported critical extension: " + set, null, certPath, i);
    }

    public static PKIXPolicyNode wrapupCertG(CertPath certPath, PKIXExtendedParameters pKIXExtendedParameters, Set set, int i, List[] listArr, PKIXPolicyNode pKIXPolicyNode, Set set2) {
        int size = certPath.getCertificates().size();
        if (pKIXPolicyNode == null) {
            if (pKIXExtendedParameters.baseParameters.isExplicitPolicyRequired()) {
                throw new ExtCertPathValidatorException("Explicit policy requested but none available.", null, certPath, i);
            }
            return null;
        }
        String str = CertPathValidatorUtilities.ISSUING_DISTRIBUTION_POINT;
        if (set != null && !set.contains("2.5.29.32.0") && !set.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (List list : listArr) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    PKIXPolicyNode pKIXPolicyNode2 = (PKIXPolicyNode) list.get(i2);
                    if ("2.5.29.32.0".equals(pKIXPolicyNode2.validPolicy)) {
                        for (PKIXPolicyNode pKIXPolicyNode3 : pKIXPolicyNode2.children) {
                            if (!"2.5.29.32.0".equals(pKIXPolicyNode3.validPolicy)) {
                                hashSet.add(pKIXPolicyNode3);
                            }
                        }
                    }
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                PKIXPolicyNode pKIXPolicyNode4 = (PKIXPolicyNode) it.next();
                if (!set.contains(pKIXPolicyNode4.validPolicy)) {
                    pKIXPolicyNode = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode, listArr, pKIXPolicyNode4);
                }
            }
            if (pKIXPolicyNode != null) {
                for (int i3 = size - 1; i3 >= 0; i3--) {
                    List list2 = listArr[i3];
                    for (int i4 = 0; i4 < list2.size(); i4++) {
                        PKIXPolicyNode pKIXPolicyNode5 = (PKIXPolicyNode) list2.get(i4);
                        if (!(!pKIXPolicyNode5.children.isEmpty())) {
                            pKIXPolicyNode = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode, listArr, pKIXPolicyNode5);
                        }
                    }
                }
            }
        } else if (pKIXExtendedParameters.baseParameters.isExplicitPolicyRequired()) {
            HashSet hashSet2 = (HashSet) set2;
            if (!hashSet2.isEmpty()) {
                HashSet hashSet3 = new HashSet();
                for (List list3 : listArr) {
                    for (int i5 = 0; i5 < list3.size(); i5++) {
                        PKIXPolicyNode pKIXPolicyNode6 = (PKIXPolicyNode) list3.get(i5);
                        if ("2.5.29.32.0".equals(pKIXPolicyNode6.validPolicy)) {
                            Iterator it2 = pKIXPolicyNode6.children.iterator();
                            while (it2.hasNext()) {
                                hashSet3.add(it2.next());
                            }
                        }
                    }
                }
                Iterator it3 = hashSet3.iterator();
                while (it3.hasNext()) {
                    hashSet2.contains(((PKIXPolicyNode) it3.next()).validPolicy);
                }
                for (int i6 = size - 1; i6 >= 0; i6--) {
                    List list4 = listArr[i6];
                    for (int i7 = 0; i7 < list4.size(); i7++) {
                        PKIXPolicyNode pKIXPolicyNode7 = (PKIXPolicyNode) list4.get(i7);
                        if (!(!pKIXPolicyNode7.children.isEmpty())) {
                            pKIXPolicyNode = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode, listArr, pKIXPolicyNode7);
                        }
                    }
                }
            } else {
                throw new ExtCertPathValidatorException("Explicit policy requested but none available.", null, certPath, i);
            }
        }
        return pKIXPolicyNode;
    }
}
