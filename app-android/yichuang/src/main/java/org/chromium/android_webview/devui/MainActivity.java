package org.chromium.android_webview.devui;

import WV.AY;
import WV.AbstractActivityC0628Yf;
import WV.AbstractC0607Xk;
import WV.AbstractC0721ah;
import WV.AbstractC0829cM;
import WV.AbstractC1067g10;
import WV.AbstractC1276jH;
import WV.AbstractC1663pK;
import WV.AbstractComponentCallbacksC1117gp;
import WV.BG;
import WV.C0041Bp;
import WV.C0301Lp;
import WV.C0446Rf;
import WV.C0498Tf;
import WV.C0525Ug;
import WV.C0550Vf;
import WV.C0569Vy;
import WV.C0576Wf;
import WV.C0638Yp;
import WV.C0696aI;
import WV.C0766bN;
import WV.C0808c10;
import WV.C0937e10;
import WV.C1015fE;
import WV.C1080gE;
import WV.C1374kp;
import WV.C1695pq;
import WV.C1758qp;
import WV.C1949tp;
import WV.C2042vG;
import WV.D00;
import WV.DC;
import WV.E00;
import WV.EnumC0413Py;
import WV.EnumC0439Qy;
import WV.FragmentC0699aL;
import WV.HH;
import WV.InterfaceC0162Gg;
import WV.InterfaceC0303Ls;
import WV.InterfaceC0465Ry;
import WV.InterfaceC0830cN;
import WV.InterfaceC1759qq;
import WV.JY;
import WV.M0;
import WV.MV;
import WV.NY;
import WV.O00;
import WV.OY;
import WV.RM;
import WV.RunnableC0316Mf;
import WV.ViewTreeObserverOnDrawListenerC0524Uf;
import WV.WA;
import WV.WJ;
import WV.WM;
import WV.XK;
import WV.XM;
import WV.YJ;
import WV.YM;
import WV.YS;
import WV.ZA;
import WV.ZJ;
import WV.ZM;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class MainActivity extends AbstractActivityC0628Yf implements M0, OY, InterfaceC0303Ls, InterfaceC0830cN {
    public static final /* synthetic */ int C = 0;
    public static final /* synthetic */ int D = 0;
    public final HashMap A;
    public final boolean B;
    public final C0525Ug b;
    public final DC c;
    public final ZM d;
    public NY e;
    public final ViewTreeObserverOnDrawListenerC0524Uf f;
    public final YS g;
    public final C0550Vf h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;
    public final CopyOnWriteArrayList k;
    public final CopyOnWriteArrayList l;
    public final CopyOnWriteArrayList m;
    public final CopyOnWriteArrayList n;
    public boolean o;
    public boolean p;
    public final YS q;
    public final C1758qp r;
    public final C0569Vy s;
    public boolean t;
    public boolean u;
    public boolean v;
    public HH w;
    public E00 x;
    public boolean y;
    public boolean z;

    public MainActivity() {
        boolean z;
        C0525Ug c0525Ug = new C0525Ug();
        this.b = c0525Ug;
        this.c = new DC(new RunnableC0316Mf(0, this));
        ZM zm = new ZM(new C0766bN(this, new YM(this)));
        this.d = zm;
        this.f = new ViewTreeObserverOnDrawListenerC0524Uf(this);
        this.g = new YS(new C0576Wf(this, 2));
        new AtomicInteger();
        this.h = new C0550Vf(this);
        this.i = new CopyOnWriteArrayList();
        this.j = new CopyOnWriteArrayList();
        this.k = new CopyOnWriteArrayList();
        this.l = new CopyOnWriteArrayList();
        this.m = new CopyOnWriteArrayList();
        this.n = new CopyOnWriteArrayList();
        C0569Vy c0569Vy = this.a;
        if (c0569Vy != null) {
            final int i = 0;
            c0569Vy.a(new InterfaceC0465Ry(this) { // from class: WV.Nf
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // WV.InterfaceC0465Ry
                public final void a(InterfaceC0517Ty interfaceC0517Ty, EnumC0413Py enumC0413Py) {
                    Window window;
                    View peekDecorView;
                    switch (i) {
                        case 0:
                            if (enumC0413Py == EnumC0413Py.ON_STOP && (window = this.b.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                                peekDecorView.cancelPendingInputEvents();
                                return;
                            }
                            return;
                        default:
                            MainActivity mainActivity = this.b;
                            if (enumC0413Py == EnumC0413Py.ON_DESTROY) {
                                mainActivity.b.b = null;
                                if (!mainActivity.isChangingConfigurations()) {
                                    mainActivity.c().a();
                                }
                                ViewTreeObserverOnDrawListenerC0524Uf viewTreeObserverOnDrawListenerC0524Uf = mainActivity.f;
                                MainActivity mainActivity2 = viewTreeObserverOnDrawListenerC0524Uf.d;
                                mainActivity2.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC0524Uf);
                                mainActivity2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC0524Uf);
                                return;
                            }
                            return;
                    }
                }
            });
            final int i2 = 1;
            this.a.a(new InterfaceC0465Ry(this) { // from class: WV.Nf
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // WV.InterfaceC0465Ry
                public final void a(InterfaceC0517Ty interfaceC0517Ty, EnumC0413Py enumC0413Py) {
                    Window window;
                    View peekDecorView;
                    switch (i2) {
                        case 0:
                            if (enumC0413Py == EnumC0413Py.ON_STOP && (window = this.b.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                                peekDecorView.cancelPendingInputEvents();
                                return;
                            }
                            return;
                        default:
                            MainActivity mainActivity = this.b;
                            if (enumC0413Py == EnumC0413Py.ON_DESTROY) {
                                mainActivity.b.b = null;
                                if (!mainActivity.isChangingConfigurations()) {
                                    mainActivity.c().a();
                                }
                                ViewTreeObserverOnDrawListenerC0524Uf viewTreeObserverOnDrawListenerC0524Uf = mainActivity.f;
                                MainActivity mainActivity2 = viewTreeObserverOnDrawListenerC0524Uf.d;
                                mainActivity2.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC0524Uf);
                                mainActivity2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC0524Uf);
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.a(new C0446Rf(this));
            zm.a();
            RM.b(this);
            zm.b.c("android:support:activity-result", new WM() { // from class: WV.Of
                @Override // WV.WM
                public final Bundle a() {
                    Bundle bundle = new Bundle();
                    C0550Vf c0550Vf = MainActivity.this.h;
                    c0550Vf.getClass();
                    LinkedHashMap linkedHashMap = c0550Vf.b;
                    bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                    bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                    bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(c0550Vf.d));
                    bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(c0550Vf.g));
                    return bundle;
                }
            });
            BG bg = new BG() { // from class: WV.Pf
                @Override // WV.BG
                public final void a() {
                    MainActivity mainActivity = MainActivity.this;
                    Bundle a = mainActivity.d.b.a("android:support:activity-result");
                    if (a != null) {
                        C0550Vf c0550Vf = mainActivity.h;
                        c0550Vf.getClass();
                        ArrayList<Integer> integerArrayList = a.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                        ArrayList<String> stringArrayList = a.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                        if (stringArrayList != null && integerArrayList != null) {
                            ArrayList<String> stringArrayList2 = a.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                            if (stringArrayList2 != null) {
                                c0550Vf.d.addAll(stringArrayList2);
                            }
                            Bundle bundle = a.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                            Bundle bundle2 = c0550Vf.g;
                            if (bundle != null) {
                                bundle2.putAll(bundle);
                            }
                            int size = stringArrayList.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                String str = stringArrayList.get(i3);
                                LinkedHashMap linkedHashMap = c0550Vf.b;
                                boolean containsKey = linkedHashMap.containsKey(str);
                                LinkedHashMap linkedHashMap2 = c0550Vf.a;
                                if (containsKey) {
                                    Integer num = (Integer) linkedHashMap.remove(str);
                                    if (bundle2.containsKey(str)) {
                                        continue;
                                    } else {
                                        if ((linkedHashMap2 instanceof InterfaceC1639oy) && !(linkedHashMap2 instanceof InterfaceC1703py)) {
                                            AbstractC2058vW.c(linkedHashMap2, "kotlin.collections.MutableMap");
                                            throw null;
                                        }
                                        linkedHashMap2.remove(num);
                                    }
                                }
                                int intValue = integerArrayList.get(i3).intValue();
                                String str2 = stringArrayList.get(i3);
                                linkedHashMap2.put(Integer.valueOf(intValue), str2);
                                linkedHashMap.put(str2, Integer.valueOf(intValue));
                            }
                        }
                    }
                }
            };
            if (c0525Ug.b != null) {
                bg.a();
            }
            c0525Ug.a.add(bg);
            new YS(new C0576Wf(this, 0));
            this.q = new YS(new C0576Wf(this, 3));
            this.r = new C1758qp(new C1374kp(this));
            this.s = new C0569Vy(this);
            this.v = true;
            this.d.b.c("android:support:lifecycle", new WM() { // from class: WV.hp
                @Override // WV.WM
                public final Bundle a() {
                    MainActivity mainActivity = MainActivity.this;
                    do {
                    } while (MainActivity.k(mainActivity.r.a.d));
                    mainActivity.s.d(EnumC0413Py.ON_STOP);
                    return new Bundle();
                }
            });
            final int i3 = 0;
            f(new InterfaceC0162Gg(this) { // from class: WV.ip
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // WV.InterfaceC0162Gg
                public final void accept(Object obj) {
                    switch (i3) {
                        case 0:
                            this.b.r.a();
                            return;
                        default:
                            this.b.r.a();
                            return;
                    }
                }
            });
            final int i4 = 1;
            this.k.add(new InterfaceC0162Gg(this) { // from class: WV.ip
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // WV.InterfaceC0162Gg
                public final void accept(Object obj) {
                    switch (i4) {
                        case 0:
                            this.b.r.a();
                            return;
                        default:
                            this.b.r.a();
                            return;
                    }
                }
            });
            BG bg2 = new BG() { // from class: WV.jp
                @Override // WV.BG
                public final void a() {
                    C1374kp c1374kp = MainActivity.this.r.a;
                    c1374kp.d.b(c1374kp, c1374kp, null);
                }
            };
            C0525Ug c0525Ug2 = this.b;
            if (c0525Ug2.b != null) {
                bg2.a();
            }
            c0525Ug2.a.add(bg2);
            this.A = new HashMap();
            if (Build.VERSION.SDK_INT >= 33) {
                z = true;
            } else {
                z = false;
            }
            this.B = z;
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0010, code lost:
    
        if (r2 != 5) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void i(int r2, java.lang.String r3) {
        /*
            r0 = 0
            if (r2 == 0) goto L14
            r1 = 1
            if (r2 == r1) goto L13
            r1 = 2
            if (r2 == r1) goto L13
            r1 = 3
            if (r2 == r1) goto L13
            r1 = 4
            if (r2 == r1) goto L13
            r1 = 5
            if (r2 == r1) goto L13
            goto L14
        L13:
            r0 = r1
        L14:
            java.lang.String r2 = "Android.WebView.DevUi.FragmentNavigation."
            java.lang.String r2 = r2.concat(r3)
            r3 = 6
            WV.AbstractC1663pK.h(r0, r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.android_webview.devui.MainActivity.i(int, java.lang.String):void");
    }

    public static void j(int i) {
        AbstractC1663pK.h(i, 8, "Android.WebView.DevUi.MenuSelection");
    }

    public static boolean k(C0301Lp c0301Lp) {
        MainActivity mainActivity;
        boolean z = false;
        for (AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp : c0301Lp.c.f()) {
            if (abstractComponentCallbacksC1117gp != null) {
                C1374kp c1374kp = abstractComponentCallbacksC1117gp.u;
                if (c1374kp == null) {
                    mainActivity = null;
                } else {
                    mainActivity = c1374kp.e;
                }
                if (mainActivity != null) {
                    z |= k(abstractComponentCallbacksC1117gp.g());
                }
                C0638Yp c0638Yp = abstractComponentCallbacksC1117gp.R;
                EnumC0439Qy enumC0439Qy = EnumC0439Qy.d;
                EnumC0439Qy enumC0439Qy2 = EnumC0439Qy.c;
                if (c0638Yp != null) {
                    c0638Yp.f();
                    if (c0638Yp.d.c.a(enumC0439Qy)) {
                        C0569Vy c0569Vy = abstractComponentCallbacksC1117gp.R.d;
                        c0569Vy.c("setCurrentState");
                        c0569Vy.e(enumC0439Qy2);
                        z = true;
                    }
                }
                if (abstractComponentCallbacksC1117gp.Q.c.a(enumC0439Qy)) {
                    C0569Vy c0569Vy2 = abstractComponentCallbacksC1117gp.Q;
                    c0569Vy2.c("setCurrentState");
                    c0569Vy2.e(enumC0439Qy2);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // WV.InterfaceC0303Ls
    public final C1080gE a() {
        Bundle bundle;
        C1080gE c1080gE = new C1080gE(0);
        if (getApplication() != null) {
            c1080gE.a(JY.d, getApplication());
        }
        c1080gE.a(RM.a, this);
        c1080gE.a(RM.b, this);
        Intent intent = getIntent();
        if (intent != null) {
            bundle = intent.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            c1080gE.a(RM.c, bundle);
        }
        return c1080gE;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        this.f.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // WV.InterfaceC0830cN
    public final XM b() {
        return this.d.b;
    }

    @Override // WV.OY
    public final NY c() {
        if (getApplication() != null) {
            if (this.e == null) {
                C0498Tf c0498Tf = (C0498Tf) getLastNonConfigurationInstance();
                if (c0498Tf != null) {
                    this.e = c0498Tf.a;
                }
                if (this.e == null) {
                    this.e = new NY();
                }
            }
            return this.e;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Override // WV.InterfaceC0517Ty
    public final C0569Vy d() {
        return this.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r0.equals("--list-dumpables") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 33) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0035, code lost:
    
        if (r0.equals("--dump-dumpable") == false) goto L70;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0010. Please report as an issue. */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dump(java.lang.String r3, java.io.FileDescriptor r4, java.io.PrintWriter r5, java.lang.String[] r6) {
        /*
            r2 = this;
            super.dump(r3, r4, r5, r6)
            if (r6 == 0) goto L4f
            int r0 = r6.length
            if (r0 != 0) goto L9
            goto L4f
        L9:
            r0 = 0
            r0 = r6[r0]
            int r1 = r0.hashCode()
            switch(r1) {
                case -645125871: goto L3f;
                case 100470631: goto L2f;
                case 472614934: goto L26;
                case 1159329357: goto L1d;
                case 1455016274: goto L14;
                default: goto L13;
            }
        L13:
            goto L4f
        L14:
            java.lang.String r1 = "--autofill"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4e
            goto L4f
        L1d:
            java.lang.String r1 = "--contentcapture"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4e
            goto L4f
        L26:
            java.lang.String r1 = "--list-dumpables"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L38
            goto L4f
        L2f:
            java.lang.String r1 = "--dump-dumpable"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L38
            goto L4f
        L38:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L4f
            goto L4e
        L3f:
            java.lang.String r1 = "--translation"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L48
            goto L4f
        L48:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L4f
        L4e:
            return
        L4f:
            r5.print(r3)
            java.lang.String r0 = "Local FragmentActivity "
            r5.print(r0)
            int r0 = java.lang.System.identityHashCode(r2)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r5.print(r0)
            java.lang.String r0 = " State:"
            r5.println(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            java.lang.String r1 = "  "
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.print(r0)
            java.lang.String r1 = "mCreated="
            r5.print(r1)
            boolean r1 = r2.t
            r5.print(r1)
            java.lang.String r1 = " mResumed="
            r5.print(r1)
            boolean r1 = r2.u
            r5.print(r1)
            java.lang.String r1 = " mStopped="
            r5.print(r1)
            boolean r1 = r2.v
            r5.print(r1)
            android.app.Application r1 = r2.getApplication()
            if (r1 == 0) goto La6
            WV.Ez r1 = WV.C0129Ez.b(r2)
            r1.a(r0, r5)
        La6:
            WV.qp r2 = r2.r
            WV.kp r2 = r2.a
            WV.Lp r2 = r2.d
            r2.u(r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.android_webview.devui.MainActivity.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    public final void f(InterfaceC0162Gg interfaceC0162Gg) {
        this.i.add(interfaceC0162Gg);
    }

    public final C2042vG g() {
        return (C2042vG) this.q.a();
    }

    public final void h() {
        getWindow().getDecorView().setTag(WJ.C1, this);
        getWindow().getDecorView().setTag(WJ.F1, this);
        getWindow().getDecorView().setTag(WJ.E1, this);
        getWindow().getDecorView().setTag(WJ.D1, this);
        getWindow().getDecorView().setTag(WJ.O0, this);
    }

    public final void l(int i, int i2, Intent intent) {
        if (!this.h.a(i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        }
    }

    public final void m(Bundle bundle) {
        this.d.b(bundle);
        C0525Ug c0525Ug = this.b;
        c0525Ug.b = this;
        Iterator it = c0525Ug.a.iterator();
        while (it.hasNext()) {
            ((BG) it.next()).a();
        }
        super.onCreate(bundle);
        int i = FragmentC0699aL.a;
        XK.b(this);
    }

    public final void n(Bundle bundle) {
        m(bundle);
        this.s.d(EnumC0413Py.ON_CREATE);
        C0301Lp c0301Lp = this.r.a.d;
        c0301Lp.H = false;
        c0301Lp.I = false;
        c0301Lp.O.g = false;
        c0301Lp.t(1);
    }

    public final boolean o(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = this.c.b.iterator();
            while (it.hasNext()) {
                if (((C0041Bp) it.next()).a.o(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        this.r.a();
        l(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        g().b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((InterfaceC0162Gg) it.next()).accept(configuration);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object, WV.HH] */
    /* JADX WARN: Type inference failed for: r2v17, types: [WV.E00, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [WV.Yk] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // WV.AbstractActivityC0628Yf, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        boolean z2;
        ?? r6;
        AbstractC1067g10 c0808c10;
        int i = AbstractC0607Xk.a;
        int i2 = AbstractC0607Xk.a;
        View decorView = getWindow().getDecorView();
        if ((decorView.getResources().getConfiguration().uiMode & 48) == 32) {
            z = true;
        } else {
            z = false;
        }
        if ((decorView.getResources().getConfiguration().uiMode & 48) == 32) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            r6 = new Object();
        } else {
            r6 = new Object();
        }
        Window window = getWindow();
        if (i3 >= 35) {
            O00.b(window);
        } else if (i3 >= 30) {
            O00.a(window);
        } else {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 1792);
        }
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(true);
        if (i3 >= 35) {
            c0808c10 = new C0937e10(window);
        } else if (i3 >= 30) {
            c0808c10 = new C0937e10(window);
        } else {
            c0808c10 = new C0808c10(window);
        }
        c0808c10.b(!z);
        c0808c10.a(!z2);
        r6.a(getWindow());
        n(bundle);
        setContentView(YJ.j);
        getWindow().setNavigationBarContrastEnforced(false);
        AY.c(findViewById(WJ.j0), new WA(0));
        AY.c(findViewById(WJ.u0), new WA(1));
        this.z = true;
        int i4 = WJ.l0;
        ?? obj = new Object();
        obj.a = (ViewGroup) findViewById(i4);
        this.w = obj;
        ?? obj2 = new Object();
        obj2.b = this;
        obj2.a = obj;
        this.x = obj2;
        Integer valueOf = Integer.valueOf(WJ.x0);
        HashMap hashMap = this.A;
        hashMap.put(valueOf, 0);
        hashMap.put(Integer.valueOf(WJ.v0), 1);
        hashMap.put(Integer.valueOf(WJ.w0), 2);
        hashMap.put(Integer.valueOf(WJ.y0), 5);
        LinearLayout linearLayout = (LinearLayout) findViewById(WJ.u0);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: WV.VA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity mainActivity = MainActivity.this;
                int intValue = ((Integer) mainActivity.A.get(Integer.valueOf(view.getId()))).intValue();
                mainActivity.t(intValue, false);
                MainActivity.i(intValue, "NavBar");
            }
        };
        int childCount = linearLayout.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            linearLayout.getChildAt(i5).setOnClickListener(onClickListener);
        }
        this.r.a.d.o.b.add(new C1949tp(new ZA(this)));
        AbstractC1663pK.c("Android.WebView.DevUi.AppLaunch", true);
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(ZJ.d, menu);
        if (!AbstractC1276jH.a(0, new Intent("android.settings.WEBVIEW_SETTINGS"))) {
            menu.findItem(WJ.K0).setVisible(false);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            MenuInflater menuInflater = getMenuInflater();
            Iterator it = this.c.b.iterator();
            while (it.hasNext()) {
                ((C0041Bp) it.next()).a.j(menu, menuInflater);
            }
            return true;
        }
        return true;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View onCreateView = this.r.a.d.f.onCreateView(view, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(view, str, context, attributeSet) : onCreateView;
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.r.a.d.k();
        this.s.d(EnumC0413Py.ON_DESTROY);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (o(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.r.a.d.i();
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.o) {
            return;
        }
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            ((InterfaceC0162Gg) it.next()).accept(new C1015fE(z));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        boolean z;
        p(intent);
        setIntent(intent);
        try {
            z = intent.hasExtra("fragment-id");
        } catch (Throwable unused) {
            Log.e("cr_IntentUtils", "hasExtra failed on intent ".concat(String.valueOf(intent)));
            z = false;
        }
        this.z = z;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == WJ.K0) {
            j(0);
            AbstractC0829cM.a(this, new Intent("android.settings.WEBVIEW_SETTINGS"), "Can't open WebView Settings for the current user");
            return true;
        }
        if (menuItem.getItemId() == WJ.I0) {
            j(1);
            AbstractC0829cM.a(this, new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("https").authority("issues.chromium.org").path("/issues/new").appendQueryParameter("component", "1456456").appendQueryParameter("template", "1923373").appendQueryParameter("priority", "P3").appendQueryParameter("type", "BUG").appendQueryParameter("customFields", "1223084:Android").build()), "Can't find a browser to open URL");
            return true;
        }
        if (menuItem.getItemId() == WJ.F0) {
            j(2);
            try {
                startActivity(new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("market").authority("details").appendQueryParameter("id", getPackageName()).build()));
                return true;
            } catch (Exception unused) {
                AbstractC0829cM.a(this, new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("https").authority("play.google.com").path("/store/apps/details").appendQueryParameter("id", getPackageName()).build()), "Can't find a browser to open URL");
                return true;
            }
        }
        if (menuItem.getItemId() == WJ.E0) {
            j(4);
            AbstractC0829cM.a(this, new Intent("android.intent.action.VIEW", Uri.parse("https://chromium.googlesource.com/chromium/src/+/HEAD/android_webview/docs/developer-ui.md")), "Can't find a browser to open URL");
            return true;
        }
        if (menuItem.getItemId() == WJ.G0) {
            j(5);
            t(3, false);
            return true;
        }
        if (menuItem.getItemId() == WJ.J0) {
            j(7);
            t(4, false);
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = this.c.b.iterator();
        while (it.hasNext()) {
            ((C0041Bp) it.next()).a.p();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.u = false;
        this.r.a.d.t(5);
        this.s.d(EnumC0413Py.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.p) {
            return;
        }
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((InterfaceC0162Gg) it.next()).accept(new C0696aI(z));
        }
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.s.d(EnumC0413Py.ON_RESUME);
        C0301Lp c0301Lp = this.r.a.d;
        c0301Lp.H = false;
        c0301Lp.I = false;
        c0301Lp.O.g = false;
        c0301Lp.t(7);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i == 0) {
            super.onPreparePanel(i, view, menu);
            Iterator it = this.c.b.iterator();
            while (it.hasNext()) {
                ((C0041Bp) it.next()).a.s();
            }
            return true;
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        r(i, strArr, iArr);
        if (i == 0 && iArr.length > 0) {
            AbstractC0721ah.a.getSharedPreferences(MainActivity.class.getCanonicalName(), 0).edit().putBoolean("POST_NOTIFICATIONS_PERMISSION_REQUESTED", true).apply();
            t(2, false);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        boolean equals;
        boolean z;
        boolean a;
        s();
        final E00 e00 = this.x;
        MainActivity mainActivity = e00.b;
        PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
        int i = 0;
        if (currentWebViewPackage == null) {
            equals = false;
        } else {
            equals = mainActivity.getPackageName().equals(currentWebViewPackage.packageName);
        }
        HH hh = e00.a;
        if (equals) {
            hh.a.setVisibility(8);
            z = false;
        } else {
            Locale locale = Locale.US;
            if (WebView.getCurrentWebViewPackage() != null) {
                AlertDialog.Builder builder = new AlertDialog.Builder(mainActivity);
                ApplicationInfo applicationInfo = mainActivity.getApplicationInfo();
                PackageManager packageManager = mainActivity.getPackageManager();
                CharSequence loadLabel = applicationInfo.loadLabel(packageManager);
                try {
                    loadLabel = String.format(locale, "%s %s", loadLabel, packageManager.getPackageInfo(mainActivity.getPackageName(), 0).versionName);
                } catch (PackageManager.NameNotFoundException unused) {
                }
                hh.b(String.format(locale, "%s is not the system's currently selected WebView provider", loadLabel));
                builder.setTitle("Different WebView Provider");
                builder.setMessage(String.format(locale, "You are using DevTools for (%s) which is not the system's currently selected WebView provider", loadLabel));
                PackageInfo currentWebViewPackage2 = WebView.getCurrentWebViewPackage();
                if (currentWebViewPackage2 == null) {
                    Log.e("cr_WebViewDevTools", "Could not find a valid WebView implementation");
                    a = false;
                } else {
                    String str = currentWebViewPackage2.packageName;
                    Intent intent = new Intent("com.android.webview.SHOW_DEV_UI");
                    intent.setPackage(str);
                    intent.addFlags(32768);
                    intent.addFlags(268435456);
                    a = AbstractC1276jH.a(0, intent);
                }
                boolean a2 = AbstractC1276jH.a(0, new Intent("android.settings.WEBVIEW_SETTINGS"));
                if (a2) {
                    final int i2 = 0;
                    hh.a("Change provider", new View.OnClickListener() { // from class: WV.C00
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i2) {
                                case 0:
                                    E00 e002 = e00;
                                    e002.getClass();
                                    AbstractC0829cM.a(e002.b, new Intent("android.settings.WEBVIEW_SETTINGS"), "Can't open WebView Settings for the current user");
                                    return;
                                default:
                                    e00.a();
                                    return;
                            }
                        }
                    });
                } else if (a) {
                    final int i3 = 1;
                    hh.a("Open DevTools in current provider", new View.OnClickListener() { // from class: WV.C00
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i3) {
                                case 0:
                                    E00 e002 = e00;
                                    e002.getClass();
                                    AbstractC0829cM.a(e002.b, new Intent("android.settings.WEBVIEW_SETTINGS"), "Can't open WebView Settings for the current user");
                                    return;
                                default:
                                    e00.a();
                                    return;
                            }
                        }
                    });
                }
                if (a) {
                    builder.setPositiveButton("Open DevTools in current provider", new D00(e00, 0));
                }
                if (a2) {
                    builder.setNeutralButton("Change provider", new D00(e00, 1));
                }
                final AlertDialog create = builder.create();
                if (create == null) {
                    hh.a.setOnClickListener(null);
                } else {
                    hh.a.setOnClickListener(new View.OnClickListener() { // from class: WV.GH
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            create.show();
                        }
                    });
                }
            } else {
                hh.b("Cannot find a valid WebView provider installed. Please install a valid WebView package. Contact android-webview-dev@chromium.org for help.");
                hh.a(null, null);
                hh.a.setOnClickListener(null);
            }
            hh.a.setVisibility(0);
            z = true;
        }
        this.y = z;
        if (!this.z) {
            return;
        }
        this.z = false;
        Intent intent2 = getIntent();
        try {
            i = intent2.getIntExtra("fragment-id", 0);
        } catch (Throwable unused2) {
            Log.e("cr_IntentUtils", "getIntExtra failed on intent ".concat(String.valueOf(intent2)));
        }
        t(i, true);
        i(i, "FromIntent");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [WV.Tf, java.lang.Object] */
    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C0498Tf c0498Tf;
        NY ny = this.e;
        if (ny == null && (c0498Tf = (C0498Tf) getLastNonConfigurationInstance()) != null) {
            ny = c0498Tf.a;
        }
        if (ny == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = ny;
        return obj;
    }

    @Override // WV.AbstractActivityC0628Yf, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        C0569Vy c0569Vy = this.a;
        if (c0569Vy != null) {
            EnumC0439Qy enumC0439Qy = EnumC0439Qy.c;
            c0569Vy.c("setCurrentState");
            c0569Vy.e(enumC0439Qy);
        }
        super.onSaveInstanceState(bundle);
        this.d.c(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        C1758qp c1758qp = this.r;
        c1758qp.a();
        super.onStart();
        this.v = false;
        boolean z = this.t;
        C1374kp c1374kp = c1758qp.a;
        if (!z) {
            this.t = true;
            C0301Lp c0301Lp = c1374kp.d;
            c0301Lp.H = false;
            c0301Lp.I = false;
            c0301Lp.O.g = false;
            c0301Lp.t(4);
        }
        c1374kp.d.y(true);
        this.s.d(EnumC0413Py.ON_START);
        C0301Lp c0301Lp2 = c1374kp.d;
        c0301Lp2.H = false;
        c0301Lp2.I = false;
        c0301Lp2.O.g = false;
        c0301Lp2.t(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.r.a();
    }

    @Override // android.app.Activity
    public final void onStop() {
        C1758qp c1758qp;
        super.onStop();
        this.v = true;
        do {
            c1758qp = this.r;
        } while (k(c1758qp.a.d));
        C0301Lp c0301Lp = c1758qp.a.d;
        c0301Lp.I = true;
        c0301Lp.O.g = true;
        c0301Lp.t(4);
        this.s.d(EnumC0413Py.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            ((InterfaceC0162Gg) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.n.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void p(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((InterfaceC0162Gg) it.next()).accept(intent);
        }
    }

    public final void q(int i, String[] strArr, int[] iArr) {
        if (!this.h.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            super.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    public final void r(int i, String[] strArr, int[] iArr) {
        this.r.a();
        q(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (Trace.isEnabled()) {
                MV.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            C1695pq c1695pq = (C1695pq) this.g.a();
            synchronized (c1695pq.b) {
                try {
                    c1695pq.c = true;
                    ArrayList arrayList = c1695pq.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((InterfaceC1759qq) obj).a();
                    }
                    c1695pq.d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void s() {
        C1758qp c1758qp = this.r;
        c1758qp.a();
        super.onResume();
        this.u = true;
        c1758qp.a.d.y(true);
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        h();
        this.f.a(getWindow().getDecorView());
        super.setContentView(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0134  */
    /* JADX WARN: Type inference failed for: r4v7, types: [WV.oj, WV.Do] */
    /* JADX WARN: Type inference failed for: r5v16, types: [android.content.DialogInterface$OnClickListener, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(int r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.android_webview.devui.MainActivity.t(int, boolean):void");
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.o = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.o = false;
            Iterator it = this.l.iterator();
            while (it.hasNext()) {
                ((InterfaceC0162Gg) it.next()).accept(new C1015fE(z));
            }
        } catch (Throwable th) {
            this.o = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.p = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.p = false;
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                ((InterfaceC0162Gg) it.next()).accept(new C0696aI(z));
            }
        } catch (Throwable th) {
            this.p = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view) {
        h();
        this.f.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View onCreateView = this.r.a.d.f.onCreateView(null, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(str, context, attributeSet) : onCreateView;
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        this.f.a(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}
