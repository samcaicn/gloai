package f.a.g;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.y;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JdkWithJettyBootPlatform.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d extends f {
    private final Method a;
    private final Method b;
    private final Method c;

    /* renamed from: d, reason: collision with root package name */
    private final Class<?> f1506d;

    /* renamed from: e, reason: collision with root package name */
    private final Class<?> f1507e;

    d(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.a = method;
        this.b = method2;
        this.c = method3;
        this.f1506d = cls;
        this.f1507e = cls2;
    }

    @Override // f.a.g.f
    public void a(SSLSocket sSLSocket, String str, List<y> list) {
        try {
            this.a.invoke(null, sSLSocket, Proxy.newProxyInstance(f.class.getClassLoader(), new Class[]{this.f1506d, this.f1507e}, new a(a((List<y>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")))));
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw f.a.c.a("unable to set alpn", (Exception) e2);
        }
    }

    @Override // f.a.g.f
    public void b(SSLSocket sSLSocket) {
        try {
            this.c.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw f.a.c.a("unable to remove alpn", (Exception) e2);
        }
    }

    @Override // f.a.g.f
    @Nullable
    public String a(SSLSocket sSLSocket) {
        try {
            a aVar = (a) ZeusTransformUtils.preCheckCast(Proxy.getInvocationHandler(this.b.invoke(null, sSLSocket)), a.class, "com.byted.broadcast.lite");
            if (!aVar.a && aVar.b == null) {
                f.c().a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            }
            if (aVar.a) {
                return null;
            }
            return aVar.b;
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw f.a.c.a("unable to get selected protocol", (Exception) e2);
        }
    }

    public static f b() {
        try {
            Class forName = ZeusTransformUtils.forName("org.eclipse.jetty.alpn.ALPN", "com.byted.broadcast.lite");
            Class<?> forName2 = ZeusTransformUtils.forName("org.eclipse.jetty.alpn.ALPN$Provider", "com.byted.broadcast.lite");
            return new d(forName.getMethod("put", SSLSocket.class, forName2), forName.getMethod(MonitorConstants.CONNECT_TYPE_GET, SSLSocket.class), forName.getMethod("remove", SSLSocket.class), ZeusTransformUtils.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", "com.byted.broadcast.lite"), ZeusTransformUtils.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", "com.byted.broadcast.lite"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    /* compiled from: JdkWithJettyBootPlatform.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class a implements InvocationHandler {
        boolean a;
        String b;
        private final List<String> c;

        a(List<String> list) {
            this.c = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = f.a.c.b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return true;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.a = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.c;
            }
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1 && ZeusTransformUtils.instanceOf(objArr[0], List.class)) {
                List list = (List) ZeusTransformUtils.preCheckCast(objArr[0], List.class, "com.byted.broadcast.lite");
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (this.c.contains(list.get(i))) {
                        String str = (String) ZeusTransformUtils.preCheckCast(list.get(i), String.class, "com.byted.broadcast.lite");
                        this.b = str;
                        return str;
                    }
                }
                String str2 = (String) ZeusTransformUtils.preCheckCast(this.c.get(0), String.class, "com.byted.broadcast.lite");
                this.b = str2;
                return str2;
            }
            if ((name.equals("protocolSelected") || name.equals("selected")) && objArr.length == 1) {
                this.b = (String) ZeusTransformUtils.preCheckCast(objArr[0], String.class, "com.byted.broadcast.lite");
                return null;
            }
            return method.invoke(this, objArr);
        }
    }
}
