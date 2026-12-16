package o;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import o.z;
import okhttp3.Protocol;

/* compiled from: Address.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class e {
    public final z a;
    public final u b;
    public final SocketFactory c;
    public final g d;
    public final List<Protocol> e;

    /* renamed from: f, reason: collision with root package name */
    public final List<p> f216f;

    /* renamed from: g, reason: collision with root package name */
    public final ProxySelector f217g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    public final Proxy f218h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    public final SSLSocketFactory f219i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    public final HostnameVerifier f220j;

    /* renamed from: k, reason: collision with root package name */
    @Nullable
    public final l f221k;

    public e(String str, int i2, u uVar, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable l lVar, g gVar, @Nullable Proxy proxy, List<Protocol> list, List<p> list2, ProxySelector proxySelector) {
        z.a aVar = new z.a();
        aVar.s(sSLSocketFactory != null ? "https" : "http");
        aVar.g(str);
        aVar.n(i2);
        this.a = aVar.c();
        Objects.requireNonNull(uVar, "dns == null");
        this.b = uVar;
        Objects.requireNonNull(socketFactory, "socketFactory == null");
        this.c = socketFactory;
        Objects.requireNonNull(gVar, "proxyAuthenticator == null");
        this.d = gVar;
        Objects.requireNonNull(list, "protocols == null");
        this.e = o.l0.e.s(list);
        Objects.requireNonNull(list2, "connectionSpecs == null");
        this.f216f = o.l0.e.s(list2);
        Objects.requireNonNull(proxySelector, "proxySelector == null");
        this.f217g = proxySelector;
        this.f218h = proxy;
        this.f219i = sSLSocketFactory;
        this.f220j = hostnameVerifier;
        this.f221k = lVar;
    }

    @Nullable
    public l a() {
        return this.f221k;
    }

    public List<p> b() {
        return this.f216f;
    }

    public u c() {
        return this.b;
    }

    public boolean d(e eVar) {
        return this.b.equals(eVar.b) && this.d.equals(eVar.d) && this.e.equals(eVar.e) && this.f216f.equals(eVar.f216f) && this.f217g.equals(eVar.f217g) && Objects.equals(this.f218h, eVar.f218h) && Objects.equals(this.f219i, eVar.f219i) && Objects.equals(this.f220j, eVar.f220j) && Objects.equals(this.f221k, eVar.f221k) && l().y() == eVar.l().y();
    }

    @Nullable
    public HostnameVerifier e() {
        return this.f220j;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.a.equals(eVar.a) && d(eVar)) {
                return true;
            }
        }
        return false;
    }

    public List<Protocol> f() {
        return this.e;
    }

    @Nullable
    public Proxy g() {
        return this.f218h;
    }

    public g h() {
        return this.d;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f216f.hashCode()) * 31) + this.f217g.hashCode()) * 31) + Objects.hashCode(this.f218h)) * 31) + Objects.hashCode(this.f219i)) * 31) + Objects.hashCode(this.f220j)) * 31) + Objects.hashCode(this.f221k);
    }

    public ProxySelector i() {
        return this.f217g;
    }

    public SocketFactory j() {
        return this.c;
    }

    @Nullable
    public SSLSocketFactory k() {
        return this.f219i;
    }

    public z l() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.a.m());
        sb.append(":");
        sb.append(this.a.y());
        if (this.f218h != null) {
            sb.append(", proxy=");
            sb.append(this.f218h);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.f217g);
        }
        sb.append("}");
        return sb.toString();
    }
}
