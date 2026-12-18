package glide.a_.i;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.a_.g.f;
import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* compiled from: CertificateChainCleaner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class c {
    public abstract List<Certificate> a(List<Certificate> list, String str) throws SSLPeerUnverifiedException;

    public static c a(X509TrustManager x509TrustManager) {
        return glide.c().a((X509TrustManager) ZeusTransformUtils.wrapperContextForParams(x509TrustManager, X509TrustManager.class, "com.byted.broadcast.lite"));
    }
}
