package com.bytedance.sdk.component.a.b.a_.b_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.b.a_.b_.f;
import com.bytedance.sdk.component.a.b.a_.e.o;
import com.bytedance.sdk.component.a.b.ac;
import com.bytedance.sdk.component.a.b.j;
import com.bytedance.sdk.component.a.b.p;
import com.bytedance.sdk.component.a.b.t;
import com.bytedance.sdk.component.a.b.v;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;

/* compiled from: StreamAllocation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class g {
    static final /* synthetic */ boolean d = true;
    public final com.bytedance.sdk.component.a.b.a a;
    public final com.bytedance.sdk.component.a.b.e b;
    public final p c;
    private glide.a e;
    private ac f;
    private final j g;
    private final Object h;
    private final f i;
    private int j;
    private c k;
    private boolean l;
    private boolean m;
    private boolean n;
    private com.bytedance.sdk.component.a.b.a_.c_.c o;

    public g(j jVar, com.bytedance.sdk.component.a.b.a aVar, com.bytedance.sdk.component.a.b.e eVar, p pVar, Object obj) throws IOException {
        com.bytedance.sdk.component.a.b.e eVar2 = (com.bytedance.sdk.component.a.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.b.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.g = jVar;
        this.a = aVar;
        this.b = eVar2;
        this.c = pVar;
        this.i = new f(aVar, g(), eVar2, pVar);
        this.h = obj;
    }

    public com.bytedance.sdk.component.a.b.a_.c_.c a(v vVar, t.a aVar, boolean z) {
        t.a aVar2 = (t.a) ZeusTransformUtils.wrapperContextForParams(aVar, t.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            com.bytedance.sdk.component.a.b.a_.c_.c a2 = a(aVar2.b(), aVar2.c(), aVar2.d(), vVar.r(), z).a(vVar, aVar2, this);
            synchronized (this.g) {
                this.o = a2;
            }
            return a2;
        } catch (IOException e) {
            throw new e(e);
        }
    }

    private c a(int i, int i2, int i3, boolean z, boolean z2) throws IOException {
        while (true) {
            c a2 = a(i, i2, i3, z);
            synchronized (this.g) {
                if (a2.b == 0) {
                    return a2;
                }
                if (a2.a(z2)) {
                    return a2;
                }
                d();
            }
        }
    }

    private c a(int i, int i2, int i3, boolean z) throws IOException {
        c cVar;
        Socket f;
        c cVar2;
        Socket socket;
        ac acVar;
        boolean z2;
        boolean z3;
        glide.a aVar;
        synchronized (this.g) {
            if (this.m) {
                throw new IllegalStateException("released");
            }
            if (this.o != null) {
                throw new IllegalStateException("codec != null");
            }
            if (this.n) {
                throw new IOException("Canceled");
            }
            cVar = this.k;
            f = f();
            cVar2 = this.k;
            socket = null;
            if (cVar2 != null) {
                cVar = null;
            } else {
                cVar2 = null;
            }
            if (!this.l) {
                cVar = null;
            }
            if (cVar2 == null) {
                com.bytedance.sdk.component.a.b.a_.a_.a.a(this.g, this.a, this, null);
                c cVar3 = this.k;
                if (cVar3 != null) {
                    cVar2 = cVar3;
                    z2 = true;
                    acVar = null;
                } else {
                    acVar = this.f;
                }
            } else {
                acVar = null;
            }
            z2 = false;
        }
        com.bytedance.sdk.component.a.b.a_.c_.a(f);
        if (cVar != null) {
            this.c.b(this.b, cVar);
        }
        if (z2) {
            this.c.a(this.b, cVar2);
        }
        if (cVar2 != null) {
            return cVar2;
        }
        if (acVar != null || ((aVar = this.e) != null && aVar.a())) {
            z3 = false;
        } else {
            this.e = this.i.b();
            z3 = true;
        }
        synchronized (this.g) {
            if (this.n) {
                throw new IOException("Canceled");
            }
            if (z3) {
                List<ac> c = this.e.c();
                int size = c.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        break;
                    }
                    ac acVar2 = (ac) ZeusTransformUtils.preCheckCast(c.get(i4), ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    com.bytedance.sdk.component.a.b.a_.a_.a.a(this.g, this.a, this, acVar2);
                    c cVar4 = this.k;
                    if (cVar4 != null) {
                        this.f = acVar2;
                        cVar2 = cVar4;
                        z2 = true;
                        break;
                    }
                    i4++;
                }
            }
            if (!z2) {
                if (acVar == null) {
                    acVar = this.e.b();
                }
                this.f = acVar;
                this.j = 0;
                cVar2 = new c(this.g, acVar);
                a(cVar2, false);
            }
        }
        if (z2) {
            this.c.a(this.b, cVar2);
            return cVar2;
        }
        cVar2.a(i, i2, i3, z, this.b, this.c);
        g().b(cVar2.a());
        synchronized (this.g) {
            this.l = true;
            com.bytedance.sdk.component.a.b.a_.a_.a.b(this.g, cVar2);
            if (cVar2.d()) {
                socket = com.bytedance.sdk.component.a.b.a_.a_.a.a(this.g, this.a, this);
                cVar2 = this.k;
            }
        }
        com.bytedance.sdk.component.a.b.a_.c_.a(socket);
        this.c.a(this.b, cVar2);
        return cVar2;
    }

    private Socket f() {
        if (!d && !Thread.holdsLock(this.g)) {
            throw new AssertionError();
        }
        c cVar = this.k;
        if (cVar == null || !cVar.a) {
            return null;
        }
        return a(false, false, true);
    }

    public void a(boolean z, com.bytedance.sdk.component.a.b.a_.c_.c cVar, long j, IOException iOException) {
        c cVar2;
        Socket a2;
        boolean z2;
        com.bytedance.sdk.component.a.b.a_.c_.c cVar3 = (com.bytedance.sdk.component.a.b.a_.c_.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.sdk.component.a.b.a_.c_.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c.b(this.b, j);
        synchronized (this.g) {
            if (cVar3 != null) {
                if (cVar3 == this.o) {
                    if (!z) {
                        this.k.b++;
                    }
                    cVar2 = this.k;
                    a2 = a(z, false, true);
                    if (this.k != null) {
                        cVar2 = null;
                    }
                    z2 = this.m;
                }
            }
            throw new IllegalStateException("expected " + this.o + " but was " + cVar3);
        }
        com.bytedance.sdk.component.a.b.a_.c_.a(a2);
        if (cVar2 != null) {
            this.c.b(this.b, cVar2);
        }
        if (iOException != null) {
            this.c.a(this.b, iOException);
        } else if (z2) {
            this.c.g(this.b);
        }
    }

    public com.bytedance.sdk.component.a.b.a_.c_.c a() {
        com.bytedance.sdk.component.a.b.a_.c_.c cVar;
        synchronized (this.g) {
            cVar = this.o;
        }
        return cVar;
    }

    private d g() {
        return com.bytedance.sdk.component.a.b.a_.a_.a.a(this.g);
    }

    public synchronized c b() {
        return this.k;
    }

    public void c() {
        c cVar;
        Socket a2;
        synchronized (this.g) {
            cVar = this.k;
            a2 = a(false, true, false);
            if (this.k != null) {
                cVar = null;
            }
        }
        com.bytedance.sdk.component.a.b.a_.c_.a(a2);
        if (cVar != null) {
            this.c.b(this.b, cVar);
        }
    }

    public void d() {
        c cVar;
        Socket a2;
        synchronized (this.g) {
            cVar = this.k;
            a2 = a(true, false, false);
            if (this.k != null) {
                cVar = null;
            }
        }
        com.bytedance.sdk.component.a.b.a_.c_.a(a2);
        if (cVar != null) {
            this.c.b(this.b, cVar);
        }
    }

    private Socket a(boolean z, boolean z2, boolean z3) {
        Socket socket;
        if (!d && !Thread.holdsLock(this.g)) {
            throw new AssertionError();
        }
        if (z3) {
            this.o = null;
        }
        if (z2) {
            this.m = true;
        }
        c cVar = this.k;
        if (cVar == null) {
            return null;
        }
        if (z) {
            cVar.a = true;
        }
        if (this.o != null) {
            return null;
        }
        if (!this.m && !this.k.a) {
            return null;
        }
        b(this.k);
        if (this.k.d.isEmpty()) {
            this.k.e = System.nanoTime();
            if (com.bytedance.sdk.component.a.b.a_.a_.a.a(this.g, this.k)) {
                socket = this.k.b();
                this.k = null;
                return socket;
            }
        }
        socket = null;
        this.k = null;
        return socket;
    }

    public void a(IOException iOException) {
        c cVar;
        boolean z;
        Socket a2;
        synchronized (this.g) {
            cVar = null;
            if (ZeusTransformUtils.instanceOf(iOException, o.class)) {
                o oVar = (o) ZeusTransformUtils.preCheckCast(iOException, o.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (oVar.a == com.bytedance.sdk.component.a.b.a_.e.b.REFUSED_STREAM) {
                    this.j++;
                }
                if (oVar.a != com.bytedance.sdk.component.a.b.a_.e.b.REFUSED_STREAM || this.j > 1) {
                    this.f = null;
                    z = true;
                }
                z = false;
            } else {
                c cVar2 = this.k;
                if (cVar2 != null && (!cVar2.d() || ZeusTransformUtils.instanceOf(iOException, com.bytedance.sdk.component.a.b.a_.e.a.class))) {
                    if (this.k.b == 0) {
                        ac acVar = this.f;
                        if (acVar != null && iOException != null) {
                            this.i.a(acVar, iOException);
                        }
                        this.f = null;
                    }
                    z = true;
                }
                z = false;
            }
            c cVar3 = this.k;
            a2 = a(z, false, true);
            if (this.k == null && this.l) {
                cVar = cVar3;
            }
        }
        com.bytedance.sdk.component.a.b.a_.c_.a(a2);
        if (cVar != null) {
            this.c.b(this.b, cVar);
        }
    }

    public void a(c cVar, boolean z) {
        if (!d && !Thread.holdsLock(this.g)) {
            throw new AssertionError();
        }
        if (this.k != null) {
            throw new IllegalStateException();
        }
        this.k = cVar;
        this.l = z;
        cVar.d.add(new a(this, this.h));
    }

    private void b(c cVar) {
        int size = cVar.d.size();
        for (int i = 0; i < size; i++) {
            if (((Reference) ZeusTransformUtils.preCheckCast(cVar.d.get(i), Reference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get() == this) {
                cVar.d.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public Socket a(c cVar) {
        if (!d && !Thread.holdsLock(this.g)) {
            throw new AssertionError();
        }
        if (this.o != null || this.k.d.size() != 1) {
            throw new IllegalStateException();
        }
        Reference<g> reference = (Reference) ZeusTransformUtils.preCheckCast(this.k.d.get(0), Reference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Socket a2 = a(true, false, false);
        this.k = cVar;
        cVar.d.add(reference);
        return a2;
    }

    public boolean e() {
        glide.a aVar;
        return this.f != null || ((aVar = this.e) != null && aVar.a()) || this.i.a();
    }

    public String toString() {
        c b = b();
        return b != null ? b.toString() : this.a.toString();
    }

    /* compiled from: StreamAllocation.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends WeakReference<g> {
        public final Object a;

        a(g gVar, Object obj) {
            super(gVar);
            this.a = obj;
        }
    }
}
