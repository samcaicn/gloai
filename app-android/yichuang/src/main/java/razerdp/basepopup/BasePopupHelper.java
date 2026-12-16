package razerdp.basepopup;

import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.Map;
import java.util.WeakHashMap;
import jxl.biff.BaseCompoundFile;
import r.a.b;
import r.a.g;
import r.c.a;
import razerdp.basepopup.BasePopupWindow;
import razerdp.library.R;
import razerdp.util.log.PopupLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class BasePopupHelper implements a.b {
    public static final int M = R.id.base_popup_content_root;
    public static int N;
    public int A;
    public ViewGroup.MarginLayoutParams B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public d H;
    public c I;
    public e J;
    public View K;
    public Runnable L;
    public BasePopupWindow a;
    public WeakHashMap<Object, b.a> b;
    public int c;
    public Animation d;
    public Animator e;

    /* renamed from: f, reason: collision with root package name */
    public Animation f626f;

    /* renamed from: g, reason: collision with root package name */
    public Animator f627g;

    /* renamed from: h, reason: collision with root package name */
    public long f628h;

    /* renamed from: i, reason: collision with root package name */
    public long f629i;

    /* renamed from: j, reason: collision with root package name */
    public int f630j;

    /* renamed from: k, reason: collision with root package name */
    public BasePopupWindow.d f631k;

    /* renamed from: l, reason: collision with root package name */
    public BasePopupWindow.c f632l;

    /* renamed from: m, reason: collision with root package name */
    public BasePopupWindow.e f633m;

    /* renamed from: n, reason: collision with root package name */
    public BasePopupWindow.GravityMode f634n;

    /* renamed from: o, reason: collision with root package name */
    public int f635o;

    /* renamed from: p, reason: collision with root package name */
    public int f636p;

    /* renamed from: q, reason: collision with root package name */
    public int f637q;

    /* renamed from: r, reason: collision with root package name */
    public int f638r;

    /* renamed from: s, reason: collision with root package name */
    public int f639s;

    /* renamed from: t, reason: collision with root package name */
    public Rect f640t;
    public r.b.c u;
    public Drawable v;
    public int w;
    public View x;
    public EditText y;
    public a.b z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public enum ShowMode {
        RELATIVE_TO_ANCHOR,
        SCREEN,
        POSITION
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            BasePopupHelper basePopupHelper = BasePopupHelper.this;
            basePopupHelper.z0(basePopupHelper.a.f653i.getWidth(), BasePopupHelper.this.a.f653i.getHeight());
            BasePopupHelper.this.a.f653i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePopupHelper basePopupHelper = BasePopupHelper.this;
            basePopupHelper.c &= -134217729;
            BasePopupWindow basePopupWindow = basePopupHelper.a;
            if (basePopupWindow != null) {
                basePopupWindow.c0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class c implements ViewTreeObserver.OnGlobalLayoutListener {
        public Rect a = new Rect();
        public Rect b = new Rect();
        public boolean c;
        public int d;
        public boolean e;

        public c() {
        }

        public void a() {
            if (this.e) {
                return;
            }
            try {
                r.c.b.h(BasePopupHelper.this.a.i().getWindow().getDecorView(), this);
                this.e = true;
            } catch (Exception e) {
                PopupLog.c(e);
            }
        }

        public void b() {
            try {
                this.e = false;
                this.a.setEmpty();
                this.b.setEmpty();
                this.c = false;
                this.d = 0;
                r.c.b.i(BasePopupHelper.this.a.i().getWindow().getDecorView(), this);
            } catch (Exception e) {
                PopupLog.c(e);
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                View decorView = BasePopupHelper.this.a.i().getWindow().getDecorView();
                View findViewById = decorView.findViewById(android.R.id.content);
                decorView.getWindowVisibleDisplayFrame(this.a);
                int height = findViewById == null ? decorView.getHeight() : findViewById.getHeight();
                Rect rect = this.b;
                Rect rect2 = this.a;
                rect.set(rect2.left, rect2.bottom, rect2.right, height);
                boolean z = this.b.height() > (height >> 2) && r.c.a.b();
                if (z == this.c && this.b.height() == this.d) {
                    return;
                }
                this.c = z;
                this.d = this.b.height();
                BasePopupHelper.this.a(this.b, z);
            } catch (Exception e) {
                PopupLog.c(e);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class d {
        public View a;
        public boolean b;

        public d(View view, boolean z) {
            this.a = view;
            this.b = z;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class e implements ViewTreeObserver.OnPreDrawListener {
        public View a;
        public boolean b;
        public float c;
        public float d;
        public int e;

        /* renamed from: f, reason: collision with root package name */
        public int f642f;

        /* renamed from: g, reason: collision with root package name */
        public int f643g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f644h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f645i;

        /* renamed from: j, reason: collision with root package name */
        public Rect f646j = new Rect();

        /* renamed from: k, reason: collision with root package name */
        public Rect f647k = new Rect();

        public e(View view) {
            this.a = view;
        }

        public void b() {
            View view = this.a;
            if (view == null || this.b) {
                return;
            }
            view.getGlobalVisibleRect(this.f646j);
            e();
            this.a.getViewTreeObserver().addOnPreDrawListener(this);
            this.b = true;
        }

        public void c() {
            View view = this.a;
            if (view == null || !this.b) {
                return;
            }
            try {
                view.getViewTreeObserver().removeOnPreDrawListener(this);
            } catch (Exception unused) {
            }
            this.b = false;
        }

        public final boolean d(View view, boolean z, boolean z2) {
            if (z && !z2) {
                if (BasePopupHelper.this.a.o()) {
                    BasePopupHelper.this.f(false);
                    return true;
                }
            } else if (!z && z2 && !BasePopupHelper.this.a.o()) {
                BasePopupHelper.this.a.d0(view, false);
                return true;
            }
            return false;
        }

        public void e() {
            View view = this.a;
            if (view == null) {
                return;
            }
            float x = view.getX();
            float y = this.a.getY();
            int width = this.a.getWidth();
            int height = this.a.getHeight();
            int visibility = this.a.getVisibility();
            boolean isShown = this.a.isShown();
            boolean z = !(x == this.c && y == this.d && width == this.e && height == this.f642f && visibility == this.f643g) && this.b;
            this.f645i = z;
            if (!z) {
                this.a.getGlobalVisibleRect(this.f647k);
                if (!this.f647k.equals(this.f646j)) {
                    this.f646j.set(this.f647k);
                    if (!d(this.a, this.f644h, isShown)) {
                        this.f645i = true;
                    }
                }
            }
            this.c = x;
            this.d = y;
            this.e = width;
            this.f642f = height;
            this.f643g = visibility;
            this.f644h = isShown;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (this.a == null) {
                return true;
            }
            e();
            if (this.f645i) {
                BasePopupHelper.this.A0(this.a, false);
            }
            return true;
        }
    }

    public BasePopupHelper(BasePopupWindow basePopupWindow) {
        ShowMode showMode = ShowMode.SCREEN;
        this.c = 458845;
        this.f634n = BasePopupWindow.GravityMode.RELATIVE_TO_ANCHOR;
        this.f635o = 0;
        this.f638r = 0;
        this.f639s = 0;
        this.v = new ColorDrawable(BasePopupWindow.f649j);
        this.w = 48;
        this.A = 16;
        new Point();
        this.L = new b();
        this.f640t = new Rect();
        this.a = basePopupWindow;
        this.b = new WeakHashMap<>();
    }

    @Nullable
    public static Activity i(Object obj) {
        return j(obj, true);
    }

    @Nullable
    public static Activity j(Object obj, boolean z) {
        Activity b2;
        if (obj instanceof Context) {
            b2 = r.c.c.b((Context) obj);
        } else if (obj instanceof Fragment) {
            b2 = ((Fragment) obj).getActivity();
        } else {
            b2 = obj instanceof Dialog ? r.c.c.b(((Dialog) obj).getContext()) : null;
        }
        return (b2 == null && z) ? r.a.c.d().e() : b2;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004f  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.View k(java.lang.Object r2) {
        /*
            boolean r0 = r2 instanceof android.app.Dialog
            r1 = 0
            if (r0 == 0) goto Le
            android.app.Dialog r2 = (android.app.Dialog) r2
            android.view.Window r2 = r2.getWindow()
        Lb:
            r0 = r2
            r2 = r1
            goto L4c
        Le:
            boolean r0 = r2 instanceof androidx.fragment.app.DialogFragment
            if (r0 == 0) goto L28
            androidx.fragment.app.DialogFragment r2 = (androidx.fragment.app.DialogFragment) r2
            android.app.Dialog r0 = r2.getDialog()
            if (r0 != 0) goto L1f
            android.view.View r2 = r2.getView()
            goto L32
        L1f:
            android.app.Dialog r2 = r2.getDialog()
            android.view.Window r2 = r2.getWindow()
            goto Lb
        L28:
            boolean r0 = r2 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L34
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            android.view.View r2 = r2.getView()
        L32:
            r0 = r1
            goto L4c
        L34:
            boolean r0 = r2 instanceof android.content.Context
            if (r0 == 0) goto L4a
            android.content.Context r2 = (android.content.Context) r2
            android.app.Activity r2 = r.c.c.b(r2)
            if (r2 != 0) goto L42
            r2 = r1
            goto L32
        L42:
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r2 = r2.findViewById(r0)
            goto L32
        L4a:
            r2 = r1
            r0 = r2
        L4c:
            if (r2 == 0) goto L4f
            return r2
        L4f:
            if (r0 != 0) goto L52
            goto L56
        L52:
            android.view.View r1 = r0.getDecorView()
        L56:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: razerdp.basepopup.BasePopupHelper.k(java.lang.Object):android.view.View");
    }

    public int A() {
        return this.f637q;
    }

    public void A0(View view, boolean z) {
        if (!this.a.o() || this.a.f652h == null) {
            return;
        }
        i0(view, z);
        this.a.f651g.update();
    }

    public Drawable B() {
        return this.v;
    }

    public BasePopupHelper B0(boolean z) {
        n0(256, z);
        return this;
    }

    public int C() {
        return this.f635o;
    }

    public Animation D(int i2, int i3) {
        if (this.d == null) {
            Animation y = this.a.y(i2, i3);
            this.d = y;
            if (y != null) {
                this.f628h = r.c.c.c(y, 0L);
                x0(this.u);
            }
        }
        return this.d;
    }

    public Animator E(int i2, int i3) {
        if (this.e == null) {
            Animator A = this.a.A(i2, i3);
            this.e = A;
            if (A != null) {
                this.f628h = r.c.c.d(A, 0L);
                x0(this.u);
            }
        }
        return this.e;
    }

    public int F() {
        return N;
    }

    public int G() {
        return this.A;
    }

    public View H(Context context, int i2) {
        try {
            View inflate = LayoutInflater.from(context).inflate(i2, (ViewGroup) new FrameLayout(context), false);
            ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
            if (layoutParams != null) {
                d(layoutParams);
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    this.B = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
                } else {
                    this.B = new ViewGroup.MarginLayoutParams(layoutParams);
                }
                int i3 = this.f638r;
                if (i3 != 0) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = this.B;
                    if (marginLayoutParams.width != i3) {
                        marginLayoutParams.width = i3;
                    }
                }
                int i4 = this.f639s;
                if (i4 != 0) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = this.B;
                    if (marginLayoutParams2.height != i4) {
                        marginLayoutParams2.height = i4;
                    }
                }
            }
            return inflate;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public boolean I() {
        return (this.c & 1024) != 0;
    }

    public boolean J() {
        r.b.c cVar = this.u;
        return cVar != null && cVar.g();
    }

    public boolean K() {
        return (this.c & BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE) != 0;
    }

    public boolean L() {
        return (this.c & BaseCompoundFile.BIG_BLOCK_SIZE) != 0;
    }

    public boolean M() {
        return (this.c & 4) != 0;
    }

    public boolean N() {
        return (this.c & 16) != 0;
    }

    public boolean O() {
        return (this.c & 2048) != 0;
    }

    public boolean P() {
        return (this.c & 1) != 0;
    }

    public boolean Q() {
        return (this.c & 2) != 0;
    }

    public boolean R() {
        return (this.c & 8) != 0;
    }

    public boolean S() {
        return (this.c & 64) != 0;
    }

    public boolean T() {
        return (this.c & 256) != 0;
    }

    public void U(Object obj, b.a aVar) {
        this.b.put(obj, aVar);
    }

    public void V() {
        BasePopupWindow basePopupWindow = this.a;
        if (basePopupWindow != null) {
            basePopupWindow.I();
        }
        BasePopupWindow.e eVar = this.f633m;
        if (eVar != null) {
            eVar.a();
        }
    }

    public void W(int i2, int i3) {
        PopupLog.h("onAutoLocationChange", Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public boolean X() {
        return this.a.q();
    }

    public void Y() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 21 || i2 == 22) {
            int i3 = N - 1;
            N = i3;
            N = Math.max(0, i3);
        }
        if (L()) {
            r.c.a.a(this.a.i());
        }
        c cVar = this.I;
        if (cVar != null) {
            cVar.b();
        }
        e eVar = this.J;
        if (eVar != null) {
            eVar.c();
        }
    }

    public boolean Z(KeyEvent keyEvent) {
        return this.a.B(keyEvent);
    }

    @Override // r.c.a.b
    public void a(Rect rect, boolean z) {
        a.b bVar = this.z;
        if (bVar != null) {
            bVar.a(rect, z);
        }
    }

    public boolean a0(MotionEvent motionEvent) {
        return this.a.C(motionEvent);
    }

    public final void b() {
        g gVar;
        BasePopupWindow basePopupWindow = this.a;
        if (basePopupWindow == null || (gVar = basePopupWindow.f651g) == null) {
            return;
        }
        gVar.setSoftInputMode(L() ? 16 : 1);
        this.a.f651g.setSoftInputMode(this.A);
        this.a.f651g.setAnimationStyle(this.f630j);
    }

    public boolean b0() {
        return this.a.E();
    }

    public BasePopupHelper c(boolean z) {
        n0(4, z);
        return this;
    }

    public void c0(@NonNull Rect rect, @NonNull Rect rect2) {
        BasePopupWindow basePopupWindow = this.a;
        if (basePopupWindow != null) {
            basePopupWindow.F(rect, rect2);
        }
    }

    public void d(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return;
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            q0(this.f634n, ((LinearLayout.LayoutParams) layoutParams).gravity);
        } else if (layoutParams instanceof FrameLayout.LayoutParams) {
            q0(this.f634n, ((FrameLayout.LayoutParams) layoutParams).gravity);
        }
    }

    public void d0() {
        j0();
        if ((this.c & 67108864) != 0) {
            return;
        }
        if (this.d != null && this.e != null) {
            z0(this.a.f653i.getWidth(), this.a.f653i.getHeight());
        } else {
            this.a.f653i.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 21 || i2 == 22) {
            N++;
        }
    }

    public void e(boolean z) {
        View view;
        BasePopupWindow basePopupWindow = this.a;
        if (basePopupWindow != null && (view = basePopupWindow.f653i) != null) {
            view.removeCallbacks(this.L);
        }
        WeakHashMap<Object, b.a> weakHashMap = this.b;
        if (weakHashMap != null) {
            weakHashMap.clear();
        }
        Animation animation = this.d;
        if (animation != null) {
            animation.cancel();
            this.d.setAnimationListener(null);
        }
        Animation animation2 = this.f626f;
        if (animation2 != null) {
            animation2.cancel();
            this.f626f.setAnimationListener(null);
        }
        Animator animator = this.e;
        if (animator != null) {
            animator.cancel();
            this.e.removeAllListeners();
        }
        Animator animator2 = this.f627g;
        if (animator2 != null) {
            animator2.cancel();
            this.f627g.removeAllListeners();
        }
        r.b.c cVar = this.u;
        if (cVar != null) {
            cVar.a();
        }
        d dVar = this.H;
        if (dVar != null) {
            dVar.a = null;
        }
        c cVar2 = this.I;
        if (cVar2 != null) {
            cVar2.b();
        }
        e eVar = this.J;
        if (eVar != null) {
            eVar.c();
        }
        this.L = null;
        this.d = null;
        this.f626f = null;
        this.e = null;
        this.f627g = null;
        this.b = null;
        this.a = null;
        this.f633m = null;
        this.f631k = null;
        this.f632l = null;
        this.u = null;
        this.v = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.H = null;
        this.J = null;
        this.K = null;
        this.I = null;
    }

    public boolean e0(MotionEvent motionEvent) {
        return this.a.J(motionEvent);
    }

    public void f(boolean z) {
        if (this.a != null) {
            BasePopupWindow.d dVar = this.f631k;
            if ((dVar == null || dVar.a()) && this.a.f653i != null) {
                if (!z || (this.c & 134217728) == 0) {
                    Message a2 = r.a.b.a(2);
                    if (z) {
                        y0(this.a.f653i.getWidth(), this.a.f653i.getHeight());
                        a2.arg1 = 1;
                        this.a.f653i.removeCallbacks(this.L);
                        this.a.f653i.postDelayed(this.L, Math.max(this.f629i, 0L));
                    } else {
                        a2.arg1 = 0;
                        this.a.c0();
                    }
                    l0(a2);
                }
            }
        }
    }

    public void f0() {
        d dVar = this.H;
        if (dVar != null) {
            View view = dVar.a;
            if (view == null) {
                view = null;
            }
            i0(view, dVar.b);
        }
    }

    public BasePopupHelper g(boolean z) {
        n0(1, z);
        return this;
    }

    public BasePopupHelper g0(boolean z) {
        n0(2, z);
        return this;
    }

    public void h(MotionEvent motionEvent) {
        BasePopupWindow basePopupWindow = this.a;
        if (basePopupWindow != null) {
            basePopupWindow.h(motionEvent);
        }
    }

    public void h0(View view, int i2, int i3) {
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(Math.max(i2, 0), i2 == -2 ? 0 : Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(Math.max(i2, i3), i3 != -2 ? Pow2.MAX_POW2 : 0));
            u0(view.getMeasuredWidth());
            t0(view.getMeasuredHeight());
            view.setFocusableInTouchMode(true);
        }
    }

    public void i0(View view, boolean z) {
        d dVar = this.H;
        if (dVar == null) {
            this.H = new d(view, z);
        } else {
            dVar.a = view;
            dVar.b = z;
        }
        if (z) {
            v0(ShowMode.POSITION);
        } else {
            v0(view == null ? ShowMode.SCREEN : ShowMode.RELATIVE_TO_ANCHOR);
        }
        n(view);
        b();
    }

    public final void j0() {
        if (this.I == null) {
            this.I = new c();
        }
        this.I.a();
        View view = this.K;
        if (view != null) {
            if (this.J == null) {
                this.J = new e(view);
            }
            if (this.J.b) {
                return;
            }
            this.J.b();
        }
    }

    public void k0(Object obj) {
        this.b.remove(obj);
    }

    public void l() {
        Animation animation = this.f626f;
        if (animation != null) {
            animation.cancel();
        }
        Animator animator = this.f627g;
        if (animator != null) {
            animator.cancel();
        }
        BasePopupWindow basePopupWindow = this.a;
        if (basePopupWindow != null) {
            r.c.a.a(basePopupWindow.i());
        }
        Runnable runnable = this.L;
        if (runnable != null) {
            runnable.run();
        }
    }

    public void l0(Message message) {
        if (message != null && message.what >= 0) {
            for (Map.Entry<Object, b.a> entry : this.b.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().a(message);
                }
            }
        }
    }

    public int m() {
        if (I() && this.w == 0) {
            this.w = 48;
        }
        return this.w;
    }

    public BasePopupHelper m0(View view) {
        if (view == null) {
            return this;
        }
        if (view.getId() == -1) {
            view.setId(M);
        }
        view.getId();
        return this;
    }

    public BasePopupHelper n(View view) {
        if (view == null) {
            return this;
        }
        view.getGlobalVisibleRect(this.f640t);
        return this;
    }

    public void n0(int i2, boolean z) {
        if (!z) {
            this.c = (~i2) & this.c;
            return;
        }
        int i3 = this.c | i2;
        this.c = i3;
        if (i2 == 128) {
            this.c = i3 | 256;
        }
    }

    public Rect o() {
        return this.f640t;
    }

    public BasePopupHelper o0(int i2) {
        this.f630j = i2;
        return this;
    }

    public View p() {
        return this.x;
    }

    public BasePopupHelper p0(Drawable drawable) {
        this.v = drawable;
        return this;
    }

    public r.b.c q() {
        return this.u;
    }

    public BasePopupHelper q0(BasePopupWindow.GravityMode gravityMode, int i2) {
        if (i2 == this.f635o && this.f634n == gravityMode) {
            return this;
        }
        this.f634n = gravityMode;
        this.f635o = i2;
        return this;
    }

    public Animation r(int i2, int i3) {
        if (this.f626f == null) {
            Animation u = this.a.u(i2, i3);
            this.f626f = u;
            if (u != null) {
                this.f629i = r.c.c.c(u, 0L);
                x0(this.u);
            }
        }
        return this.f626f;
    }

    public BasePopupHelper r0(int i2) {
        if (i2 != 0) {
            u().height = i2;
        }
        return this;
    }

    public Animator s(int i2, int i3) {
        if (this.f627g == null) {
            Animator w = this.a.w(i2, i3);
            this.f627g = w;
            if (w != null) {
                this.f629i = r.c.c.d(w, 0L);
                x0(this.u);
            }
        }
        return this.f627g;
    }

    public BasePopupHelper s0(int i2) {
        if (i2 != 0) {
            u().width = i2;
        }
        return this;
    }

    public BasePopupWindow.GravityMode t() {
        return this.f634n;
    }

    public BasePopupHelper t0(int i2) {
        return this;
    }

    public ViewGroup.MarginLayoutParams u() {
        if (this.B == null) {
            int i2 = this.f638r;
            if (i2 == 0) {
                i2 = -1;
            }
            int i3 = this.f639s;
            if (i3 == 0) {
                i3 = -2;
            }
            this.B = new ViewGroup.MarginLayoutParams(i2, i3);
        }
        return this.B;
    }

    public BasePopupHelper u0(int i2) {
        return this;
    }

    public int v() {
        return this.D;
    }

    public BasePopupHelper v0(ShowMode showMode) {
        return this;
    }

    public int w() {
        return this.C;
    }

    public BasePopupHelper w0(int i2) {
        this.A = i2;
        return this;
    }

    public int x() {
        return this.F;
    }

    public void x0(r.b.c cVar) {
        this.u = cVar;
        if (cVar != null) {
            if (cVar.b() <= 0) {
                long j2 = this.f628h;
                if (j2 > 0) {
                    cVar.j(j2);
                }
            }
            if (cVar.c() <= 0) {
                long j3 = this.f629i;
                if (j3 > 0) {
                    cVar.k(j3);
                }
            }
        }
    }

    public int y() {
        return this.E;
    }

    public void y0(int i2, int i3) {
        if (r(i2, i3) == null) {
            s(i2, i3);
        }
        Animation animation = this.f626f;
        if (animation != null) {
            animation.cancel();
            this.a.f653i.startAnimation(this.f626f);
            BasePopupWindow.d dVar = this.f631k;
            if (dVar != null) {
                dVar.b();
            }
            n0(134217728, true);
            return;
        }
        Animator animator = this.f627g;
        if (animator != null) {
            animator.cancel();
            this.f627g.start();
            BasePopupWindow.d dVar2 = this.f631k;
            if (dVar2 != null) {
                dVar2.b();
            }
            n0(134217728, true);
        }
    }

    public int z() {
        return this.f636p;
    }

    public void z0(int i2, int i3) {
        if (D(i2, i3) == null) {
            E(i2, i3);
        }
        Animation animation = this.d;
        if (animation != null) {
            animation.cancel();
            this.a.f653i.startAnimation(this.d);
            return;
        }
        Animator animator = this.e;
        if (animator != null) {
            animator.cancel();
            this.e.start();
        }
    }
}
