package f.k.a;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* compiled from: IgnoreHostProxySelector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i extends ProxySelector {

    /* renamed from: d, reason: collision with root package name */
    public static final List<Proxy> f1409d = Arrays.asList(Proxy.NO_PROXY);
    public final ProxySelector a;
    public final String b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1410c;

    public i(ProxySelector proxySelector, String str, int i) {
        k.d(proxySelector);
        this.a = proxySelector;
        k.d(str);
        this.b = str;
        this.f1410c = i;
    }

    public static void a(String str, int i) {
        ProxySelector.setDefault(new i(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.a.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.b.equals(uri.getHost()) && this.f1410c == uri.getPort() ? f1409d : this.a.select(uri);
    }
}
