package o.l0.o;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.X509TrustManager;
import o.l0.m.f;

/* compiled from: CertificateChainCleaner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class c {
    public static c b(X509TrustManager x509TrustManager) {
        return glide.l().c(x509TrustManager);
    }

    public abstract List<Certificate> a(List<Certificate> list, String str);
}
