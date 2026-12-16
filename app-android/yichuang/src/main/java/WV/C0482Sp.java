package WV;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AndroidRuntimeException;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentState;
import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.android_webview.devui.MainActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Sp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0482Sp {
    public final C2013up a;
    public final C0508Tp b;
    public final AbstractComponentCallbacksC1117gp c;
    public boolean d = false;
    public int e = -1;

    public C0482Sp(C2013up c2013up, C0508Tp c0508Tp, AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        this.a = c2013up;
        this.b = c0508Tp;
        this.c = abstractComponentCallbacksC1117gp;
    }

    public final void a() {
        Bundle bundle;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        Bundle bundle2 = abstractComponentCallbacksC1117gp.b;
        if (bundle2 != null) {
            bundle2.getBundle("savedInstanceState");
        }
        abstractComponentCallbacksC1117gp.v.L();
        abstractComponentCallbacksC1117gp.a = 3;
        abstractComponentCallbacksC1117gp.F = false;
        abstractComponentCallbacksC1117gp.r();
        if (abstractComponentCallbacksC1117gp.F) {
            if (abstractComponentCallbacksC1117gp.H != null) {
                Bundle bundle3 = abstractComponentCallbacksC1117gp.b;
                if (bundle3 != null) {
                    bundle = bundle3.getBundle("savedInstanceState");
                } else {
                    bundle = null;
                }
                SparseArray<Parcelable> sparseArray = abstractComponentCallbacksC1117gp.c;
                if (sparseArray != null) {
                    abstractComponentCallbacksC1117gp.H.restoreHierarchyState(sparseArray);
                    abstractComponentCallbacksC1117gp.c = null;
                }
                abstractComponentCallbacksC1117gp.F = false;
                abstractComponentCallbacksC1117gp.H(bundle);
                if (abstractComponentCallbacksC1117gp.F) {
                    if (abstractComponentCallbacksC1117gp.H != null) {
                        abstractComponentCallbacksC1117gp.R.e(EnumC0413Py.ON_CREATE);
                    }
                } else {
                    throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC1117gp + " did not call through to super.onViewStateRestored()");
                }
            }
            abstractComponentCallbacksC1117gp.b = null;
            C0301Lp c0301Lp = abstractComponentCallbacksC1117gp.v;
            c0301Lp.H = false;
            c0301Lp.I = false;
            c0301Lp.O.g = false;
            c0301Lp.t(4);
            this.a.a(abstractComponentCallbacksC1117gp, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC1117gp + " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp;
        View view;
        View view2;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2;
        int i = -1;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp3 = this.c;
        View view3 = abstractComponentCallbacksC1117gp3.G;
        while (true) {
            abstractComponentCallbacksC1117gp = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(WJ.g0);
            if (tag instanceof AbstractComponentCallbacksC1117gp) {
                abstractComponentCallbacksC1117gp2 = (AbstractComponentCallbacksC1117gp) tag;
            } else {
                abstractComponentCallbacksC1117gp2 = null;
            }
            if (abstractComponentCallbacksC1117gp2 != null) {
                abstractComponentCallbacksC1117gp = abstractComponentCallbacksC1117gp2;
                break;
            }
            Object parent = view3.getParent();
            if (parent instanceof View) {
                view3 = (View) parent;
            } else {
                view3 = null;
            }
        }
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp4 = abstractComponentCallbacksC1117gp3.w;
        if (abstractComponentCallbacksC1117gp != null && !abstractComponentCallbacksC1117gp.equals(abstractComponentCallbacksC1117gp4)) {
            int i2 = abstractComponentCallbacksC1117gp3.y;
            C0560Vp c0560Vp = AbstractC0586Wp.a;
            new RuntimeException("Attempting to nest fragment " + abstractComponentCallbacksC1117gp3 + " within the view of parent fragment " + abstractComponentCallbacksC1117gp + " via container with ID " + i2 + " without using parent's childFragmentManager");
            AbstractC0586Wp.a(abstractComponentCallbacksC1117gp3).getClass();
        }
        C0508Tp c0508Tp = this.b;
        c0508Tp.getClass();
        ViewGroup viewGroup = abstractComponentCallbacksC1117gp3.G;
        if (viewGroup != null) {
            ArrayList arrayList = c0508Tp.a;
            int indexOf = arrayList.indexOf(abstractComponentCallbacksC1117gp3);
            int i3 = indexOf - 1;
            while (true) {
                if (i3 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp5 = (AbstractComponentCallbacksC1117gp) arrayList.get(indexOf);
                        if (abstractComponentCallbacksC1117gp5.G == viewGroup && (view = abstractComponentCallbacksC1117gp5.H) != null) {
                            i = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp6 = (AbstractComponentCallbacksC1117gp) arrayList.get(i3);
                    if (abstractComponentCallbacksC1117gp6.G == viewGroup && (view2 = abstractComponentCallbacksC1117gp6.H) != null) {
                        i = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i3--;
                }
            }
        }
        abstractComponentCallbacksC1117gp3.G.addView(abstractComponentCallbacksC1117gp3.H, i);
    }

    public final void c() {
        C0482Sp c0482Sp;
        Bundle bundle;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = abstractComponentCallbacksC1117gp.g;
        C0508Tp c0508Tp = this.b;
        if (abstractComponentCallbacksC1117gp2 != null) {
            c0482Sp = (C0482Sp) c0508Tp.b.get(abstractComponentCallbacksC1117gp2.e);
            if (c0482Sp != null) {
                abstractComponentCallbacksC1117gp.h = abstractComponentCallbacksC1117gp.g.e;
                abstractComponentCallbacksC1117gp.g = null;
            } else {
                throw new IllegalStateException("Fragment " + abstractComponentCallbacksC1117gp + " declared target fragment " + abstractComponentCallbacksC1117gp.g + " that does not belong to this FragmentManager!");
            }
        } else {
            String str = abstractComponentCallbacksC1117gp.h;
            if (str != null) {
                c0482Sp = (C0482Sp) c0508Tp.b.get(str);
                if (c0482Sp == null) {
                    throw new IllegalStateException("Fragment " + abstractComponentCallbacksC1117gp + " declared target fragment " + abstractComponentCallbacksC1117gp.h + " that does not belong to this FragmentManager!");
                }
            } else {
                c0482Sp = null;
            }
        }
        if (c0482Sp != null) {
            c0482Sp.k();
        }
        C0301Lp c0301Lp = abstractComponentCallbacksC1117gp.t;
        abstractComponentCallbacksC1117gp.u = c0301Lp.w;
        abstractComponentCallbacksC1117gp.w = c0301Lp.y;
        C2013up c2013up = this.a;
        c2013up.g(abstractComponentCallbacksC1117gp, false);
        ArrayList arrayList = abstractComponentCallbacksC1117gp.U;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp3 = ((C0858cp) obj).a;
            abstractComponentCallbacksC1117gp3.T.a();
            RM.b(abstractComponentCallbacksC1117gp3);
            Bundle bundle2 = abstractComponentCallbacksC1117gp3.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("registryState");
            } else {
                bundle = null;
            }
            abstractComponentCallbacksC1117gp3.T.b(bundle);
        }
        arrayList.clear();
        abstractComponentCallbacksC1117gp.v.b(abstractComponentCallbacksC1117gp.u, abstractComponentCallbacksC1117gp.e(), abstractComponentCallbacksC1117gp);
        abstractComponentCallbacksC1117gp.a = 0;
        abstractComponentCallbacksC1117gp.F = false;
        abstractComponentCallbacksC1117gp.t(abstractComponentCallbacksC1117gp.u.b);
        if (abstractComponentCallbacksC1117gp.F) {
            Iterator it = abstractComponentCallbacksC1117gp.t.p.iterator();
            while (it.hasNext()) {
                ((InterfaceC0404Pp) it.next()).a();
            }
            C0301Lp c0301Lp2 = abstractComponentCallbacksC1117gp.v;
            c0301Lp2.H = false;
            c0301Lp2.I = false;
            c0301Lp2.O.g = false;
            c0301Lp2.t(0);
            c2013up.b(abstractComponentCallbacksC1117gp, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC1117gp + " did not call through to super.onAttach()");
    }

    public final int d() {
        C0852cj c0852cj;
        int i;
        int i2;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        if (abstractComponentCallbacksC1117gp.t == null) {
            return abstractComponentCallbacksC1117gp.a;
        }
        int i3 = this.e;
        int ordinal = abstractComponentCallbacksC1117gp.P.ordinal();
        int i4 = 0;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        i3 = Math.min(i3, -1);
                    }
                } else {
                    i3 = Math.min(i3, 5);
                }
            } else {
                i3 = Math.min(i3, 1);
            }
        } else {
            i3 = Math.min(i3, 0);
        }
        if (abstractComponentCallbacksC1117gp.n) {
            if (abstractComponentCallbacksC1117gp.o) {
                i3 = Math.max(this.e, 2);
                View view = abstractComponentCallbacksC1117gp.H;
                if (view != null && view.getParent() == null) {
                    i3 = Math.min(i3, 2);
                }
            } else {
                i3 = this.e < 4 ? Math.min(i3, abstractComponentCallbacksC1117gp.a) : Math.min(i3, 1);
            }
        }
        if (abstractComponentCallbacksC1117gp.p && abstractComponentCallbacksC1117gp.G == null) {
            i3 = Math.min(i3, 4);
        }
        if (!abstractComponentCallbacksC1117gp.k) {
            i3 = Math.min(i3, 1);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC1117gp.G;
        if (viewGroup != null) {
            abstractComponentCallbacksC1117gp.k().F();
            Object tag = viewGroup.getTag(WJ.j1);
            if (tag instanceof C0852cj) {
                c0852cj = (C0852cj) tag;
            } else {
                c0852cj = new C0852cj(viewGroup);
                viewGroup.setTag(WJ.j1, c0852cj);
            }
            c0852cj.getClass();
            C2180xQ f = c0852cj.f(abstractComponentCallbacksC1117gp);
            if (f != null) {
                i = f.b;
            } else {
                i = 0;
            }
            C2180xQ g = c0852cj.g(abstractComponentCallbacksC1117gp);
            if (g != null) {
                i4 = g.b;
            }
            if (i == 0) {
                i2 = -1;
            } else {
                i2 = AbstractC2308zQ.a[AbstractC2244yQ.c(i)];
            }
            if (i2 != -1 && i2 != 1) {
                i4 = i;
            }
        }
        if (i4 == 2) {
            i3 = Math.min(i3, 6);
        } else if (i4 == 3) {
            i3 = Math.max(i3, 3);
        } else if (abstractComponentCallbacksC1117gp.l) {
            if (abstractComponentCallbacksC1117gp.p()) {
                i3 = Math.min(i3, 1);
            } else {
                i3 = Math.min(i3, -1);
            }
        }
        if (abstractComponentCallbacksC1117gp.I && abstractComponentCallbacksC1117gp.a < 5) {
            i3 = Math.min(i3, 4);
        }
        if (abstractComponentCallbacksC1117gp.m) {
            return Math.max(i3, 3);
        }
        return i3;
    }

    public final void e() {
        Bundle bundle;
        Bundle bundle2;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        Bundle bundle3 = abstractComponentCallbacksC1117gp.b;
        if (bundle3 != null) {
            bundle = bundle3.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!abstractComponentCallbacksC1117gp.N) {
            C2013up c2013up = this.a;
            c2013up.h(abstractComponentCallbacksC1117gp, false);
            abstractComponentCallbacksC1117gp.v.L();
            abstractComponentCallbacksC1117gp.a = 1;
            abstractComponentCallbacksC1117gp.F = false;
            abstractComponentCallbacksC1117gp.Q.a(new C0987ep(abstractComponentCallbacksC1117gp));
            abstractComponentCallbacksC1117gp.u(bundle);
            abstractComponentCallbacksC1117gp.N = true;
            if (abstractComponentCallbacksC1117gp.F) {
                abstractComponentCallbacksC1117gp.Q.d(EnumC0413Py.ON_CREATE);
                c2013up.c(abstractComponentCallbacksC1117gp, false);
                return;
            } else {
                throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC1117gp + " did not call through to super.onCreate()");
            }
        }
        abstractComponentCallbacksC1117gp.a = 1;
        Bundle bundle4 = abstractComponentCallbacksC1117gp.b;
        if (bundle4 != null && (bundle2 = bundle4.getBundle("childFragmentManager")) != null) {
            abstractComponentCallbacksC1117gp.v.Q(bundle2);
            C0301Lp c0301Lp = abstractComponentCallbacksC1117gp.v;
            c0301Lp.H = false;
            c0301Lp.I = false;
            c0301Lp.O.g = false;
            c0301Lp.t(1);
        }
    }

    public final void f() {
        Bundle bundle;
        String str;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        if (abstractComponentCallbacksC1117gp.n) {
            return;
        }
        Bundle bundle2 = abstractComponentCallbacksC1117gp.b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater z = abstractComponentCallbacksC1117gp.z(bundle);
        abstractComponentCallbacksC1117gp.M = z;
        ViewGroup viewGroup2 = abstractComponentCallbacksC1117gp.G;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = abstractComponentCallbacksC1117gp.y;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) abstractComponentCallbacksC1117gp.t.x.e(i);
                    if (viewGroup == null) {
                        if (!abstractComponentCallbacksC1117gp.q && !abstractComponentCallbacksC1117gp.p) {
                            try {
                                str = abstractComponentCallbacksC1117gp.J().getResources().getResourceName(abstractComponentCallbacksC1117gp.y);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(abstractComponentCallbacksC1117gp.y) + " (" + str + ") for fragment " + abstractComponentCallbacksC1117gp);
                        }
                    } else if (!(viewGroup instanceof C1694pp)) {
                        C0560Vp c0560Vp = AbstractC0586Wp.a;
                        new RuntimeException("Attempting to add fragment " + abstractComponentCallbacksC1117gp + " to container " + viewGroup + " which is not a FragmentContainerView");
                        AbstractC0586Wp.a(abstractComponentCallbacksC1117gp).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + abstractComponentCallbacksC1117gp + " for a container view with no id");
                }
            }
        }
        abstractComponentCallbacksC1117gp.G = viewGroup;
        abstractComponentCallbacksC1117gp.I(z, viewGroup, bundle);
        View view = abstractComponentCallbacksC1117gp.H;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            abstractComponentCallbacksC1117gp.H.setTag(WJ.g0, abstractComponentCallbacksC1117gp);
            if (viewGroup != null) {
                b();
            }
            if (abstractComponentCallbacksC1117gp.A) {
                abstractComponentCallbacksC1117gp.H.setVisibility(8);
            }
            if (abstractComponentCallbacksC1117gp.H.isAttachedToWindow()) {
                View view2 = abstractComponentCallbacksC1117gp.H;
                ViewTreeObserverOnGlobalLayoutListenerC2188xY viewTreeObserverOnGlobalLayoutListenerC2188xY = AY.a;
                view2.requestApplyInsets();
            } else {
                View view3 = abstractComponentCallbacksC1117gp.H;
                view3.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0456Rp(view3));
            }
            Bundle bundle3 = abstractComponentCallbacksC1117gp.b;
            if (bundle3 != null) {
                bundle3.getBundle("savedInstanceState");
            }
            abstractComponentCallbacksC1117gp.G(abstractComponentCallbacksC1117gp.H);
            abstractComponentCallbacksC1117gp.v.t(2);
            this.a.m(abstractComponentCallbacksC1117gp, abstractComponentCallbacksC1117gp.H, false);
            int visibility = abstractComponentCallbacksC1117gp.H.getVisibility();
            abstractComponentCallbacksC1117gp.f().j = abstractComponentCallbacksC1117gp.H.getAlpha();
            if (abstractComponentCallbacksC1117gp.G != null && visibility == 0) {
                View findFocus = abstractComponentCallbacksC1117gp.H.findFocus();
                if (findFocus != null) {
                    abstractComponentCallbacksC1117gp.f().k = findFocus;
                }
                abstractComponentCallbacksC1117gp.H.setAlpha(0.0f);
            }
        }
        abstractComponentCallbacksC1117gp.a = 2;
    }

    public final void g() {
        boolean z;
        boolean z2;
        AbstractComponentCallbacksC1117gp b;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        boolean z3 = true;
        int i = 0;
        if (abstractComponentCallbacksC1117gp.l && !abstractComponentCallbacksC1117gp.p()) {
            z = true;
        } else {
            z = false;
        }
        C0508Tp c0508Tp = this.b;
        if (z) {
            c0508Tp.i(abstractComponentCallbacksC1117gp.e, null);
        }
        if (!z) {
            C0378Op c0378Op = c0508Tp.d;
            if (c0378Op.b.containsKey(abstractComponentCallbacksC1117gp.e) && c0378Op.e) {
                z2 = c0378Op.f;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = abstractComponentCallbacksC1117gp.h;
                if (str != null && (b = c0508Tp.b(str)) != null && b.C) {
                    abstractComponentCallbacksC1117gp.g = b;
                }
                abstractComponentCallbacksC1117gp.a = 0;
                return;
            }
        }
        C1374kp c1374kp = abstractComponentCallbacksC1117gp.u;
        if (c1374kp != null) {
            z3 = c0508Tp.d.f;
        } else {
            MainActivity mainActivity = c1374kp.b;
            if (mainActivity != null) {
                z3 = true ^ mainActivity.isChangingConfigurations();
            }
        }
        if (z || z3) {
            C0378Op c0378Op2 = c0508Tp.d;
            c0378Op2.getClass();
            c0378Op2.c(abstractComponentCallbacksC1117gp.e, false);
        }
        abstractComponentCallbacksC1117gp.v.k();
        abstractComponentCallbacksC1117gp.Q.d(EnumC0413Py.ON_DESTROY);
        abstractComponentCallbacksC1117gp.a = 0;
        abstractComponentCallbacksC1117gp.F = false;
        abstractComponentCallbacksC1117gp.N = false;
        abstractComponentCallbacksC1117gp.F = true;
        if (abstractComponentCallbacksC1117gp.F) {
            this.a.d(abstractComponentCallbacksC1117gp, false);
            ArrayList d = c0508Tp.d();
            int size = d.size();
            while (i < size) {
                Object obj = d.get(i);
                i++;
                C0482Sp c0482Sp = (C0482Sp) obj;
                if (c0482Sp != null) {
                    String str2 = abstractComponentCallbacksC1117gp.e;
                    AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = c0482Sp.c;
                    if (str2.equals(abstractComponentCallbacksC1117gp2.h)) {
                        abstractComponentCallbacksC1117gp2.g = abstractComponentCallbacksC1117gp;
                        abstractComponentCallbacksC1117gp2.h = null;
                    }
                }
            }
            String str3 = abstractComponentCallbacksC1117gp.h;
            if (str3 != null) {
                abstractComponentCallbacksC1117gp.g = c0508Tp.b(str3);
            }
            c0508Tp.h(this);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC1117gp + " did not call through to super.onDestroy()");
    }

    public final void h() {
        View view;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        ViewGroup viewGroup = abstractComponentCallbacksC1117gp.G;
        if (viewGroup != null && (view = abstractComponentCallbacksC1117gp.H) != null) {
            viewGroup.removeView(view);
        }
        abstractComponentCallbacksC1117gp.v.t(1);
        if (abstractComponentCallbacksC1117gp.H != null) {
            C0638Yp c0638Yp = abstractComponentCallbacksC1117gp.R;
            c0638Yp.f();
            if (c0638Yp.d.c.a(EnumC0439Qy.c)) {
                abstractComponentCallbacksC1117gp.R.e(EnumC0413Py.ON_DESTROY);
            }
        }
        abstractComponentCallbacksC1117gp.a = 1;
        abstractComponentCallbacksC1117gp.F = false;
        abstractComponentCallbacksC1117gp.x();
        if (abstractComponentCallbacksC1117gp.F) {
            C1860sQ c1860sQ = C0129Ez.b(abstractComponentCallbacksC1117gp).b.b;
            if (c1860sQ.c <= 0) {
                abstractComponentCallbacksC1117gp.r = false;
                this.a.n(abstractComponentCallbacksC1117gp, false);
                abstractComponentCallbacksC1117gp.G = null;
                abstractComponentCallbacksC1117gp.H = null;
                abstractComponentCallbacksC1117gp.R = null;
                C1145hE c1145hE = abstractComponentCallbacksC1117gp.S;
                c1145hE.getClass();
                C1145hE.a("setValue");
                c1145hE.g++;
                c1145hE.e = null;
                c1145hE.c(null);
                abstractComponentCallbacksC1117gp.o = false;
                return;
            }
            c1860sQ.b(0).getClass();
            throw new ClassCastException();
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC1117gp + " did not call through to super.onDestroyView()");
    }

    public final void i() {
        boolean z;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        abstractComponentCallbacksC1117gp.a = -1;
        abstractComponentCallbacksC1117gp.F = false;
        abstractComponentCallbacksC1117gp.y();
        abstractComponentCallbacksC1117gp.M = null;
        if (abstractComponentCallbacksC1117gp.F) {
            C0301Lp c0301Lp = abstractComponentCallbacksC1117gp.v;
            if (!c0301Lp.f0J) {
                c0301Lp.k();
                abstractComponentCallbacksC1117gp.v = new C0301Lp();
            }
            this.a.e(abstractComponentCallbacksC1117gp, false);
            abstractComponentCallbacksC1117gp.a = -1;
            abstractComponentCallbacksC1117gp.u = null;
            abstractComponentCallbacksC1117gp.w = null;
            abstractComponentCallbacksC1117gp.t = null;
            if (!abstractComponentCallbacksC1117gp.l || abstractComponentCallbacksC1117gp.p()) {
                C0378Op c0378Op = this.b.d;
                if (c0378Op.b.containsKey(abstractComponentCallbacksC1117gp.e) && c0378Op.e) {
                    z = c0378Op.f;
                } else {
                    z = true;
                }
                if (!z) {
                    return;
                }
            }
            abstractComponentCallbacksC1117gp.m();
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC1117gp + " did not call through to super.onDetach()");
    }

    public final void j() {
        Bundle bundle;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        if (abstractComponentCallbacksC1117gp.n && abstractComponentCallbacksC1117gp.o && !abstractComponentCallbacksC1117gp.r) {
            Bundle bundle2 = abstractComponentCallbacksC1117gp.b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            LayoutInflater z = abstractComponentCallbacksC1117gp.z(bundle);
            abstractComponentCallbacksC1117gp.M = z;
            abstractComponentCallbacksC1117gp.I(z, null, bundle);
            View view = abstractComponentCallbacksC1117gp.H;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                abstractComponentCallbacksC1117gp.H.setTag(WJ.g0, abstractComponentCallbacksC1117gp);
                if (abstractComponentCallbacksC1117gp.A) {
                    abstractComponentCallbacksC1117gp.H.setVisibility(8);
                }
                Bundle bundle3 = abstractComponentCallbacksC1117gp.b;
                if (bundle3 != null) {
                    bundle3.getBundle("savedInstanceState");
                }
                abstractComponentCallbacksC1117gp.G(abstractComponentCallbacksC1117gp.H);
                abstractComponentCallbacksC1117gp.v.t(2);
                this.a.m(abstractComponentCallbacksC1117gp, abstractComponentCallbacksC1117gp.H, false);
                abstractComponentCallbacksC1117gp.a = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        C0852cj c0852cj;
        ViewGroup viewGroup2;
        C0852cj c0852cj2;
        ViewGroup viewGroup3;
        C0852cj c0852cj3;
        C0508Tp c0508Tp = this.b;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        if (this.d) {
            return;
        }
        try {
            this.d = true;
            boolean z = false;
            while (true) {
                int d = d();
                int i = abstractComponentCallbacksC1117gp.a;
                int i2 = 3;
                if (d != i) {
                    if (d > i) {
                        switch (i + 1) {
                            case 0:
                                c();
                                break;
                            case 1:
                                e();
                                break;
                            case 2:
                                j();
                                f();
                                break;
                            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                a();
                                break;
                            case 4:
                                if (abstractComponentCallbacksC1117gp.H != null && (viewGroup3 = abstractComponentCallbacksC1117gp.G) != null) {
                                    abstractComponentCallbacksC1117gp.k().F();
                                    Object tag = viewGroup3.getTag(WJ.j1);
                                    if (tag instanceof C0852cj) {
                                        c0852cj3 = (C0852cj) tag;
                                    } else {
                                        c0852cj3 = new C0852cj(viewGroup3);
                                        viewGroup3.setTag(WJ.j1, c0852cj3);
                                    }
                                    int visibility = abstractComponentCallbacksC1117gp.H.getVisibility();
                                    if (visibility != 0) {
                                        if (visibility != 4) {
                                            if (visibility != 8) {
                                                throw new IllegalArgumentException("Unknown visibility " + visibility);
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                    } else {
                                        i2 = 2;
                                    }
                                    c0852cj3.d(i2, 2, this);
                                }
                                abstractComponentCallbacksC1117gp.a = 4;
                                break;
                            case 5:
                                p();
                                break;
                            case 6:
                                abstractComponentCallbacksC1117gp.a = 6;
                                break;
                            case 7:
                                n();
                                break;
                        }
                    } else {
                        switch (i - 1) {
                            case -1:
                                i();
                                break;
                            case 0:
                                g();
                                break;
                            case 1:
                                h();
                                abstractComponentCallbacksC1117gp.a = 1;
                                break;
                            case 2:
                                abstractComponentCallbacksC1117gp.o = false;
                                abstractComponentCallbacksC1117gp.a = 2;
                                break;
                            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                if (abstractComponentCallbacksC1117gp.H != null && abstractComponentCallbacksC1117gp.c == null) {
                                    o();
                                }
                                if (abstractComponentCallbacksC1117gp.H != null && (viewGroup2 = abstractComponentCallbacksC1117gp.G) != null) {
                                    abstractComponentCallbacksC1117gp.k().F();
                                    Object tag2 = viewGroup2.getTag(WJ.j1);
                                    if (tag2 instanceof C0852cj) {
                                        c0852cj2 = (C0852cj) tag2;
                                    } else {
                                        c0852cj2 = new C0852cj(viewGroup2);
                                        viewGroup2.setTag(WJ.j1, c0852cj2);
                                    }
                                    c0852cj2.d(1, 3, this);
                                }
                                abstractComponentCallbacksC1117gp.a = 3;
                                break;
                            case 4:
                                q();
                                break;
                            case 5:
                                abstractComponentCallbacksC1117gp.a = 5;
                                break;
                            case 6:
                                l();
                                break;
                        }
                    }
                    z = true;
                } else {
                    if (!z && i == -1 && abstractComponentCallbacksC1117gp.l && !abstractComponentCallbacksC1117gp.p()) {
                        C0378Op c0378Op = c0508Tp.d;
                        c0378Op.getClass();
                        c0378Op.c(abstractComponentCallbacksC1117gp.e, true);
                        c0508Tp.h(this);
                        abstractComponentCallbacksC1117gp.m();
                    }
                    if (abstractComponentCallbacksC1117gp.L) {
                        if (abstractComponentCallbacksC1117gp.H != null && (viewGroup = abstractComponentCallbacksC1117gp.G) != null) {
                            abstractComponentCallbacksC1117gp.k().F();
                            Object tag3 = viewGroup.getTag(WJ.j1);
                            if (tag3 instanceof C0852cj) {
                                c0852cj = (C0852cj) tag3;
                            } else {
                                c0852cj = new C0852cj(viewGroup);
                                viewGroup.setTag(WJ.j1, c0852cj);
                            }
                            if (abstractComponentCallbacksC1117gp.A) {
                                c0852cj.d(3, 1, this);
                            } else {
                                c0852cj.d(2, 1, this);
                            }
                        }
                        C0301Lp c0301Lp = abstractComponentCallbacksC1117gp.t;
                        if (c0301Lp != null && abstractComponentCallbacksC1117gp.k && C0301Lp.G(abstractComponentCallbacksC1117gp)) {
                            c0301Lp.G = true;
                        }
                        abstractComponentCallbacksC1117gp.L = false;
                        abstractComponentCallbacksC1117gp.v.n();
                    }
                    this.d = false;
                    return;
                }
            }
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }

    public final void l() {
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        abstractComponentCallbacksC1117gp.v.t(5);
        if (abstractComponentCallbacksC1117gp.H != null) {
            abstractComponentCallbacksC1117gp.R.e(EnumC0413Py.ON_PAUSE);
        }
        abstractComponentCallbacksC1117gp.Q.d(EnumC0413Py.ON_PAUSE);
        abstractComponentCallbacksC1117gp.a = 6;
        abstractComponentCallbacksC1117gp.F = false;
        abstractComponentCallbacksC1117gp.B();
        if (abstractComponentCallbacksC1117gp.F) {
            this.a.f(abstractComponentCallbacksC1117gp, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC1117gp + " did not call through to super.onPause()");
    }

    public final void m(ClassLoader classLoader) {
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        Bundle bundle = abstractComponentCallbacksC1117gp.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (abstractComponentCallbacksC1117gp.b.getBundle("savedInstanceState") == null) {
                abstractComponentCallbacksC1117gp.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                abstractComponentCallbacksC1117gp.c = abstractComponentCallbacksC1117gp.b.getSparseParcelableArray("viewState");
                abstractComponentCallbacksC1117gp.d = abstractComponentCallbacksC1117gp.b.getBundle("viewRegistryState");
                FragmentState fragmentState = (FragmentState) abstractComponentCallbacksC1117gp.b.getParcelable("state");
                if (fragmentState != null) {
                    abstractComponentCallbacksC1117gp.h = fragmentState.m;
                    abstractComponentCallbacksC1117gp.i = fragmentState.n;
                    abstractComponentCallbacksC1117gp.f6J = fragmentState.o;
                }
                if (!abstractComponentCallbacksC1117gp.f6J) {
                    abstractComponentCallbacksC1117gp.I = true;
                }
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + abstractComponentCallbacksC1117gp, e);
            }
        }
    }

    public final void n() {
        View view;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        C1052fp c1052fp = abstractComponentCallbacksC1117gp.K;
        if (c1052fp == null) {
            view = null;
        } else {
            view = c1052fp.k;
        }
        if (view != null) {
            if (view != abstractComponentCallbacksC1117gp.H) {
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != abstractComponentCallbacksC1117gp.H) {
                    }
                }
            }
            view.requestFocus();
            break;
        }
        abstractComponentCallbacksC1117gp.f().k = null;
        abstractComponentCallbacksC1117gp.v.L();
        abstractComponentCallbacksC1117gp.v.y(true);
        abstractComponentCallbacksC1117gp.a = 7;
        abstractComponentCallbacksC1117gp.F = false;
        abstractComponentCallbacksC1117gp.C();
        if (abstractComponentCallbacksC1117gp.F) {
            C0569Vy c0569Vy = abstractComponentCallbacksC1117gp.Q;
            EnumC0413Py enumC0413Py = EnumC0413Py.ON_RESUME;
            c0569Vy.d(enumC0413Py);
            if (abstractComponentCallbacksC1117gp.H != null) {
                abstractComponentCallbacksC1117gp.R.e(enumC0413Py);
            }
            C0301Lp c0301Lp = abstractComponentCallbacksC1117gp.v;
            c0301Lp.H = false;
            c0301Lp.I = false;
            c0301Lp.O.g = false;
            c0301Lp.t(7);
            this.a.i(abstractComponentCallbacksC1117gp, false);
            this.b.i(abstractComponentCallbacksC1117gp.e, null);
            abstractComponentCallbacksC1117gp.b = null;
            abstractComponentCallbacksC1117gp.c = null;
            abstractComponentCallbacksC1117gp.d = null;
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC1117gp + " did not call through to super.onResume()");
    }

    public final void o() {
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        if (abstractComponentCallbacksC1117gp.H != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            abstractComponentCallbacksC1117gp.H.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                abstractComponentCallbacksC1117gp.c = sparseArray;
            }
            Bundle bundle = new Bundle();
            abstractComponentCallbacksC1117gp.R.e.c(bundle);
            if (!bundle.isEmpty()) {
                abstractComponentCallbacksC1117gp.d = bundle;
            }
        }
    }

    public final void p() {
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        abstractComponentCallbacksC1117gp.v.L();
        abstractComponentCallbacksC1117gp.v.y(true);
        abstractComponentCallbacksC1117gp.a = 5;
        abstractComponentCallbacksC1117gp.F = false;
        abstractComponentCallbacksC1117gp.E();
        if (abstractComponentCallbacksC1117gp.F) {
            C0569Vy c0569Vy = abstractComponentCallbacksC1117gp.Q;
            EnumC0413Py enumC0413Py = EnumC0413Py.ON_START;
            c0569Vy.d(enumC0413Py);
            if (abstractComponentCallbacksC1117gp.H != null) {
                abstractComponentCallbacksC1117gp.R.e(enumC0413Py);
            }
            C0301Lp c0301Lp = abstractComponentCallbacksC1117gp.v;
            c0301Lp.H = false;
            c0301Lp.I = false;
            c0301Lp.O.g = false;
            c0301Lp.t(5);
            this.a.k(abstractComponentCallbacksC1117gp, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC1117gp + " did not call through to super.onStart()");
    }

    public final void q() {
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.c;
        C0301Lp c0301Lp = abstractComponentCallbacksC1117gp.v;
        c0301Lp.I = true;
        c0301Lp.O.g = true;
        c0301Lp.t(4);
        if (abstractComponentCallbacksC1117gp.H != null) {
            abstractComponentCallbacksC1117gp.R.e(EnumC0413Py.ON_STOP);
        }
        abstractComponentCallbacksC1117gp.Q.d(EnumC0413Py.ON_STOP);
        abstractComponentCallbacksC1117gp.a = 4;
        abstractComponentCallbacksC1117gp.F = false;
        abstractComponentCallbacksC1117gp.F();
        if (abstractComponentCallbacksC1117gp.F) {
            this.a.l(abstractComponentCallbacksC1117gp, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC1117gp + " did not call through to super.onStop()");
    }

    public C0482Sp(C2013up c2013up, C0508Tp c0508Tp, ClassLoader classLoader, C0067Cp c0067Cp, Bundle bundle) {
        this.a = c2013up;
        this.b = c0508Tp;
        FragmentState fragmentState = (FragmentState) bundle.getParcelable("state");
        AbstractComponentCallbacksC1117gp a = c0067Cp.a(fragmentState.a);
        a.e = fragmentState.b;
        a.n = fragmentState.c;
        a.p = fragmentState.d;
        a.q = true;
        a.x = fragmentState.e;
        a.y = fragmentState.f;
        a.z = fragmentState.g;
        a.C = fragmentState.h;
        a.l = fragmentState.i;
        a.B = fragmentState.j;
        a.A = fragmentState.k;
        a.P = EnumC0439Qy.b()[fragmentState.l];
        a.h = fragmentState.m;
        a.i = fragmentState.n;
        a.f6J = fragmentState.o;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        C0301Lp c0301Lp = a.t;
        if (c0301Lp != null && (c0301Lp.H || c0301Lp.I)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        a.f = bundle2;
    }

    public C0482Sp(C2013up c2013up, C0508Tp c0508Tp, AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp, Bundle bundle) {
        this.a = c2013up;
        this.b = c0508Tp;
        this.c = abstractComponentCallbacksC1117gp;
        abstractComponentCallbacksC1117gp.c = null;
        abstractComponentCallbacksC1117gp.d = null;
        abstractComponentCallbacksC1117gp.s = 0;
        abstractComponentCallbacksC1117gp.o = false;
        abstractComponentCallbacksC1117gp.k = false;
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = abstractComponentCallbacksC1117gp.g;
        abstractComponentCallbacksC1117gp.h = abstractComponentCallbacksC1117gp2 != null ? abstractComponentCallbacksC1117gp2.e : null;
        abstractComponentCallbacksC1117gp.g = null;
        abstractComponentCallbacksC1117gp.b = bundle;
        abstractComponentCallbacksC1117gp.f = bundle.getBundle("arguments");
    }
}
