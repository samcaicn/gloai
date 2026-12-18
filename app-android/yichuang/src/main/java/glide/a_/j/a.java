package glide.a_.j;

import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadScheduledThreadPoolExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.a_.b_.g;
import glide.a_.j.c;
import glide.aa;
import glide.ac;
import glide.ag;
import glide.ah;
import glide.p;
import glide.x_;
import glide.y_;
import g.f;
import g.l;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: RealWebSocket.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a implements c.a, ag {
    static final /* synthetic */ boolean b = true;
    private static final List<y> c = Collections.singletonList(y.HTTP_1_1);
    final ah a;

    /* renamed from: d, reason: collision with root package name */
    private final aa f1512d;

    /* renamed from: e, reason: collision with root package name */
    private final Random f1513e;

    /* renamed from: f, reason: collision with root package name */
    private final long f1514f;

    /* renamed from: g, reason: collision with root package name */
    private final String f1515g;
    private glide.e h;
    private final Runnable i;
    private glide.a_.j.c j;
    private glide.a_.j.d k;
    private ScheduledExecutorService l;
    private e m;
    private long p;
    private boolean q;
    private ScheduledFuture<?> r;
    private String t;
    private boolean u;
    private int v;
    private int w;
    private int x;
    private boolean y;
    private final ArrayDeque<f> n = new ArrayDeque<>();
    private final ArrayDeque<Object> o = new ArrayDeque<>();
    private int s = -1;

    public a(aa aaVar, ah ahVar, Random random, long j) {
        if (!"GET".equals(aaVar.b())) {
            throw new IllegalArgumentException("Request must be GET: " + aaVar.b());
        }
        this.f1512d = aaVar;
        this.a = ahVar;
        this.f1513e = random;
        this.f1514f = j;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.f1515g = glide.a(bArr).b();
        this.i = new Runnable() { // from class: glide.a_.j.a.1
            @Override // java.lang.Runnable
            public void run() {
                do {
                    try {
                    } catch (IOException e2) {
                        a.this.a(e2, (ac) null);
                        return;
                    }
                } while (a.this.c());
            }
        };
    }

    @Override // glide.ag
    public void a() {
        this.h.c();
    }

    public void a(x xVar) {
        x a = xVar.z().a(p.NONE).a(c).a();
        final aa c2 = this.f1512d.f().a("Upgrade", "websocket").a("Connection", "Upgrade").a("Sec-WebSocket-Key", this.f1515g).a("Sec-WebSocket-Version", "13").c();
        glide.e a2 = glide.a_.a_.a.a(a, c2);
        this.h = a2;
        a2.a(new glide.f() { // from class: glide.a_.j.a.2
            @Override // glide.f
            public void onResponse(glide.e eVar, ac acVar) {
                glide.e eVar2 = (glide.e) ZeusTransformUtils.wrapperContextForParams(eVar, glide.e_.class, "com.byted.broadcast.lite");
                try {
                    a.this.a(acVar);
                    g a3 = glide.a_.a_.a.a(eVar2);
                    a3.e();
                    e a4 = a3.c().a(a3);
                    try {
                        a.this.a.onOpen(a.this, acVar);
                        a.this.a("OkHttp WebSocket " + c2.a().l(), a4);
                        a3.c().b().setSoTimeout(0);
                        a.this.b();
                    } catch (Exception e2) {
                        a.this.a(e2, (ac) null);
                    }
                } catch (ProtocolException e3) {
                    a.this.a(e3, acVar);
                    glide.a_.c_.a(acVar);
                }
            }

            @Override // glide.f
            public void onFailure(glide.e eVar, IOException iOException) {
                a.this.a(iOException, (ac) null);
            }
        });
    }

    void a(ac acVar) throws ProtocolException {
        if (acVar.c() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + acVar.c() + " " + acVar.e() + "'");
        }
        String a = acVar.a("Connection");
        if (!"Upgrade".equalsIgnoreCase(a)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + a + "'");
        }
        String a2 = acVar.a("Upgrade");
        if (!"websocket".equalsIgnoreCase(a2)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + a2 + "'");
        }
        String a3 = acVar.a("Sec-WebSocket-Accept");
        String b2 = glide.a(this.f1515g + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").c().b();
        if (b2.equals(a3)) {
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + b2 + "' but was '" + a3 + "'");
    }

    public void a(String str, e eVar) throws IOException {
        synchronized (this) {
            this.m = eVar;
            this.k = new glide.a_.j.d(eVar.c, eVar.f1517e, this.f1513e);
            PThreadScheduledThreadPoolExecutor pThreadScheduledThreadPoolExecutor = new PThreadScheduledThreadPoolExecutor(1, glide.a_.c_.a(str, false));
            this.l = pThreadScheduledThreadPoolExecutor;
            if (this.f1514f != 0) {
                d dVar = new d();
                long j = this.f1514f;
                pThreadScheduledThreadPoolExecutor.scheduleAtFixedRate(dVar, j, j, TimeUnit.MILLISECONDS);
            }
            if (!this.o.isEmpty()) {
                e();
            }
        }
        this.j = new glide.a_.j.c(eVar.c, eVar.f1516d, this);
    }

    public void b() throws IOException {
        while (this.s == -1) {
            this.j.a();
        }
    }

    @Override // glide.a_.j.c.a
    public void b(String str) throws IOException {
        this.a.onMessage(this, str);
    }

    @Override // glide.a_.j.c.a
    public void a(f fVar) throws IOException {
        this.a.onMessage(this, fVar);
    }

    @Override // glide.a_.j.c.a
    public synchronized void b(f fVar) {
        if (!this.u && (!this.q || !this.o.isEmpty())) {
            this.n.add(fVar);
            e();
            this.w++;
        }
    }

    @Override // glide.a_.j.c.a
    public synchronized void c(f fVar) {
        this.x++;
        this.y = false;
    }

    @Override // glide.a_.j.c.a
    public void b(int i, String str) {
        e eVar;
        if (i == -1) {
            throw new IllegalArgumentException();
        }
        synchronized (this) {
            if (this.s != -1) {
                throw new IllegalStateException("already closed");
            }
            this.s = i;
            this.t = str;
            eVar = null;
            if (this.q && this.o.isEmpty()) {
                e eVar2 = this.m;
                this.m = null;
                ScheduledFuture<?> scheduledFuture = this.r;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.l.shutdown();
                eVar = eVar2;
            }
        }
        try {
            this.a.onClosing(this, i, str);
            if (eVar != null) {
                this.a.onClosed(this, i, str);
            }
        } finally {
            glide.a_.c_.a(eVar);
        }
    }

    @Override // glide.ag
    public boolean a(String str) {
        Objects.requireNonNull(str, "text == null");
        return a(glide.a(str), 1);
    }

    private synchronized boolean a(f fVar, int i) {
        if (!this.u && !this.q) {
            if (this.p + fVar.g() > 16777216) {
                a(1001, (String) null);
                return false;
            }
            this.p += fVar.g();
            this.o.add(new c(i, fVar));
            e();
            return true;
        }
        return false;
    }

    @Override // glide.ag
    public boolean a(int i, String str) {
        return a(i, str, 60000L);
    }

    synchronized boolean a(int i, String str, long j) {
        glide.a_.j.b.b(i);
        f fVar = null;
        if (str != null) {
            fVar = glide.a(str);
            if (fVar.g() > 123) {
                throw new IllegalArgumentException("reason.size() > 123: " + str);
            }
        }
        if (!this.u && !this.q) {
            this.q = true;
            this.o.add(new b(i, fVar, j));
            e();
            return true;
        }
        return false;
    }

    private void e() {
        if (!b && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ScheduledExecutorService scheduledExecutorService = this.l;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(this.i);
        }
    }

    boolean c() throws IOException {
        e eVar;
        String str;
        synchronized (this) {
            if (this.u) {
                return false;
            }
            glide.a_.j.d dVar = this.k;
            f fVar = (f) ZeusTransformUtils.preCheckCast(this.n.poll(), glide.class, "com.byted.broadcast.lite");
            int i = -1;
            Object obj = null;
            if (fVar == null) {
                Object poll = this.o.poll();
                if (ZeusTransformUtils.instanceOf(poll, b.class)) {
                    int i2 = this.s;
                    str = this.t;
                    if (i2 != -1) {
                        e eVar2 = this.m;
                        this.m = null;
                        this.l.shutdown();
                        obj = poll;
                        i = i2;
                        eVar = eVar2;
                    } else {
                        this.r = this.l.schedule(new RunnableC0071a(), ((b) ZeusTransformUtils.preCheckCast(poll, b.class, "com.byted.broadcast.lite")).c, TimeUnit.MILLISECONDS);
                        i = i2;
                        eVar = null;
                    }
                } else {
                    if (poll == null) {
                        return false;
                    }
                    eVar = null;
                    str = null;
                }
                obj = poll;
            } else {
                eVar = null;
                str = null;
            }
            try {
                if (fVar != null) {
                    dVar.b(fVar);
                } else if (ZeusTransformUtils.instanceOf(obj, c.class)) {
                    f fVar2 = ((c) ZeusTransformUtils.preCheckCast(obj, c.class, "com.byted.broadcast.lite")).b;
                    g.d a = l.a(dVar.a(((c) ZeusTransformUtils.preCheckCast(obj, c.class, "com.byted.broadcast.lite")).a, fVar2.g()));
                    a.b(fVar2);
                    a.close();
                    synchronized (this) {
                        this.p -= fVar2.g();
                    }
                } else if (ZeusTransformUtils.instanceOf(obj, b.class)) {
                    b bVar = (b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite");
                    dVar.a(bVar.a, bVar.b);
                    if (eVar != null) {
                        this.a.onClosed(this, i, str);
                    }
                } else {
                    throw new AssertionError();
                }
                return true;
            } finally {
                glide.a_.c_.a(eVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RealWebSocket.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.d();
        }
    }

    void d() {
        synchronized (this) {
            if (this.u) {
                return;
            }
            glide.a_.j.d dVar = this.k;
            int i = this.y ? this.v : -1;
            this.v++;
            this.y = true;
            if (i != -1) {
                a(new SocketTimeoutException("sent ping but didn't receive pong within " + this.f1514f + "ms (after " + (i - 1) + " successful ping/pongs)"), (ac) null);
                return;
            }
            try {
                dVar.a(glide.b);
            } catch (IOException e2) {
                a(e2, (ac) null);
            }
        }
    }

    public void a(Exception exc, @Nullable ac acVar) {
        synchronized (this) {
            if (this.u) {
                return;
            }
            this.u = true;
            e eVar = this.m;
            this.m = null;
            ScheduledFuture<?> scheduledFuture = this.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ScheduledExecutorService scheduledExecutorService = this.l;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
            try {
                this.a.onFailure(this, exc, acVar);
            } finally {
                glide.a_.c_.a(eVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c {
        final int a;
        final f b;

        c(int i, f fVar) {
            this.a = i;
            this.b = fVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b {
        final int a;
        final f b;
        final long c;

        b(int i, f fVar, long j) {
            this.a = i;
            this.b = fVar;
            this.c = j;
        }
    }

    /* compiled from: RealWebSocket.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static abstract class e implements Closeable {
        public final boolean c;

        /* renamed from: d, reason: collision with root package name */
        public final g.e f1516d;

        /* renamed from: e, reason: collision with root package name */
        public final g.d f1517e;

        public e(boolean z, g.e eVar, g.d dVar) {
            g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
            g.d dVar2 = (g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite");
            this.c = z;
            this.f1516d = eVar2;
            this.f1517e = dVar2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* renamed from: glide.a_.j.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class RunnableC0071a implements Runnable {
        RunnableC0071a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a();
        }
    }
}
