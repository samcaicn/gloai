package glide.b_.a;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* compiled from: LottieTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m<T> {

    /* renamed from: e, reason: collision with root package name */
    public static Executor f658e = Executors.newCachedThreadPool();
    public final Set<h<T>> a;
    public final Set<h<Throwable>> b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f659c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    public volatile l<T> f660d;

    /* compiled from: LottieTask.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m.this.f660d == null) {
                return;
            }
            l lVar = m.this.f660d;
            if (lVar.b() != null) {
                m.this.i(lVar.b());
            } else {
                m.this.g(lVar.a());
            }
        }
    }

    /* compiled from: LottieTask.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b extends FutureTask<l<T>> {
        public b(Callable<l<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (isCancelled()) {
                return;
            }
            try {
                m.this.l(get());
            } catch (InterruptedException | ExecutionException e2) {
                m.this.l(new l(e2));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public m(Callable<l<T>> callable) {
        this(callable, false);
    }

    public synchronized m<T> e(h<Throwable> hVar) {
        if (this.f660d != null && this.f660d.a() != null) {
            hVar.onResult(this.f660d.a());
        }
        this.b.add(hVar);
        return this;
    }

    public synchronized m<T> f(h<T> hVar) {
        if (this.f660d != null && this.f660d.b() != null) {
            hVar.onResult(this.f660d.b());
        }
        this.a.add(hVar);
        return this;
    }

    public final synchronized void g(Throwable th) {
        ArrayList arrayList = new ArrayList(this.b);
        if (arrayList.isEmpty()) {
            glide.b_.a.v.d.d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((h) it.next()).onResult(th);
        }
    }

    public final void h() {
        this.f659c.post(new a());
    }

    public final synchronized void i(T t) {
        Iterator it = new ArrayList(this.a).iterator();
        while (it.hasNext()) {
            ((h) it.next()).onResult(t);
        }
    }

    public synchronized m<T> j(h<Throwable> hVar) {
        this.b.remove(hVar);
        return this;
    }

    public synchronized m<T> k(h<T> hVar) {
        this.a.remove(hVar);
        return this;
    }

    public final void l(@Nullable l<T> lVar) {
        if (this.f660d == null) {
            this.f660d = lVar;
            h();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public m(Callable<l<T>> callable, boolean z) {
        this.a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.f659c = new Handler(Looper.getMainLooper());
        this.f660d = null;
        if (z) {
            try {
                l(callable.call());
                return;
            } catch (Throwable th) {
                l(new l<>(th));
                return;
            }
        }
        f658e.execute(new b(callable));
    }
}
