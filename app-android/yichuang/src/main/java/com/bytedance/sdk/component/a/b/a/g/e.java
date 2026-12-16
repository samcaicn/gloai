package com.bytedance.sdk.component.a.b.a.g;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.b.a.i.f;
import com.bytedance.sdk.component.a.b.v;
import com.bytedance.sdk.component.a.b.w;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: Platform.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    private static final e a = a();
    private static final Logger b = Logger.getLogger(v.class.getName());

    public String a(SSLSocket sSLSocket) {
        return null;
    }

    public void a(SSLSocket sSLSocket, String str, List<w> list) {
    }

    public void b(SSLSocket sSLSocket) {
    }

    public boolean b(String str) {
        return true;
    }

    public String c() {
        return "OkHttp";
    }

    public static e b() {
        return a;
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
        a(5, str, (Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static List<String> a(List<w> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList arrayList = new ArrayList(list2.size());
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            w wVar = (w) ZeusTransformUtils.preCheckCast(list2.get(i), w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (wVar != w.HTTP_1_0) {
                arrayList.add(wVar.toString());
            }
        }
        return arrayList;
    }

    public com.bytedance.sdk.component.a.b.a.i.c a(X509TrustManager x509TrustManager) {
        return new com.bytedance.sdk.component.a.b.a.i.a(b((X509TrustManager) ZeusTransformUtils.wrapperContextForParams(x509TrustManager, X509TrustManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    private static e a() {
        e a2 = a.a();
        if (a2 != null) {
            return a2;
        }
        b a3 = b.a();
        if (a3 != null) {
            return a3;
        }
        e a4 = c.a();
        return a4 != null ? a4 : new e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] b(List<w> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.sdk.component.a.a.c cVar = new com.bytedance.sdk.component.a.a.c();
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            w wVar = (w) ZeusTransformUtils.preCheckCast(list2.get(i), w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (wVar != w.HTTP_1_0) {
                cVar.i(wVar.toString().length());
                cVar.b(wVar.toString());
            }
        }
        return cVar.p();
    }

    public f b(X509TrustManager x509TrustManager) {
        return new com.bytedance.sdk.component.a.b.a.i.b(((X509TrustManager) ZeusTransformUtils.wrapperContextForParams(x509TrustManager, X509TrustManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAcceptedIssuers());
    }
}
