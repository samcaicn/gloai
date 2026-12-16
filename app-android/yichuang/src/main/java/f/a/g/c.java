package f.a.g;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.y;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Jdk9Platform.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class c extends f {
    final Method a;
    final Method b;

    c(Method method, Method method2) {
        this.a = method;
        this.b = method2;
    }

    @Override // f.a.g.f
    public void a(SSLSocket sSLSocket, String str, List<y> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> a = a((List<y>) list2);
            this.a.invoke(sSLParameters, a.toArray(new String[a.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw f.a.c.a("unable to set ssl parameters", (Exception) e2);
        }
    }

    @Override // f.a.g.f
    @Nullable
    public String a(SSLSocket sSLSocket) {
        try {
            String str = (String) ZeusTransformUtils.preCheckCast(this.b.invoke(sSLSocket, new Object[0]), String.class, "com.byted.broadcast.lite");
            if (str == null) {
                return null;
            }
            if (str.equals("")) {
                return null;
            }
            return str;
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw f.a.c.a("unable to get selected protocols", (Exception) e2);
        }
    }

    @Override // f.a.g.f
    public X509TrustManager a(SSLSocketFactory sSLSocketFactory) {
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }

    public static c b() {
        try {
            return new c(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
