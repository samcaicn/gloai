package glide.n_.a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.ColorUtils;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.R;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ImmersionBar.java */
@TargetApi(19)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class g implements h {
    public Activity a;
    public Fragment b;
    public android.app.Fragment c;
    public Dialog d;
    public Window e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f341f;
    public ViewGroup g;
    public g h;
    public boolean i;
    public boolean j;
    public boolean k;
    public glide.n_.a.b l;
    public glide.n_.a.a m;
    public int n;
    public int o;
    public int p;
    public f q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public int x;
    public int y;

    /* compiled from: ImmersionBar.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a implements Runnable {
        public final /* synthetic */ ViewGroup.LayoutParams a;
        public final /* synthetic */ View b;
        public final /* synthetic */ int c;
        public final /* synthetic */ Integer d;

        public a(ViewGroup.LayoutParams layoutParams, View view, int i, Integer num) {
            this.a = layoutParams;
            this.b = view;
            this.c = i;
            this.d = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.height = (this.b.getHeight() + this.c) - this.d.intValue();
            View view = this.b;
            view.setPadding(view.getPaddingLeft(), (this.b.getPaddingTop() + this.c) - this.d.intValue(), this.b.getPaddingRight(), this.b.getPaddingBottom());
            this.b.setLayoutParams(this.a);
        }
    }

    /* compiled from: ImmersionBar.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BarHide.values().length];
            a = iArr;
            try {
                iArr[BarHide.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BarHide.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BarHide.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[BarHide.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public g(Activity activity) {
        this.i = false;
        this.j = false;
        this.k = false;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = null;
        new HashMap();
        this.r = 0;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.a = activity;
        E(activity.getWindow());
    }

    public g(DialogFragment dialogFragment) {
        this.i = false;
        this.j = false;
        this.k = false;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = null;
        new HashMap();
        this.r = 0;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.k = true;
        this.j = true;
        this.a = dialogFragment.getActivity();
        this.c = dialogFragment;
        this.d = dialogFragment.getDialog();
        e();
        E(this.d.getWindow());
    }

    public g(android.app.Fragment fragment) {
        this.i = false;
        this.j = false;
        this.k = false;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = null;
        new HashMap();
        this.r = 0;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.i = true;
        this.a = fragment.getActivity();
        this.c = fragment;
        e();
        E(this.a.getWindow());
    }

    public g(androidx.fragment.app.DialogFragment dialogFragment) {
        this.i = false;
        this.j = false;
        this.k = false;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = null;
        new HashMap();
        this.r = 0;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.k = true;
        this.j = true;
        this.a = dialogFragment.getActivity();
        this.b = dialogFragment;
        this.d = dialogFragment.getDialog();
        e();
        E(this.d.getWindow());
    }

    public g(Fragment fragment) {
        this.i = false;
        this.j = false;
        this.k = false;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = null;
        new HashMap();
        this.r = 0;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.i = true;
        this.a = fragment.getActivity();
        this.b = fragment;
        e();
        E(this.a.getWindow());
    }

    public static boolean H() {
        return l.m() || Build.VERSION.SDK_INT >= 26;
    }

    public static boolean I() {
        return l.m() || l.k() || Build.VERSION.SDK_INT >= 23;
    }

    public static void V(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT < 19 || activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = R.id.immersion_fits_layout_overlap;
                Integer num = (Integer) view.getTag(i2);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i) {
                    view.setTag(i2, Integer.valueOf(i));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, 0);
                    }
                    layoutParams.height = i;
                    view.setLayoutParams(layoutParams);
                }
            }
        }
    }

    public static void W(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT < 19 || activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = R.id.immersion_fits_layout_overlap;
                Integer num = (Integer) view.getTag(i2);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i) {
                    view.setTag(i2, Integer.valueOf(i));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, -2);
                    }
                    int i3 = layoutParams.height;
                    if (i3 == -2 || i3 == -1) {
                        view.post(new a(layoutParams, view, i, num));
                    } else {
                        layoutParams.height = i3 + (i - num.intValue());
                        view.setPadding(view.getPaddingLeft(), (view.getPaddingTop() + i) - num.intValue(), view.getPaddingRight(), view.getPaddingBottom());
                        view.setLayoutParams(layoutParams);
                    }
                }
            }
        }
    }

    public static void X(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT < 19 || activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = R.id.immersion_fits_layout_overlap;
                Integer num = (Integer) view.getTag(i2);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i) {
                    view.setTag(i2, Integer.valueOf(i));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, (marginLayoutParams.topMargin + i) - num.intValue(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    view.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public static boolean d(View view) {
        if (view == null) {
            return false;
        }
        if (view.getFitsSystemWindows()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (((childAt instanceof DrawerLayout) && d(childAt)) || childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static g e0(@NonNull Activity activity) {
        return w().b(activity);
    }

    public static p w() {
        return p.e();
    }

    @TargetApi(14)
    public static int x(@NonNull Activity activity) {
        return new glide.n_.a.a(activity).i();
    }

    public final int A(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            int i2 = b.a[this.l.j.ordinal()];
            if (i2 == 1) {
                i |= 518;
            } else if (i2 == 2) {
                i |= 1028;
            } else if (i2 == 3) {
                i |= 514;
            } else if (i2 == 4) {
                i |= 0;
            }
        }
        return i | 4096;
    }

    public void B() {
        if (Build.VERSION.SDK_INT < 19 || !this.l.H) {
            return;
        }
        d0();
        Q();
        i();
        f();
        b0();
        this.s = true;
    }

    @RequiresApi(api = 21)
    public final int C(int i) {
        if (!this.s) {
            this.l.c = this.e.getNavigationBarColor();
        }
        int i2 = i | 1024;
        glide.n_.a.b bVar = this.l;
        if (bVar.h && bVar.E) {
            i2 |= 512;
        }
        this.e.clearFlags(67108864);
        if (this.m.k()) {
            this.e.clearFlags(134217728);
        }
        this.e.addFlags(Integer.MIN_VALUE);
        glide.n_.a.b bVar2 = this.l;
        if (bVar2.q) {
            this.e.setStatusBarColor(ColorUtils.blendARGB(bVar2.a, bVar2.r, bVar2.d));
        } else {
            this.e.setStatusBarColor(ColorUtils.blendARGB(bVar2.a, 0, bVar2.d));
        }
        glide.n_.a.b bVar3 = this.l;
        if (bVar3.E) {
            this.e.setNavigationBarColor(ColorUtils.blendARGB(bVar3.b, bVar3.s, bVar3.f339f));
        } else {
            this.e.setNavigationBarColor(bVar3.c);
        }
        return i2;
    }

    public final void D() {
        this.e.addFlags(67108864);
        Z();
        if (this.m.k() || l.i()) {
            glide.n_.a.b bVar = this.l;
            if (bVar.E && bVar.F) {
                this.e.addFlags(134217728);
            } else {
                this.e.clearFlags(134217728);
            }
            if (this.n == 0) {
                this.n = this.m.d();
            }
            if (this.o == 0) {
                this.o = this.m.f();
            }
            Y();
        }
    }

    public final void E(Window window) {
        this.e = window;
        this.l = new glide.n_.a.b();
        ViewGroup viewGroup = (ViewGroup) this.e.getDecorView();
        this.f341f = viewGroup;
        this.g = (ViewGroup) viewGroup.findViewById(android.R.id.content);
    }

    public boolean F() {
        return this.s;
    }

    public boolean G() {
        return this.j;
    }

    public g J(boolean z) {
        K(z, this.l.D);
        return this;
    }

    public g K(boolean z, int i) {
        glide.n_.a.b bVar = this.l;
        bVar.C = z;
        bVar.D = i;
        this.u = z;
        return this;
    }

    public g L(boolean z, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.l.l = z;
        if (!z || H()) {
            glide.n_.a.b bVar = this.l;
            bVar.f339f = bVar.g;
        } else {
            this.l.f339f = f2;
        }
        return this;
    }

    public void M(Configuration configuration) {
        if (!l.i() && Build.VERSION.SDK_INT != 19) {
            i();
        } else if (this.s && !this.i && this.l.F) {
            B();
        } else {
            i();
        }
    }

    public void N() {
        g gVar;
        c();
        if (this.k && (gVar = this.h) != null) {
            glide.n_.a.b bVar = gVar.l;
            bVar.C = gVar.u;
            if (bVar.j != BarHide.FLAG_SHOW_BAR) {
                gVar.Q();
            }
        }
        this.s = false;
    }

    public void O() {
        if (this.i || !this.s || this.l == null) {
            return;
        }
        if (l.i() && this.l.G) {
            B();
        } else if (this.l.j != BarHide.FLAG_SHOW_BAR) {
            Q();
        }
    }

    public final void P() {
        c0();
        m();
        if (this.i || !l.i()) {
            return;
        }
        l();
    }

    public void Q() {
        int i = 256;
        if (Build.VERSION.SDK_INT < 21 || l.i()) {
            D();
        } else {
            h();
            i = R(U(C(256)));
        }
        this.f341f.setSystemUiVisibility(A(i));
        T();
        if (this.l.J != null) {
            j.a().b(this.a.getApplication());
        }
    }

    public final int R(int i) {
        return (Build.VERSION.SDK_INT < 26 || !this.l.l) ? i : i | 16;
    }

    public final void S(int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            viewGroup.setPadding(i, i2, i3, i4);
        }
        this.v = i;
        this.w = i2;
        this.x = i3;
        this.y = i4;
    }

    public final void T() {
        if (l.m()) {
            q.c(this.e, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.l.k);
            glide.n_.a.b bVar = this.l;
            if (bVar.E) {
                q.c(this.e, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", bVar.l);
            }
        }
        if (l.k()) {
            glide.n_.a.b bVar2 = this.l;
            int i = bVar2.z;
            if (i != 0) {
                q.e(this.a, i);
            } else {
                q.f(this.a, bVar2.k);
            }
        }
    }

    public final int U(int i) {
        return (Build.VERSION.SDK_INT < 23 || !this.l.k) ? i : i | 8192;
    }

    public final void Y() {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup viewGroup = this.f341f;
        int i = d.b;
        View findViewById = viewGroup.findViewById(i);
        if (findViewById == null) {
            findViewById = new View(this.a);
            findViewById.setId(i);
            this.f341f.addView(findViewById);
        }
        if (this.m.l()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.m.d());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.m.f(), -1);
            layoutParams.gravity = 8388613;
        }
        findViewById.setLayoutParams(layoutParams);
        glide.n_.a.b bVar = this.l;
        findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.b, bVar.s, bVar.f339f));
        glide.n_.a.b bVar2 = this.l;
        if (bVar2.E && bVar2.F && !bVar2.i) {
            findViewById.setVisibility(0);
        } else {
            findViewById.setVisibility(8);
        }
    }

    public final void Z() {
        ViewGroup viewGroup = this.f341f;
        int i = d.a_;
        View findViewById = viewGroup.findViewById(i);
        if (findViewById == null) {
            findViewById = new View(this.a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.m.i());
            layoutParams.gravity = 48;
            findViewById.setLayoutParams(layoutParams);
            findViewById.setVisibility(0);
            findViewById.setId(i);
            this.f341f.addView(findViewById);
        }
        glide.n_.a.b bVar = this.l;
        if (bVar.q) {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.a, bVar.r, bVar.d));
        } else {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.a, 0, bVar.d));
        }
    }

    @Override // glide.n_.a.o
    public void a(boolean z) {
        View findViewById = this.f341f.findViewById(d.b);
        if (findViewById != null) {
            this.m = new glide.n_.a.a(this.a);
            int paddingBottom = this.g.getPaddingBottom();
            int paddingRight = this.g.getPaddingRight();
            if (z) {
                findViewById.setVisibility(0);
                if (!d(this.f341f.findViewById(android.R.id.content))) {
                    if (this.n == 0) {
                        this.n = this.m.d();
                    }
                    if (this.o == 0) {
                        this.o = this.m.f();
                    }
                    if (!this.l.i) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
                        if (this.m.l()) {
                            layoutParams.gravity = 80;
                            paddingBottom = this.n;
                            layoutParams.height = paddingBottom;
                            if (this.l.h) {
                                paddingBottom = 0;
                            }
                            paddingRight = 0;
                        } else {
                            layoutParams.gravity = 8388613;
                            int i = this.o;
                            layoutParams.width = i;
                            if (this.l.h) {
                                i = 0;
                            }
                            paddingRight = i;
                            paddingBottom = 0;
                        }
                        findViewById.setLayoutParams(layoutParams);
                    }
                    S(0, this.g.getPaddingTop(), paddingRight, paddingBottom);
                }
            } else {
                findViewById.setVisibility(8);
            }
            paddingBottom = 0;
            paddingRight = 0;
            S(0, this.g.getPaddingTop(), paddingRight, paddingBottom);
        }
    }

    public g a0(boolean z, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.l.k = z;
        if (!z || I()) {
            glide.n_.a.b bVar = this.l;
            bVar.z = bVar.A;
            bVar.d = bVar.e;
        } else {
            this.l.d = f2;
        }
        return this;
    }

    public final void b() {
        int i;
        int i2;
        glide.n_.a.b bVar = this.l;
        if (bVar.m && (i2 = bVar.a) != 0) {
            a0(i2 > -4539718, bVar.o);
        }
        glide.n_.a.b bVar2 = this.l;
        if (!bVar2.n || (i = bVar2.b) == 0) {
            return;
        }
        L(i > -4539718, bVar2.p);
    }

    public final void b0() {
        if (this.l.t.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.l.t.entrySet()) {
                View key = entry.getKey();
                Map<Integer, Integer> value = entry.getValue();
                Integer valueOf = Integer.valueOf(this.l.a);
                Integer valueOf2 = Integer.valueOf(this.l.r);
                for (Map.Entry<Integer, Integer> entry2 : value.entrySet()) {
                    Integer key2 = entry2.getKey();
                    valueOf2 = entry2.getValue();
                    valueOf = key2;
                }
                if (key != null) {
                    if (Math.abs(this.l.u - 0.0f) == 0.0f) {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.l.d));
                    } else {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.l.u));
                    }
                }
            }
        }
    }

    public final void c() {
        if (this.a != null) {
            f fVar = this.q;
            if (fVar != null) {
                fVar.a();
                this.q = null;
            }
            e.b().d(this);
            j.a().c(this.l.J);
        }
    }

    public final void c0() {
        glide.n_.a.a aVar = new glide.n_.a.a(this.a);
        this.m = aVar;
        if (!this.s || this.t) {
            this.p = aVar.a();
        }
    }

    public final void d0() {
        b();
        if (Build.VERSION.SDK_INT >= 19) {
            c0();
            g gVar = this.h;
            if (gVar != null) {
                if (this.i) {
                    gVar.l = this.l;
                }
                if (this.k && gVar.u) {
                    gVar.l.C = false;
                }
            }
        }
    }

    public final void e() {
        if (this.h == null) {
            this.h = e0(this.a);
        }
        g gVar = this.h;
        if (gVar == null || gVar.s) {
            return;
        }
        gVar.B();
    }

    public final void f() {
        if (Build.VERSION.SDK_INT >= 19) {
            if (!this.i) {
                if (this.l.C) {
                    if (this.q == null) {
                        this.q = new f(this);
                    }
                    this.q.c(this.l.D);
                    return;
                } else {
                    f fVar = this.q;
                    if (fVar != null) {
                        fVar.b();
                        return;
                    }
                    return;
                }
            }
            g gVar = this.h;
            if (gVar != null) {
                if (gVar.l.C) {
                    if (gVar.q == null) {
                        gVar.q = new f(gVar);
                    }
                    g gVar2 = this.h;
                    gVar2.q.c(gVar2.l.D);
                    return;
                }
                f fVar2 = gVar.q;
                if (fVar2 != null) {
                    fVar2.b();
                }
            }
        }
    }

    public final void g() {
        int x = this.l.y ? x(this.a) : 0;
        int i = this.r;
        if (i == 1) {
            W(this.a, x, this.l.w);
        } else if (i == 2) {
            X(this.a, x, this.l.w);
        } else {
            if (i != 3) {
                return;
            }
            V(this.a, x, this.l.x);
        }
    }

    public final void h() {
        if (Build.VERSION.SDK_INT < 28 || this.s) {
            return;
        }
        WindowManager.LayoutParams attributes = this.e.getAttributes();
        attributes.layoutInDisplayCutoutMode = 1;
        this.e.setAttributes(attributes);
    }

    public final void i() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            if (i < 21 || l.i()) {
                k();
            } else {
                j();
            }
            g();
        }
    }

    public final void j() {
        c0();
        if (d(this.f341f.findViewById(android.R.id.content))) {
            S(0, 0, 0, 0);
            return;
        }
        int i = (this.l.v && this.r == 4) ? this.m.i() : 0;
        if (this.l.B) {
            i = this.m.i() + this.p;
        }
        S(0, i, 0, 0);
    }

    public final void k() {
        if (this.l.B) {
            this.t = true;
            this.g.post(this);
        } else {
            this.t = false;
            P();
        }
    }

    public final void l() {
        View findViewById = this.f341f.findViewById(d.b);
        glide.n_.a.b bVar = this.l;
        if (!bVar.E || !bVar.F) {
            e.b().d(this);
            findViewById.setVisibility(8);
        } else if (findViewById != null) {
            e.b().a(this);
            e.b().c(this.a.getApplication());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m() {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.f341f
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            boolean r0 = d(r0)
            r1 = 0
            if (r0 == 0) goto L14
            r5.S(r1, r1, r1, r1)
            return
        L14:
            glide.n_.a.b r0 = r5.l
            boolean r0 = r0.v
            if (r0 == 0) goto L26
            int r0 = r5.r
            r2 = 4
            if (r0 != r2) goto L26
            glide.n_.a.a r0 = r5.m
            int r0 = r0.i()
            goto L27
        L26:
            r0 = 0
        L27:
            glide.n_.a.b r2 = r5.l
            boolean r2 = r2.B
            if (r2 == 0) goto L36
            glide.n_.a.a r0 = r5.m
            int r0 = r0.i()
            int r2 = r5.p
            int r0 = r0 + r2
        L36:
            glide.n_.a.a r2 = r5.m
            boolean r2 = r2.k()
            if (r2 == 0) goto L86
            glide.n_.a.b r2 = r5.l
            boolean r3 = r2.E
            if (r3 == 0) goto L86
            boolean r3 = r2.F
            if (r3 == 0) goto L86
            boolean r2 = r2.h
            if (r2 != 0) goto L64
            glide.n_.a.a r2 = r5.m
            boolean r2 = r2.l()
            if (r2 == 0) goto L5d
            glide.n_.a.a r2 = r5.m
            int r2 = r2.d()
            r3 = r2
            r2 = 0
            goto L66
        L5d:
            glide.n_.a.a r2 = r5.m
            int r2 = r2.f()
            goto L65
        L64:
            r2 = 0
        L65:
            r3 = 0
        L66:
            glide.n_.a.b r4 = r5.l
            boolean r4 = r4.i
            if (r4 == 0) goto L77
            glide.n_.a.a r4 = r5.m
            boolean r4 = r4.l()
            if (r4 == 0) goto L75
            goto L87
        L75:
            r2 = 0
            goto L88
        L77:
            glide.n_.a.a r4 = r5.m
            boolean r4 = r4.l()
            if (r4 != 0) goto L88
            glide.n_.a.a r2 = r5.m
            int r2 = r2.f()
            goto L88
        L86:
            r2 = 0
        L87:
            r3 = 0
        L88:
            r5.S(r1, r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.n_.a.g.m():void");
    }

    public int n() {
        return this.p;
    }

    public Activity o() {
        return this.a;
    }

    public glide.n_.a.a p() {
        if (this.m == null) {
            this.m = new glide.n_.a.a(this.a);
        }
        return this.m;
    }

    public glide.n_.a.b q() {
        return this.l;
    }

    public android.app.Fragment r() {
        return this.c;
    }

    @Override // java.lang.Runnable
    public void run() {
        P();
    }

    public int s() {
        return this.y;
    }

    public int t() {
        return this.v;
    }

    public int u() {
        return this.x;
    }

    public int v() {
        return this.w;
    }

    public Fragment y() {
        return this.b;
    }

    public Window z() {
        return this.e;
    }
}
