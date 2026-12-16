package k.a.p.b;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import k.a.m;
import k.a.q.c;

/* compiled from: HandlerScheduler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b extends m {
    public final Handler a;
    public final boolean b;

    /* compiled from: HandlerScheduler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a extends m.b {
        public final Handler a;
        public final boolean b;
        public volatile boolean c;

        public a(Handler handler, boolean z) {
            this.a = handler;
            this.b = z;
        }

        @Override // k.a.m.b
        @SuppressLint({"NewApi"})
        public k.a.q.b c(Runnable runnable, long j2, TimeUnit timeUnit) {
            Objects.requireNonNull(runnable, "run == null");
            Objects.requireNonNull(timeUnit, "unit == null");
            if (this.c) {
                return c.a();
            }
            Runnable s2 = k.a.v.a.s(runnable);
            Handler handler = this.a;
            RunnableC0022b runnableC0022b = new RunnableC0022b(handler, s2);
            Message obtain = Message.obtain(handler, runnableC0022b);
            obtain.obj = this;
            if (this.b) {
                obtain.setAsynchronous(true);
            }
            this.a.sendMessageDelayed(obtain, timeUnit.toMillis(j2));
            if (!this.c) {
                return runnableC0022b;
            }
            this.a.removeCallbacks(runnableC0022b);
            return c.a();
        }

        @Override // k.a.q.b
        public void dispose() {
            this.c = true;
            this.a.removeCallbacksAndMessages(this);
        }

        @Override // k.a.q.b
        public boolean isDisposed() {
            return this.c;
        }
    }

    /* compiled from: HandlerScheduler.java */
    /* renamed from: k.a.p.b.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class RunnableC0022b implements Runnable, k.a.q.b {
        public final Handler a;
        public final Runnable b;
        public volatile boolean c;

        public RunnableC0022b(Handler handler, Runnable runnable) {
            this.a = handler;
            this.b = runnable;
        }

        @Override // k.a.q.b
        public void dispose() {
            this.a.removeCallbacks(this);
            this.c = true;
        }

        @Override // k.a.q.b
        public boolean isDisposed() {
            return this.c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.b.run();
            } catch (Throwable th) {
                k.a.v.a.q(th);
            }
        }
    }

    public b(Handler handler, boolean z) {
        this.a = handler;
        this.b = z;
    }

    @Override // k.a.m
    public m.b a() {
        return new a(this.a, this.b);
    }

    @Override // k.a.m
    @SuppressLint({"NewApi"})
    public k.a.q.b c(Runnable runnable, long j2, TimeUnit timeUnit) {
        Objects.requireNonNull(runnable, "run == null");
        Objects.requireNonNull(timeUnit, "unit == null");
        Runnable s2 = k.a.v.a.s(runnable);
        Handler handler = this.a;
        RunnableC0022b runnableC0022b = new RunnableC0022b(handler, s2);
        Message obtain = Message.obtain(handler, runnableC0022b);
        if (this.b) {
            obtain.setAsynchronous(true);
        }
        this.a.sendMessageDelayed(obtain, timeUnit.toMillis(j2));
        return runnableC0022b;
    }
}
