package java.security.cert;

import java.security.InvalidAlgorithmParameterException;
import java.util.Collection;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class CertStoreSpi {
    public abstract Collection<? extends CRL> engineGetCRLs(CRLSelector cRLSelector) throws CertStoreException;

    public abstract Collection<? extends Certificate> engineGetCertificates(CertSelector certSelector) throws CertStoreException;

    public CertStoreSpi(CertStoreParameters params) throws InvalidAlgorithmParameterException {
    }
}
