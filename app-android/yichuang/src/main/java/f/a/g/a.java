package f.a.g;

import android.os.Build;
import android.util.Log;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.y;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AndroidPlatform.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends f {
    private final Class<?> a;
    private final e<Socket> b;
    private final e<Socket> c;

    /* renamed from: d, reason: collision with root package name */
    private final e<Socket> f1503d;

    /* renamed from: e, reason: collision with root package name */
    private final e<Socket> f1504e;

    /* renamed from: f, reason: collision with root package name */
    private final c f1505f = c.a();

    a(Class<?> cls, e<Socket> eVar, e<Socket> eVar2, e<Socket> eVar3, e<Socket> eVar4) {
        this.a = cls;
        this.b = eVar;
        this.c = eVar2;
        this.f1503d = eVar3;
        this.f1504e = eVar4;
    }

    @Override // f.a.g.f
    public void a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e2) {
            if (!f.a.c.a(e2)) {
                throw e2;
            }
            throw new IOException(e2);
        } catch (ClassCastException e3) {
            if (Build.VERSION.SDK_INT == 26) {
                IOException iOException = new IOException("Exception in connect");
                iOException.initCause(e3);
                throw iOException;
            }
            throw e3;
        } catch (SecurityException e4) {
            IOException iOException2 = new IOException("Exception in connect");
            iOException2.initCause(e4);
            throw iOException2;
        } catch (Exception e5) {
            IOException iOException3 = new IOException("Exception in connect");
            iOException3.initCause(e5);
            throw iOException3;
        }
    }

    @Override // f.a.g.f
    public X509TrustManager a(SSLSocketFactory sSLSocketFactory) {
        Object a = a(sSLSocketFactory, this.a, "sslParameters");
        if (a == null) {
            try {
                a = a(sSLSocketFactory, Class.forName("com.google.android.gms.org.conscrypt.SSLParametersImpl", false, sSLSocketFactory.getClass().getClassLoader()), "sslParameters");
            } catch (ClassNotFoundException unused) {
                return super.a(sSLSocketFactory);
            }
        }
        X509TrustManager x509TrustManager = (X509TrustManager) ZeusTransformUtils.preCheckCast(a(a, X509TrustManager.class, "x509TrustManager"), X509TrustManager.class, "com.byted.broadcast.lite");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) ZeusTransformUtils.preCheckCast(a(a, X509TrustManager.class, "trustManager"), X509TrustManager.class, "com.byted.broadcast.lite");
    }

    @Override // f.a.g.f
    public void a(SSLSocket sSLSocket, String str, List<y> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (str != null) {
            this.b.b(sSLSocket, true);
            this.c.b(sSLSocket, str);
        }
        e<Socket> eVar = this.f1504e;
        if (eVar == null || !eVar.a((e<Socket>) sSLSocket)) {
            return;
        }
        this.f1504e.d(sSLSocket, b((List<y>) list2));
    }

    @Override // f.a.g.f
    @Nullable
    public String a(SSLSocket sSLSocket) {
        byte[] bArr;
        e<Socket> eVar = this.f1503d;
        if (eVar == null || !eVar.a((e<Socket>) sSLSocket) || (bArr = (byte[]) this.f1503d.d(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, f.a.c.f1421e);
    }

    @Override // f.a.g.f
    public void a(int i, String str, Throwable th) {
        int min;
        int i2 = i != 5 ? 3 : 5;
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int i3 = 0;
        int length = str.length();
        while (i3 < length) {
            int indexOf = str.indexOf(10, i3);
            if (indexOf == -1) {
                indexOf = length;
            }
            while (true) {
                min = Math.min(indexOf, i3 + DownloadErrorCode.ERROR_HTTP_RESPONSE_ERROR_BASE);
                Log.println(i2, "OkHttp", str.substring(i3, min));
                if (min >= indexOf) {
                    break;
                } else {
                    i3 = min;
                }
            }
            i3 = min + 1;
        }
    }

    @Override // f.a.g.f
    public Object a(String str) {
        return this.f1505f.a(str);
    }

    @Override // f.a.g.f
    public void a(String str, Object obj) {
        if (this.f1505f.a(obj)) {
            return;
        }
        a(5, str, (Throwable) null);
    }

    @Override // f.a.g.f
    public boolean b(String str) {
        try {
            Class<?> forName = ZeusTransformUtils.forName("android.security.NetworkSecurityPolicy", "com.byted.broadcast.lite");
            return a(str, forName, forName.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.b(str);
        } catch (IllegalAccessException e2) {
            e = e2;
            throw f.a.c.a("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e3) {
            e = e3;
            throw f.a.c.a("unable to determine cleartext support", e);
        } catch (InvocationTargetException e4) {
            e = e4;
            throw f.a.c.a("unable to determine cleartext support", e);
        }
    }

    private boolean a(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) ZeusTransformUtils.preCheckCast(cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } catch (NoSuchMethodException unused) {
            return b(str, cls, obj);
        }
    }

    private boolean b(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) ZeusTransformUtils.preCheckCast(cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0]), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.b(str);
        }
    }

    private static boolean b() {
        if (Security.getProvider("GMSCore_OpenSSL") != null) {
            return true;
        }
        try {
            ZeusTransformUtils.forName("android.net.Network", "com.byted.broadcast.lite");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // f.a.g.f
    public f.a.i.c a(X509TrustManager x509TrustManager) {
        X509TrustManager x509TrustManager2 = (X509TrustManager) ZeusTransformUtils.wrapperContextForParams(x509TrustManager, X509TrustManager.class, "com.byted.broadcast.lite");
        try {
            Class forName = ZeusTransformUtils.forName("android.net.http.X509TrustManagerExtensions", "com.byted.broadcast.lite");
            return new C0070a(forName.getConstructor(X509TrustManager.class).newInstance(x509TrustManager2), forName.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.a(x509TrustManager2);
        }
    }

    public static f a() {
        Class forName;
        e eVar;
        e eVar2;
        try {
            try {
                forName = ZeusTransformUtils.forName("com.android.org.conscrypt.SSLParametersImpl", "com.byted.broadcast.lite");
            } catch (ClassNotFoundException unused) {
                forName = ZeusTransformUtils.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl", "com.byted.broadcast.lite");
            }
            Class cls = forName;
            e eVar3 = new e(null, "setUseSessionTickets", Boolean.TYPE);
            e eVar4 = new e(null, "setHostname", String.class);
            if (b()) {
                e eVar5 = new e(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                eVar2 = new e(null, "setAlpnProtocols", byte[].class);
                eVar = eVar5;
            } else {
                eVar = null;
                eVar2 = null;
            }
            return new a(cls, eVar3, eVar4, eVar, eVar2);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    @Override // f.a.g.f
    public f.a.i.e b(X509TrustManager x509TrustManager) {
        X509TrustManager x509TrustManager2 = (X509TrustManager) ZeusTransformUtils.wrapperContextForParams(x509TrustManager, X509TrustManager.class, "com.byted.broadcast.lite");
        try {
            Method declaredMethod = x509TrustManager2.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new b(x509TrustManager2, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.b(x509TrustManager2);
        }
    }

    /* compiled from: AndroidPlatform.java */
    /* renamed from: f.a.g.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class C0070a extends f.a.i.c {
        private final Object a;
        private final Method b;

        public int hashCode() {
            return 0;
        }

        C0070a(Object obj, Method method) {
            this.a = obj;
            this.b = method;
        }

        @Override // f.a.i.c
        public List<Certificate> a(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            try {
                return (List) ZeusTransformUtils.preCheckCast(this.b.invoke(this.a, (X509Certificate[]) list2.toArray(new X509Certificate[list2.size()]), "RSA", str), List.class, "com.byted.broadcast.lite");
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (InvocationTargetException e3) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e3.getMessage());
                sSLPeerUnverifiedException.initCause(e3);
                throw sSLPeerUnverifiedException;
            }
        }

        public boolean equals(Object obj) {
            return ZeusTransformUtils.instanceOf(obj, C0070a.class);
        }
    }

    /* compiled from: AndroidPlatform.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class c {
        private final Method a;
        private final Method b;
        private final Method c;

        c(Method method, Method method2, Method method3) {
            this.a = method;
            this.b = method2;
            this.c = method3;
        }

        Object a(String str) {
            Method method = this.a;
            if (method != null) {
                try {
                    Object invoke = method.invoke(null, new Object[0]);
                    this.b.invoke(invoke, str);
                    return invoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        boolean a(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.c.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        static c a() {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class forName = ZeusTransformUtils.forName("dalvik.system.CloseGuard", "com.byted.broadcast.lite");
                Method method4 = forName.getMethod(MonitorConstants.CONNECT_TYPE_GET, new Class[0]);
                method2 = forName.getMethod("open", String.class);
                method = forName.getMethod("warnIfOpen", new Class[0]);
                method3 = method4;
            } catch (Exception unused) {
                method = null;
                method2 = null;
            }
            return new c(method3, method2, method);
        }
    }

    /* compiled from: AndroidPlatform.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class b implements f.a.i.e {
        private final X509TrustManager a;
        private final Method b;

        b(X509TrustManager x509TrustManager, Method method) {
            X509TrustManager x509TrustManager2 = (X509TrustManager) ZeusTransformUtils.wrapperContextForParams(x509TrustManager, X509TrustManager.class, "com.byted.broadcast.lite");
            this.b = method;
            this.a = x509TrustManager2;
        }

        @Override // f.a.i.e
        public X509Certificate a(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) ZeusTransformUtils.preCheckCast(this.b.invoke(this.a, x509Certificate), TrustAnchor.class, "com.byted.broadcast.lite");
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException e2) {
                throw f.a.c.a("unable to get issues and signature", (Exception) e2);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(obj, b.class)) {
                return false;
            }
            b bVar = (b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite");
            return this.a.equals(bVar.a) && this.b.equals(bVar.b);
        }

        public int hashCode() {
            return this.a.hashCode() + (this.b.hashCode() * 31);
        }
    }
}
