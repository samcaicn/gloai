package f.a.g;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.y;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.conscrypt.Conscrypt;
import org.conscrypt.OpenSSLProvider;

/* compiled from: ConscryptPlatform.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends f {
    private b() {
    }

    private Provider f() {
        return new OpenSSLProvider();
    }

    @Override // f.a.g.f
    public X509TrustManager a(SSLSocketFactory sSLSocketFactory) {
        if (!Conscrypt.isConscrypt(sSLSocketFactory)) {
            return super.a(sSLSocketFactory);
        }
        try {
            Object a = a(sSLSocketFactory, (Class<Object>) Object.class, "sslParameters");
            if (a != null) {
                return (X509TrustManager) ZeusTransformUtils.preCheckCast(a(a, X509TrustManager.class, "x509TrustManager"), X509TrustManager.class, "com.byted.broadcast.lite");
            }
            return null;
        } catch (Exception e2) {
            throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on Conscrypt", e2);
        }
    }

    @Override // f.a.g.f
    public void a(SSLSocket sSLSocket, String str, List<y> list) {
        List<y> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Conscrypt.isConscrypt(sSLSocket)) {
            if (str != null) {
                Conscrypt.setUseSessionTickets(sSLSocket, true);
                Conscrypt.setHostname(sSLSocket, str);
            }
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) f.a(list2).toArray(new String[0]));
            return;
        }
        super.a(sSLSocket, str, list2);
    }

    @Override // f.a.g.f
    @Nullable
    public String a(SSLSocket sSLSocket) {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return super.a(sSLSocket);
    }

    @Override // f.a.g.f
    public SSLContext ac_() {
        try {
            return SSLContext.getInstance("TLS", f());
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException("No TLS provider", e2);
        }
    }

    public static f b() {
        try {
            ZeusTransformUtils.forName("org.conscrypt.ConscryptEngineSocket", "com.byted.broadcast.lite");
            if (!Conscrypt.isAvailable()) {
                return null;
            }
            Conscrypt.setUseEngineSocketByDefault(true);
            return new b();
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
