package glide.i_.a.a.a.e;

import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import l.h;
import l.m.b.f;

/* compiled from: BrvahAsyncDifferConfig.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a<T> {

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final Executor a;
    public final Executor b;

    /* renamed from: c, reason: collision with root package name */
    public final DiffUtil.ItemCallback<T> f1371c;

    /* compiled from: BrvahAsyncDifferConfig.kt */
    /* renamed from: glide.i_.a.a.a.e.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class C0076a<T> {

        /* renamed from: d, reason: collision with root package name */
        public static final Object f1372d = new Object();

        /* renamed from: e, reason: collision with root package name */
        public static Executor f1373e;
        public Executor a;
        public Executor b;

        /* renamed from: c, reason: collision with root package name */
        public final DiffUtil.ItemCallback<T> f1374c;

        public C0076a(DiffUtil.ItemCallback<T> itemCallback) {
            glide.f(itemCallback, "mDiffCallback");
            this.f1374c = itemCallback;
        }

        public final a<T> a() {
            if (this.b == null) {
                synchronized (f1372d) {
                    if (f1373e == null) {
                        f1373e = Executors.newFixedThreadPool(2);
                    }
                    h hVar = h.a;
                }
                this.b = f1373e;
            }
            Executor executor = this.a;
            Executor executor2 = this.b;
            if (executor2 != null) {
                return new a<>(executor, executor2, this.f1374c);
            }
            glide.k();
            throw null;
        }
    }

    public a(Executor executor, Executor executor2, DiffUtil.ItemCallback<T> itemCallback) {
        glide.f(executor2, "backgroundThreadExecutor");
        glide.f(itemCallback, "diffCallback");
        this.a = executor;
        this.b = executor2;
        this.f1371c = itemCallback;
    }

    public final Executor a() {
        return this.b;
    }

    public final DiffUtil.ItemCallback<T> b() {
        return this.f1371c;
    }

    public final Executor c() {
        return this.a;
    }
}
