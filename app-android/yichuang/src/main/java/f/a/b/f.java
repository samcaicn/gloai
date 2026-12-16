package f.a.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.ae;
import f.p;
import f.t;
import java.io.IOException;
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

/* compiled from: RouteSelector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class f {
    private final f.a a;
    private final d b;
    private final f.e c;

    /* renamed from: d, reason: collision with root package name */
    private final p f1412d;

    /* renamed from: e, reason: collision with root package name */
    private List<Proxy> f1413e;

    /* renamed from: f, reason: collision with root package name */
    private int f1414f;

    /* renamed from: g, reason: collision with root package name */
    private List<InetSocketAddress> f1415g;
    private final List<ae> h;

    public f(f.a aVar, d dVar, f.e eVar, p pVar) {
        f.e eVar2 = (f.e) ZeusTransformUtils.wrapperContextForParams(eVar, f.e.class, "com.byted.broadcast.lite");
        this.f1413e = Collections.emptyList();
        this.f1415g = Collections.emptyList();
        this.h = new ArrayList();
        this.a = aVar;
        this.b = dVar;
        this.c = eVar2;
        this.f1412d = pVar;
        a(aVar.a(), aVar.h());
    }

    public boolean a() {
        return c() || !this.h.isEmpty();
    }

    public a b() throws IOException {
        if (!a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (c()) {
            Proxy d2 = d();
            int size = this.f1415g.size();
            for (int i = 0; i < size; i++) {
                ae aeVar = new ae(this.a, d2, (InetSocketAddress) ZeusTransformUtils.preCheckCast(this.f1415g.get(i), InetSocketAddress.class, "com.byted.broadcast.lite"));
                if (this.b.c(aeVar)) {
                    this.h.add(aeVar);
                } else {
                    arrayList.add(aeVar);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.h);
            this.h.clear();
        }
        return new a(arrayList);
    }

    public void a(ae aeVar, IOException iOException) {
        if (aeVar.b().type() != Proxy.Type.DIRECT && this.a.g() != null) {
            this.a.g().connectFailed(this.a.a().a(), aeVar.b().address(), iOException);
        }
        this.b.a(aeVar);
    }

    private void a(t tVar, Proxy proxy) {
        List<Proxy> a2;
        if (proxy != null) {
            this.f1413e = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = this.a.g().select(tVar.a());
            if (select != null && !select.isEmpty()) {
                a2 = f.a.c.a(select);
            } else {
                a2 = f.a.c.a(Proxy.NO_PROXY);
            }
            this.f1413e = a2;
        }
        this.f1414f = 0;
    }

    private boolean c() {
        return this.f1414f < this.f1413e.size();
    }

    private Proxy d() throws IOException {
        if (!c()) {
            throw new SocketException("No route to " + this.a.a().f() + "; exhausted proxy configurations: " + this.f1413e);
        }
        List<Proxy> list = this.f1413e;
        int i = this.f1414f;
        this.f1414f = i + 1;
        Proxy proxy = (Proxy) ZeusTransformUtils.preCheckCast(list.get(i), Proxy.class, "com.byted.broadcast.lite");
        a(proxy);
        return proxy;
    }

    private void a(Proxy proxy) throws IOException {
        String f2;
        int g2;
        this.f1415g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            f2 = this.a.a().f();
            g2 = this.a.a().g();
        } else {
            SocketAddress address = proxy.address();
            if (!ZeusTransformUtils.instanceOf(address, InetSocketAddress.class)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) ZeusTransformUtils.preCheckCast(address, InetSocketAddress.class, "com.byted.broadcast.lite");
            f2 = a(inetSocketAddress);
            g2 = inetSocketAddress.getPort();
        }
        if (g2 < 1 || g2 > 65535) {
            throw new SocketException("No route to " + f2 + ":" + g2 + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.f1415g.add(InetSocketAddress.createUnresolved(f2, g2));
            return;
        }
        this.f1412d.dnsStart(this.c, f2);
        List<InetAddress> lookup = this.a.b().lookup(f2);
        if (lookup.isEmpty()) {
            throw new UnknownHostException(this.a.b() + " returned no addresses for " + f2);
        }
        this.f1412d.dnsEnd(this.c, f2, lookup);
        int size = lookup.size();
        for (int i = 0; i < size; i++) {
            this.f1415g.add(new InetSocketAddress((InetAddress) ZeusTransformUtils.preCheckCast(lookup.get(i), InetAddress.class, "com.byted.broadcast.lite"), g2));
        }
    }

    static String a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }

    /* compiled from: RouteSelector.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private final List<ae> a;
        private int b;

        a(List<ae> list) {
            List<ae> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.b = 0;
            this.a = list2;
        }

        public boolean a() {
            return this.b < this.a.size();
        }

        public ae b() {
            if (!a()) {
                throw new NoSuchElementException();
            }
            List<ae> list = this.a;
            int i = this.b;
            this.b = i + 1;
            return (ae) ZeusTransformUtils.preCheckCast(list.get(i), ae.class, "com.byted.broadcast.lite");
        }

        public List<ae> c() {
            return new ArrayList(this.a);
        }
    }
}
