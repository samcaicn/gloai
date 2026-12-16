package io.netty.handler.ssl;

import java.security.KeyStore;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.KeyManagerFactorySpi;
import javax.net.ssl.ManagerFactoryParameters;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class OpenSslCachingX509KeyManagerFactory extends KeyManagerFactory {
    public OpenSslCachingX509KeyManagerFactory(final KeyManagerFactory keyManagerFactory) {
        super(new KeyManagerFactorySpi() { // from class: io.netty.handler.ssl.OpenSslCachingX509KeyManagerFactory.1
            @Override // javax.net.ssl.KeyManagerFactorySpi
            public KeyManager[] engineGetKeyManagers() {
                return KeyManagerFactory.this.getKeyManagers();
            }

            @Override // javax.net.ssl.KeyManagerFactorySpi
            public void engineInit(KeyStore keyStore, char[] cArr) {
                KeyManagerFactory.this.init(keyStore, cArr);
            }

            @Override // javax.net.ssl.KeyManagerFactorySpi
            public void engineInit(ManagerFactoryParameters managerFactoryParameters) {
                KeyManagerFactory.this.init(managerFactoryParameters);
            }
        }, keyManagerFactory.getProvider(), keyManagerFactory.getAlgorithm());
    }
}
