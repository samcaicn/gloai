package com.bytedance.sdk.component.a.b.a.g;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.b.w;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JdkWithJettyBootPlatform.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends e {
    private final Method a;
    private final Method b;
    private final Method c;
    private final Class<?> d;
    private final Class<?> e;

    c(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.a = method;
        this.b = method2;
        this.c = method3;
        this.d = cls;
        this.e = cls2;
    }

    @Override // com.bytedance.sdk.component.a.b.a.g.e
    public void a(SSLSocket sSLSocket, String str, List<w> list) {
        try {
            this.a.invoke(null, sSLSocket, Proxy.newProxyInstance(e.class.getClassLoader(), new Class[]{this.d, this.e}, new a(a((List<w>) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.bytedance.sdk.component.a.b.a.c.a("unable to set alpn", (Exception) e);
        }
    }

    @Override // com.bytedance.sdk.component.a.b.a.g.e
    public void b(SSLSocket sSLSocket) {
        try {
            this.c.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.bytedance.sdk.component.a.b.a.c.a("unable to remove alpn", (Exception) e);
        }
    }

    @Override // com.bytedance.sdk.component.a.b.a.g.e
    public String a(SSLSocket sSLSocket) {
        try {
            a aVar = (a) ZeusTransformUtils.preCheckCast(Proxy.getInvocationHandler(this.b.invoke(null, sSLSocket)), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!aVar.a && aVar.b == null) {
                e.b().a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            }
            if (aVar.a) {
                return null;
            }
            return aVar.b;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.bytedance.sdk.component.a.b.a.c.a("unable to get selected protocol", (Exception) e);
        }
    }

    public static e a() {
        try {
            Class forName = ZeusTransformUtils.forName("org.eclipse.jetty.alpn.ALPN", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Class<?> forName2 = ZeusTransformUtils.forName("org.eclipse.jetty.alpn.ALPN$Provider", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return new c(forName.getMethod("put", SSLSocket.class, forName2), forName.getMethod("get", SSLSocket.class), forName.getMethod("remove", SSLSocket.class), ZeusTransformUtils.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    /* compiled from: JdkWithJettyBootPlatform.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a implements InvocationHandler {
        boolean a;
        String b;
        private final List<String> c;

        a(List<String> list) {
            this.c = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = com.bytedance.sdk.component.a.b.a.c.b;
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
                List list = (List) ZeusTransformUtils.preCheckCast(objArr[0], List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (this.c.contains(list.get(i))) {
                        String str = (String) ZeusTransformUtils.preCheckCast(list.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.b = str;
                        return str;
                    }
                }
                String str2 = (String) ZeusTransformUtils.preCheckCast(this.c.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = str2;
                return str2;
            }
            if ((name.equals("protocolSelected") || name.equals("selected")) && objArr.length == 1) {
                this.b = (String) ZeusTransformUtils.preCheckCast(objArr[0], String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return null;
            }
            return method.invoke(this, objArr);
        }
    }
}
