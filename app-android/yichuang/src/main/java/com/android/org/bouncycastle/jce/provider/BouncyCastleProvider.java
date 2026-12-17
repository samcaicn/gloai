package com.android.org.bouncycastle.jce.provider;

import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import com.android.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import com.android.org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import com.android.org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import com.android.org.bouncycastle.jcajce.provider.symmetric.util.ClassUtil;
import com.android.org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import com.android.org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import java.io.IOException;
import java.security.AccessController;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class BouncyCastleProvider extends Provider implements ConfigurableProvider {
    public static final String[] ASYMMETRIC_CIPHERS;
    public static final String[] ASYMMETRIC_GENERIC;
    public static final ProviderConfiguration CONFIGURATION;
    public static final String[] DIGESTS;
    public static final String[] KEYSTORES;
    public static final String PROVIDER_NAME = "BC";
    public static final String[] SYMMETRIC_CIPHERS;
    public static final String[] SYMMETRIC_GENERIC;
    public static final String[] SYMMETRIC_MACS;
    public static final Map keyInfoConverters;
    private final Provider privateProvider;

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    final class PrivateProvider extends Provider {
        public PrivateProvider() {
            super("BCPrivate", 1.0d, "Android BC private use only");
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.org.bouncycastle.jce.provider.BouncyCastleProviderConfiguration, com.android.org.bouncycastle.jcajce.provider.config.ProviderConfiguration, java.lang.Object] */
    static {
        var obj = new Object();
        obj.ecThreadSpec = new ThreadLocal();
        obj.dhThreadSpec = new ThreadLocal();
        new HashSet();
        new HashMap();
        CONFIGURATION = obj;
        keyInfoConverters = new HashMap();
        ClassUtil.loadClass(BouncyCastleProvider.class, "java.security.cert.PKIXRevocationChecker");
        SYMMETRIC_GENERIC = new String[]{"PBEPBKDF2", "PBEPKCS12", "PBES2AlgorithmParameters"};
        SYMMETRIC_MACS = new String[0];
        SYMMETRIC_CIPHERS = new String[]{"AES", "ARC4", "Blowfish", "DES", "DESede", "RC2", "Twofish"};
        ASYMMETRIC_GENERIC = new String[]{"X509"};
        ASYMMETRIC_CIPHERS = new String[]{"DSA", "DH", "EC", "RSA"};
        DIGESTS = new String[]{"MD5", "SHA1", "SHA224", "SHA256", "SHA384", "SHA512"};
        KEYSTORES = new String[]{PROVIDER_NAME, "BCFKS", "PKCS12"};
    }

    public BouncyCastleProvider() {
        super(PROVIDER_NAME, 1.68d, "BouncyCastle Security Provider v1.68");
        this.privateProvider = new PrivateProvider();
        AccessController.doPrivileged(new PrivilegedAction() { // from class: com.android.org.bouncycastle.jce.provider.BouncyCastleProvider.1
            @Override // java.security.PrivilegedAction
            public final Object run() {
                BouncyCastleProvider bouncyCastleProvider = BouncyCastleProvider.this;
                bouncyCastleProvider.loadAlgorithms(BouncyCastleProvider.DIGESTS, "com.android.org.bouncycastle.jcajce.provider.digest.");
                bouncyCastleProvider.loadAlgorithms(BouncyCastleProvider.SYMMETRIC_GENERIC, "com.android.org.bouncycastle.jcajce.provider.symmetric.");
                bouncyCastleProvider.loadAlgorithms(BouncyCastleProvider.SYMMETRIC_MACS, "com.android.org.bouncycastle.jcajce.provider.symmetric.");
                bouncyCastleProvider.loadAlgorithms(BouncyCastleProvider.SYMMETRIC_CIPHERS, "com.android.org.bouncycastle.jcajce.provider.symmetric.");
                bouncyCastleProvider.loadAlgorithms(BouncyCastleProvider.ASYMMETRIC_GENERIC, "com.android.org.bouncycastle.jcajce.provider.asymmetric.");
                bouncyCastleProvider.loadAlgorithms(BouncyCastleProvider.ASYMMETRIC_CIPHERS, "com.android.org.bouncycastle.jcajce.provider.asymmetric.");
                bouncyCastleProvider.loadAlgorithms(BouncyCastleProvider.KEYSTORES, "com.android.org.bouncycastle.jcajce.provider.keystore.");
                bouncyCastleProvider.put("CertPathValidator.PKIX", "com.android.org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
                bouncyCastleProvider.put("CertPathBuilder.PKIX", "com.android.org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi");
                bouncyCastleProvider.put("CertStore.Collection", "com.android.org.bouncycastle.jce.provider.CertStoreCollectionSpi");
                return null;
            }
        });
    }

    public static PrivateKey getPrivateKey(PrivateKeyInfo privateKeyInfo) throws IOException {
        try {
            return KeyFactory.getInstance(privateKeyInfo.privateKeyAlgorithm.algorithm.identifier).generatePrivate(new PKCS8EncodedKeySpec(privateKeyInfo.getEncoded()));
        } catch (NoSuchAlgorithmException unused) {
            return null;
        } catch (InvalidKeySpecException e) {
            throw new IOException(e);
        }
    }

    public static PublicKey getPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
        try {
            return KeyFactory.getInstance(subjectPublicKeyInfo.algId.algorithm.identifier).generatePublic(new X509EncodedKeySpec(subjectPublicKeyInfo.getEncoded()));
        } catch (NoSuchAlgorithmException unused) {
            return null;
        } catch (InvalidKeySpecException e) {
            throw new IOException(e);
        }
    }

    @Override // com.android.org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAlgorithm(String str, String str2) {
        if (!containsKey(str)) {
            put(str, str2);
            return;
        }
        throw new IllegalStateException("duplicate provider key (" + str + ") found");
    }

    @Override // com.android.org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAttributes(String str, Map map) {
        for (String str2 : map.keySet()) {
            String str3 = str + " " + str2;
            if (!containsKey(str3)) {
                put(str3, map.get(str2));
            } else {
                throw new IllegalStateException("duplicate provider attribute key (" + str3 + ") found");
            }
        }
    }

    @Override // com.android.org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addKeyInfoConverter(ASN1ObjectIdentifier aSN1ObjectIdentifier, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter) {
        Map map = keyInfoConverters;
        synchronized (map) {
            ((HashMap) map).put(aSN1ObjectIdentifier, asymmetricKeyInfoConverter);
        }
    }

    @Override // com.android.org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addPrivateAlgorithm(String str, String str2) {
        if (!this.privateProvider.containsKey(str)) {
            this.privateProvider.put(str, str2);
            return;
        }
        throw new IllegalStateException("duplicate provider key (" + str + ") found");
    }

    public AsymmetricKeyInfoConverter getKeyInfoConverter(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return (AsymmetricKeyInfoConverter) ((HashMap) keyInfoConverters).get(aSN1ObjectIdentifier);
    }

    public Provider getPrivateProvider() {
        return this.privateProvider;
    }

    public boolean hasAlgorithm(String str, String str2) {
        if (!containsKey(str + "." + str2)) {
            if (!containsKey("Alg.Alias." + str + "." + str2)) {
                return false;
            }
        }
        return true;
    }

    public final void loadAlgorithms(String[] strArr, String str) {
        for (int i = 0; i != strArr.length; i++) {
            Class loadClass = ClassUtil.loadClass(BouncyCastleProvider.class, str + strArr[i] + "$Mappings");
            if (loadClass != null) {
                try {
                    ((AlgorithmProvider) loadClass.newInstance()).configure(this);
                } catch (Exception e) {
                    throw new InternalError("cannot create instance of " + str + strArr[i] + "$Mappings : " + e);
                }
            }
        }
    }

    public void setParameter(String str, Object obj) {
        ProviderConfiguration providerConfiguration = CONFIGURATION;
        synchronized (providerConfiguration) {
            ((BouncyCastleProviderConfiguration) providerConfiguration).setParameter(str, obj);
        }
    }

    @Override // com.android.org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAlgorithm(String str, ASN1ObjectIdentifier aSN1ObjectIdentifier, String str2) {
        addAlgorithm(str + "." + aSN1ObjectIdentifier, str2);
        addAlgorithm(str + ".OID." + aSN1ObjectIdentifier, str2);
    }

    @Override // com.android.org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addPrivateAlgorithm(String str, ASN1ObjectIdentifier aSN1ObjectIdentifier, String str2) {
        addPrivateAlgorithm(str + "." + aSN1ObjectIdentifier, str2);
    }
}
