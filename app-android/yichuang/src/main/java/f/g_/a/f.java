package f.g_.a;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import f.g_.a.k.c;
import f.g_.a.k.h;
import f.g_.a.k.i;
import f.g_.a.k.l;
import f.g_.a.k.m;
import f.g_.a.k.n;
import f.g_.a.n.h.j;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: RequestManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f implements ComponentCallbacks2, i {
    public static final f.g_.a.n.e m;
    public static final f.g_.a.n.e n;
    public static final f.g_.a.n.e o;
    public final f.g_.a.b a;
    public final Context b;

    /* renamed from: c, reason: collision with root package name */
    public final h f1047c;

    /* renamed from: d, reason: collision with root package name */
    @GuardedBy("this")
    public final m f1048d;

    /* renamed from: e, reason: collision with root package name */
    @GuardedBy("this")
    public final l f1049e;

    /* renamed from: f, reason: collision with root package name */
    @GuardedBy("this")
    public final n f1050f;
    public final Runnable g;
    public final Handler h;
    public final f.g_.a.k.c i;
    public final CopyOnWriteArrayList<f.g_.a.n.d<Object>> j;

    @GuardedBy("this")
    public f.g_.a.n.e k;
    public boolean l;

    /* compiled from: RequestManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            fVar.f1047c.a(fVar);
        }
    }

    /* compiled from: RequestManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b implements c.a {

        @GuardedBy("RequestManager.this")
        public final m a;

        public b(@NonNull m mVar) {
            this.a = mVar;
        }

        @Override // f.g_.a.k.c.a
        public void a(boolean z) {
            if (z) {
                synchronized (f.this) {
                    this.a.e();
                }
            }
        }
    }

    static {
        f.g_.a.n.e p0 = f.g_.a.n.e.p0(Bitmap.class);
        p0.O();
        m = p0;
        f.g_.a.n.e p02 = f.g_.a.n.e.p0(GifDrawable.class);
        p02.O();
        n = p02;
        o = f.g_.a.n.e.q0(f.g_.a.j.k.h.f1116c).a0(Priority.LOW).i0(true);
    }

    public f(@NonNull f.g_.a.b bVar, @NonNull h hVar, @NonNull l lVar, @NonNull Context context) {
        this(bVar, hVar, lVar, new m(), bVar.g(), context);
    }

    public synchronized boolean A(@NonNull j<?> jVar) {
        f.g_.a.n.c request = jVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.f1048d.a(request)) {
            return false;
        }
        this.f1050f.k(jVar);
        jVar.c(null);
        return true;
    }

    public final void B(@NonNull j<?> jVar) {
        boolean A = A(jVar);
        f.g_.a.n.c request = jVar.getRequest();
        if (A || this.a.p(jVar) || request == null) {
            return;
        }
        jVar.c(null);
        request.clear();
    }

    @NonNull
    @CheckResult
    public <ResourceType> e<ResourceType> h(@NonNull Class<ResourceType> cls) {
        return new e<>(this.a, this, cls, this.b);
    }

    @NonNull
    @CheckResult
    public e<Bitmap> i() {
        return h(Bitmap.class).b(m);
    }

    @NonNull
    @CheckResult
    public e<Drawable> j() {
        return h(Drawable.class);
    }

    @NonNull
    @CheckResult
    public e<GifDrawable> k() {
        return h(GifDrawable.class).b(n);
    }

    public void l(@Nullable j<?> jVar) {
        if (jVar == null) {
            return;
        }
        B(jVar);
    }

    @NonNull
    @CheckResult
    public e<File> m() {
        return h(File.class).b(o);
    }

    public List<f.g_.a.n.d<Object>> n() {
        return this.j;
    }

    public synchronized f.g_.a.n.e o() {
        return this.k;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // f.g_.a.k.i
    public synchronized void onDestroy() {
        this.f1050f.onDestroy();
        Iterator<j<?>> it = this.f1050f.i().iterator();
        while (it.hasNext()) {
            l(it.next());
        }
        this.f1050f.h();
        this.f1048d.b();
        this.f1047c.b(this);
        this.f1047c.b(this.i);
        this.h.removeCallbacks(this.g);
        this.a.s(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // f.g_.a.k.i
    public synchronized void onStart() {
        x();
        this.f1050f.onStart();
    }

    @Override // f.g_.a.k.i
    public synchronized void onStop() {
        w();
        this.f1050f.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.l) {
            v();
        }
    }

    @NonNull
    public <T> g<?, T> p(Class<T> cls) {
        return this.a.i().e(cls);
    }

    @NonNull
    @CheckResult
    public e<Drawable> q(@Nullable File file) {
        e<Drawable> j = j();
        j.D0(file);
        return j;
    }

    @NonNull
    @CheckResult
    public e<Drawable> r(@Nullable @DrawableRes @RawRes Integer num) {
        return j().E0(num);
    }

    @NonNull
    @CheckResult
    public e<Drawable> s(@Nullable Object obj) {
        e<Drawable> j = j();
        j.F0(obj);
        return j;
    }

    @NonNull
    @CheckResult
    public e<Drawable> t(@Nullable String str) {
        e<Drawable> j = j();
        j.G0(str);
        return j;
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f1048d + ", treeNode=" + this.f1049e + "}";
    }

    public synchronized void u() {
        this.f1048d.c();
    }

    public synchronized void v() {
        u();
        Iterator<f> it = this.f1049e.a().iterator();
        while (it.hasNext()) {
            it.next().u();
        }
    }

    public synchronized void w() {
        this.f1048d.d();
    }

    public synchronized void x() {
        this.f1048d.f();
    }

    public synchronized void y(@NonNull f.g_.a.n.e eVar) {
        f.g_.a.n.e e2 = eVar.e();
        e2.c();
        this.k = e2;
    }

    public synchronized void z(@NonNull j<?> jVar, @NonNull f.g_.a.n.c cVar) {
        this.f1050f.j(jVar);
        this.f1048d.g(cVar);
    }

    public f(f.g_.a.b bVar, h hVar, l lVar, m mVar, f.g_.a.k.d dVar, Context context) {
        this.f1050f = new n();
        a aVar = new a();
        this.g = aVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.h = handler;
        this.a = bVar;
        this.f1047c = hVar;
        this.f1049e = lVar;
        this.f1048d = mVar;
        this.b = context;
        f.g_.a.k.c a2 = dVar.a(context.getApplicationContext(), new b(mVar));
        this.i = a2;
        if (f.g_.a.p.j.p()) {
            handler.post(aVar);
        } else {
            hVar.a(this);
        }
        hVar.a(a2);
        this.j = new CopyOnWriteArrayList<>(bVar.i().c());
        y(bVar.i().d());
        bVar.o(this);
    }
}
