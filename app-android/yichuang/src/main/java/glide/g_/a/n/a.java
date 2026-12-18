package glide.g_.a.n;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import com.faceunity.wrapper.faceunity;
import glide.g_.a.j.i;
import glide.g_.a.j.k.h;
import glide.g_.a.j.m.d.k;
import glide.g_.a.j.m.d.m;
import glide.g_.a.j.m.d.o;
import glide.g_.a.j.m.d.z;
import glide.g_.a.n.a;
import glide.g_.a.p.j;
import java.util.Map;

/* compiled from: BaseRequestOptions.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class a<T extends a<T>> implements Cloneable {
    public int a;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    public Drawable f1270e;

    /* renamed from: f, reason: collision with root package name */
    public int f1271f;

    @Nullable
    public Drawable g;
    public int h;
    public boolean m;

    @Nullable
    public Drawable o;
    public int p;
    public boolean t;

    @Nullable
    public Resources.Theme u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean z;
    public float b = 1.0f;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public h f1268c = h.f1118e;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public Priority f1269d = Priority.NORMAL;
    public boolean i = true;
    public int j = -1;
    public int k = -1;

    @NonNull
    public glide.g_.a.j.c l = glide.g_.a.o.c.c();
    public boolean n = true;

    @NonNull
    public glide.g_.a.j.f q = new glide.g_.a.j.f();

    @NonNull
    public Map<Class<?>, i<?>> r = new CachedHashCodeArrayMap();

    @NonNull
    public Class<?> s = Object.class;
    public boolean y = true;

    public static boolean J(int i, int i2) {
        return (i & i2) != 0;
    }

    public final float A() {
        return this.b;
    }

    @Nullable
    public final Resources.Theme B() {
        return this.u;
    }

    @NonNull
    public final Map<Class<?>, i<?>> C() {
        return this.r;
    }

    public final boolean D() {
        return this.z;
    }

    public final boolean E() {
        return this.w;
    }

    public final boolean F() {
        return this.i;
    }

    public final boolean G() {
        return I(8);
    }

    public boolean H() {
        return this.y;
    }

    public final boolean I(int i) {
        return J(this.a, i);
    }

    public final boolean K() {
        return this.n;
    }

    public final boolean L() {
        return this.m;
    }

    public final boolean M() {
        return I(2048);
    }

    public final boolean N() {
        return j.s(this.k, this.j);
    }

    @NonNull
    public T O() {
        this.t = true;
        d0();
        return this;
    }

    @NonNull
    @CheckResult
    public T P() {
        return X(DownsampleStrategy.c, new glide.g_.a.j.m.d.i());
    }

    @NonNull
    @CheckResult
    public T Q() {
        return W(DownsampleStrategy.b, new glide.g_.a.j.m.d.j());
    }

    @NonNull
    @CheckResult
    public T R() {
        return W(DownsampleStrategy.a, new o());
    }

    @NonNull
    public final T W(@NonNull DownsampleStrategy downsampleStrategy, @NonNull i<Bitmap> iVar) {
        return c0(downsampleStrategy, iVar, false);
    }

    @NonNull
    public final T X(@NonNull DownsampleStrategy downsampleStrategy, @NonNull i<Bitmap> iVar) {
        if (this.v) {
            return (T) e().X(downsampleStrategy, iVar);
        }
        h(downsampleStrategy);
        return k0(iVar, false);
    }

    @NonNull
    @CheckResult
    public T Y(int i, int i2) {
        if (this.v) {
            return (T) e().Y(i, i2);
        }
        this.k = i;
        this.j = i2;
        this.a |= 512;
        e0();
        return this;
    }

    @NonNull
    @CheckResult
    public T Z(@DrawableRes int i) {
        if (this.v) {
            return (T) e().Z(i);
        }
        this.h = i;
        int i2 = this.a | 128;
        this.a = i2;
        this.g = null;
        this.a = i2 & (-65);
        e0();
        return this;
    }

    @NonNull
    @CheckResult
    public T a0(@NonNull Priority priority) {
        if (this.v) {
            return (T) e().a0(priority);
        }
        glide.g_.a.p.i.d(priority);
        this.f1269d = priority;
        this.a |= 8;
        e0();
        return this;
    }

    @NonNull
    @CheckResult
    public T b(@NonNull a<?> aVar) {
        if (this.v) {
            return (T) e().b(aVar);
        }
        if (J(aVar.a, 2)) {
            this.b = aVar.b;
        }
        if (J(aVar.a, faceunity.FUAITYPE_HUMAN_PROCESSOR_3D_SELFIE)) {
            this.w = aVar.w;
        }
        if (J(aVar.a, faceunity.FUAITYPE_HUMAN_PROCESSOR_SEGMENTATION)) {
            this.z = aVar.z;
        }
        if (J(aVar.a, 4)) {
            this.f1268c = aVar.f1268c;
        }
        if (J(aVar.a, 8)) {
            this.f1269d = aVar.f1269d;
        }
        if (J(aVar.a, 16)) {
            this.f1270e = aVar.f1270e;
            this.f1271f = 0;
            this.a &= -33;
        }
        if (J(aVar.a, 32)) {
            this.f1271f = aVar.f1271f;
            this.f1270e = null;
            this.a &= -17;
        }
        if (J(aVar.a, 64)) {
            this.g = aVar.g;
            this.h = 0;
            this.a &= -129;
        }
        if (J(aVar.a, 128)) {
            this.h = aVar.h;
            this.g = null;
            this.a &= -65;
        }
        if (J(aVar.a, 256)) {
            this.i = aVar.i;
        }
        if (J(aVar.a, 512)) {
            this.k = aVar.k;
            this.j = aVar.j;
        }
        if (J(aVar.a, 1024)) {
            this.l = aVar.l;
        }
        if (J(aVar.a, 4096)) {
            this.s = aVar.s;
        }
        if (J(aVar.a, 8192)) {
            this.o = aVar.o;
            this.p = 0;
            this.a &= -16385;
        }
        if (J(aVar.a, 16384)) {
            this.p = aVar.p;
            this.o = null;
            this.a &= -8193;
        }
        if (J(aVar.a, 32768)) {
            this.u = aVar.u;
        }
        if (J(aVar.a, 65536)) {
            this.n = aVar.n;
        }
        if (J(aVar.a, faceunity.FUAITYPE_HUMAN_PROCESSOR_2D_DANCE)) {
            this.m = aVar.m;
        }
        if (J(aVar.a, 2048)) {
            this.r.putAll(aVar.r);
            this.y = aVar.y;
        }
        if (J(aVar.a, faceunity.FUAITYPE_HUMAN_PROCESSOR_3D_DANCE)) {
            this.x = aVar.x;
        }
        if (!this.n) {
            this.r.clear();
            int i = this.a & (-2049);
            this.a = i;
            this.m = false;
            this.a = i & (-131073);
            this.y = true;
        }
        this.a |= aVar.a;
        this.q.d(aVar.q);
        e0();
        return this;
    }

    @NonNull
    public final T b0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull i<Bitmap> iVar) {
        return c0(downsampleStrategy, iVar, true);
    }

    @NonNull
    public T c() {
        if (this.t && !this.v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.v = true;
        O();
        return this;
    }

    @NonNull
    public final T c0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull i<Bitmap> iVar, boolean z) {
        T X;
        if (z) {
            X = l0(downsampleStrategy, iVar);
        } else {
            X = X(downsampleStrategy, iVar);
        }
        X.y = true;
        return X;
    }

    @NonNull
    @CheckResult
    public T d() {
        return l0(DownsampleStrategy.c, new glide.g_.a.j.m.d.i());
    }

    public final T d0() {
        return this;
    }

    @Override // 
    @CheckResult
    public T e() {
        try {
            T t = (T) super.clone();
            glide.g_.a.j.f fVar = new glide.g_.a.j.f();
            t.q = fVar;
            fVar.d(this.q);
            CachedHashCodeArrayMap cachedHashCodeArrayMap = new CachedHashCodeArrayMap();
            t.r = cachedHashCodeArrayMap;
            cachedHashCodeArrayMap.putAll(this.r);
            t.t = false;
            t.v = false;
            return t;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    @NonNull
    public final T e0() {
        if (!this.t) {
            d0();
            return this;
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(aVar.b, this.b) == 0 && this.f1271f == aVar.f1271f && j.c(this.f1270e, aVar.f1270e) && this.h == aVar.h && j.c(this.g, aVar.g) && this.p == aVar.p && j.c(this.o, aVar.o) && this.i == aVar.i && this.j == aVar.j && this.k == aVar.k && this.m == aVar.m && this.n == aVar.n && this.w == aVar.w && this.x == aVar.x && this.f1268c.equals(aVar.f1268c) && this.f1269d == aVar.f1269d && this.q.equals(aVar.q) && this.r.equals(aVar.r) && this.s.equals(aVar.s) && j.c(this.l, aVar.l) && j.c(this.u, aVar.u);
    }

    @NonNull
    @CheckResult
    public T f(@NonNull Class<?> cls) {
        if (this.v) {
            return (T) e().f(cls);
        }
        glide.g_.a.p.i.d(cls);
        this.s = cls;
        this.a |= 4096;
        e0();
        return this;
    }

    @NonNull
    @CheckResult
    public <Y> T f0(@NonNull glide.g_.a.j.e<Y> eVar, @NonNull Y y) {
        if (this.v) {
            return (T) e().f0(eVar, y);
        }
        glide.g_.a.p.i.d(eVar);
        glide.g_.a.p.i.d(y);
        this.q.e(eVar, y);
        e0();
        return this;
    }

    @NonNull
    @CheckResult
    public T g(@NonNull h hVar) {
        if (this.v) {
            return (T) e().g(hVar);
        }
        glide.g_.a.p.i.d(hVar);
        this.f1268c = hVar;
        this.a |= 4;
        e0();
        return this;
    }

    @NonNull
    @CheckResult
    public T g0(@NonNull glide.g_.a.j.c cVar) {
        if (this.v) {
            return (T) e().g0(cVar);
        }
        glide.g_.a.p.i.d(cVar);
        this.l = cVar;
        this.a |= 1024;
        e0();
        return this;
    }

    @NonNull
    @CheckResult
    public T h(@NonNull DownsampleStrategy downsampleStrategy) {
        glide.g_.a.j.e<Y> eVar = DownsampleStrategy.f;
        glide.g_.a.p.i.d(downsampleStrategy);
        return f0(eVar, downsampleStrategy);
    }

    @NonNull
    @CheckResult
    public T h0(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        if (this.v) {
            return (T) e().h0(f2);
        }
        if (f2 >= 0.0f && f2 <= 1.0f) {
            this.b = f2;
            this.a |= 2;
            e0();
            return this;
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    public int hashCode() {
        return j.n(this.u, j.n(this.l, j.n(this.s, j.n(this.r, j.n(this.q, j.n(this.f1269d, j.n(this.f1268c, j.o(this.x, j.o(this.w, j.o(this.n, j.o(this.m, j.m(this.k, j.m(this.j, j.o(this.i, j.n(this.o, j.m(this.p, j.n(this.g, j.m(this.h, j.n(this.f1270e, j.m(this.f1271f, j.j(this.b)))))))))))))))))))));
    }

    @NonNull
    @CheckResult
    public T i(@DrawableRes int i) {
        if (this.v) {
            return (T) e().i(i);
        }
        this.f1271f = i;
        int i2 = this.a | 32;
        this.a = i2;
        this.f1270e = null;
        this.a = i2 & (-17);
        e0();
        return this;
    }

    @NonNull
    @CheckResult
    public T i0(boolean z) {
        if (this.v) {
            return (T) e().i0(true);
        }
        this.i = !z;
        this.a |= 256;
        e0();
        return this;
    }

    @NonNull
    @CheckResult
    public T j() {
        return b0(DownsampleStrategy.a, new o());
    }

    @NonNull
    @CheckResult
    public T j0(@NonNull i<Bitmap> iVar) {
        return k0(iVar, true);
    }

    @NonNull
    @CheckResult
    public T k(@NonNull DecodeFormat decodeFormat) {
        glide.g_.a.p.i.d(decodeFormat);
        return (T) f0(k.f1225f, decodeFormat).f0(glide.g_.a.j.m.h.h.a, decodeFormat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public T k0(@NonNull i<Bitmap> iVar, boolean z) {
        if (this.v) {
            return (T) e().k0(iVar, z);
        }
        m mVar = new m(iVar, z);
        m0(Bitmap.class, iVar, z);
        m0(Drawable.class, mVar, z);
        mVar.c();
        m0(BitmapDrawable.class, mVar, z);
        m0(GifDrawable.class, new glide.g_.a.j.m.h.e(iVar), z);
        e0();
        return this;
    }

    @NonNull
    @CheckResult
    public T l(@IntRange(from = 0) long j) {
        return f0(z.f1239d, Long.valueOf(j));
    }

    @NonNull
    @CheckResult
    public final T l0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull i<Bitmap> iVar) {
        if (this.v) {
            return (T) e().l0(downsampleStrategy, iVar);
        }
        h(downsampleStrategy);
        return j0(iVar);
    }

    @NonNull
    public final h m() {
        return this.f1268c;
    }

    @NonNull
    public <Y> T m0(@NonNull Class<Y> cls, @NonNull i<Y> iVar, boolean z) {
        if (this.v) {
            return (T) e().m0(cls, iVar, z);
        }
        glide.g_.a.p.i.d(cls);
        glide.g_.a.p.i.d(iVar);
        this.r.put(cls, iVar);
        int i = this.a | 2048;
        this.a = i;
        this.n = true;
        int i2 = i | 65536;
        this.a = i2;
        this.y = false;
        if (z) {
            this.a = i2 | faceunity.FUAITYPE_HUMAN_PROCESSOR_2D_DANCE;
            this.m = true;
        }
        e0();
        return this;
    }

    public final int n() {
        return this.f1271f;
    }

    @NonNull
    @CheckResult
    public T n0(@NonNull i<Bitmap>... iVarArr) {
        if (iVarArr.length > 1) {
            return k0(new glide.g_.a.j.d(iVarArr), true);
        }
        if (iVarArr.length == 1) {
            return j0(iVarArr[0]);
        }
        e0();
        return this;
    }

    @Nullable
    public final Drawable o() {
        return this.f1270e;
    }

    @NonNull
    @CheckResult
    public T o0(boolean z) {
        if (this.v) {
            return (T) e().o0(z);
        }
        this.z = z;
        this.a |= faceunity.FUAITYPE_HUMAN_PROCESSOR_SEGMENTATION;
        e0();
        return this;
    }

    @Nullable
    public final Drawable p() {
        return this.o;
    }

    public final int q() {
        return this.p;
    }

    public final boolean r() {
        return this.x;
    }

    @NonNull
    public final glide.g_.a.j.f s() {
        return this.q;
    }

    public final int t() {
        return this.j;
    }

    public final int u() {
        return this.k;
    }

    @Nullable
    public final Drawable v() {
        return this.g;
    }

    public final int w() {
        return this.h;
    }

    @NonNull
    public final Priority x() {
        return this.f1269d;
    }

    @NonNull
    public final Class<?> y() {
        return this.s;
    }

    @NonNull
    public final glide.g_.a.j.c z() {
        return this.l;
    }
}
