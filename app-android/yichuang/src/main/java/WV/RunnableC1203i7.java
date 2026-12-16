package WV;

import android.net.http.SslError;
import android.util.Log;
import java.security.PrivateKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashMap;
import org.chromium.android_webview.AwContentsClientBridge;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.i7, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1203i7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ RunnableC1203i7(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, WV.Fe] */
    @Override // java.lang.Runnable
    public final void run() {
        X509Certificate[] x509CertificateArr;
        switch (this.a) {
            case 0:
                C1138h7 c1138h7 = (C1138h7) this.c;
                SslError sslError = (SslError) this.d;
                C1323k00 c1323k00 = (C1323k00) ((AwContentsClientBridge) this.b).a;
                c1323k00.getClass();
                TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onReceivedSslError", null);
                try {
                    AbstractC1009f8.a(33);
                    c1323k00.h.onReceivedSslError(c1323k00.e, new C0742b00(c1138h7), sslError);
                    if (i != null) {
                        i.close();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (i != null) {
                        try {
                            i.close();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th;
                }
            default:
                C1522n7 c1522n7 = (C1522n7) this.b;
                if (!c1522n7.d) {
                    c1522n7.d = true;
                    PrivateKey privateKey = (PrivateKey) this.c;
                    if (privateKey != null && (x509CertificateArr = (X509Certificate[]) this.d) != null && x509CertificateArr.length != 0) {
                        int length = x509CertificateArr.length;
                        byte[][] bArr = new byte[length];
                        for (int i2 = 0; i2 < x509CertificateArr.length; i2++) {
                            try {
                                bArr[i2] = x509CertificateArr[i2].getEncoded();
                            } catch (CertificateEncodingException e) {
                                Log.w("cr_AwContentsCB", "Could not retrieve encoded certificate chain: ".concat(String.valueOf(e)));
                                c1522n7.a(null, null);
                                return;
                            }
                        }
                        C0160Ge c0160Ge = c1522n7.e.d;
                        c0160Ge.getClass();
                        String a = C0160Ge.a(c1522n7.c, c1522n7.b);
                        HashMap hashMap = c0160Ge.a;
                        ?? obj = new Object();
                        obj.a = privateKey;
                        byte[][] bArr2 = new byte[length];
                        for (int i3 = 0; i3 < length; i3++) {
                            byte[] bArr3 = bArr[i3];
                            bArr2[i3] = Arrays.copyOf(bArr3, bArr3.length);
                        }
                        obj.b = bArr2;
                        hashMap.put(a, obj);
                        c0160Ge.b.remove(a);
                        c1522n7.a(privateKey, bArr);
                        return;
                    }
                    Log.w("cr_AwContentsCB", "Empty client certificate chain?");
                    c1522n7.a(null, null);
                    return;
                }
                throw new IllegalStateException("The callback was already called.");
        }
    }
}
