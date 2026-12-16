package WV;

import android.webkit.ClientCertRequest;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.h00, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1130h00 extends ClientCertRequest {
    public final C1522n7 a;
    public final String[] b;
    public final Principal[] c;
    public final String d;
    public final int e;

    public C1130h00(C1522n7 c1522n7, String[] strArr, Principal[] principalArr, String str, int i) {
        this.a = c1522n7;
        this.b = strArr;
        this.c = principalArr;
        this.d = str;
        this.e = i;
    }

    @Override // android.webkit.ClientCertRequest
    public final void cancel() {
        C1522n7 c1522n7 = this.a;
        c1522n7.getClass();
        PostTask.d(7, new RunnableC1458m7(c1522n7, 0));
    }

    @Override // android.webkit.ClientCertRequest
    public final String getHost() {
        return this.d;
    }

    @Override // android.webkit.ClientCertRequest
    public final String[] getKeyTypes() {
        return this.b;
    }

    @Override // android.webkit.ClientCertRequest
    public final int getPort() {
        return this.e;
    }

    @Override // android.webkit.ClientCertRequest
    public final Principal[] getPrincipals() {
        return this.c;
    }

    @Override // android.webkit.ClientCertRequest
    public final void ignore() {
        C1522n7 c1522n7 = this.a;
        c1522n7.getClass();
        PostTask.d(7, new RunnableC1458m7(c1522n7, 1));
    }

    @Override // android.webkit.ClientCertRequest
    public final void proceed(PrivateKey privateKey, X509Certificate[] x509CertificateArr) {
        C1522n7 c1522n7 = this.a;
        c1522n7.getClass();
        PostTask.d(7, new RunnableC1203i7(1, c1522n7, privateKey, x509CertificateArr));
    }
}
