package WV;

import android.os.Binder;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.m4, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1455m4 {
    public static final ExecutorC1263j4 e = new Object();
    public static final ExecutorC1794rO f = new ExecutorC1794rO();
    public final C1391l4 a;
    public volatile int b = 0;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();

    /* JADX WARN: Type inference failed for: r0v4, types: [WV.i4] */
    public AbstractC1455m4() {
        Object obj = PostTask.a;
        this.a = new C1391l4(this, new Callable() { // from class: WV.i4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object obj2;
                AbstractC1455m4 abstractC1455m4 = AbstractC1455m4.this;
                abstractC1455m4.d.set(true);
                try {
                    obj2 = abstractC1455m4.b();
                    try {
                        Binder.flushPendingCommands();
                        return obj2;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            abstractC1455m4.c.set(true);
                            throw th;
                        } finally {
                            abstractC1455m4.h(obj2);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj2 = null;
                }
            }
        });
    }

    public final boolean a(boolean z) {
        this.c.set(true);
        return this.a.cancel(z);
    }

    public abstract Object b();

    public final void c(Executor executor) {
        d();
        executor.execute(this.a);
    }

    public final void d() {
        if (this.b != 0) {
            int i = this.b;
            if (i != 1) {
                if (i == 2) {
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
                }
            } else {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
        }
        this.b = 1;
    }

    public final Object e() {
        int i;
        String str;
        if (this.b == 1 && !this.d.get()) {
            i = 0;
        } else {
            i = this.b;
        }
        C1391l4 c1391l4 = this.a;
        if (i != 2 && ThreadUtils.f()) {
            AbstractC1663pK.h(i, 3, "Android.Jank.AsyncTaskGetOnUiThreadStatus");
            StackTraceElement[] stackTrace = new Exception().getStackTrace();
            if (stackTrace.length > 1) {
                str = stackTrace[1].getClassName() + "." + stackTrace[1].getMethodName() + ".";
            } else {
                str = "";
            }
            TraceEvent i2 = TraceEvent.i(str + "AsyncTask.get", null);
            try {
                Object obj = c1391l4.get();
                if (i2 != null) {
                    i2.close();
                }
                return obj;
            } catch (Throwable th) {
                if (i2 != null) {
                    try {
                        i2.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        }
        return c1391l4.get();
    }

    public final Object f(long j, TimeUnit timeUnit) {
        int i;
        String str;
        if (this.b == 1 && !this.d.get()) {
            i = 0;
        } else {
            i = this.b;
        }
        C1391l4 c1391l4 = this.a;
        if (i != 2 && ThreadUtils.f()) {
            AbstractC1663pK.h(i, 3, "Android.Jank.AsyncTaskGetOnUiThreadStatus");
            StackTraceElement[] stackTrace = new Exception().getStackTrace();
            if (stackTrace.length > 1) {
                str = stackTrace[1].getClassName() + "." + stackTrace[1].getMethodName() + ".";
            } else {
                str = "";
            }
            TraceEvent i2 = TraceEvent.i(str + "AsyncTask.get", null);
            try {
                Object obj = c1391l4.get(j, timeUnit);
                if (i2 != null) {
                    i2.close();
                }
                return obj;
            } catch (Throwable th) {
                if (i2 != null) {
                    try {
                        i2.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        }
        return c1391l4.get(j, timeUnit);
    }

    public abstract void g(Object obj);

    public final void h(final Object obj) {
        if (this instanceof B9) {
            this.b = 2;
        } else {
            Object obj2 = PostTask.a;
            ThreadUtils.d(new Runnable() { // from class: WV.k4
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC1455m4 abstractC1455m4 = AbstractC1455m4.this;
                    Object obj3 = obj;
                    if (!abstractC1455m4.c.get()) {
                        abstractC1455m4.g(obj3);
                    }
                    abstractC1455m4.b = 2;
                }
            });
        }
    }
}
