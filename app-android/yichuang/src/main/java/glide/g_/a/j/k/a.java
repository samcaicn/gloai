package glide.g_.a.j.k;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import glide.g_.a.j.k.n;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* compiled from: ActiveResources.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a {
    public final boolean a;
    public final Executor b;

    /* renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    public final Map<glide.g_.a.j.c, d> f1098c;

    /* renamed from: d, reason: collision with root package name */
    public final ReferenceQueue<n<?>> f1099d;

    /* renamed from: e, reason: collision with root package name */
    public n.a f1100e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f1101f;

    @Nullable
    public volatile c g;

    /* compiled from: ActiveResources.java */
    /* renamed from: glide.g_.a.j.k.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class ThreadFactoryC0046a implements ThreadFactory {

        /* compiled from: ActiveResources.java */
        /* renamed from: glide.g_.a.j.k.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public class RunnableC0047a implements Runnable {
            public final /* synthetic */ Runnable a;

            public RunnableC0047a(ThreadFactoryC0046a threadFactoryC0046a, Runnable runnable) {
                this.a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.a.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new RunnableC0047a(this, runnable), "glide-active-resources");
        }
    }

    /* compiled from: ActiveResources.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* compiled from: ActiveResources.java */
    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface c {
        void a();
    }

    /* compiled from: ActiveResources.java */
    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class d extends WeakReference<n<?>> {
        public final glide.g_.a.j.c a;
        public final boolean b;

        /* renamed from: c, reason: collision with root package name */
        @Nullable
        public s<?> f1102c;

        public d(@NonNull glide.g_.a.j.c cVar, @NonNull n<?> nVar, @NonNull ReferenceQueue<? super n<?>> referenceQueue, boolean z) {
            super(nVar, referenceQueue);
            s<?> sVar;
            glide.g_.a.p.i.d(cVar);
            this.a = cVar;
            if (nVar.e() && z) {
                s<?> d2 = nVar.d();
                glide.g_.a.p.i.d(d2);
                sVar = d2;
            } else {
                sVar = null;
            }
            this.f1102c = sVar;
            this.b = nVar.e();
        }

        public void a() {
            this.f1102c = null;
            clear();
        }
    }

    public a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC0046a()));
    }

    public synchronized void a(glide.g_.a.j.c cVar, n<?> nVar) {
        d put = this.f1098c.put(cVar, new d(cVar, nVar, this.f1099d, this.a));
        if (put != null) {
            put.a();
        }
    }

    public void b() {
        while (!this.f1101f) {
            try {
                c((d) this.f1099d.remove());
                c cVar = this.g;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void c(@NonNull d dVar) {
        s<?> sVar;
        synchronized (this) {
            this.f1098c.remove(dVar.a);
            if (dVar.b && (sVar = dVar.f1102c) != null) {
                this.f1100e.d(dVar.a, new n<>(sVar, true, false, dVar.a, this.f1100e));
            }
        }
    }

    public synchronized void d(glide.g_.a.j.c cVar) {
        d remove = this.f1098c.remove(cVar);
        if (remove != null) {
            remove.a();
        }
    }

    @Nullable
    public synchronized n<?> e(glide.g_.a.j.c cVar) {
        d dVar = this.f1098c.get(cVar);
        if (dVar == null) {
            return null;
        }
        n<?> nVar = dVar.get();
        if (nVar == null) {
            c(dVar);
        }
        return nVar;
    }

    public void f(n.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f1100e = aVar;
            }
        }
    }

    @VisibleForTesting
    public a(boolean z, Executor executor) {
        this.f1098c = new HashMap();
        this.f1099d = new ReferenceQueue<>();
        this.a = z;
        this.b = executor;
        executor.execute(new b());
    }
}
