package com.bytedance.sdk.component.a.b.a_.e;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.a.r;
import com.bytedance.sdk.component.a.a.s;
import com.bytedance.sdk.component.a.a.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: Http2Stream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class i {
    static final /* synthetic */ boolean i = true;
    long a;
    long b;
    final int c;
    final g d;
    final a e;
    final c f;
    final c g;
    com.bytedance.sdk.component.a.b.a_.e.b h;
    private final List<com.bytedance.sdk.component.a.b.a_.e.c> j;
    private List<com.bytedance.sdk.component.a.b.a_.e.c> k;
    private boolean l;
    private final b m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(int i2, g gVar, boolean z, boolean z2, List<com.bytedance.sdk.component.a.b.a_.e.c> list) {
        List<com.bytedance.sdk.component.a.b.a_.e.c> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = 0L;
        this.f = new c();
        this.g = new c();
        this.h = null;
        Objects.requireNonNull(gVar, "connection == null");
        Objects.requireNonNull(list2, "requestHeaders == null");
        this.c = i2;
        this.d = gVar;
        this.b = gVar.m.d();
        b bVar = new b(gVar.l.d());
        this.m = bVar;
        a aVar = new a();
        this.e = aVar;
        bVar.b = z2;
        aVar.b = z;
        this.j = list2;
    }

    public int a() {
        return this.c;
    }

    public synchronized boolean b() {
        if (this.h != null) {
            return false;
        }
        if ((this.m.b || this.m.a) && (this.e.b || this.e.a)) {
            if (this.l) {
                return false;
            }
        }
        return true;
    }

    public boolean c() {
        return this.d.b == ((this.c & 1) == 1);
    }

    public synchronized List<com.bytedance.sdk.component.a.b.a_.e.c> d() throws IOException {
        List<com.bytedance.sdk.component.a.b.a_.e.c> list;
        if (!c()) {
            throw new IllegalStateException("servers cannot read response headers");
        }
        this.f.a();
        while (this.k == null && this.h == null) {
            try {
                l();
            } catch (Throwable th) {
                this.f.h();
                throw th;
            }
        }
        this.f.h();
        list = this.k;
        if (list != null) {
            this.k = null;
        } else {
            throw new o(this.h);
        }
        return list;
    }

    public t e() {
        return this.f;
    }

    public t f() {
        return this.g;
    }

    public s g() {
        return this.m;
    }

    public r h() {
        synchronized (this) {
            if (!this.l && !c()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.e;
    }

    public void a(com.bytedance.sdk.component.a.b.a_.e.b bVar) throws IOException {
        if (d(bVar)) {
            this.d.b(this.c, bVar);
        }
    }

    public void b(com.bytedance.sdk.component.a.b.a_.e.b bVar) {
        if (d(bVar)) {
            this.d.a(this.c, bVar);
        }
    }

    private boolean d(com.bytedance.sdk.component.a.b.a_.e.b bVar) {
        if (!i && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.h != null) {
                return false;
            }
            if (this.m.b && this.e.b) {
                return false;
            }
            this.h = bVar;
            notifyAll();
            this.d.b(this.c);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(List<com.bytedance.sdk.component.a.b.a_.e.c> list) {
        boolean z;
        List<com.bytedance.sdk.component.a.b.a_.e.c> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!i && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            z = true;
            this.l = true;
            if (this.k == null) {
                this.k = list2;
                z = b();
                notifyAll();
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.k);
                arrayList.add(null);
                arrayList.addAll(list2);
                this.k = arrayList;
            }
        }
        if (z) {
            return;
        }
        this.d.b(this.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.bytedance.sdk.component.a.a.e eVar, int i2) throws IOException {
        com.bytedance.sdk.component.a.a.e eVar2 = (com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!i && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        this.m.a(eVar2, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        boolean b2;
        if (!i && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.m.b = true;
            b2 = b();
            notifyAll();
        }
        if (b2) {
            return;
        }
        this.d.b(this.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void c(com.bytedance.sdk.component.a.b.a_.e.b bVar) {
        if (this.h == null) {
            this.h = bVar;
            notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http2Stream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class b implements s {
        static final /* synthetic */ boolean c = true;
        boolean a;
        boolean b;
        private final com.bytedance.sdk.component.a.a.c e = new com.bytedance.sdk.component.a.a.c();
        private final com.bytedance.sdk.component.a.a.c f = new com.bytedance.sdk.component.a.a.c();
        private final long g;

        b(long j) {
            this.g = j;
        }

        @Override // com.bytedance.sdk.component.a.a.s
        public long a(com.bytedance.sdk.component.a.a.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            synchronized (i.this) {
                b();
                c();
                if (this.f.b() == 0) {
                    return -1L;
                }
                com.bytedance.sdk.component.a.a.c cVar2 = this.f;
                long a = cVar2.a(cVar, Math.min(j, cVar2.b()));
                i.this.a += a;
                if (i.this.a >= i.this.d.l.d() / 2) {
                    i.this.d.a(i.this.c, i.this.a);
                    i.this.a = 0L;
                }
                synchronized (i.this.d) {
                    i.this.d.j += a;
                    if (i.this.d.j >= i.this.d.l.d() / 2) {
                        i.this.d.a(0, i.this.d.j);
                        i.this.d.j = 0L;
                    }
                }
                return a;
            }
        }

        private void b() throws IOException {
            i.this.f.a();
            while (this.f.b() == 0 && !this.b && !this.a && i.this.h == null) {
                try {
                    i.this.l();
                } finally {
                    i.this.f.h();
                }
            }
        }

        void a(com.bytedance.sdk.component.a.a.e eVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            com.bytedance.sdk.component.a.a.e eVar2 = (com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!c && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            while (j > 0) {
                synchronized (i.this) {
                    z = this.b;
                    z2 = true;
                    z3 = this.f.b() + j > this.g;
                }
                if (z3) {
                    eVar2.h(j);
                    i.this.b(com.bytedance.sdk.component.a.b.a_.e.b.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    eVar2.h(j);
                    return;
                }
                long a = eVar2.a(this.e, j);
                if (a == -1) {
                    throw new EOFException();
                }
                j -= a;
                synchronized (i.this) {
                    if (this.f.b() != 0) {
                        z2 = false;
                    }
                    this.f.a(this.e);
                    if (z2) {
                        i.this.notifyAll();
                    }
                }
            }
        }

        @Override // com.bytedance.sdk.component.a.a.s
        public t a() {
            return i.this.f;
        }

        @Override // com.bytedance.sdk.component.a.a.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (i.this) {
                this.a = true;
                this.f.q();
                i.this.notifyAll();
            }
            i.this.j();
        }

        private void c() throws IOException {
            if (this.a) {
                throw new IOException("stream closed");
            }
            if (i.this.h != null) {
                throw new o(i.this.h);
            }
        }
    }

    void j() throws IOException {
        boolean z;
        boolean b2;
        if (!i && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            z = !this.m.b && this.m.a && (this.e.b || this.e.a);
            b2 = b();
        }
        if (z) {
            a(com.bytedance.sdk.component.a.b.a_.e.b.CANCEL);
        } else {
            if (b2) {
                return;
            }
            this.d.b(this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Stream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class a implements r {
        static final /* synthetic */ boolean c = true;
        boolean a;
        boolean b;
        private final com.bytedance.sdk.component.a.a.c e = new com.bytedance.sdk.component.a.a.c();

        a() {
        }

        @Override // com.bytedance.sdk.component.a.a.r
        public void a_(com.bytedance.sdk.component.a.a.c cVar, long j) throws IOException {
            if (!c && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            this.e.a_(cVar, j);
            while (this.e.b() >= 16384) {
                a(false);
            }
        }

        private void a(boolean z) throws IOException {
            long min;
            synchronized (i.this) {
                i.this.g.a();
                while (i.this.b <= 0 && !this.b && !this.a && i.this.h == null) {
                    try {
                        i.this.l();
                    } finally {
                    }
                }
                i.this.g.h();
                i.this.k();
                min = Math.min(i.this.b, this.e.b());
                i.this.b -= min;
            }
            i.this.g.a();
            try {
                i.this.d.a(i.this.c, z && min == this.e.b(), this.e, min);
            } finally {
            }
        }

        @Override // com.bytedance.sdk.component.a.a.r, java.io.Flushable
        public void flush() throws IOException {
            if (!c && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            synchronized (i.this) {
                i.this.k();
            }
            while (this.e.b() > 0) {
                a(false);
                i.this.d.b();
            }
        }

        @Override // com.bytedance.sdk.component.a.a.r
        public t a() {
            return i.this.g;
        }

        @Override // com.bytedance.sdk.component.a.a.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!c && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            synchronized (i.this) {
                if (this.a) {
                    return;
                }
                if (!i.this.e.b) {
                    if (this.e.b() > 0) {
                        while (this.e.b() > 0) {
                            a(true);
                        }
                    } else {
                        i.this.d.a(i.this.c, true, (com.bytedance.sdk.component.a.a.c) null, 0L);
                    }
                }
                synchronized (i.this) {
                    this.a = true;
                }
                i.this.d.b();
                i.this.j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j) {
        this.b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    void k() throws IOException {
        if (this.e.a) {
            throw new IOException("stream closed");
        }
        if (this.e.b) {
            throw new IOException("stream finished");
        }
        if (this.h != null) {
            throw new o(this.h);
        }
    }

    void l() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Stream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class c extends com.bytedance.sdk.component.a.a.a {
        c() {
        }

        @Override // com.bytedance.sdk.component.a.a.a
        public void R_() {
            i.this.b(com.bytedance.sdk.component.a.b.a_.e.b.CANCEL);
        }

        @Override // com.bytedance.sdk.component.a.a.a
        public IOException b(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        public void h() throws IOException {
            if (b()) {
                throw b((IOException) null);
            }
        }
    }
}
