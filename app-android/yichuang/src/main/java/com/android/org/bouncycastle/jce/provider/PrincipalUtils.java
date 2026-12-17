package com.android.org.bouncycastle.jce.provider;

import com.android.org.bouncycastle.asn1.x500.X500Name;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class PrincipalUtils {
    public static X500Name getEncodedIssuerPrincipal(Object obj) {
        if (obj instanceof X509Certificate) {
            return getX500Name(((X509Certificate) obj).getIssuerX500Principal());
        }
        throw new ClassCastException();
    }

    public static X500Name getIssuerPrincipal(X509CRL x509crl) {
        if (x509crl != null) {
            return getX500Name(x509crl.getIssuerX500Principal());
        }
        throw new IllegalStateException();
    }

    public static X500Name getX500Name(X500Principal x500Principal) {
        if (x500Principal != null) {
            byte[] encoded = x500Principal.getEncoded();
            if (encoded != null) {
                X500Name x500Name = X500Name.getInstance(encoded);
                if (x500Name != null) {
                    return x500Name;
                }
                throw new IllegalStateException();
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }
}
