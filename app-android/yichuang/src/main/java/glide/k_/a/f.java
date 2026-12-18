package glide.k_.a;

import android.content.Context;
import android.net.Uri;
import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: HttpProxyCacheServer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f {
    public static final q.e.b i = q.e.c.i("HttpProxyCacheServer");
    public final Object a;
    public final ExecutorService b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<String, g> f1394c;

    /* renamed from: d, reason: collision with root package name */
    public final ServerSocket f1395d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1396e;

    /* renamed from: f, reason: collision with root package name */
    public final Thread f1397f;
    public final glide.k_.a.c g;
    public final j h;

    /* compiled from: HttpProxyCacheServer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class a {
        public File a;

        /* renamed from: d, reason: collision with root package name */
        public glide.k_.a.s.c f1399d;

        /* renamed from: c, reason: collision with root package name */
        public glide.k_.a.q.a f1398c = new glide.k_.a.q.g(536870912);
        public glide.k_.a.q.c b = new glide.k_.a.q.f();

        /* renamed from: e, reason: collision with root package name */
        public glide.k_.a.r.b f1400e = new glide.k_.a.r.a();

        public a(Context context) {
            this.f1399d = glide.k_.a.s.d.b(context);
            this.a = p.c(context);
        }

        public final glide.k_.a.c b() {
            return new glide.k_.a.c(this.a, this.b, this.f1398c, this.f1399d, this.f1400e);
        }
    }

    /* compiled from: HttpProxyCacheServer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public final class b implements Runnable {
        public final Socket a;

        public b(Socket socket) {
            this.a = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            glide.this.o(this.a);
        }
    }

    /* compiled from: HttpProxyCacheServer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public final class c implements Runnable {
        public final CountDownLatch a;

        public c(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.countDown();
            glide.this.r();
        }
    }

    public f(Context context) {
        this(new a(context).b());
    }

    public final String c(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(this.f1396e), m.f(str));
    }

    public final void d(Socket socket) {
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (IOException e2) {
            n(new ProxyCacheException("Error closing socket", e2));
        }
    }

    public final void e(Socket socket) {
        try {
            if (socket.isInputShutdown()) {
                return;
            }
            socket.shutdownInput();
        } catch (SocketException unused) {
            i.debug("Releasing input stream… Socket is closed by client.");
        } catch (IOException e2) {
            n(new ProxyCacheException("Error closing socket input stream", e2));
        }
    }

    public final void f(Socket socket) {
        try {
            if (socket.isOutputShutdown()) {
                return;
            }
            socket.shutdownOutput();
        } catch (IOException e2) {
            i.warn("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e2.getMessage());
        }
    }

    public final File g(String str) {
        glide.k_.a.c cVar = this.g;
        return new File(cVar.a, cVar.b.a(str));
    }

    public final g h(String str) {
        g gVar;
        synchronized (this.a) {
            gVar = this.f1394c.get(str);
            if (gVar == null) {
                gVar = new g(str, this.g);
                this.f1394c.put(str, gVar);
            }
        }
        return gVar;
    }

    public final int i() {
        int i2;
        synchronized (this.a) {
            i2 = 0;
            Iterator<g> it = this.f1394c.values().iterator();
            while (it.hasNext()) {
                i2 += it.next().b();
            }
        }
        return i2;
    }

    public String j(String str) {
        return k(str, true);
    }

    public String k(String str, boolean z) {
        if (!z || !m(str)) {
            return l() ? c(str) : str;
        }
        File g = g(str);
        q(g);
        return Uri.fromFile(g).toString();
    }

    public final boolean l() {
        return this.h.e(3, 70);
    }

    public boolean m(String str) {
        k.e(str, "Url can't be null!");
        return g(str).exists();
    }

    public final void n(Throwable th) {
        i.error("HttpProxyCacheServer error", th);
    }

    public final void o(Socket socket) {
        try {
            try {
                d c2 = d.c(socket.getInputStream());
                q.e.b bVar = i;
                bVar.debug("Request to cache proxy:" + c2);
                String e2 = m.e(c2.a);
                if (this.h.d(e2)) {
                    this.h.g(socket);
                } else {
                    h(e2).d(c2, socket);
                }
                p(socket);
                bVar.debug("Opened connections: " + i());
            } catch (ProxyCacheException e3) {
                e = e3;
                n(new ProxyCacheException("Error processing request", e));
            } catch (SocketException unused) {
                q.e.b bVar2 = i;
                bVar2.debug("Closing socket… Socket is closed by client.");
                p(socket);
                bVar2.debug("Opened connections: " + i());
            } catch (IOException e4) {
                e = e4;
                n(new ProxyCacheException("Error processing request", e));
            }
        } finally {
            p(socket);
            i.debug("Opened connections: " + i());
        }
    }

    public final void p(Socket socket) {
        e(socket);
        f(socket);
        d(socket);
    }

    public final void q(File file) {
        try {
            this.g.f1388c.a(file);
        } catch (IOException e2) {
            i.error("Error touching file " + file, e2);
        }
    }

    public final void r() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Socket accept = this.f1395d.accept();
                i.debug("Accept new socket " + accept);
                this.b.submit(new b(accept));
            } catch (IOException e2) {
                n(new ProxyCacheException("Error during waiting connection", e2));
                return;
            }
        }
    }

    public f(glide.k_.a.c cVar) {
        this.a = new Object();
        this.b = Executors.newFixedThreadPool(8);
        this.f1394c = new ConcurrentHashMap();
        k.d(cVar);
        this.g = cVar;
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f1395d = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.f1396e = localPort;
            i.a("127.0.0.1", localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new c(countDownLatch));
            this.f1397f = thread;
            thread.start();
            countDownLatch.await();
            this.h = new j("127.0.0.1", localPort);
            i.info("Proxy cache server started. Is it alive? " + l());
        } catch (IOException | InterruptedException e2) {
            this.b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e2);
        }
    }
}
