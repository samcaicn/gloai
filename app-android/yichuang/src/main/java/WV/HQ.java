package WV;

import android.net.http.SslCertificate;
import android.util.Log;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class HQ {
    public static SslCertificate a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new SslCertificate(A10.c(bArr));
        } catch (KeyStoreException e) {
            Log.w("SslUtil", "Could not read certificate: ".concat(String.valueOf(e)));
            return null;
        } catch (NoSuchAlgorithmException e2) {
            Log.w("SslUtil", "Could not read certificate: ".concat(String.valueOf(e2)));
            return null;
        } catch (CertificateException e3) {
            Log.w("SslUtil", "Could not read certificate: ".concat(String.valueOf(e3)));
            return null;
        }
    }
}
