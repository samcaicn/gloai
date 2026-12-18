package glide.a_.g;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.x_;
import glide.y_;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: Platform.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f {
    private static final f a = b();
    private static final Logger b = Logger.getLogger(x.class.getName());

    @Nullable
    public String a(SSLSocket sSLSocket) {
        return null;
    }

    public void a(SSLSocket sSLSocket, String str, List<y> list) {
    }

    public void b(SSLSocket sSLSocket) {
    }

    public boolean b(String str) {
        return true;
    }

    public String d() {
        return "OkHttp";
    }

    public static f c() {
        return a;
    }

    public X509TrustManager a(SSLSocketFactory sSLSocketFactory) {
        try {
            Object a2 = a(sSLSocketFactory, (Class<Object>) ZeusTransformUtils.forName("sun.security.ssl.SSLContextImpl", "com.byted.broadcast.lite"), "context");
            if (a2 == null) {
                return null;
            }
            return (X509TrustManager) ZeusTransformUtils.preCheckCast(a(a2, X509TrustManager.class, "trustManager"), X509TrustManager.class, "com.byted.broadcast.lite");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public void a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    public void a(int i, String str, Throwable th) {
        b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public Object a(String str) {
        if (b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public void a(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        a(5, str, (Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
    }

    public static List<String> a(List<y> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList(list2.size());
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            y yVar = (y) ZeusTransformUtils.preCheckCast(list2.get(i), y.class, "com.byted.broadcast.lite");
            if (yVar != y.HTTP_1_0) {
                arrayList.add(yVar.toString());
            }
        }
        return arrayList;
    }

    public glide.a_.i.c a(X509TrustManager x509TrustManager) {
        return new glide.a_.i.a(b((X509TrustManager) ZeusTransformUtils.wrapperContextForParams(x509TrustManager, X509TrustManager.class, "com.byted.broadcast.lite")));
    }

    public glide.a_.i.c b(SSLSocketFactory sSLSocketFactory) {
        X509TrustManager a2 = a(sSLSocketFactory);
        if (a2 == null) {
            throw new IllegalStateException("Unable to extract the trust manager on " + c() + ", sslSocketFactory is " + sSLSocketFactory.getClass());
        }
        return a(a2);
    }

    public static boolean e() {
        if ("conscrypt".equals(System.getProperty("okhttp.platform"))) {
            return true;
        }
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    private static f b() {
        f b2;
        f a2 = a.a();
        if (a2 != null) {
            return a2;
        }
        if (e() && (b2 = b.b()) != null) {
            return b2;
        }
        c b3 = c.b();
        if (b3 != null) {
            return b3;
        }
        f b4 = d.b();
        return b4 != null ? b4 : new f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] b(List<y> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        g.c cVar = new g.c();
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            y yVar = (y) ZeusTransformUtils.preCheckCast(list2.get(i), y.class, "com.byted.broadcast.lite");
            if (yVar != y.HTTP_1_0) {
                cVar.k(yVar.toString().length());
                cVar.b(yVar.toString());
            }
        }
        return cVar.u();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T a(Object obj, Class<T> cls, String str) {
        Object a2;
        for (Class<?> cls2 = obj.getClass(); cls2 != Object.class; cls2 = cls2.getSuperclass()) {
            try {
                Field declaredField = cls2.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (obj2 != null && ZeusTransformUtils.instanceOf(cls, obj2)) {
                    return cls.cast(obj2);
                }
                return null;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (NoSuchFieldException unused2) {
            }
        }
        if (str.equals("delegate") || (a2 = a(obj, (Class<Object>) Object.class, "delegate")) == null) {
            return null;
        }
        return (T) a(a2, cls, str);
    }

    public SSLContext ac_() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException("No TLS provider", e2);
        }
    }

    public glide.a_.i.e b(X509TrustManager x509TrustManager) {
        return new glide.a_.i.b(((X509TrustManager) ZeusTransformUtils.wrapperContextForParams(x509TrustManager, X509TrustManager.class, "com.byted.broadcast.lite")).getAcceptedIssuers());
    }
}
