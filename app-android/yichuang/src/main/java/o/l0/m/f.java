package o.l0.m;

import io.netty.handler.ssl.JdkSslContext;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import o.e0;
import okhttp3.Protocol;

/* compiled from: Platform.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class f {
    public static final f a = k();
    public static final Logger b = Logger.getLogger(e0.class.getName());

    public static List<String> b(List<Protocol> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Protocol protocol = list.get(i2);
            if (protocol != Protocol.HTTP_1_0) {
                arrayList.add(protocol.toString());
            }
        }
        return arrayList;
    }

    public static byte[] e(List<Protocol> list) {
        p.c cVar = new p.c();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Protocol protocol = list.get(i2);
            if (protocol != Protocol.HTTP_1_0) {
                cVar.l0(protocol.toString().length());
                cVar.v0(protocol.toString());
            }
        }
        return cVar.X();
    }

    public static f i() {
        f x = a.x();
        if (x != null) {
            return x;
        }
        f x2 = b.x();
        Objects.requireNonNull(x2, "No platform found on Android");
        return x2;
    }

    public static f j() {
        c v;
        if (s() && (v = c.v()) != null) {
            return v;
        }
        e v2 = e.v();
        if (v2 != null) {
            return v2;
        }
        f v3 = d.v();
        return v3 != null ? v3 : new f();
    }

    public static f k() {
        if (q()) {
            return i();
        }
        return j();
    }

    public static f l() {
        return a;
    }

    public static boolean q() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean s() {
        if ("conscrypt".equals(o.l0.e.q("okhttp.platform", null))) {
            return true;
        }
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    public void a(SSLSocket sSLSocket) {
    }

    public o.l0.o.c c(X509TrustManager x509TrustManager) {
        return new o.l0.o.a(d(x509TrustManager));
    }

    public o.l0.o.e d(X509TrustManager x509TrustManager) {
        return new o.l0.o.b(x509TrustManager.getAcceptedIssuers());
    }

    public void f(SSLSocketFactory sSLSocketFactory) {
    }

    public void g(SSLSocket sSLSocket, @Nullable String str, List<Protocol> list) {
    }

    public void h(Socket socket, InetSocketAddress inetSocketAddress, int i2) {
        socket.connect(inetSocketAddress, i2);
    }

    public String m() {
        return "OkHttp";
    }

    public SSLContext n() {
        try {
            return SSLContext.getInstance(JdkSslContext.PROTOCOL);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    @Nullable
    public String o(SSLSocket sSLSocket) {
        return null;
    }

    @Nullable
    public Object p(String str) {
        if (b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean r(String str) {
        return true;
    }

    public void t(int i2, String str, @Nullable Throwable th) {
        b.log(i2 == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public void u(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        t(5, str, (Throwable) obj);
    }
}
