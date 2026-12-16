package WV;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.net.http.X509TrustManagerExtensions;
import android.util.Log;
import android.util.Pair;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class A10 {
    public static CertificateFactory a;
    public static X509TrustManagerExtensions b;
    public static z10 c;
    public static X509TrustManagerExtensions d;
    public static KeyStore e;
    public static KeyStore f;
    public static File g;
    public static HashSet h;
    public static boolean i;
    public static final Object j = new Object();
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static void a() {
        synchronized (j) {
            b = null;
            h = null;
            e();
        }
        J.N.V(24);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List b(X509TrustManagerExtensions x509TrustManagerExtensions, X509Certificate[] x509CertificateArr, String str, String str2, byte[] bArr, byte[] bArr2) {
        Object obj;
        try {
            try {
                Iterator it = Arrays.asList(new Object()).iterator();
                if (it.hasNext()) {
                    obj = it.next();
                } else {
                    obj = null;
                }
                InterfaceC1642p0 interfaceC1642p0 = (InterfaceC1642p0) obj;
                if (interfaceC1642p0 == null || (bArr == null && bArr2 == null)) {
                    return x509TrustManagerExtensions.checkServerTrusted(x509CertificateArr, str, str2);
                }
                return ((C1706q0) interfaceC1642p0).a(x509TrustManagerExtensions, x509CertificateArr, str, str2, bArr, bArr2);
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        } catch (RuntimeException e2) {
            Log.e("cr_X509Util", "checkServerTrusted() unexpectedly threw: %s", e2);
            throw new CertificateException(e2);
        }
    }

    public static X509Certificate c(byte[] bArr) {
        synchronized (j) {
            e();
        }
        return (X509Certificate) a.generateCertificate(new ByteArrayInputStream(bArr));
    }

    public static X509TrustManagerExtensions d(KeyStore keyStore) {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStore);
        try {
            for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
                if (trustManager instanceof X509TrustManager) {
                    try {
                        return new X509TrustManagerExtensions((X509TrustManager) trustManager);
                    } catch (IllegalArgumentException e2) {
                        Log.e("cr_X509Util", "Error creating trust manager (" + trustManager.getClass().getName() + "): " + String.valueOf(e2));
                    }
                }
            }
            Log.e("cr_X509Util", "Could not find suitable trust manager");
            return null;
        } catch (RuntimeException e3) {
            Log.e("cr_X509Util", "TrustManagerFactory.getTrustManagers() unexpectedly threw: %s", e3);
            throw new KeyStoreException(e3);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [WV.z10, android.content.BroadcastReceiver] */
    public static void e() {
        if (a == null) {
            a = CertificateFactory.getInstance("X.509");
        }
        if (b == null) {
            b = d(null);
        }
        if (!i) {
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
                f = keyStore;
                try {
                    keyStore.load(null);
                } catch (IOException unused) {
                }
                g = new File(System.getenv("ANDROID_ROOT") + "/etc/security/cacerts");
            } catch (KeyStoreException unused2) {
            }
            i = true;
        }
        if (h == null) {
            h = new HashSet();
        }
        if (c == null) {
            c = new BroadcastReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.security.action.KEYCHAIN_CHANGED");
            intentFilter.addAction("android.security.action.KEY_ACCESS_CHANGED");
            intentFilter.addAction("android.security.action.TRUST_STORE_CHANGED");
            AbstractC0721ah.c(AbstractC0721ah.a, c, intentFilter);
        }
    }

    public static void f() {
        if (e == null) {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            e = keyStore;
            try {
                keyStore.load(null);
            } catch (IOException unused) {
            }
        }
        if (d == null) {
            d = d(e);
        }
    }

    public static boolean g(X509Certificate x509Certificate) {
        if (f != null) {
            Pair pair = new Pair(x509Certificate.getSubjectX500Principal(), x509Certificate.getPublicKey());
            if (h.contains(pair)) {
                return true;
            }
            byte[] digest = MessageDigest.getInstance("MD5").digest(x509Certificate.getSubjectX500Principal().getEncoded());
            char[] cArr = new char[8];
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = i2 * 2;
                char[] cArr2 = k;
                byte b2 = digest[3 - i2];
                cArr[i3] = cArr2[(b2 >> 4) & 15];
                cArr[i3 + 1] = cArr2[b2 & 15];
            }
            String str = new String(cArr);
            int i4 = 0;
            while (true) {
                String str2 = str + "." + i4;
                if (!new File(g, str2).exists()) {
                    break;
                }
                Certificate certificate = f.getCertificate("system:" + str2);
                if (certificate != null) {
                    if (!(certificate instanceof X509Certificate)) {
                        Log.e("cr_X509Util", "Anchor " + str2 + " not an X509Certificate: " + certificate.getClass().getName());
                    } else {
                        X509Certificate x509Certificate2 = (X509Certificate) certificate;
                        if (x509Certificate.getSubjectX500Principal().equals(x509Certificate2.getSubjectX500Principal()) && x509Certificate.getPublicKey().equals(x509Certificate2.getPublicKey())) {
                            h.add(pair);
                            return true;
                        }
                    }
                }
                i4++;
            }
        }
        return false;
    }

    public static boolean h(X509Certificate x509Certificate) {
        List<String> extendedKeyUsage;
        try {
            extendedKeyUsage = x509Certificate.getExtendedKeyUsage();
        } catch (NullPointerException unused) {
        }
        if (extendedKeyUsage == null) {
            return true;
        }
        for (String str : extendedKeyUsage) {
            if (str.equals("1.3.6.1.5.5.7.3.1") || str.equals("2.5.29.37.0") || str.equals("2.16.840.1.113730.4.1") || str.equals("1.3.6.1.4.1.311.10.3.3")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ca A[Catch: all -> 0x0079, TryCatch #4 {, blocks: (B:38:0x006e, B:40:0x0072, B:41:0x0077, B:45:0x0080, B:46:0x00c4, B:48:0x00ca, B:49:0x00d9, B:50:0x00de, B:55:0x0087, B:64:0x008b, B:59:0x0093, B:60:0x00c1), top: B:37:0x006e, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0093 A[Catch: all -> 0x0079, TRY_ENTER, TryCatch #4 {, blocks: (B:38:0x006e, B:40:0x0072, B:41:0x0077, B:45:0x0080, B:46:0x00c4, B:48:0x00ca, B:49:0x00d9, B:50:0x00de, B:55:0x0087, B:64:0x008b, B:59:0x0093, B:60:0x00c1), top: B:37:0x006e, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.chromium.net.AndroidCertVerifyResult i(byte[][] r10, java.lang.String r11, java.lang.String r12, byte[] r13, byte[] r14) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.A10.i(byte[][], java.lang.String, java.lang.String, byte[], byte[]):org.chromium.net.AndroidCertVerifyResult");
    }
}
