package javax.crypto;

import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.security.AccessController;
import java.security.CodeSource;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.security.Provider;
import java.security.SecureRandom;
import java.util.Enumeration;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import sun.security.jca.GetInstance;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class JceSecurity {
    private static final URL NULL_URL;
    private static final Map<Class<?>, URL> codeBaseCacheRef;
    static final SecureRandom RANDOM = new SecureRandom();
    private static CryptoPermissions defaultPolicy = null;
    private static CryptoPermissions exemptPolicy = null;
    private static final Map<Provider, Object> verificationResults = new IdentityHashMap();
    private static final Map<Provider, Object> verifyingProviders = new IdentityHashMap();
    private static final Object PROVIDER_VERIFIED = Boolean.TRUE;

    static {
        try {
            NULL_URL = new URL("http://null.sun.com/");
            codeBaseCacheRef = new WeakHashMap();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private JceSecurity() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static GetInstance.Instance getInstance(String type, Class<?> clazz, String algorithm, String provider) throws NoSuchAlgorithmException, NoSuchProviderException {
        Provider.Service s = GetInstance.getService(type, algorithm, provider);
        Exception ve = getVerificationResult(s.getProvider());
        if (ve != null) {
            String msg = "JCE cannot authenticate the provider " + provider;
            throw ((NoSuchProviderException) new NoSuchProviderException(msg).initCause(ve));
        }
        return GetInstance.getInstance(s, clazz);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static GetInstance.Instance getInstance(String type, Class<?> clazz, String algorithm, Provider provider) throws NoSuchAlgorithmException {
        Provider.Service s = GetInstance.getService(type, algorithm, provider);
        Exception ve = getVerificationResult(provider);
        if (ve != null) {
            String msg = "JCE cannot authenticate the provider " + provider.getName();
            throw new SecurityException(msg, ve);
        }
        return GetInstance.getInstance(s, clazz);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static GetInstance.Instance getInstance(String type, Class<?> clazz, String algorithm) throws NoSuchAlgorithmException {
        List<Provider.Service> services = GetInstance.getServices(type, algorithm);
        NoSuchAlgorithmException failure = null;
        Iterator<Provider.Service> it = services.iterator();
        while (it.hasNext()) {
            Provider.Service s = it.next();
            if (canUseProvider(s.getProvider())) {
                try {
                    GetInstance.Instance instance = GetInstance.getInstance(s, clazz);
                    return instance;
                } catch (NoSuchAlgorithmException e) {
                    failure = e;
                }
            }
        }
        throw new NoSuchAlgorithmException("Algorithm " + algorithm + " not available", failure);
    }

    static CryptoPermissions verifyExemptJar(URL codeBase) throws Exception {
        JarVerifier jv = new JarVerifier(codeBase, true);
        jv.verify();
        return jv.getPermissions();
    }

    static void verifyProviderJar(URL codeBase) throws Exception {
        JarVerifier jv = new JarVerifier(codeBase, false);
        jv.verify();
    }

    static synchronized Exception getVerificationResult(Provider p) {
        synchronized (JceSecurity.class) {
            Object o = verificationResults.get(p);
            if (o == PROVIDER_VERIFIED) {
                return null;
            }
            if (o != null) {
                return (Exception) o;
            }
            if (verifyingProviders.get(p) != null) {
                return new NoSuchProviderException("Recursion during verification");
            }
            try {
                verifyingProviders.put(p, Boolean.FALSE);
                URL providerURL = getCodeBase(p.getClass());
                verifyProviderJar(providerURL);
                verificationResults.put(p, PROVIDER_VERIFIED);
                return null;
            } catch (Exception e) {
                verificationResults.put(p, e);
                return e;
            } finally {
                verifyingProviders.remove(p);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean canUseProvider(Provider p) {
        return true;
    }

    static URL getCodeBase(final Class<?> clazz) {
        URL url;
        synchronized (codeBaseCacheRef) {
            URL url2 = codeBaseCacheRef.get(clazz);
            if (url2 == null) {
                url2 = (URL) AccessController.doPrivileged(new PrivilegedAction<URL>() { // from class: javax.crypto.JceSecurity.1
                    @Override // java.security.PrivilegedAction
                    public URL run() {
                        CodeSource cs;
                        ProtectionDomain pd = Class.this.getProtectionDomain();
                        if (pd != null && (cs = pd.getCodeSource()) != null) {
                            return cs.getLocation();
                        }
                        return JceSecurity.NULL_URL;
                    }
                });
                codeBaseCacheRef.put(clazz, url2);
            }
            url = url2 == NULL_URL ? null : url2;
        }
        return url;
    }

    private static void loadPolicies(File jarPathName, CryptoPermissions defaultPolicy2, CryptoPermissions exemptPolicy2) throws Exception {
        InputStream is;
        JarFile jf = new JarFile(jarPathName);
        Enumeration<JarEntry> entries = jf.entries();
        while (entries.hasMoreElements()) {
            JarEntry je = entries.nextElement();
            InputStream is2 = null;
            try {
                if (je.getName().startsWith("default_")) {
                    is = jf.getInputStream(je);
                    defaultPolicy2.load(is);
                } else if (je.getName().startsWith("exempt_")) {
                    is = jf.getInputStream(je);
                    exemptPolicy2.load(is);
                } else if (is2 != null) {
                    is2.close();
                }
                JarVerifier.verifyPolicySigned(je.getCertificates());
            } finally {
                if (is2 != null) {
                    is2.close();
                }
            }
        }
        jf.close();
    }

    static CryptoPermissions getDefaultPolicy() {
        return defaultPolicy;
    }

    static CryptoPermissions getExemptPolicy() {
        return exemptPolicy;
    }
}
