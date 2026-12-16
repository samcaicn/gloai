package javax.crypto;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.ProviderException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.List;
import sun.security.jca.GetInstance;
import sun.security.jca.Providers;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class KeyAgreement {
    private static final int I_NO_PARAMS = 1;
    private static final int I_PARAMS = 2;
    private static int warnCount = 10;
    private final String algorithm;
    private final Object lock;
    private Provider provider;
    private KeyAgreementSpi spi;

    protected KeyAgreement(KeyAgreementSpi keyAgreeSpi, Provider provider, String algorithm) {
        this.spi = keyAgreeSpi;
        this.provider = provider;
        this.algorithm = algorithm;
        this.lock = null;
    }

    private KeyAgreement(String algorithm) {
        this.algorithm = algorithm;
        this.lock = new Object();
    }

    public final String getAlgorithm() {
        return this.algorithm;
    }

    public static final KeyAgreement getInstance(String algorithm) throws NoSuchAlgorithmException {
        List<Provider.Service> services = GetInstance.getServices("KeyAgreement", algorithm);
        for (Provider.Service s : services) {
            if (JceSecurity.canUseProvider(s.getProvider())) {
                return new KeyAgreement(algorithm);
            }
        }
        throw new NoSuchAlgorithmException("Algorithm " + algorithm + " not available");
    }

    public static final KeyAgreement getInstance(String algorithm, String provider) throws NoSuchAlgorithmException, NoSuchProviderException {
        Providers.checkBouncyCastleDeprecation(provider, "KeyAgreement", algorithm);
        GetInstance.Instance instance = JceSecurity.getInstance("KeyAgreement", (Class<?>) KeyAgreementSpi.class, algorithm, provider);
        return new KeyAgreement((KeyAgreementSpi) instance.impl, instance.provider, algorithm);
    }

    public static final KeyAgreement getInstance(String algorithm, Provider provider) throws NoSuchAlgorithmException {
        Providers.checkBouncyCastleDeprecation(provider, "KeyAgreement", algorithm);
        GetInstance.Instance instance = JceSecurity.getInstance("KeyAgreement", (Class<?>) KeyAgreementSpi.class, algorithm, provider);
        return new KeyAgreement((KeyAgreementSpi) instance.impl, instance.provider, algorithm);
    }

    void chooseFirstProvider() {
        if (this.spi != null) {
            return;
        }
        synchronized (this.lock) {
            if (this.spi != null) {
                return;
            }
            Exception lastException = null;
            for (Provider.Service s : GetInstance.getServices("KeyAgreement", this.algorithm)) {
                if (JceSecurity.canUseProvider(s.getProvider())) {
                    try {
                        Object obj = s.newInstance(null);
                        if (obj instanceof KeyAgreementSpi) {
                            this.spi = (KeyAgreementSpi) obj;
                            this.provider = s.getProvider();
                            return;
                        }
                    } catch (Exception e) {
                        lastException = e;
                    }
                }
            }
            ProviderException e2 = new ProviderException("Could not construct KeyAgreementSpi instance");
            if (lastException == null) {
                throw e2;
            }
            e2.initCause(lastException);
            throw e2;
        }
    }

    private void implInit(KeyAgreementSpi spi, int type, Key key, AlgorithmParameterSpec params, SecureRandom random) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (type == 1) {
            spi.engineInit(key, random);
        } else {
            spi.engineInit(key, params, random);
        }
    }

    private void chooseProvider(int initType, Key key, AlgorithmParameterSpec params, SecureRandom random) throws InvalidKeyException, InvalidAlgorithmParameterException {
        synchronized (this.lock) {
            if (this.spi != null && key == null) {
                implInit(this.spi, initType, key, params, random);
                return;
            }
            Exception lastException = null;
            for (Provider.Service s : GetInstance.getServices("KeyAgreement", this.algorithm)) {
                if (s.supportsParameter(key) && JceSecurity.canUseProvider(s.getProvider())) {
                    try {
                        KeyAgreementSpi spi = (KeyAgreementSpi) s.newInstance(null);
                        implInit(spi, initType, key, params, random);
                        this.provider = s.getProvider();
                        this.spi = spi;
                        return;
                    } catch (Exception e) {
                        if (lastException == null) {
                            lastException = e;
                        }
                    }
                }
            }
            if (lastException instanceof InvalidKeyException) {
                throw ((InvalidKeyException) lastException);
            }
            if (lastException instanceof InvalidAlgorithmParameterException) {
                throw ((InvalidAlgorithmParameterException) lastException);
            }
            if (lastException instanceof RuntimeException) {
                throw ((RuntimeException) lastException);
            }
            String kName = key != null ? key.getClass().getName() : "(null)";
            throw new InvalidKeyException("No installed provider supports this key: " + kName, lastException);
        }
    }

    public final Provider getProvider() {
        chooseFirstProvider();
        return this.provider;
    }

    public final void init(Key key) throws InvalidKeyException {
        init(key, JceSecurity.RANDOM);
    }

    public final void init(Key key, SecureRandom random) throws InvalidKeyException {
        if (this.spi != null && (key == null || this.lock == null)) {
            this.spi.engineInit(key, random);
            return;
        }
        try {
            chooseProvider(1, key, null, random);
        } catch (InvalidAlgorithmParameterException e) {
            throw new InvalidKeyException(e);
        }
    }

    public final void init(Key key, AlgorithmParameterSpec params) throws InvalidKeyException, InvalidAlgorithmParameterException {
        init(key, params, JceSecurity.RANDOM);
    }

    private String getProviderName() {
        return this.provider == null ? "(no provider)" : this.provider.getName();
    }

    public final void init(Key key, AlgorithmParameterSpec params, SecureRandom random) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (this.spi != null) {
            this.spi.engineInit(key, params, random);
        } else {
            chooseProvider(2, key, params, random);
        }
    }

    public final Key doPhase(Key key, boolean lastPhase) throws InvalidKeyException, IllegalStateException {
        chooseFirstProvider();
        return this.spi.engineDoPhase(key, lastPhase);
    }

    public final byte[] generateSecret() throws IllegalStateException {
        chooseFirstProvider();
        return this.spi.engineGenerateSecret();
    }

    public final int generateSecret(byte[] sharedSecret, int offset) throws IllegalStateException, ShortBufferException {
        chooseFirstProvider();
        return this.spi.engineGenerateSecret(sharedSecret, offset);
    }

    public final SecretKey generateSecret(String algorithm) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        chooseFirstProvider();
        return this.spi.engineGenerateSecret(algorithm);
    }

    public KeyAgreementSpi getCurrentSpi() {
        return this.spi;
    }
}
