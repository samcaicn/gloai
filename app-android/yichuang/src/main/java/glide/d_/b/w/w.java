package glide.d_.b.w;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class w {

    /* renamed from: f, reason: collision with root package name */
    public static final d<f, Runnable> f1018f = new a();
    public static final d<Message, Runnable> g = new b();
    public final HandlerThread a;

    /* renamed from: d, reason: collision with root package name */
    public volatile Handler f1020d;
    public final Queue<f> b = new ConcurrentLinkedQueue();

    /* renamed from: c, reason: collision with root package name */
    public final Queue<Message> f1019c = new ConcurrentLinkedQueue();

    /* renamed from: e, reason: collision with root package name */
    public final Object f1021e = new Object();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements d<f, Runnable> {
        @Override // glide.d_.b.w.w.d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(f fVar, Runnable runnable) {
            Message message;
            Message message2;
            return runnable == null ? fVar == null || (message2 = fVar.a) == null || message2.getCallback() == null : (fVar == null || (message = fVar.a) == null || !runnable.equals(message.getCallback())) ? false : true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b implements d<Message, Runnable> {
        @Override // glide.d_.b.w.w.d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(Message message, Runnable runnable) {
            return runnable == null ? message == null || message.getCallback() == null : message != null && runnable.equals(message.getCallback());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class c implements Runnable {
        public c() {
        }

        public void a() {
            while (!w.this.b.isEmpty()) {
                f fVar = (f) w.this.b.poll();
                if (w.this.f1020d != null) {
                    try {
                        w.this.f1020d.sendMessageAtTime(fVar.a, fVar.b);
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        public void b() {
            while (!w.this.f1019c.isEmpty()) {
                if (w.this.f1020d != null) {
                    try {
                        w.this.f1020d.sendMessageAtFrontOfQueue((Message) w.this.f1019c.poll());
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            b();
            a();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface d<A, B> {
        boolean a(A a, B b);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class e extends HandlerThread {
        public volatile int a;
        public volatile boolean b;

        public e(String str) {
            super(str);
            this.a = 0;
            this.b = false;
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
            synchronized (w.this.f1021e) {
                w.this.f1020d = new Handler();
            }
            w.this.f1020d.post(new c());
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable th) {
                    try {
                        glide.d_.b.c.g.f();
                        if (this.a < 5) {
                            glide.d_.b.d.a().c("NPTH_CATCH", th);
                        } else if (!this.b) {
                            this.b = true;
                            glide.d_.b.d.a().c("NPTH_ERR_MAX", new RuntimeException());
                        }
                        this.a++;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class f {
        public Message a;
        public long b;

        public f(Message message, long j) {
            this.a = message;
            this.b = j;
        }
    }

    public w(String str) {
        this.a = new e(str);
    }

    public static <L, O> boolean g(Collection<L> collection, O o, d<? super L, O> dVar) {
        boolean z = false;
        if (collection != null && !collection.isEmpty() && dVar != null) {
            try {
                Iterator<L> it = collection.iterator();
                while (it.hasNext()) {
                    if (dVar.a(it.next(), o)) {
                        it.remove();
                        z = true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    @Nullable
    public Handler a() {
        return this.f1020d;
    }

    public final boolean d(Message message, long j) {
        if (j < 0) {
            j = 0;
        }
        return k(message, SystemClock.uptimeMillis() + j);
    }

    public final boolean e(Runnable runnable) {
        return d(m(runnable), 0L);
    }

    public final boolean f(Runnable runnable, long j) {
        return d(m(runnable), j);
    }

    public void i() {
        this.a.start();
    }

    public final void j(Runnable runnable) {
        if (!this.b.isEmpty() || !this.f1019c.isEmpty()) {
            g(this.b, runnable, f1018f);
            g(this.f1019c, runnable, g);
        }
        if (this.f1020d != null) {
            this.f1020d.removeCallbacks(runnable);
        }
    }

    public final boolean k(Message message, long j) {
        if (this.f1020d == null) {
            synchronized (this.f1021e) {
                if (this.f1020d == null) {
                    this.b.add(new f(message, j));
                    return true;
                }
            }
        }
        try {
            return this.f1020d.sendMessageAtTime(message, j);
        } catch (Throwable unused) {
            return true;
        }
    }

    public HandlerThread l() {
        return this.a;
    }

    public final Message m(Runnable runnable) {
        return Message.obtain(this.f1020d, runnable);
    }
}
