package com.android.org.bouncycastle.jcajce.util;

import com.android.org.bouncycastle.jce.provider.BouncyCastleProvider;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.security.cert.CertificateFactory;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class BCJcaJceHelper implements JcaJceHelper {
    public static volatile BouncyCastleProvider bcProvider;
    public final Provider provider;

    public BCJcaJceHelper() {
        Provider provider;
        synchronized (BCJcaJceHelper.class) {
            provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
            if (!(provider instanceof BouncyCastleProvider)) {
                if (bcProvider != null) {
                    provider = bcProvider;
                } else {
                    bcProvider = new BouncyCastleProvider();
                    provider = bcProvider;
                }
            }
        }
        this.provider = provider;
    }

    public final CertificateFactory createCertificateFactory() {
        return CertificateFactory.getInstance("X.509", this.provider);
    }

    @Override // com.android.org.bouncycastle.jcajce.util.JcaJceHelper
    public final Signature createSignature(String str) {
        return Signature.getInstance(str, this.provider);
    }

    public final Provider getPrivateProvider() {
        Provider provider = this.provider;
        if (provider instanceof BouncyCastleProvider) {
            return ((BouncyCastleProvider) provider).getPrivateProvider();
        }
        throw new IllegalStateException("Internal error in BCJcaJceHelper");
    }
}
