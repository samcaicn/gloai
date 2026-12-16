package com.android.org.bouncycastle.jce.provider;

import com.android.org.bouncycastle.asn1.x509.Extension;
import com.android.org.bouncycastle.jcajce.PKIXCertStoreSelector;
import com.android.org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import com.android.org.bouncycastle.jcajce.PKIXExtendedParameters;
import com.android.org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory;
import com.android.org.bouncycastle.jce.exception.ExtCertPathBuilderException;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.CertSelector;
import java.security.cert.CertificateParsingException;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathBuilderResult;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class PKIXCertPathBuilderSpi extends CertPathBuilderSpi {
    public AnnotatedException certPathException;
    public final boolean isForCRLCheck;

    public PKIXCertPathBuilderSpi() {
        this(false);
    }

    public final CertPathBuilderResult build(X509Certificate x509Certificate, PKIXExtendedBuilderParameters pKIXExtendedBuilderParameters, List list) {
        HashSet hashSet;
        ArrayList arrayList = (ArrayList) list;
        CertPathBuilderResult certPathBuilderResult = null;
        if (arrayList.contains(x509Certificate) || pKIXExtendedBuilderParameters.excludedCerts.contains(x509Certificate)) {
            return null;
        }
        if (pKIXExtendedBuilderParameters.maxPathLength != -1 && arrayList.size() - 1 > pKIXExtendedBuilderParameters.maxPathLength) {
            return null;
        }
        arrayList.add(x509Certificate);
        try {
            CertificateFactory certificateFactory = new CertificateFactory();
            PKIXCertPathValidatorSpi pKIXCertPathValidatorSpi = new PKIXCertPathValidatorSpi(this.isForCRLCheck);
            try {
                PKIXExtendedParameters pKIXExtendedParameters = pKIXExtendedBuilderParameters.baseParameters;
                try {
                    if (CertPathValidatorUtilities.findTrustAnchor(x509Certificate, pKIXExtendedParameters.trustAnchors, pKIXExtendedParameters.baseParameters.getSigProvider()) != null) {
                        try {
                            CertPath engineGenerateCertPath = certificateFactory.engineGenerateCertPath(list);
                            try {
                                PKIXCertPathValidatorResult pKIXCertPathValidatorResult = (PKIXCertPathValidatorResult) pKIXCertPathValidatorSpi.engineValidate(engineGenerateCertPath, pKIXExtendedBuilderParameters);
                                return new PKIXCertPathBuilderResult(engineGenerateCertPath, pKIXCertPathValidatorResult.getTrustAnchor(), pKIXCertPathValidatorResult.getPolicyTree(), pKIXCertPathValidatorResult.getPublicKey());
                            } catch (Exception e) {
                                throw new AnnotatedException("Certification path could not be validated.", e);
                            }
                        } catch (Exception e2) {
                            throw new AnnotatedException("Certification path could not be constructed from certificate list.", e2);
                        }
                    }
                } catch (Exception unused) {
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(pKIXExtendedBuilderParameters.baseParameters.extraCertStores);
                try {
                    arrayList2.addAll(CertPathValidatorUtilities.getAdditionalStoresFromAltNames(x509Certificate.getExtensionValue(Extension.issuerAlternativeName.identifier), pKIXExtendedBuilderParameters.baseParameters.namedCertificateStoreMap));
                    hashSet = new HashSet();
                    try {
                        hashSet.addAll(CertPathValidatorUtilities.findIssuerCerts(x509Certificate, pKIXExtendedBuilderParameters.baseParameters.baseParameters.getCertStores(), arrayList2));
                    } catch (AnnotatedException e3) {
                        throw new AnnotatedException("Cannot find issuer certificate for certificate in certification path.", e3);
                    }
                } catch (CertificateParsingException e4) {
                    throw new AnnotatedException("No additional X.509 stores can be added from certificate locations.", e4);
                }
            } catch (AnnotatedException e5) {
                this.certPathException = e5;
            }
            if (!hashSet.isEmpty()) {
                Iterator it = hashSet.iterator();
                while (it.hasNext() && certPathBuilderResult == null) {
                    certPathBuilderResult = build((X509Certificate) it.next(), pKIXExtendedBuilderParameters, list);
                }
                if (certPathBuilderResult == null) {
                    arrayList.remove(x509Certificate);
                }
                return certPathBuilderResult;
            }
            throw new AnnotatedException("No issuer certificate for certificate in certification path found.");
        } catch (Exception unused2) {
            throw new RuntimeException("Exception creating support classes.");
        }
    }

    @Override // java.security.cert.CertPathBuilderSpi
    public CertPathBuilderResult engineBuild(CertPathParameters certPathParameters) throws CertPathBuilderException, InvalidAlgorithmParameterException {
        PKIXExtendedBuilderParameters pKIXExtendedBuilderParameters;
        X509Certificate x509Certificate;
        if (certPathParameters instanceof PKIXBuilderParameters) {
            PKIXBuilderParameters pKIXBuilderParameters = (PKIXBuilderParameters) certPathParameters;
            new ArrayList();
            new HashMap();
            new ArrayList();
            new HashMap();
            CertSelector targetCertConstraints = pKIXBuilderParameters.getTargetCertConstraints();
            if (targetCertConstraints != null) {
            }
            if (pKIXBuilderParameters.getDate() == null) {
                new Date();
            }
            pKIXBuilderParameters.isRevocationEnabled();
            pKIXBuilderParameters.getTrustAnchors();
            pKIXExtendedBuilderParameters = new PKIXExtendedBuilderParameters(new PKIXExtendedBuilderParameters.Builder(pKIXBuilderParameters));
        } else if (certPathParameters instanceof PKIXExtendedBuilderParameters) {
            pKIXExtendedBuilderParameters = (PKIXExtendedBuilderParameters) certPathParameters;
        } else {
            throw new InvalidAlgorithmParameterException("Parameters must be an instance of " + PKIXBuilderParameters.class.getName() + " or " + PKIXExtendedBuilderParameters.class.getName() + ".");
        }
        ArrayList arrayList = new ArrayList();
        String str = CertPathValidatorUtilities.ISSUING_DISTRIBUTION_POINT;
        PKIXExtendedParameters pKIXExtendedParameters = pKIXExtendedBuilderParameters.baseParameters;
        PKIXCertStoreSelector pKIXCertStoreSelector = pKIXExtendedParameters.targetConstraints;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            CertPathValidatorUtilities.findCertificates(linkedHashSet, pKIXCertStoreSelector, pKIXExtendedParameters.extraCertStores);
            CertPathValidatorUtilities.findCertificates(linkedHashSet, pKIXCertStoreSelector, pKIXExtendedParameters.baseParameters.getCertStores());
            boolean isEmpty = linkedHashSet.isEmpty();
            CertPathBuilderResult certPathBuilderResult = null;
            Collection collection = linkedHashSet;
            if (isEmpty) {
                CertSelector certSelector = pKIXCertStoreSelector.baseSelector;
                if (certSelector instanceof X509CertSelector) {
                    x509Certificate = ((X509CertSelector) certSelector).getCertificate();
                } else {
                    x509Certificate = null;
                }
                if (x509Certificate != null) {
                    collection = Collections.singleton(x509Certificate);
                } else {
                    throw new CertPathBuilderException("No certificate found matching targetConstraints.");
                }
            }
            Iterator it = collection.iterator();
            while (it.hasNext() && certPathBuilderResult == null) {
                certPathBuilderResult = build((X509Certificate) it.next(), pKIXExtendedBuilderParameters, arrayList);
            }
            if (certPathBuilderResult == null && this.certPathException != null) {
                throw new CertPathBuilderException(this.certPathException.getMessage(), this.certPathException.getCause());
            }
            if (certPathBuilderResult == null && this.certPathException == null) {
                throw new CertPathBuilderException("Unable to find certificate chain.");
            }
            return certPathBuilderResult;
        } catch (AnnotatedException e) {
            throw new ExtCertPathBuilderException(e);
        }
    }

    public PKIXCertPathBuilderSpi(boolean z) {
        this.isForCRLCheck = z;
    }
}
