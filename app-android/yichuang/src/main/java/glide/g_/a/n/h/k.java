package glide.g_.a.n.h;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ViewTarget.java */
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class k<T extends View, Z> extends glide.g_.a.n.h.a<Z> {
    public static int g = R.id.glide_custom_view_target_tag;
    public final T b;

    /* renamed from: c, reason: collision with root package name */
    public final a f1284c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    public View.OnAttachStateChangeListener f1285d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1286e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1287f;

    /* compiled from: ViewTarget.java */
    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class a {

        /* renamed from: e, reason: collision with root package name */
        @Nullable
        @VisibleForTesting
        public static Integer f1288e;
        public final View a;
        public final List<i> b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        public boolean f1289c;

        /* renamed from: d, reason: collision with root package name */
        @Nullable
        public ViewTreeObserverOnPreDrawListenerC0063a f1290d;

        /* compiled from: ViewTarget.java */
        /* renamed from: glide.g_.a.n.h.k$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public static final class ViewTreeObserverOnPreDrawListenerC0063a implements ViewTreeObserver.OnPreDrawListener {
            public final WeakReference<a> a;

            public ViewTreeObserverOnPreDrawListenerC0063a(@NonNull a aVar) {
                this.a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        public a(@NonNull View view) {
            this.a = view;
        }

        public static int c(@NonNull Context context) {
            if (f1288e == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                glide.g_.a.p.i.d(windowManager);
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f1288e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f1288e.intValue();
        }

        public void a() {
            if (this.b.isEmpty()) {
                return;
            }
            int g = g();
            int f2 = f();
            if (i(g, f2)) {
                j(g, f2);
                b();
            }
        }

        public void b() {
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f1290d);
            }
            this.f1290d = null;
            this.b.clear();
        }

        public void d(@NonNull i iVar) {
            int g = g();
            int f2 = f();
            if (i(g, f2)) {
                iVar.e(g, f2);
                return;
            }
            if (!this.b.contains(iVar)) {
                this.b.add(iVar);
            }
            if (this.f1290d == null) {
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0063a viewTreeObserverOnPreDrawListenerC0063a = new ViewTreeObserverOnPreDrawListenerC0063a(this);
                this.f1290d = viewTreeObserverOnPreDrawListenerC0063a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0063a);
            }
        }

        public final int e(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f1289c && this.a.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.a.getContext());
        }

        public final int f() {
            int paddingTop = this.a.getPaddingTop() + this.a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return e(this.a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        public final int g() {
            int paddingLeft = this.a.getPaddingLeft() + this.a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return e(this.a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        public final boolean h(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        public final boolean i(int i, int i2) {
            return h(i) && h(i2);
        }

        public final void j(int i, int i2) {
            Iterator it = new ArrayList(this.b).iterator();
            while (it.hasNext()) {
                ((i) it.next()).e(i, i2);
            }
        }

        public void k(@NonNull i iVar) {
            this.b.remove(iVar);
        }
    }

    public k(@NonNull T t) {
        glide.g_.a.p.i.d(t);
        this.b = t;
        this.f1284c = new a(t);
    }

    @Override // glide.g_.a.n.h.j
    @CallSuper
    public void a(@NonNull i iVar) {
        this.f1284c.k(iVar);
    }

    @Override // glide.g_.a.n.h.a, glide.g_.a.n.h.j
    public void c(@Nullable glide.g_.a.n.c cVar) {
        k(cVar);
    }

    @Override // glide.g_.a.n.h.a, glide.g_.a.n.h.j
    @CallSuper
    public void e(@Nullable Drawable drawable) {
        super.e(drawable);
        i();
    }

    @Override // glide.g_.a.n.h.a, glide.g_.a.n.h.j
    @CallSuper
    public void f(@Nullable Drawable drawable) {
        super.f(drawable);
        this.f1284c.b();
        if (this.f1286e) {
            return;
        }
        j();
    }

    @Override // glide.g_.a.n.h.j
    @CallSuper
    public void g(@NonNull i iVar) {
        this.f1284c.d(iVar);
    }

    @Override // glide.g_.a.n.h.a, glide.g_.a.n.h.j
    @Nullable
    public glide.g_.a.n.c getRequest() {
        Object h = h();
        if (h == null) {
            return null;
        }
        if (h instanceof glide.g_.a.n.c) {
            return (glide.g_.a.n.c) h;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Nullable
    public final Object h() {
        return this.b.getTag(g);
    }

    public final void i() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f1285d;
        if (onAttachStateChangeListener == null || this.f1287f) {
            return;
        }
        this.b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f1287f = true;
    }

    public final void j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f1285d;
        if (onAttachStateChangeListener == null || !this.f1287f) {
            return;
        }
        this.b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f1287f = false;
    }

    public final void k(@Nullable Object obj) {
        this.b.setTag(g, obj);
    }

    public String toString() {
        return "Target for: " + this.b;
    }
}
