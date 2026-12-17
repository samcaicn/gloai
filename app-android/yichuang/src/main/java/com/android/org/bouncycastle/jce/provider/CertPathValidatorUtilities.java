package com.android.org.bouncycastle.jce.provider;

import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1GeneralizedTime;
import com.android.org.bouncycastle.asn1.ASN1Integer;
import com.android.org.bouncycastle.asn1.ASN1OctetString;
import com.android.org.bouncycastle.asn1.ASN1OutputStream;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.isismtt.ISISMTTObjectIdentifiers;
import com.android.org.bouncycastle.asn1.x500.X500Name;
import com.android.org.bouncycastle.asn1.x509.AuthorityKeyIdentifier;
import com.android.org.bouncycastle.asn1.x509.CRLDistPoint;
import com.android.org.bouncycastle.asn1.x509.DistributionPoint;
import com.android.org.bouncycastle.asn1.x509.DistributionPointName;
import com.android.org.bouncycastle.asn1.x509.Extension;
import com.android.org.bouncycastle.asn1.x509.GeneralName;
import com.android.org.bouncycastle.asn1.x509.GeneralNames;
import com.android.org.bouncycastle.jcajce.PKIXCRLStoreSelector;
import com.android.org.bouncycastle.jcajce.PKIXCertStoreSelector;
import com.android.org.bouncycastle.jcajce.util.BCJcaJceHelper;
import com.android.org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.Properties;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.PolicyQualifierInfo;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPublicKeySpec;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class CertPathValidatorUtilities {
    public static final String AUTHORITY_KEY_IDENTIFIER;
    public static final String CRL_NUMBER;
    public static final String ISSUING_DISTRIBUTION_POINT;

    static {
        Extension.certificatePolicies.getClass();
        Extension.basicConstraints.getClass();
        Extension.policyMappings.getClass();
        Extension.subjectAlternativeName.getClass();
        Extension.nameConstraints.getClass();
        Extension.keyUsage.getClass();
        Extension.inhibitAnyPolicy.getClass();
        ISSUING_DISTRIBUTION_POINT = Extension.issuingDistributionPoint.identifier;
        Extension.deltaCRLIndicator.getClass();
        Extension.policyConstraints.getClass();
        Extension.freshestCRL.getClass();
        Extension.cRLDistributionPoints.getClass();
        AUTHORITY_KEY_IDENTIFIER = Extension.authorityKeyIdentifier.identifier;
        CRL_NUMBER = Extension.cRLNumber.identifier;
    }

    public static void findCertificates(LinkedHashSet linkedHashSet, PKIXCertStoreSelector pKIXCertStoreSelector, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                linkedHashSet.addAll(((CertStore) it.next()).getCertificates(new PKIXCertStoreSelector.SelectorClone(pKIXCertStoreSelector)));
            } catch (CertStoreException e) {
                throw new AnnotatedException("Problem while picking certificates from certificate store.", e);
            }
        }
    }

    public static Collection findIssuerCerts(X509Certificate x509Certificate, List list, List list2) {
        byte[] bArr;
        X509CertSelector x509CertSelector = new X509CertSelector();
        try {
            if (x509Certificate != null) {
                x509CertSelector.setSubject(PrincipalUtils.getX500Name(x509Certificate.getIssuerX500Principal()).getEncoded());
                try {
                    byte[] extensionValue = x509Certificate.getExtensionValue(AUTHORITY_KEY_IDENTIFIER);
                    if (extensionValue != null) {
                        ASN1OctetString aSN1OctetString = AuthorityKeyIdentifier.getInstance(ASN1OctetString.getInstance(extensionValue).string).keyidentifier;
                        if (aSN1OctetString != null) {
                            bArr = aSN1OctetString.string;
                        } else {
                            bArr = null;
                        }
                        if (bArr != null) {
                            x509CertSelector.setSubjectKeyIdentifier(new ASN1OctetString(bArr).getEncoded());
                        }
                    }
                } catch (Exception unused) {
                }
                PKIXCertStoreSelector pKIXCertStoreSelector = new PKIXCertStoreSelector((CertSelector) x509CertSelector.clone());
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    findCertificates(linkedHashSet, pKIXCertStoreSelector, list);
                    findCertificates(linkedHashSet, pKIXCertStoreSelector, list2);
                    return linkedHashSet;
                } catch (AnnotatedException e) {
                    throw new AnnotatedException("Issuer certificate cannot be searched.", e);
                }
            }
            throw new IllegalStateException();
        } catch (Exception e2) {
            throw new AnnotatedException("Subject criteria for certificate selector to find issuer certificate could not be set.", e2);
        }
    }

    public static TrustAnchor findTrustAnchor(X509Certificate x509Certificate, Set set, String str) {
        X509CertSelector x509CertSelector = new X509CertSelector();
        X500Principal issuerX500Principal = x509Certificate.getIssuerX500Principal();
        x509CertSelector.setSubject(issuerX500Principal);
        Iterator it = set.iterator();
        TrustAnchor trustAnchor = null;
        Exception exc = null;
        X500Name x500Name = null;
        PublicKey publicKey = null;
        while (it.hasNext() && trustAnchor == null) {
            trustAnchor = (TrustAnchor) it.next();
            if (trustAnchor.getTrustedCert() != null) {
                if (x509CertSelector.match(trustAnchor.getTrustedCert())) {
                    publicKey = trustAnchor.getTrustedCert().getPublicKey();
                }
                trustAnchor = null;
            } else {
                if (trustAnchor.getCA() != null && trustAnchor.getCAName() != null && trustAnchor.getCAPublicKey() != null) {
                    if (x500Name == null) {
                        x500Name = X500Name.getInstance(issuerX500Principal.getEncoded());
                    }
                    try {
                        if (x500Name.equals(X500Name.getInstance(trustAnchor.getCA().getEncoded()))) {
                            publicKey = trustAnchor.getCAPublicKey();
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                }
                trustAnchor = null;
            }
            if (publicKey != null) {
                if (str == null) {
                    try {
                        x509Certificate.verify(publicKey);
                    } catch (Exception e) {
                        exc = e;
                        trustAnchor = null;
                        publicKey = null;
                    }
                } else {
                    x509Certificate.verify(publicKey, str);
                }
            }
        }
        if (trustAnchor == null && exc != null) {
            throw new AnnotatedException("TrustAnchor found but certificate validation failed.", exc);
        }
        return trustAnchor;
    }

    public static List getAdditionalStoresFromAltNames(byte[] bArr, Map map) {
        if (bArr == null) {
            return Collections.EMPTY_LIST;
        }
        GeneralName[] names = GeneralNames.getInstance(ASN1OctetString.getInstance(bArr).string).getNames();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i != names.length; i++) {
            CertPathValidatorUtilities$$ExternalSyntheticThrowCCEIfNotNull0.m(map.get(names[i]));
        }
        return arrayList;
    }

    public static List getAdditionalStoresFromCRLDistributionPoint(CRLDistPoint cRLDistPoint, Map map, BCJcaJceHelper bCJcaJceHelper) {
        if (cRLDistPoint == null) {
            return Collections.EMPTY_LIST;
        }
        try {
            DistributionPoint[] distributionPoints = cRLDistPoint.getDistributionPoints();
            ArrayList arrayList = new ArrayList();
            for (DistributionPoint distributionPoint : distributionPoints) {
                DistributionPointName distributionPointName = distributionPoint.distributionPoint;
                if (distributionPointName != null && distributionPointName.type == 0) {
                    for (GeneralName generalName : GeneralNames.getInstance(distributionPointName.name).getNames()) {
                        CertPathValidatorUtilities$$ExternalSyntheticThrowCCEIfNotNull0.m(map.get(generalName));
                    }
                }
            }
            if (arrayList.isEmpty() && Properties.isOverrideSet("com.android.org.bouncycastle.x509.enableCRLDP")) {
                try {
                    bCJcaJceHelper.createCertificateFactory();
                    for (int i = 0; i < distributionPoints.length; i++) {
                        DistributionPointName distributionPointName2 = distributionPoints[i].distributionPoint;
                        if (distributionPointName2 != null && distributionPointName2.type == 0) {
                            GeneralName[] names = GeneralNames.getInstance(distributionPointName2.name).getNames();
                            for (int i2 = 0; i2 < names.length && names[i].tag != 6; i2++) {
                            }
                        }
                    }
                } catch (Exception e) {
                    throw new AnnotatedException("cannot create certificate factory: " + e.getMessage(), e);
                }
            }
            return arrayList;
        } catch (Exception e2) {
            throw new AnnotatedException("Distribution points could not be read.", e2);
        }
    }

    public static void getCRLIssuersFromDistributionPoint(DistributionPoint distributionPoint, Collection collection, X509CRLSelector x509CRLSelector) {
        ArrayList arrayList = new ArrayList();
        GeneralNames generalNames = distributionPoint.cRLIssuer;
        if (generalNames != null) {
            for (GeneralName generalName : generalNames.getNames()) {
                if (generalName.tag == 4) {
                    try {
                        arrayList.add(X500Name.getInstance(generalName.obj.toASN1Primitive().getEncoded()));
                    } catch (IOException e) {
                        throw new AnnotatedException("CRL issuer information from distribution point cannot be decoded.", e);
                    }
                }
            }
        } else if (distributionPoint.distributionPoint != null) {
            Iterator it = ((HashSet) collection).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else {
            throw new AnnotatedException("CRL issuer is omitted from distribution point but no distributionPoint field present.");
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            try {
                x509CRLSelector.addIssuerName(((X500Name) it2.next()).getEncoded());
            } catch (IOException e2) {
                throw new AnnotatedException("Cannot decode CRL issuer information.", e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable, com.android.org.bouncycastle.jce.provider.ExtCRLException, java.security.cert.CRLException] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void getCertStatus(java.util.Date r5, java.security.cert.X509CRL r6, java.lang.Object r7, com.android.org.bouncycastle.jce.provider.CertStatus r8) {
        /*
            int r0 = com.android.org.bouncycastle.jce.provider.X509CRLObject.$r8$clinit     // Catch: java.security.cert.CRLException -> Ld4
            com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = com.android.org.bouncycastle.asn1.x509.Extension.issuingDistributionPoint     // Catch: java.lang.Exception -> L42
            java.lang.String r0 = r0.identifier     // Catch: java.lang.Exception -> L42
            byte[] r0 = r6.getExtensionValue(r0)     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L45
            com.android.org.bouncycastle.asn1.ASN1OctetString r0 = com.android.org.bouncycastle.asn1.ASN1OctetString.getInstance(r0)     // Catch: java.lang.Exception -> L42
            byte[] r0 = r0.string     // Catch: java.lang.Exception -> L42
            com.android.org.bouncycastle.asn1.x509.IssuingDistributionPoint r0 = com.android.org.bouncycastle.asn1.x509.IssuingDistributionPoint.getInstance(r0)     // Catch: java.lang.Exception -> L42
            boolean r0 = r0.indirectCRL     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L45
            r0 = r7
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
            java.math.BigInteger r0 = r0.getSerialNumber()
            java.security.cert.X509CRLEntry r0 = r6.getRevokedCertificate(r0)
            if (r0 != 0) goto L28
            return
        L28:
            javax.security.auth.x500.X500Principal r1 = r0.getCertificateIssuer()
            if (r1 != 0) goto L33
            com.android.org.bouncycastle.asn1.x500.X500Name r6 = com.android.org.bouncycastle.jce.provider.PrincipalUtils.getIssuerPrincipal(r6)
            goto L37
        L33:
            com.android.org.bouncycastle.asn1.x500.X500Name r6 = com.android.org.bouncycastle.jce.provider.PrincipalUtils.getX500Name(r1)
        L37:
            com.android.org.bouncycastle.asn1.x500.X500Name r7 = com.android.org.bouncycastle.jce.provider.PrincipalUtils.getEncodedIssuerPrincipal(r7)
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L61
            return
        L42:
            r5 = move-exception
            goto Lca
        L45:
            com.android.org.bouncycastle.asn1.x500.X500Name r0 = com.android.org.bouncycastle.jce.provider.PrincipalUtils.getEncodedIssuerPrincipal(r7)
            com.android.org.bouncycastle.asn1.x500.X500Name r1 = com.android.org.bouncycastle.jce.provider.PrincipalUtils.getIssuerPrincipal(r6)
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L54
            return
        L54:
            java.security.cert.X509Certificate r7 = (java.security.cert.X509Certificate) r7
            java.math.BigInteger r7 = r7.getSerialNumber()
            java.security.cert.X509CRLEntry r0 = r6.getRevokedCertificate(r7)
            if (r0 != 0) goto L61
            return
        L61:
            boolean r6 = r0.hasExtensions()
            if (r6 == 0) goto L8b
            boolean r6 = r0.hasUnsupportedCriticalExtension()
            if (r6 != 0) goto L83
            com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier r6 = com.android.org.bouncycastle.asn1.x509.Extension.reasonCode     // Catch: java.lang.Exception -> L7a
            java.lang.String r6 = r6.identifier     // Catch: java.lang.Exception -> L7a
            com.android.org.bouncycastle.asn1.ASN1Primitive r6 = getExtensionValue(r0, r6)     // Catch: java.lang.Exception -> L7a
            com.android.org.bouncycastle.asn1.ASN1Enumerated r6 = com.android.org.bouncycastle.asn1.ASN1Enumerated.getInstance(r6)     // Catch: java.lang.Exception -> L7a
            goto L8c
        L7a:
            r5 = move-exception
            com.android.org.bouncycastle.jce.provider.AnnotatedException r6 = new com.android.org.bouncycastle.jce.provider.AnnotatedException
            java.lang.String r7 = "Reason code CRL entry extension could not be decoded."
            r6.<init>(r7, r5)
            throw r6
        L83:
            com.android.org.bouncycastle.jce.provider.AnnotatedException r5 = new com.android.org.bouncycastle.jce.provider.AnnotatedException
            java.lang.String r6 = "CRL entry has unsupported critical extensions."
            r5.<init>(r6)
            throw r5
        L8b:
            r6 = 0
        L8c:
            if (r6 != 0) goto L90
            r6 = 0
            goto L9d
        L90:
            byte[] r7 = r6.bytes
            int r1 = r7.length
            int r6 = r6.start
            int r1 = r1 - r6
            r2 = 4
            if (r1 > r2) goto Lc2
            int r6 = com.android.org.bouncycastle.asn1.ASN1Integer.intValue(r7, r6)
        L9d:
            long r1 = r5.getTime()
            java.util.Date r5 = r0.getRevocationDate()
            long r3 = r5.getTime()
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lb9
            if (r6 == 0) goto Lb9
            r5 = 1
            if (r6 == r5) goto Lb9
            r5 = 2
            if (r6 == r5) goto Lb9
            r5 = 10
            if (r6 != r5) goto Lc1
        Lb9:
            r8.certStatus = r6
            java.util.Date r5 = r0.getRevocationDate()
            r8.revocationDate = r5
        Lc1:
            return
        Lc2:
            java.lang.ArithmeticException r5 = new java.lang.ArithmeticException
            java.lang.String r6 = "ASN.1 Enumerated out of int range"
            r5.<init>(r6)
            throw r5
        Lca:
            com.android.org.bouncycastle.jce.provider.ExtCRLException r6 = new com.android.org.bouncycastle.jce.provider.ExtCRLException     // Catch: java.security.cert.CRLException -> Ld4
            java.lang.String r7 = "Exception reading IssuingDistributionPoint"
            r6.<init>(r7)     // Catch: java.security.cert.CRLException -> Ld4
            r6.cause = r5     // Catch: java.security.cert.CRLException -> Ld4
            throw r6     // Catch: java.security.cert.CRLException -> Ld4
        Ld4:
            r5 = move-exception
            com.android.org.bouncycastle.jce.provider.AnnotatedException r6 = new com.android.org.bouncycastle.jce.provider.AnnotatedException
            java.lang.String r7 = "Failed check for indirect CRL."
            r6.<init>(r7, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.jce.provider.CertPathValidatorUtilities.getCertStatus(java.util.Date, java.security.cert.X509CRL, java.lang.Object, com.android.org.bouncycastle.jce.provider.CertStatus):void");
    }

    public static Set getDeltaCRLs(Date date, X509CRL x509crl, List list, List list2, BCJcaJceHelper bCJcaJceHelper) {
        BigInteger bigInteger;
        boolean contains;
        X509CRLSelector x509CRLSelector = new X509CRLSelector();
        try {
            x509CRLSelector.addIssuerName(PrincipalUtils.getIssuerPrincipal(x509crl).getEncoded());
            try {
                ASN1Primitive extensionValue = getExtensionValue(x509crl, CRL_NUMBER);
                BigInteger bigInteger2 = null;
                if (extensionValue != null) {
                    bigInteger = ASN1Integer.getInstance(extensionValue).getPositiveValue();
                } else {
                    bigInteger = null;
                }
                try {
                    byte[] extensionValue2 = x509crl.getExtensionValue(ISSUING_DISTRIBUTION_POINT);
                    if (bigInteger != null) {
                        bigInteger2 = bigInteger.add(BigInteger.valueOf(1L));
                    }
                    x509CRLSelector.setMinCRLNumber(bigInteger2);
                    PKIXCRLStoreSelector.Builder builder = new PKIXCRLStoreSelector.Builder(x509CRLSelector);
                    builder.issuingDistributionPoint = Arrays.clone(extensionValue2);
                    builder.issuingDistributionPointEnabled = true;
                    builder.maxBaseCRLNumber = bigInteger;
                    HashSet hashSet = (HashSet) PKIXCRLUtil.findCRLs(new PKIXCRLStoreSelector(builder), date, list, list2);
                    if (hashSet.isEmpty() && Properties.isOverrideSet("com.android.org.bouncycastle.x509.enableCRLDP")) {
                        try {
                            bCJcaJceHelper.createCertificateFactory();
                            DistributionPoint[] distributionPoints = CRLDistPoint.getInstance(extensionValue2).getDistributionPoints();
                            for (int i = 0; i < distributionPoints.length; i++) {
                                DistributionPointName distributionPointName = distributionPoints[i].distributionPoint;
                                if (distributionPointName != null && distributionPointName.type == 0) {
                                    GeneralName[] names = GeneralNames.getInstance(distributionPointName.name).getNames();
                                    for (int i2 = 0; i2 < names.length && names[i].tag != 6; i2++) {
                                    }
                                }
                            }
                        } catch (Exception e) {
                            throw new AnnotatedException("cannot create certificate factory: " + e.getMessage(), e);
                        }
                    }
                    HashSet hashSet2 = new HashSet();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        X509CRL x509crl2 = (X509CRL) it.next();
                        Set<String> criticalExtensionOIDs = x509crl2.getCriticalExtensionOIDs();
                        if (criticalExtensionOIDs == null) {
                            contains = false;
                        } else {
                            contains = criticalExtensionOIDs.contains(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR);
                        }
                        if (contains) {
                            hashSet2.add(x509crl2);
                        }
                    }
                    return hashSet2;
                } catch (Exception e2) {
                    throw new AnnotatedException("Issuing distribution point extension value could not be read.", e2);
                }
            } catch (Exception e3) {
                throw new AnnotatedException("CRL number extension could not be extracted from CRL.", e3);
            }
        } catch (IOException e4) {
            throw new AnnotatedException("Cannot extract issuer from CRL.", e4);
        }
    }

    public static ASN1Primitive getExtensionValue(X509Extension x509Extension, String str) {
        byte[] extensionValue = x509Extension.getExtensionValue(str);
        if (extensionValue == null) {
            return null;
        }
        try {
            return ASN1Primitive.fromByteArray(ASN1OctetString.getInstance(extensionValue).string);
        } catch (Exception e) {
            throw new AnnotatedException("exception processing extension " + str, e);
        }
    }

    public static PublicKey getNextWorkingKey(List list, int i, BCJcaJceHelper bCJcaJceHelper) {
        DSAPublicKey dSAPublicKey;
        PublicKey publicKey = ((Certificate) list.get(i)).getPublicKey();
        if (!(publicKey instanceof DSAPublicKey)) {
            return publicKey;
        }
        DSAPublicKey dSAPublicKey2 = (DSAPublicKey) publicKey;
        if (dSAPublicKey2.getParams() != null) {
            return dSAPublicKey2;
        }
        do {
            i++;
            if (i < list.size()) {
                PublicKey publicKey2 = ((X509Certificate) list.get(i)).getPublicKey();
                if (publicKey2 instanceof DSAPublicKey) {
                    dSAPublicKey = (DSAPublicKey) publicKey2;
                } else {
                    throw new CertPathValidatorException("DSA parameters cannot be inherited from previous certificate.");
                }
            } else {
                throw new CertPathValidatorException("DSA parameters cannot be inherited from previous certificate.");
            }
        } while (dSAPublicKey.getParams() == null);
        DSAParams params = dSAPublicKey.getParams();
        try {
            return KeyFactory.getInstance("DSA", bCJcaJceHelper.provider).generatePublic(new DSAPublicKeySpec(dSAPublicKey2.getY(), params.getP(), params.getQ(), params.getG()));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public static final Set getQualifierSet(ASN1Sequence aSN1Sequence) {
        HashSet hashSet = new HashSet();
        if (aSN1Sequence == null) {
            return hashSet;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ASN1OutputStream aSN1OutputStream = new ASN1OutputStream(byteArrayOutputStream);
        Enumeration objects = aSN1Sequence.getObjects();
        while (objects.hasMoreElements()) {
            try {
                aSN1OutputStream.writeObject((ASN1Encodable) objects.nextElement());
                hashSet.add(new PolicyQualifierInfo(byteArrayOutputStream.toByteArray()));
                byteArrayOutputStream.reset();
            } catch (IOException e) {
                throw new ExtCertPathValidatorException("Policy qualifier info cannot be decoded.", e);
            }
        }
        return hashSet;
    }

    public static Date getValidCertDateFromValidityModel(Date date, int i, CertPath certPath, int i2) {
        ASN1GeneralizedTime aSN1GeneralizedTime;
        if (1 == i && i2 > 0) {
            int i3 = i2 - 1;
            X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i3);
            if (i3 == 0) {
                try {
                    byte[] extensionValue = ((X509Certificate) certPath.getCertificates().get(i3)).getExtensionValue(ISISMTTObjectIdentifiers.id_isismtt_at_dateOfCertGen.identifier);
                    if (extensionValue != null) {
                        aSN1GeneralizedTime = ASN1GeneralizedTime.getInstance(ASN1Primitive.fromByteArray(extensionValue));
                    } else {
                        aSN1GeneralizedTime = null;
                    }
                    if (aSN1GeneralizedTime != null) {
                        try {
                            return aSN1GeneralizedTime.getDate();
                        } catch (ParseException e) {
                            throw new AnnotatedException("Date from date of cert gen extension could not be parsed.", e);
                        }
                    }
                } catch (IOException unused) {
                    throw new AnnotatedException("Date of cert gen extension could not be read.");
                } catch (IllegalArgumentException unused2) {
                    throw new AnnotatedException("Date of cert gen extension could not be read.");
                }
            }
            return x509Certificate.getNotBefore();
        }
        return date;
    }

    public static boolean isSelfIssued(X509Certificate x509Certificate) {
        return x509Certificate.getSubjectDN().equals(x509Certificate.getIssuerDN());
    }

    public static PKIXPolicyNode removePolicyNode(PKIXPolicyNode pKIXPolicyNode, List[] listArr, PKIXPolicyNode pKIXPolicyNode2) {
        PKIXPolicyNode pKIXPolicyNode3 = (PKIXPolicyNode) pKIXPolicyNode2.parent;
        if (pKIXPolicyNode == null) {
            return null;
        }
        if (pKIXPolicyNode3 == null) {
            for (int i = 0; i < listArr.length; i++) {
                listArr[i] = new ArrayList();
            }
            return null;
        }
        pKIXPolicyNode3.children.remove(pKIXPolicyNode2);
        removePolicyNodeRecurse(listArr, pKIXPolicyNode2);
        return pKIXPolicyNode;
    }

    public static void removePolicyNodeRecurse(List[] listArr, PKIXPolicyNode pKIXPolicyNode) {
        listArr[pKIXPolicyNode.depth].remove(pKIXPolicyNode);
        if (!pKIXPolicyNode.children.isEmpty()) {
            Iterator it = pKIXPolicyNode.children.iterator();
            while (it.hasNext()) {
                removePolicyNodeRecurse(listArr, (PKIXPolicyNode) it.next());
            }
        }
    }
}
