package o.l0.h;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import o.k0;
import o.v;
import o.z;

/* compiled from: RouteSelector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class i {
    public final o.e a;
    public final h b;
    public final o.j c;
    public final v d;

    /* renamed from: f, reason: collision with root package name */
    public int f343f;
    public List<Proxy> e = Collections.emptyList();

    /* renamed from: g, reason: collision with root package name */
    public List<InetSocketAddress> f344g = Collections.emptyList();

    /* renamed from: h, reason: collision with root package name */
    public final List<k0> f345h = new ArrayList();

    /* compiled from: RouteSelector.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a {
        public final List<k0> a;
        public int b = 0;

        public a(List<k0> list) {
            this.a = list;
        }

        public List<k0> a() {
            return new ArrayList(this.a);
        }

        public boolean b() {
            return this.b < this.a.size();
        }

        public k0 c() {
            if (b()) {
                List<k0> list = this.a;
                int i2 = this.b;
                this.b = i2 + 1;
                return list.get(i2);
            }
            throw new NoSuchElementException();
        }
    }

    public i(o.e eVar, h hVar, o.j jVar, v vVar) {
        this.a = eVar;
        this.b = hVar;
        this.c = jVar;
        this.d = vVar;
        g(eVar.l(), eVar.g());
    }

    public static String a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }

    public boolean b() {
        return c() || !this.f345h.isEmpty();
    }

    public final boolean c() {
        return this.f343f < this.e.size();
    }

    public a d() {
        if (b()) {
            ArrayList arrayList = new ArrayList();
            while (c()) {
                Proxy e = e();
                int size = this.f344g.size();
                for (int i2 = 0; i2 < size; i2++) {
                    k0 k0Var = new k0(this.a, e, this.f344g.get(i2));
                    if (this.b.c(k0Var)) {
                        this.f345h.add(k0Var);
                    } else {
                        arrayList.add(k0Var);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(this.f345h);
                this.f345h.clear();
            }
            return new a(arrayList);
        }
        throw new NoSuchElementException();
    }

    public final Proxy e() {
        if (c()) {
            List<Proxy> list = this.e;
            int i2 = this.f343f;
            this.f343f = i2 + 1;
            Proxy proxy = list.get(i2);
            f(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.a.l().m() + "; exhausted proxy configurations: " + this.e);
    }

    public final void f(Proxy proxy) {
        String m2;
        int y;
        this.f344g = new ArrayList();
        if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.SOCKS) {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                m2 = a(inetSocketAddress);
                y = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
        } else {
            m2 = this.a.l().m();
            y = this.a.l().y();
        }
        if (y >= 1 && y <= 65535) {
            if (proxy.type() == Proxy.Type.SOCKS) {
                this.f344g.add(InetSocketAddress.createUnresolved(m2, y));
                return;
            }
            this.d.j(this.c, m2);
            List<InetAddress> lookup = this.a.c().lookup(m2);
            if (!lookup.isEmpty()) {
                this.d.i(this.c, m2, lookup);
                int size = lookup.size();
                for (int i2 = 0; i2 < size; i2++) {
                    this.f344g.add(new InetSocketAddress(lookup.get(i2), y));
                }
                return;
            }
            throw new UnknownHostException(this.a.c() + " returned no addresses for " + m2);
        }
        throw new SocketException("No route to " + m2 + ":" + y + "; port is out of range");
    }

    public final void g(z zVar, Proxy proxy) {
        if (proxy != null) {
            this.e = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = this.a.i().select(zVar.E());
            this.e = (select == null || select.isEmpty()) ? o.l0.e.t(Proxy.NO_PROXY) : o.l0.e.s(select);
        }
        this.f343f = 0;
    }
}
