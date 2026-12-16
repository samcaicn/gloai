package WV;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractComponentCallbacksC1117gp implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC0517Ty, OY, InterfaceC0303Ls, InterfaceC0830cN {
    public static final Object W = new Object();
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean F;
    public ViewGroup G;
    public View H;
    public boolean I;
    public C1052fp K;
    public boolean L;
    public LayoutInflater M;
    public boolean N;
    public String O;
    public EnumC0439Qy P;
    public C0569Vy Q;
    public C0638Yp R;
    public final C1145hE S;
    public ZM T;
    public final ArrayList U;
    public final C0858cp V;
    public Bundle b;
    public SparseArray c;
    public Bundle d;
    public Bundle f;
    public AbstractComponentCallbacksC1117gp g;
    public int i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public C0301Lp t;
    public C1374kp u;
    public AbstractComponentCallbacksC1117gp w;
    public int x;
    public int y;
    public String z;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String h = null;
    public Boolean j = null;
    public C0301Lp v = new C0301Lp();
    public final boolean E = true;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6J = true;

    public AbstractComponentCallbacksC1117gp() {
        new RunnableC0794bp(this);
        this.P = EnumC0439Qy.e;
        this.S = new C1145hE();
        new AtomicInteger();
        this.U = new ArrayList();
        this.V = new C0858cp(this);
        l();
    }

    public boolean A(MenuItem menuItem) {
        return false;
    }

    public void B() {
        this.F = true;
    }

    public void C() {
        this.F = true;
    }

    public void E() {
        this.F = true;
    }

    public void F() {
        this.F = true;
    }

    public void H(Bundle bundle) {
        this.F = true;
    }

    public void I(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.v.L();
        this.r = true;
        this.R = new C0638Yp(this, c(), new RunnableC0729ap(this));
        View w = w(layoutInflater);
        this.H = w;
        if (w != null) {
            this.R.f();
            this.H.setTag(WJ.C1, this.R);
            this.H.setTag(WJ.F1, this.R);
            this.H.setTag(WJ.E1, this.R);
            C1145hE c1145hE = this.S;
            C0638Yp c0638Yp = this.R;
            c1145hE.getClass();
            C1145hE.a("setValue");
            c1145hE.g++;
            c1145hE.e = c0638Yp;
            c1145hE.c(null);
            return;
        }
        if (this.R.d == null) {
            this.R = null;
            return;
        }
        throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
    }

    public final Context J() {
        Context h = h();
        if (h != null) {
            return h;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final View K() {
        View view = this.H;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public final void L(int i, int i2, int i3, int i4) {
        if (this.K == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        f().b = i;
        f().c = i2;
        f().d = i3;
        f().e = i4;
    }

    @Override // WV.InterfaceC0303Ls
    public final C1080gE a() {
        Application application;
        Context applicationContext = J().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        C1080gE c1080gE = new C1080gE(0);
        if (application != null) {
            c1080gE.a(JY.d, application);
        }
        c1080gE.a(RM.a, this);
        c1080gE.a(RM.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            c1080gE.a(RM.c, bundle);
        }
        return c1080gE;
    }

    @Override // WV.InterfaceC0830cN
    public final XM b() {
        return this.T.b;
    }

    @Override // WV.OY
    public final NY c() {
        if (this.t != null) {
            if (j() != 1) {
                HashMap hashMap = this.t.O.d;
                NY ny = (NY) hashMap.get(this.e);
                if (ny == null) {
                    NY ny2 = new NY();
                    hashMap.put(this.e, ny2);
                    return ny2;
                }
                return ny;
            }
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // WV.InterfaceC0517Ty
    public final C0569Vy d() {
        return this.Q;
    }

    public AbstractC1630op e() {
        return new C0922dp(this);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.fp, java.lang.Object] */
    public final C1052fp f() {
        if (this.K == null) {
            ?? obj = new Object();
            Object obj2 = W;
            obj.g = obj2;
            obj.h = obj2;
            obj.i = obj2;
            obj.j = 1.0f;
            obj.k = null;
            this.K = obj;
        }
        return this.K;
    }

    public final C0301Lp g() {
        if (this.u != null) {
            return this.v;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public final Context h() {
        C1374kp c1374kp = this.u;
        if (c1374kp == null) {
            return null;
        }
        return c1374kp.b;
    }

    public final LayoutInflater i() {
        LayoutInflater layoutInflater = this.M;
        if (layoutInflater == null) {
            LayoutInflater z = z(null);
            this.M = z;
            return z;
        }
        return layoutInflater;
    }

    public final int j() {
        EnumC0439Qy enumC0439Qy = this.P;
        if (enumC0439Qy != EnumC0439Qy.b && this.w != null) {
            return Math.min(enumC0439Qy.ordinal(), this.w.j());
        }
        return enumC0439Qy.ordinal();
    }

    public final C0301Lp k() {
        C0301Lp c0301Lp = this.t;
        if (c0301Lp != null) {
            return c0301Lp;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final void l() {
        this.Q = new C0569Vy(this);
        this.T = new ZM(new C0766bN(this, new YM(this)));
        Bundle bundle = null;
        ArrayList arrayList = this.U;
        C0858cp c0858cp = this.V;
        if (!arrayList.contains(c0858cp)) {
            if (this.a >= 0) {
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = c0858cp.a;
                abstractComponentCallbacksC1117gp.T.a();
                RM.b(abstractComponentCallbacksC1117gp);
                Bundle bundle2 = abstractComponentCallbacksC1117gp.b;
                if (bundle2 != null) {
                    bundle = bundle2.getBundle("registryState");
                }
                abstractComponentCallbacksC1117gp.T.b(bundle);
                return;
            }
            arrayList.add(c0858cp);
        }
    }

    public final void m() {
        l();
        this.O = this.e;
        this.e = UUID.randomUUID().toString();
        this.k = false;
        this.l = false;
        this.n = false;
        this.o = false;
        this.q = false;
        this.s = 0;
        this.t = null;
        this.v = new C0301Lp();
        this.u = null;
        this.x = 0;
        this.y = 0;
        this.z = null;
        this.A = false;
        this.B = false;
    }

    public final boolean n() {
        if (this.u != null && this.k) {
            return true;
        }
        return false;
    }

    public final boolean o() {
        boolean o;
        if (!this.A) {
            C0301Lp c0301Lp = this.t;
            if (c0301Lp != null) {
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.w;
                c0301Lp.getClass();
                if (abstractComponentCallbacksC1117gp == null) {
                    o = false;
                } else {
                    o = abstractComponentCallbacksC1117gp.o();
                }
                if (o) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.F = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        MainActivity mainActivity;
        C1374kp c1374kp = this.u;
        if (c1374kp == null) {
            mainActivity = null;
        } else {
            mainActivity = c1374kp.a;
        }
        if (mainActivity != null) {
            mainActivity.onCreateContextMenu(contextMenu, view, contextMenuInfo);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.F = true;
    }

    public final boolean p() {
        if (this.s > 0) {
            return true;
        }
        return false;
    }

    public final boolean q() {
        View view;
        if (n() && !o() && (view = this.H) != null && view.getWindowToken() != null && this.H.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void r() {
        this.F = true;
    }

    public void t(MainActivity mainActivity) {
        MainActivity mainActivity2;
        this.F = true;
        C1374kp c1374kp = this.u;
        if (c1374kp == null) {
            mainActivity2 = null;
        } else {
            mainActivity2 = c1374kp.a;
        }
        if (mainActivity2 != null) {
            this.F = true;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.e);
        if (this.x != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.x));
        }
        if (this.z != null) {
            sb.append(" tag=");
            sb.append(this.z);
        }
        sb.append(")");
        return sb.toString();
    }

    public void u(Bundle bundle) {
        Bundle bundle2;
        this.F = true;
        Bundle bundle3 = this.b;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.v.Q(bundle2);
            C0301Lp c0301Lp = this.v;
            c0301Lp.H = false;
            c0301Lp.I = false;
            c0301Lp.O.g = false;
            c0301Lp.t(1);
        }
        C0301Lp c0301Lp2 = this.v;
        if (c0301Lp2.v >= 1) {
            return;
        }
        c0301Lp2.H = false;
        c0301Lp2.I = false;
        c0301Lp2.O.g = false;
        c0301Lp2.t(1);
    }

    public View w(LayoutInflater layoutInflater) {
        return null;
    }

    public void x() {
        this.F = true;
    }

    public void y() {
        this.F = true;
    }

    public LayoutInflater z(Bundle bundle) {
        C1374kp c1374kp = this.u;
        if (c1374kp != null) {
            MainActivity mainActivity = c1374kp.e;
            LayoutInflater cloneInContext = mainActivity.getLayoutInflater().cloneInContext(mainActivity);
            cloneInContext.setFactory2(this.v.f);
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public void D(Bundle bundle) {
    }

    public void G(View view) {
    }

    public void v(Menu menu, MenuInflater menuInflater) {
    }

    public void s(int i, int i2, Intent intent) {
    }
}
