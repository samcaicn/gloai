package k.a;

import java.util.concurrent.TimeUnit;

/* compiled from: Scheduler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class m {

    /* compiled from: Scheduler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a implements k.a.q.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f82098a;

        /* renamed from: b, reason: collision with root package name */
        public final b f82099b;

        /* renamed from: c, reason: collision with root package name */
        public Thread f82100c;

        public a(Runnable runnable, b bVar) {
            this.f82098a = runnable;
            this.f82099b = bVar;
        }

        @Override // k.a.q.b
        public void dispose() {
            if (this.f82100c == Thread.currentThread()) {
                b bVar = this.f82099b;
                if (bVar instanceof k.a.t.g.d) {
                    ((k.a.t.g.d) bVar).f();
                    return;
                }
            }
            this.f82099b.dispose();
        }

        @Override // k.a.q.b
        public boolean isDisposed() {
            return this.f82099b.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f82100c = Thread.currentThread();
            try {
                this.f82098a.run();
            } finally {
                dispose();
                this.f82100c = null;
            }
        }
    }

    /* compiled from: Scheduler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static abstract class b implements k.a.q.b {
        public long a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        public k.a.q.b b(Runnable runnable) {
            return c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract k.a.q.b c(Runnable runnable, long j2, TimeUnit timeUnit);
    }

    static {
        TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15L).longValue());
    }

    public abstract b a();

    public k.a.q.b b(Runnable runnable) {
        return c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public k.a.q.b c(Runnable runnable, long j2, TimeUnit timeUnit) {
        b a2 = a();
        a aVar = new a(k.a.v.a.s(runnable), a2);
        a2.c(aVar, j2, timeUnit);
        return aVar;
    }
}
