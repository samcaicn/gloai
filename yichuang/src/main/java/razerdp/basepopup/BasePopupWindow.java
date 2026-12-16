package razerdp.basepopup;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.Objects;
import r.a.g;
import r.a.i;
import razerdp.util.log.PopupLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class BasePopupWindow implements r.a.a, PopupWindow.OnDismissListener, LifecycleObserver {

    /* renamed from: j, reason: collision with root package name */
    public static int f649j = Color.parseColor("#8f000000");
    public View a;
    public boolean b;
    public BasePopupHelper c;
    public Activity d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f650f;

    /* renamed from: g, reason: collision with root package name */
    public g f651g;

    /* renamed from: h, reason: collision with root package name */
    public View f652h;

    /* renamed from: i, reason: collision with root package name */
    public View f653i;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public enum GravityMode {
        RELATIVE_TO_ANCHOR,
        ALIGN_TO_ANCHOR_SIDE
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            BasePopupWindow.this.onDestroy();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ boolean b;

        public b(View view, boolean z) {
            this.a = view;
            this.b = z;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            BasePopupWindow.this.f650f = false;
            view.removeOnAttachStateChangeListener(this);
            BasePopupWindow.this.d0(this.a, this.b);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface c {
        boolean a(View view, View view2, boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static abstract class d implements PopupWindow.OnDismissListener {
        public boolean a() {
            return true;
        }

        public void b() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface e {
        void a();
    }

    public BasePopupWindow(Context context) {
        this(context, 0, 0);
    }

    public Animator A(int i2, int i3) {
        return z();
    }

    public boolean B(KeyEvent keyEvent) {
        return false;
    }

    public boolean C(MotionEvent motionEvent) {
        return false;
    }

    public void D(String str) {
        PopupLog.a("BasePopupWindow", str);
    }

    public boolean E() {
        if (!this.c.P()) {
            return !this.c.Q();
        }
        f();
        return true;
    }

    public void F(@NonNull Rect rect, @NonNull Rect rect2) {
    }

    public boolean G() {
        return true;
    }

    public void H(Exception exc) {
        PopupLog.b("BasePopupWindow", "onShowError: ", exc);
        D(exc.getMessage());
    }

    public void I() {
    }

    public boolean J(MotionEvent motionEvent) {
        return false;
    }

    public void K(@NonNull View view) {
    }

    public final String L() {
        return "宿主（" + String.valueOf(this.e) + "）";
    }

    public final void M(@NonNull View view, @Nullable View view2, boolean z) {
        if (this.f650f) {
            return;
        }
        this.f650f = true;
        view.addOnAttachStateChangeListener(new b(view2, z));
    }

    public BasePopupWindow N(boolean z) {
        O(z, 16);
        return this;
    }

    public BasePopupWindow O(boolean z, int i2) {
        if (z) {
            Y(i2);
        } else {
            Y(48);
        }
        return this;
    }

    public BasePopupWindow P(boolean z) {
        this.c.c(z);
        return this;
    }

    public BasePopupWindow Q(int i2) {
        this.c.p0(new ColorDrawable(i2));
        return this;
    }

    public BasePopupWindow R(int i2) {
        this.c.r0(i2);
        return this;
    }

    public BasePopupWindow S(d dVar) {
        this.c.f631k = dVar;
        return this;
    }

    public BasePopupWindow T(boolean z) {
        this.c.g(z);
        return this;
    }

    public BasePopupWindow U(boolean z) {
        this.c.g0(z);
        return this;
    }

    public BasePopupWindow V(int i2) {
        this.c.o0(i2);
        return this;
    }

    public BasePopupWindow W(int i2) {
        X(GravityMode.RELATIVE_TO_ANCHOR, i2);
        return this;
    }

    public BasePopupWindow X(GravityMode gravityMode, int i2) {
        this.c.q0(gravityMode, i2);
        return this;
    }

    @Deprecated
    public BasePopupWindow Y(int i2) {
        this.c.w0(i2);
        return this;
    }

    public BasePopupWindow Z(int i2) {
        this.c.s0(i2);
        return this;
    }

    public void a0() {
        if (d(null)) {
            this.c.B0(false);
            d0(null, false);
        }
    }

    public void b0(View view) {
        if (d(view)) {
            if (view != null) {
                this.c.B0(true);
            }
            d0(view, false);
        }
    }

    public BasePopupWindow c(LifecycleOwner lifecycleOwner) {
        if (i() instanceof LifecycleOwner) {
            i().getLifecycle().removeObserver(this);
        }
        lifecycleOwner.getLifecycle().addObserver(this);
        return this;
    }

    public void c0() {
        try {
            try {
                this.f651g.h();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } finally {
            this.c.Y();
        }
    }

    public final boolean d(View view) {
        BasePopupHelper basePopupHelper = this.c;
        c cVar = basePopupHelper.f632l;
        boolean z = true;
        if (cVar == null) {
            return true;
        }
        View view2 = this.f652h;
        if (basePopupHelper.d == null && basePopupHelper.e == null) {
            z = false;
        }
        return cVar.a(view2, view, z);
    }

    public void d0(View view, boolean z) {
        if (o() || this.f652h == null) {
            return;
        }
        if (this.b) {
            H(new IllegalAccessException("该BasePopup已经被Destroy，不可以继续show了哦~"));
            return;
        }
        View j2 = j();
        if (j2 == null) {
            H(new NullPointerException("PopupWindow需要" + L() + "的DecorView的WindowToken，请检查是否存在DecorView"));
            return;
        }
        if (j2.getWindowToken() == null) {
            H(new IllegalStateException(L() + "窗口尚未准备好，等待准备就绪后弹出"));
            M(j2, view, z);
            return;
        }
        D(L() + "窗口已经准备好，执行弹出");
        if (G()) {
            this.c.i0(view, z);
            try {
                if (o()) {
                    H(new IllegalStateException("BasePopup已经显示了"));
                    return;
                }
                this.c.d0();
                if (view != null) {
                    this.f651g.showAtLocation(view, k(), 0, 0);
                } else {
                    this.f651g.showAtLocation(j2, 0, 0, 0);
                }
                D("弹窗执行成功");
            } catch (Exception e2) {
                e2.printStackTrace();
                H(e2);
            }
        }
    }

    public View e(int i2) {
        return this.c.H(i(), i2);
    }

    public void f() {
        g(true);
    }

    public void g(boolean z) {
        if (!o() || this.f652h == null) {
            return;
        }
        this.c.f(z);
    }

    public void h(MotionEvent motionEvent) {
        if (this.c.Q()) {
            i f2 = this.f651g.f();
            if (f2 == null) {
                View view = this.a;
                if (view != null) {
                    view.getRootView().dispatchTouchEvent(motionEvent);
                    return;
                } else {
                    this.d.getWindow().getDecorView().getRootView().dispatchTouchEvent(motionEvent);
                    return;
                }
            }
            f2.d(motionEvent);
        }
    }

    public Activity i() {
        return this.d;
    }

    @Nullable
    public final View j() {
        View k2 = BasePopupHelper.k(this.e);
        this.a = k2;
        return k2;
    }

    public int k() {
        return this.c.C();
    }

    public PopupWindow l() {
        return this.f651g;
    }

    public Animation m(float f2, float f3, int i2) {
        return r.c.d.a(f2, f3, i2);
    }

    public void n(int i2, int i3) {
        View b2 = b();
        this.f652h = b2;
        this.c.m0(b2);
        View r2 = r();
        this.f653i = r2;
        if (r2 == null) {
            this.f653i = this.f652h;
        }
        Z(i2);
        R(i3);
        g gVar = new g(new g.a(i(), this.c));
        this.f651g = gVar;
        gVar.setContentView(this.f652h);
        this.f651g.setOnDismissListener(this);
        V(0);
        this.c.h0(this.f652h, i2, i3);
        View view = this.f652h;
        if (view != null) {
            K(view);
        }
    }

    public boolean o() {
        g gVar = this.f651g;
        if (gVar == null) {
            return false;
        }
        return gVar.isShowing();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.b = true;
        D("onDestroy");
        this.c.l();
        g gVar = this.f651g;
        if (gVar != null) {
            gVar.a(true);
        }
        BasePopupHelper basePopupHelper = this.c;
        if (basePopupHelper != null) {
            basePopupHelper.e(true);
        }
        this.e = null;
        this.a = null;
        this.f651g = null;
        this.f653i = null;
        this.f652h = null;
        this.d = null;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar = this.c.f631k;
        if (dVar != null) {
            dVar.onDismiss();
        }
    }

    public final void p(Activity activity) {
        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new a());
    }

    public boolean q() {
        if (!this.c.M()) {
            return false;
        }
        f();
        return true;
    }

    public View r() {
        return null;
    }

    public void s(Object obj, int i2, int i3) {
    }

    public Animation t() {
        return null;
    }

    public Animation u(int i2, int i3) {
        return t();
    }

    public Animator v() {
        return null;
    }

    public Animator w(int i2, int i3) {
        return v();
    }

    public Animation x() {
        return null;
    }

    public Animation y(int i2, int i3) {
        return x();
    }

    public Animator z() {
        return null;
    }

    public BasePopupWindow(Context context, int i2, int i3) {
        this(context, i2, i3, 0);
    }

    public BasePopupWindow(Object obj, int i2, int i3, int i4) {
        this.e = obj;
        Activity i5 = BasePopupHelper.i(obj);
        Objects.requireNonNull(i5, "无法从context处获得Activity，请确保您的Context是否为Activity");
        if (i5 instanceof LifecycleOwner) {
            c((LifecycleOwner) i5);
        } else {
            p(i5);
        }
        s(obj, i2, i3);
        this.d = i5;
        this.c = new BasePopupHelper(this);
        n(i2, i3);
    }
}
