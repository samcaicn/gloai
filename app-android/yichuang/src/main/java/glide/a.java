package glide;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.t_;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: Address.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a {
    final t a;
    final o b;
    final SocketFactory c;

    /* renamed from: d, reason: collision with root package name */
    final b f1388d;

    /* renamed from: e, reason: collision with root package name */
    final List<y> f1389e;

    /* renamed from: f, reason: collision with root package name */
    final List<k> f1390f;

    /* renamed from: g, reason: collision with root package name */
    final ProxySelector f1391g;

    @Nullable
    final Proxy h;

    @Nullable
    final SSLSocketFactory i;

    @Nullable
    final HostnameVerifier j;

    @Nullable
    final g k;

    public a(String str, int i, o oVar, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable g gVar, b bVar, @Nullable Proxy proxy, List<y> list, List<k> list2, ProxySelector proxySelector) {
        o oVar2 = (o) ZeusTransformUtils.wrapperContextForParams(oVar, o.class, "com.byted.broadcast.lite");
        HostnameVerifier hostnameVerifier2 = (HostnameVerifier) ZeusTransformUtils.wrapperContextForParams(hostnameVerifier, HostnameVerifier.class, "com.byted.broadcast.lite");
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        this.a = new t.a().a(sSLSocketFactory != null ? "https" : "http").d(str).a(i).c();
        Objects.requireNonNull(oVar2, "dns == null");
        this.b = oVar2;
        Objects.requireNonNull(socketFactory, "socketFactory == null");
        this.c = socketFactory;
        Objects.requireNonNull(bVar2, "proxyAuthenticator == null");
        this.f1388d = bVar2;
        Objects.requireNonNull(list3, "protocols == null");
        this.f1389e = glide.a_.c_.a(list3);
        Objects.requireNonNull(list4, "connectionSpecs == null");
        this.f1390f = glide.a_.c_.a(list4);
        Objects.requireNonNull(proxySelector, "proxySelector == null");
        this.f1391g = proxySelector;
        this.h = proxy;
        this.i = sSLSocketFactory;
        this.j = hostnameVerifier2;
        this.k = gVar;
    }

    public t a() {
        return this.a;
    }

    public o b() {
        return this.b;
    }

    public SocketFactory c() {
        return this.c;
    }

    public b d() {
        return this.f1388d;
    }

    public List<y> e() {
        return this.f1389e;
    }

    public List<k> f() {
        return this.f1390f;
    }

    public ProxySelector g() {
        return this.f1391g;
    }

    @Nullable
    public Proxy h() {
        return this.h;
    }

    @Nullable
    public SSLSocketFactory i() {
        return this.i;
    }

    @Nullable
    public HostnameVerifier j() {
        return this.j;
    }

    @Nullable
    public g k() {
        return this.k;
    }

    public boolean equals(@Nullable Object obj) {
        return ZeusTransformUtils.instanceOf(obj, a.class) && this.a.equals(((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite")).a) && a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"));
    }

    public int hashCode() {
        int hashCode = (((((((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.f1388d.hashCode()) * 31) + this.f1389e.hashCode()) * 31) + this.f1390f.hashCode()) * 31) + this.f1391g.hashCode()) * 31;
        Proxy proxy = this.h;
        int hashCode2 = (hashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.i;
        int hashCode3 = (hashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.j;
        int hashCode4 = (hashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        g gVar = this.k;
        return hashCode4 + (gVar != null ? gVar.hashCode() : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(a aVar) {
        return this.b.equals(aVar.b) && this.f1388d.equals(aVar.f1388d) && this.f1389e.equals(aVar.f1389e) && this.f1390f.equals(aVar.f1390f) && this.f1391g.equals(aVar.f1391g) && glide.a_.c_.a(this.h, aVar.h) && glide.a_.c_.a(this.i, aVar.i) && glide.a_.c_.a(this.j, aVar.j) && glide.a_.c_.a(this.k, aVar.k) && a().g() == aVar.a().g();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.a.f());
        sb.append(":");
        sb.append(this.a.g());
        if (this.h != null) {
            sb.append(", proxy=");
            sb.append(this.h);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.f1391g);
        }
        sb.append("}");
        return sb.toString();
    }
}
