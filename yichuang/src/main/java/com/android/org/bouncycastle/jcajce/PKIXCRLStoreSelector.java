package com.android.org.bouncycastle.jcajce;

import com.android.org.bouncycastle.asn1.ASN1Integer;
import com.android.org.bouncycastle.asn1.ASN1OctetString;
import com.android.org.bouncycastle.asn1.x509.Extension;
import com.android.org.bouncycastle.util.Arrays;
import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class PKIXCRLStoreSelector implements Cloneable {
    public final CRLSelector baseSelector;
    public final boolean completeCRLEnabled;
    public final byte[] issuingDistributionPoint;
    public final boolean issuingDistributionPointEnabled;
    public final BigInteger maxBaseCRLNumber;

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public final class Builder {
        public final CRLSelector baseSelector;
        public boolean completeCRLEnabled = false;
        public BigInteger maxBaseCRLNumber = null;
        public byte[] issuingDistributionPoint = null;
        public boolean issuingDistributionPointEnabled = false;

        public Builder(CRLSelector cRLSelector) {
            this.baseSelector = (CRLSelector) ((X509CRLSelector) cRLSelector).clone();
        }
    }

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public final class SelectorClone extends X509CRLSelector {
        public final PKIXCRLStoreSelector selector;

        public SelectorClone(PKIXCRLStoreSelector pKIXCRLStoreSelector) {
            this.selector = pKIXCRLStoreSelector;
            CRLSelector cRLSelector = pKIXCRLStoreSelector.baseSelector;
            if (cRLSelector instanceof X509CRLSelector) {
                X509CRLSelector x509CRLSelector = (X509CRLSelector) cRLSelector;
                setCertificateChecking(x509CRLSelector.getCertificateChecking());
                setDateAndTime(x509CRLSelector.getDateAndTime());
                setIssuers(x509CRLSelector.getIssuers());
                setMinCRLNumber(x509CRLSelector.getMinCRL());
                setMaxCRLNumber(x509CRLSelector.getMaxCRL());
            }
        }

        @Override // java.security.cert.X509CRLSelector, java.security.cert.CRLSelector
        public final boolean match(CRL crl) {
            ASN1Integer aSN1Integer;
            PKIXCRLStoreSelector pKIXCRLStoreSelector = this.selector;
            if (pKIXCRLStoreSelector == null) {
                if (crl == null) {
                    return false;
                }
                return true;
            }
            pKIXCRLStoreSelector.getClass();
            if (!(crl instanceof X509CRL)) {
                return pKIXCRLStoreSelector.baseSelector.match(crl);
            }
            X509CRL x509crl = (X509CRL) crl;
            try {
                byte[] extensionValue = x509crl.getExtensionValue(Extension.deltaCRLIndicator.identifier);
                if (extensionValue != null) {
                    aSN1Integer = ASN1Integer.getInstance(ASN1OctetString.getInstance(extensionValue).string);
                } else {
                    aSN1Integer = null;
                }
                if (pKIXCRLStoreSelector.completeCRLEnabled && aSN1Integer != null) {
                    return false;
                }
                if (aSN1Integer != null && pKIXCRLStoreSelector.maxBaseCRLNumber != null && aSN1Integer.getPositiveValue().compareTo(pKIXCRLStoreSelector.maxBaseCRLNumber) == 1) {
                    return false;
                }
                if (pKIXCRLStoreSelector.issuingDistributionPointEnabled) {
                    byte[] extensionValue2 = x509crl.getExtensionValue(Extension.issuingDistributionPoint.identifier);
                    byte[] bArr = pKIXCRLStoreSelector.issuingDistributionPoint;
                    if (bArr == null) {
                        if (extensionValue2 != null) {
                            return false;
                        }
                    } else if (!Arrays.areEqual(extensionValue2, bArr)) {
                        return false;
                    }
                }
                return pKIXCRLStoreSelector.baseSelector.match(crl);
            } catch (Exception unused) {
                return false;
            }
        }
    }

    public PKIXCRLStoreSelector(Builder builder) {
        this.baseSelector = builder.baseSelector;
        this.completeCRLEnabled = builder.completeCRLEnabled;
        this.maxBaseCRLNumber = builder.maxBaseCRLNumber;
        this.issuingDistributionPoint = builder.issuingDistributionPoint;
        this.issuingDistributionPointEnabled = builder.issuingDistributionPointEnabled;
    }

    public final Object clone() {
        return this;
    }
}
