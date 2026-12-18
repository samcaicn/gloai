package glide.g_.a.j.m.h;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import glide.g_.a.p.j;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: GifFrameLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f {
    public final glide.g_.a.i.a a;
    public final Handler b;

    /* renamed from: c, reason: collision with root package name */
    public final List<b> f1247c;

    /* renamed from: d, reason: collision with root package name */
    public final glide.g_.a.f f1248d;

    /* renamed from: e, reason: collision with root package name */
    public final glide.g_.a.j.k.x.e f1249e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1250f;
    public boolean g;
    public boolean h;
    public glide.g_.a.e<Bitmap> i;
    public a j;
    public boolean k;
    public a l;
    public Bitmap m;
    public glide.g_.a.j.i<Bitmap> n;
    public a o;

    @Nullable
    public d p;
    public int q;
    public int r;
    public int s;

    /* compiled from: GifFrameLoader.java */
    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a extends glide.g_.a.n.h.c<Bitmap> {

        /* renamed from: d, reason: collision with root package name */
        public final Handler f1251d;

        /* renamed from: e, reason: collision with root package name */
        public final int f1252e;

        /* renamed from: f, reason: collision with root package name */
        public final long f1253f;
        public Bitmap g;

        public a(Handler handler, int i, long j) {
            this.f1251d = handler;
            this.f1252e = i;
            this.f1253f = j;
        }

        @Override // glide.g_.a.n.h.j
        public void f(@Nullable Drawable drawable) {
            this.g = null;
        }

        public Bitmap h() {
            return this.g;
        }

        @Override // glide.g_.a.n.h.j
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Bitmap bitmap, @Nullable glide.g_.a.n.i.b<? super Bitmap> bVar) {
            this.g = bitmap;
            this.f1251d.sendMessageAtTime(this.f1251d.obtainMessage(1, this), this.f1253f);
        }
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface b {
        void a();
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                glide.this.m((a) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            glide.this.f1248d.l((a) message.obj);
            return false;
        }
    }

    /* compiled from: GifFrameLoader.java */
    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface d {
        void a();
    }

    public f(glide.g_.a.b bVar, glide.g_.a.i.a aVar, int i, int i2, glide.g_.a.j.i<Bitmap> iVar, Bitmap bitmap) {
        this(bVar.f(), glide.g_.a.b.u(bVar.h()), aVar, null, i(glide.g_.a.b.u(bVar.h()), i, i2), iVar, bitmap);
    }

    public static glide.g_.a.j.c g() {
        return new glide.g_.a.o.d(Double.valueOf(Math.random()));
    }

    public static glide.g_.a.e<Bitmap> i(glide.g_.a.f fVar, int i, int i2) {
        return fVar.i().b(glide.g_.a.n.e.q0(glide.g_.a.j.k.h.b).o0(true).i0(true).Y(i, i2));
    }

    public void a() {
        this.f1247c.clear();
        n();
        q();
        a aVar = this.j;
        if (aVar != null) {
            this.f1248d.l(aVar);
            this.j = null;
        }
        a aVar2 = this.l;
        if (aVar2 != null) {
            this.f1248d.l(aVar2);
            this.l = null;
        }
        a aVar3 = this.o;
        if (aVar3 != null) {
            this.f1248d.l(aVar3);
            this.o = null;
        }
        this.a.clear();
        this.k = true;
    }

    public ByteBuffer b() {
        return this.a.getData().asReadOnlyBuffer();
    }

    public Bitmap c() {
        a aVar = this.j;
        return aVar != null ? aVar.h() : this.m;
    }

    public int d() {
        a aVar = this.j;
        if (aVar != null) {
            return aVar.f1252e;
        }
        return -1;
    }

    public Bitmap e() {
        return this.m;
    }

    public int f() {
        return this.a.c();
    }

    public int h() {
        return this.s;
    }

    public int j() {
        return this.a.h() + this.q;
    }

    public int k() {
        return this.r;
    }

    public final void l() {
        if (!this.f1250f || this.g) {
            return;
        }
        if (this.h) {
            glide.g_.a.p.i.a(this.o == null, "Pending target must be null when starting from the first frame");
            this.a.f();
            this.h = false;
        }
        a aVar = this.o;
        if (aVar != null) {
            this.o = null;
            m(aVar);
            return;
        }
        this.g = true;
        long uptimeMillis = SystemClock.uptimeMillis() + this.a.d();
        this.a.b();
        this.l = new a(this.b, this.a.g(), uptimeMillis);
        glide.g_.a.e<Bitmap> b2 = this.i.b(glide.g_.a.n.e.r0(g()));
        b2.F0(this.a);
        b2.x0(this.l);
    }

    @VisibleForTesting
    public void m(a aVar) {
        d dVar = this.p;
        if (dVar != null) {
            dVar.a();
        }
        this.g = false;
        if (this.k) {
            this.b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f1250f) {
            this.o = aVar;
            return;
        }
        if (aVar.h() != null) {
            n();
            a aVar2 = this.j;
            this.j = aVar;
            for (int size = this.f1247c.size() - 1; size >= 0; size--) {
                this.f1247c.get(size).a();
            }
            if (aVar2 != null) {
                this.b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        l();
    }

    public final void n() {
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.f1249e.c(bitmap);
            this.m = null;
        }
    }

    public void o(glide.g_.a.j.i<Bitmap> iVar, Bitmap bitmap) {
        glide.g_.a.p.i.d(iVar);
        this.n = iVar;
        glide.g_.a.p.i.d(bitmap);
        this.m = bitmap;
        this.i = this.i.b(new glide.g_.a.n.e().j0(iVar));
        this.q = j.g(bitmap);
        this.r = bitmap.getWidth();
        this.s = bitmap.getHeight();
    }

    public final void p() {
        if (this.f1250f) {
            return;
        }
        this.f1250f = true;
        this.k = false;
        l();
    }

    public final void q() {
        this.f1250f = false;
    }

    public void r(b bVar) {
        if (!this.k) {
            if (!this.f1247c.contains(bVar)) {
                boolean isEmpty = this.f1247c.isEmpty();
                this.f1247c.add(bVar);
                if (isEmpty) {
                    p();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
    }

    public void s(b bVar) {
        this.f1247c.remove(bVar);
        if (this.f1247c.isEmpty()) {
            q();
        }
    }

    public f(glide.g_.a.j.k.x.e eVar, glide.g_.a.f fVar, glide.g_.a.i.a aVar, Handler handler, glide.g_.a.e<Bitmap> eVar2, glide.g_.a.j.i<Bitmap> iVar, Bitmap bitmap) {
        this.f1247c = new ArrayList();
        this.f1248d = fVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f1249e = eVar;
        this.b = handler;
        this.i = eVar2;
        this.a = aVar;
        o(iVar, bitmap);
    }
}
