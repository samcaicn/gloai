package java.security.cert;

import java.security.GeneralSecurityException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class CertStoreException extends GeneralSecurityException {
    private static final long serialVersionUID = 2395296107471573245L;

    public CertStoreException() {
    }

    public CertStoreException(String msg) {
        super(msg);
    }

    public CertStoreException(Throwable cause) {
        super(cause);
    }

    public CertStoreException(String msg, Throwable cause) {
        super(msg, cause);
    }
}
