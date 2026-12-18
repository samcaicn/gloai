package com.bytedance.sdk.component.a.b.a_.b_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.b.ac;
import com.bytedance.sdk.component.a.b.p;
import com.bytedance.sdk.component.a.b.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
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
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class f {
    private final com.bytedance.sdk.component.a.b.a a;
    private final d b;
    private final com.bytedance.sdk.component.a.b.e c;
    private final p d;
    private List<Proxy> e;
    private int f;
    private List<InetSocketAddress> g;
    private final List<ac> h;

    public f(com.bytedance.sdk.component.a.b.a aVar, d dVar, com.bytedance.sdk.component.a.b.e eVar, p pVar) throws IOException {
        com.bytedance.sdk.component.a.b.e eVar2 = (com.bytedance.sdk.component.a.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.b.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = Collections.emptyList();
        this.g = Collections.emptyList();
        this.h = new ArrayList();
        this.a = aVar;
        this.b = dVar;
        this.c = eVar2;
        this.d = pVar;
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
            Proxy d = d();
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                ac acVar = new ac(this.a, d, (InetSocketAddress) ZeusTransformUtils.preCheckCast(this.g.get(i), InetSocketAddress.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                if (this.b.c(acVar)) {
                    this.h.add(acVar);
                } else {
                    arrayList.add(acVar);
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

    public void a(ac acVar, IOException iOException) {
        if (acVar.b().type() != Proxy.Type.DIRECT && this.a.g() != null) {
            this.a.g().connectFailed(this.a.a().b(), acVar.b().address(), iOException);
        }
        this.b.a(acVar);
    }

    private void a(s sVar, Proxy proxy) throws IOException {
        List<Proxy> a2;
        if (proxy != null) {
            this.e = Collections.singletonList(proxy);
        } else {
            try {
                List<Proxy> select = this.a.g().select(sVar.b());
                if (select != null && !select.isEmpty()) {
                    a2 = com.bytedance.sdk.component.a.b.a_.c_.a(select);
                } else {
                    a2 = com.bytedance.sdk.component.a.b.a_.c_.a(Proxy.NO_PROXY);
                }
                this.e = a2;
            } catch (IllegalArgumentException unused) {
                throw new IOException();
            }
        }
        this.f = 0;
    }

    private boolean c() {
        return this.f < this.e.size();
    }

    private Proxy d() throws IOException {
        if (!c()) {
            throw new SocketException("No route to " + this.a.a().g() + "; exhausted proxy configurations: " + this.e);
        }
        List<Proxy> list = this.e;
        int i = this.f;
        this.f = i + 1;
        Proxy proxy = (Proxy) ZeusTransformUtils.preCheckCast(list.get(i), Proxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(proxy);
        return proxy;
    }

    private void a(Proxy proxy) throws IOException {
        String g;
        int h;
        this.g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            g = this.a.a().g();
            h = this.a.a().h();
        } else {
            SocketAddress address = proxy.address();
            if (!ZeusTransformUtils.instanceOf(address, InetSocketAddress.class)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) ZeusTransformUtils.preCheckCast(address, InetSocketAddress.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            g = a(inetSocketAddress);
            h = inetSocketAddress.getPort();
        }
        if (h < 1 || h > 65535) {
            throw new SocketException("No route to " + g + ":" + h + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.g.add(InetSocketAddress.createUnresolved(g, h));
            return;
        }
        this.d.a(this.c, g);
        List<InetAddress> a2 = this.a.b().a(g);
        if (a2.isEmpty()) {
            throw new UnknownHostException(this.a.b() + " returned no addresses for " + g);
        }
        this.d.a(this.c, g, a2);
        int size = a2.size();
        for (int i = 0; i < size; i++) {
            this.g.add(new InetSocketAddress((InetAddress) ZeusTransformUtils.preCheckCast(a2.get(i), InetAddress.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), h));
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
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private final List<ac> a;
        private int b;

        a(List<ac> list) {
            List<ac> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = 0;
            this.a = list2;
        }

        public boolean a() {
            return this.b < this.a.size();
        }

        public ac b() {
            if (!a()) {
                throw new NoSuchElementException();
            }
            List<ac> list = this.a;
            int i = this.b;
            this.b = i + 1;
            return (ac) ZeusTransformUtils.preCheckCast(list.get(i), ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public List<ac> c() {
            return new ArrayList(this.a);
        }
    }
}
