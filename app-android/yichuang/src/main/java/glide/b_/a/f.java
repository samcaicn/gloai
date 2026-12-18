package glide.b_.a;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.faceunity.param.MakeupParamHelper;
import glide.b_.a.u.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: LottieDrawable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f extends Drawable implements Drawable.Callback, Animatable {
    public final Matrix a = new Matrix();
    public glide.b_.a.d b;

    /* renamed from: c, reason: collision with root package name */
    public final glide.b_.a.v.e f641c;

    /* renamed from: d, reason: collision with root package name */
    public float f642d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f643e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f644f;
    public final ArrayList<q> g;
    public final ValueAnimator.AnimatorUpdateListener h;

    @Nullable
    public ImageView.ScaleType i;

    @Nullable
    public glide.b_.a.r.b j;

    @Nullable
    public String k;

    @Nullable
    public glide.b_.a.b l;

    @Nullable
    public glide.b_.a.r.a m;

    @Nullable
    public glide.b_.a.a n;

    @Nullable
    public glide.b_.a.p o;
    public boolean p;

    @Nullable
    public glide.b_.a.s.k.b q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements q {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.U(this.a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b implements q {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f645c;

        public b(String str, String str2, boolean z) {
            this.a = str;
            this.b = str2;
            this.f645c = z;
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.V(this.a, this.b, this.f645c);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class c implements q {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public c(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.T(this.a, this.b);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class d implements q {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        public d(float f2, float f3) {
            this.a = f2;
            this.b = f3;
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.W(this.a, this.b);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class e implements q {
        public final /* synthetic */ int a;

        public e(int i) {
            this.a = i;
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.N(this.a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* renamed from: glide.b_.a.f$f, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class C0021f implements q {
        public final /* synthetic */ float a;

        public C0021f(float f2) {
            this.a = f2;
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.b0(this.a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class g implements q {
        public final /* synthetic */ glide.b_.a.s.d a;
        public final /* synthetic */ Object b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ glide.b_.a.w.c f649c;

        public g(glide.b_.a.s.d dVar, Object obj, glide.b_.a.w.c cVar) {
            this.a = dVar;
            this.b = obj;
            this.f649c = cVar;
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.c(this.a, this.b, this.f649c);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class h implements ValueAnimator.AnimatorUpdateListener {
        public h() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (glide.this.q != null) {
                glide.this.q.F(glide.this.f641c.i());
            }
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class i implements q {
        public i() {
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.H();
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class j implements q {
        public j() {
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.J();
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class k implements q {
        public final /* synthetic */ int a;

        public k(int i) {
            this.a = i;
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.X(this.a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class l implements q {
        public final /* synthetic */ float a;

        public l(float f2) {
            this.a = f2;
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.Z(this.a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class m implements q {
        public final /* synthetic */ int a;

        public m(int i) {
            this.a = i;
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.Q(this.a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class n implements q {
        public final /* synthetic */ float a;

        public n(float f2) {
            this.a = f2;
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.S(this.a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class o implements q {
        public final /* synthetic */ String a;

        public o(String str) {
            this.a = str;
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.Y(this.a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class p implements q {
        public final /* synthetic */ String a;

        public p(String str) {
            this.a = str;
        }

        @Override // glide.b_.a.f.q
        public void a(glide.b_.a.d dVar) {
            glide.this.R(this.a);
        }
    }

    /* compiled from: LottieDrawable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface q {
        void a(glide.b_.a.d dVar);
    }

    public f() {
        glide.b_.a.v.e eVar = new glide.b_.a.v.e();
        this.f641c = eVar;
        this.f642d = 1.0f;
        this.f643e = true;
        this.f644f = false;
        new HashSet();
        this.g = new ArrayList<>();
        h hVar = new h();
        this.h = hVar;
        this.r = 255;
        this.u = true;
        this.v = false;
        eVar.addUpdateListener(hVar);
    }

    public float A() {
        return this.f642d;
    }

    public float B() {
        return this.f641c.n();
    }

    @Nullable
    public glide.b_.a.p C() {
        return this.o;
    }

    @Nullable
    public Typeface D(String str, String str2) {
        glide.b_.a.r.a o2 = o();
        if (o2 != null) {
            return o2.b(str, str2);
        }
        return null;
    }

    public boolean E() {
        glide.b_.a.v.e eVar = this.f641c;
        if (eVar == null) {
            return false;
        }
        return eVar.isRunning();
    }

    public boolean F() {
        return this.t;
    }

    public void G() {
        this.g.clear();
        this.f641c.p();
    }

    @MainThread
    public void H() {
        if (this.q == null) {
            this.g.add(new i());
            return;
        }
        if (this.f643e || y() == 0) {
            this.f641c.q();
        }
        if (this.f643e) {
            return;
        }
        N((int) (B() < 0.0f ? v() : t()));
        this.f641c.h();
    }

    public List<glide.b_.a.s.d> I(glide.b_.a.s.d dVar) {
        if (this.q == null) {
            glide.b_.a.v.d.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.q.c(dVar, 0, arrayList, new glide.b_.a.s.d(new String[0]));
        return arrayList;
    }

    @MainThread
    public void J() {
        if (this.q == null) {
            this.g.add(new j());
            return;
        }
        if (this.f643e || y() == 0) {
            this.f641c.u();
        }
        if (this.f643e) {
            return;
        }
        N((int) (B() < 0.0f ? v() : t()));
        this.f641c.h();
    }

    public void K(boolean z) {
        this.t = z;
    }

    public boolean L(glide.b_.a.d dVar) {
        if (this.b == dVar) {
            return false;
        }
        this.v = false;
        f();
        this.b = dVar;
        d();
        this.f641c.w(dVar);
        b0(this.f641c.getAnimatedFraction());
        f0(this.f642d);
        k0();
        Iterator it = new ArrayList(this.g).iterator();
        while (it.hasNext()) {
            ((q) it.next()).a(dVar);
            it.remove();
        }
        this.g.clear();
        dVar.u(this.s);
        return true;
    }

    public void M(glide.b_.a.a aVar) {
        glide.b_.a.r.a aVar2 = this.m;
        if (aVar2 != null) {
            aVar2.c(aVar);
        }
    }

    public void N(int i2) {
        if (this.b == null) {
            this.g.add(new e(i2));
        } else {
            this.f641c.x(i2);
        }
    }

    public void O(glide.b_.a.b bVar) {
        this.l = bVar;
        glide.b_.a.r.b bVar2 = this.j;
        if (bVar2 != null) {
            bVar2.d(bVar);
        }
    }

    public void P(@Nullable String str) {
        this.k = str;
    }

    public void Q(int i2) {
        if (this.b == null) {
            this.g.add(new m(i2));
        } else {
            this.f641c.y(i2 + 0.99f);
        }
    }

    public void R(String str) {
        glide.b_.a.d dVar = this.b;
        if (dVar == null) {
            this.g.add(new p(str));
            return;
        }
        glide.b_.a.s.g k2 = dVar.k(str);
        if (k2 != null) {
            Q((int) (k2.b + k2.f729c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void S(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        glide.b_.a.d dVar = this.b;
        if (dVar == null) {
            this.g.add(new n(f2));
        } else {
            Q((int) glide.b_.a.v.g.j(dVar.o(), this.b.f(), f2));
        }
    }

    public void T(int i2, int i3) {
        if (this.b == null) {
            this.g.add(new c(i2, i3));
        } else {
            this.f641c.z(i2, i3 + 0.99f);
        }
    }

    public void U(String str) {
        glide.b_.a.d dVar = this.b;
        if (dVar == null) {
            this.g.add(new a(str));
            return;
        }
        glide.b_.a.s.g k2 = dVar.k(str);
        if (k2 != null) {
            int i2 = (int) k2.b;
            T(i2, ((int) k2.f729c) + i2);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public void V(String str, String str2, boolean z) {
        glide.b_.a.d dVar = this.b;
        if (dVar == null) {
            this.g.add(new b(str, str2, z));
            return;
        }
        glide.b_.a.s.g k2 = dVar.k(str);
        if (k2 != null) {
            int i2 = (int) k2.b;
            glide.b_.a.s.g k3 = this.b.k(str2);
            if (str2 != null) {
                T(i2, (int) (k3.b + (z ? 1.0f : 0.0f)));
                return;
            }
            throw new IllegalArgumentException("Cannot find marker with name " + str2 + ".");
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void W(@FloatRange(from = 0.0d, to = 1.0d) float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3) {
        glide.b_.a.d dVar = this.b;
        if (dVar == null) {
            this.g.add(new d(f2, f3));
        } else {
            T((int) glide.b_.a.v.g.j(dVar.o(), this.b.f(), f2), (int) glide.b_.a.v.g.j(this.b.o(), this.b.f(), f3));
        }
    }

    public void X(int i2) {
        if (this.b == null) {
            this.g.add(new k(i2));
        } else {
            this.f641c.A(i2);
        }
    }

    public void Y(String str) {
        glide.b_.a.d dVar = this.b;
        if (dVar == null) {
            this.g.add(new o(str));
            return;
        }
        glide.b_.a.s.g k2 = dVar.k(str);
        if (k2 != null) {
            X((int) k2.b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void Z(float f2) {
        glide.b_.a.d dVar = this.b;
        if (dVar == null) {
            this.g.add(new l(f2));
        } else {
            X((int) glide.b_.a.v.g.j(dVar.o(), this.b.f(), f2));
        }
    }

    public void a0(boolean z) {
        this.s = z;
        glide.b_.a.d dVar = this.b;
        if (dVar != null) {
            dVar.u(z);
        }
    }

    public void b0(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        if (this.b == null) {
            this.g.add(new C0021f(f2));
            return;
        }
        glide.b_.a.c.a("Drawable#setProgress");
        this.f641c.x(glide.b_.a.v.g.j(this.b.o(), this.b.f(), f2));
        glide.b_.a.c.b("Drawable#setProgress");
    }

    public <T> void c(glide.b_.a.s.d dVar, T t, glide.b_.a.w.c<T> cVar) {
        if (this.q == null) {
            this.g.add(new g(dVar, t, cVar));
            return;
        }
        boolean z = true;
        if (dVar.d() != null) {
            dVar.d().g(t, cVar);
        } else {
            List<glide.b_.a.s.d> I = I(dVar);
            for (int i2 = 0; i2 < I.size(); i2++) {
                I.get(i2).d().g(t, cVar);
            }
            z = true ^ I.isEmpty();
        }
        if (z) {
            invalidateSelf();
            if (t == glide.b_.a.k.A) {
                b0(x());
            }
        }
    }

    public void c0(int i2) {
        this.f641c.setRepeatCount(i2);
    }

    public final void d() {
        this.q = new glide.b_.a.s.k.b(this, s.a(this.b), this.b.j(), this.b);
    }

    public void d0(int i2) {
        this.f641c.setRepeatMode(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.v = false;
        glide.b_.a.c.a("Drawable#draw");
        if (this.f644f) {
            try {
                g(canvas);
            } catch (Throwable th) {
                glide.b_.a.v.d.b("Lottie crashed in draw!", th);
            }
        } else {
            g(canvas);
        }
        glide.b_.a.c.b("Drawable#draw");
    }

    public void e() {
        this.g.clear();
        this.f641c.cancel();
    }

    public void e0(boolean z) {
        this.f644f = z;
    }

    public void f() {
        if (this.f641c.isRunning()) {
            this.f641c.cancel();
        }
        this.b = null;
        this.q = null;
        this.j = null;
        this.f641c.g();
        invalidateSelf();
    }

    public void f0(float f2) {
        this.f642d = f2;
        k0();
    }

    public final void g(@NonNull Canvas canvas) {
        if (ImageView.ScaleType.FIT_XY == this.i) {
            h(canvas);
        } else {
            i(canvas);
        }
    }

    public void g0(ImageView.ScaleType scaleType) {
        this.i = scaleType;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.r;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.b == null) {
            return -1;
        }
        return (int) (r0.b().height() * A());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.b == null) {
            return -1;
        }
        return (int) (r0.b().width() * A());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final void h(Canvas canvas) {
        float f2;
        if (this.q == null) {
            return;
        }
        int i2 = -1;
        Rect bounds = getBounds();
        float width = bounds.width() / this.b.b().width();
        float height = bounds.height() / this.b.b().height();
        if (this.u) {
            float min = Math.min(width, height);
            if (min < 1.0f) {
                f2 = 1.0f / min;
                width /= f2;
                height /= f2;
            } else {
                f2 = 1.0f;
            }
            if (f2 > 1.0f) {
                i2 = canvas.save();
                float width2 = bounds.width() / 2.0f;
                float height2 = bounds.height() / 2.0f;
                float f3 = width2 * min;
                float f4 = min * height2;
                canvas.translate(width2 - f3, height2 - f4);
                canvas.scale(f2, f2, f3, f4);
            }
        }
        this.a.reset();
        this.a.preScale(width, height);
        this.q.f(canvas, this.a, this.r);
        if (i2 > 0) {
            canvas.restoreToCount(i2);
        }
    }

    public void h0(float f2) {
        this.f641c.B(f2);
    }

    public final void i(Canvas canvas) {
        float f2;
        if (this.q == null) {
            return;
        }
        float f3 = this.f642d;
        float u = u(canvas);
        if (f3 > u) {
            f2 = this.f642d / u;
        } else {
            u = f3;
            f2 = 1.0f;
        }
        int i2 = -1;
        if (f2 > 1.0f) {
            i2 = canvas.save();
            float width = this.b.b().width() / 2.0f;
            float height = this.b.b().height() / 2.0f;
            float f4 = width * u;
            float f5 = height * u;
            canvas.translate((A() * width) - f4, (A() * height) - f5);
            canvas.scale(f2, f2, f4, f5);
        }
        this.a.reset();
        this.a.preScale(u, u);
        this.q.f(canvas, this.a, this.r);
        if (i2 > 0) {
            canvas.restoreToCount(i2);
        }
    }

    public void i0(Boolean bool) {
        this.f643e = bool.booleanValue();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.v) {
            return;
        }
        this.v = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return E();
    }

    public void j(boolean z) {
        if (this.p == z) {
            return;
        }
        if (Build.VERSION.SDK_INT < 19) {
            glide.b_.a.v.d.c("Merge paths are not supported pre-Kit Kat.");
            return;
        }
        this.p = z;
        if (this.b != null) {
            d();
        }
    }

    public void j0(glide.b_.a.p pVar) {
    }

    public boolean k() {
        return this.p;
    }

    public final void k0() {
        if (this.b == null) {
            return;
        }
        float A = A();
        setBounds(0, 0, (int) (this.b.b().width() * A), (int) (this.b.b().height() * A));
    }

    @MainThread
    public void l() {
        this.g.clear();
        this.f641c.h();
    }

    public boolean l0() {
        return this.o == null && this.b.c().size() > 0;
    }

    public glide.b_.a.d m() {
        return this.b;
    }

    @Nullable
    public final Context n() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public final glide.b_.a.r.a o() {
        if (getCallback() == null) {
            return null;
        }
        if (this.m == null) {
            this.m = new glide.b_.a.r.a(getCallback(), this.n);
        }
        return this.m;
    }

    public int p() {
        return (int) this.f641c.j();
    }

    @Nullable
    public Bitmap q(String str) {
        glide.b_.a.r.b r = r();
        if (r != null) {
            return r.a(str);
        }
        return null;
    }

    public final glide.b_.a.r.b r() {
        if (getCallback() == null) {
            return null;
        }
        glide.b_.a.r.b bVar = this.j;
        if (bVar != null && !bVar.b(n())) {
            this.j = null;
        }
        if (this.j == null) {
            this.j = new glide.b_.a.r.b(getCallback(), this.k, this.l, this.b.i());
        }
        return this.j;
    }

    @Nullable
    public String s() {
        return this.k;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int i2) {
        this.r = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        glide.b_.a.v.d.c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        H();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        l();
    }

    public float t() {
        return this.f641c.l();
    }

    public final float u(@NonNull Canvas canvas) {
        return Math.min(canvas.getWidth() / this.b.b().width(), canvas.getHeight() / this.b.b().height());
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public float v() {
        return this.f641c.m();
    }

    @Nullable
    public glide.b_.a.n w() {
        glide.b_.a.d dVar = this.b;
        if (dVar != null) {
            return dVar.m();
        }
        return null;
    }

    @FloatRange(from = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_WILLOW, to = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_ONE_WORD)
    public float x() {
        return this.f641c.i();
    }

    public int y() {
        return this.f641c.getRepeatCount();
    }

    public int z() {
        return this.f641c.getRepeatMode();
    }
}
