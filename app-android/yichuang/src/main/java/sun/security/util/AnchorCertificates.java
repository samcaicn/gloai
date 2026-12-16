package sun.security.util;

import java.io.File;
import java.io.FileInputStream;
import java.security.AccessController;
import java.security.KeyStore;
import java.security.PrivilegedAction;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import sun.security.x509.X509CertImpl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class AnchorCertificates {
    private static final String HASH = "SHA-256";
    private static final Debug debug = Debug.getInstance("certpath");
    private static Set<String> certs = Collections.emptySet();
    private static Set<X500Principal> certIssuers = Collections.emptySet();

    static {
        AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: sun.security.util.AnchorCertificates.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                X509Certificate cert;
                String fp;
                File f = new File(FilePaths.cacerts());
                try {
                    KeyStore cacerts = KeyStore.getInstance("JKS");
                    FileInputStream fis = new FileInputStream(f);
                    try {
                        cacerts.load(fis, null);
                        AnchorCertificates.certs = new HashSet();
                        AnchorCertificates.certIssuers = new HashSet();
                        Enumeration<String> list = cacerts.aliases();
                        while (list.hasMoreElements()) {
                            String alias = list.nextElement();
                            if (alias.contains(" [jdk") && (fp = X509CertImpl.getFingerprint(AnchorCertificates.HASH, (cert = (X509Certificate) cacerts.getCertificate(alias)), AnchorCertificates.debug)) != null) {
                                AnchorCertificates.certs.add(fp);
                                AnchorCertificates.certIssuers.add(cert.getSubjectX500Principal());
                            }
                        }
                        fis.close();
                    } finally {
                    }
                } catch (Exception e) {
                    if (AnchorCertificates.debug != null) {
                        AnchorCertificates.debug.println("Error parsing cacerts");
                        e.printStackTrace();
                    }
                }
                return null;
            }
        });
    }

    public static boolean contains(X509Certificate cert) {
        String key = X509CertImpl.getFingerprint(HASH, cert, debug);
        boolean result = key == null ? false : certs.contains(key);
        if (result && debug != null) {
            debug.println("AnchorCertificate.contains: matched " + ((Object) cert.getSubjectX500Principal()));
        }
        return result;
    }

    private AnchorCertificates() {
    }
}
