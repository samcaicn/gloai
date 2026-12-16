package WV;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import java.security.cert.X509Certificate;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.q0, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1706q0 implements InterfaceC1642p0 {
    public final List a(X509TrustManagerExtensions x509TrustManagerExtensions, X509Certificate[] x509CertificateArr, String str, String str2, byte[] bArr, byte[] bArr2) {
        if (Build.VERSION.SDK_INT >= 36) {
            return x509TrustManagerExtensions.checkServerTrusted(x509CertificateArr, bArr, bArr2, str, str2);
        }
        return x509TrustManagerExtensions.checkServerTrusted(x509CertificateArr, str, str2);
    }
}
