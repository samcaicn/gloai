package WV;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.BackStackRecordState;
import androidx.fragment.app.BackStackState;
import androidx.fragment.app.FragmentManagerState;
import androidx.fragment.app.FragmentState;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.android_webview.devui.MainActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Lp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0301Lp {
    public final C0067Cp A;
    public final C0093Dp B;
    public V0 C;
    public V0 D;
    public V0 E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f0J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public C0378Op O;
    public final RunnableC0119Ep P;
    public boolean b;
    public ArrayList e;
    public C2042vG g;
    public final ArrayList n;
    public final C2013up o;
    public final CopyOnWriteArrayList p;
    public final C2077vp q;
    public final C2077vp r;
    public final C2077vp s;
    public final C2077vp t;
    public final C0041Bp u;
    public int v;
    public C1374kp w;
    public AbstractC1630op x;
    public AbstractComponentCallbacksC1117gp y;
    public AbstractComponentCallbacksC1117gp z;
    public final ArrayList a = new ArrayList();
    public final C0508Tp c = new C0508Tp();
    public ArrayList d = new ArrayList();
    public final LayoutInflaterFactory2C1885sp f = new LayoutInflaterFactory2C1885sp(this);
    public V9 h = null;
    public boolean i = false;
    public final C0015Ap j = new C0015Ap(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final Map m = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v16, types: [WV.vp] */
    /* JADX WARN: Type inference failed for: r0v17, types: [WV.vp] */
    /* JADX WARN: Type inference failed for: r0v18, types: [WV.vp] */
    /* JADX WARN: Type inference failed for: r0v19, types: [WV.vp] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object, WV.Dp] */
    public C0301Lp() {
        Collections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new C2013up(this);
        this.p = new CopyOnWriteArrayList();
        final int i = 0;
        this.q = new InterfaceC0162Gg(this) { // from class: WV.vp
            public final /* synthetic */ C0301Lp b;

            {
                this.b = this;
            }

            @Override // WV.InterfaceC0162Gg
            public final void accept(Object obj) {
                switch (i) {
                    case 0:
                        C0301Lp c0301Lp = this.b;
                        if (c0301Lp.H()) {
                            c0301Lp.h(false);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        C0301Lp c0301Lp2 = this.b;
                        if (c0301Lp2.H() && num.intValue() == 80) {
                            c0301Lp2.l(false);
                            return;
                        }
                        return;
                    case 2:
                        C1015fE c1015fE = (C1015fE) obj;
                        C0301Lp c0301Lp3 = this.b;
                        if (c0301Lp3.H()) {
                            boolean z = c1015fE.a;
                            c0301Lp3.m(false);
                            return;
                        }
                        return;
                    default:
                        C0696aI c0696aI = (C0696aI) obj;
                        C0301Lp c0301Lp4 = this.b;
                        if (c0301Lp4.H()) {
                            boolean z2 = c0696aI.a;
                            c0301Lp4.r(false);
                            return;
                        }
                        return;
                }
            }
        };
        final int i2 = 1;
        this.r = new InterfaceC0162Gg(this) { // from class: WV.vp
            public final /* synthetic */ C0301Lp b;

            {
                this.b = this;
            }

            @Override // WV.InterfaceC0162Gg
            public final void accept(Object obj) {
                switch (i2) {
                    case 0:
                        C0301Lp c0301Lp = this.b;
                        if (c0301Lp.H()) {
                            c0301Lp.h(false);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        C0301Lp c0301Lp2 = this.b;
                        if (c0301Lp2.H() && num.intValue() == 80) {
                            c0301Lp2.l(false);
                            return;
                        }
                        return;
                    case 2:
                        C1015fE c1015fE = (C1015fE) obj;
                        C0301Lp c0301Lp3 = this.b;
                        if (c0301Lp3.H()) {
                            boolean z = c1015fE.a;
                            c0301Lp3.m(false);
                            return;
                        }
                        return;
                    default:
                        C0696aI c0696aI = (C0696aI) obj;
                        C0301Lp c0301Lp4 = this.b;
                        if (c0301Lp4.H()) {
                            boolean z2 = c0696aI.a;
                            c0301Lp4.r(false);
                            return;
                        }
                        return;
                }
            }
        };
        final int i3 = 2;
        this.s = new InterfaceC0162Gg(this) { // from class: WV.vp
            public final /* synthetic */ C0301Lp b;

            {
                this.b = this;
            }

            @Override // WV.InterfaceC0162Gg
            public final void accept(Object obj) {
                switch (i3) {
                    case 0:
                        C0301Lp c0301Lp = this.b;
                        if (c0301Lp.H()) {
                            c0301Lp.h(false);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        C0301Lp c0301Lp2 = this.b;
                        if (c0301Lp2.H() && num.intValue() == 80) {
                            c0301Lp2.l(false);
                            return;
                        }
                        return;
                    case 2:
                        C1015fE c1015fE = (C1015fE) obj;
                        C0301Lp c0301Lp3 = this.b;
                        if (c0301Lp3.H()) {
                            boolean z = c1015fE.a;
                            c0301Lp3.m(false);
                            return;
                        }
                        return;
                    default:
                        C0696aI c0696aI = (C0696aI) obj;
                        C0301Lp c0301Lp4 = this.b;
                        if (c0301Lp4.H()) {
                            boolean z2 = c0696aI.a;
                            c0301Lp4.r(false);
                            return;
                        }
                        return;
                }
            }
        };
        final int i4 = 3;
        this.t = new InterfaceC0162Gg(this) { // from class: WV.vp
            public final /* synthetic */ C0301Lp b;

            {
                this.b = this;
            }

            @Override // WV.InterfaceC0162Gg
            public final void accept(Object obj) {
                switch (i4) {
                    case 0:
                        C0301Lp c0301Lp = this.b;
                        if (c0301Lp.H()) {
                            c0301Lp.h(false);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        C0301Lp c0301Lp2 = this.b;
                        if (c0301Lp2.H() && num.intValue() == 80) {
                            c0301Lp2.l(false);
                            return;
                        }
                        return;
                    case 2:
                        C1015fE c1015fE = (C1015fE) obj;
                        C0301Lp c0301Lp3 = this.b;
                        if (c0301Lp3.H()) {
                            boolean z = c1015fE.a;
                            c0301Lp3.m(false);
                            return;
                        }
                        return;
                    default:
                        C0696aI c0696aI = (C0696aI) obj;
                        C0301Lp c0301Lp4 = this.b;
                        if (c0301Lp4.H()) {
                            boolean z2 = c0696aI.a;
                            c0301Lp4.r(false);
                            return;
                        }
                        return;
                }
            }
        };
        this.u = new C0041Bp(this);
        this.v = -1;
        this.A = new C0067Cp(this);
        this.B = new Object();
        this.F = new ArrayDeque();
        this.P = new RunnableC0119Ep(this);
    }

    public static HashSet C(V9 v9) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < v9.a.size(); i++) {
            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = ((C0612Xp) v9.a.get(i)).b;
            if (abstractComponentCallbacksC1117gp != null && v9.g) {
                hashSet.add(abstractComponentCallbacksC1117gp);
            }
        }
        return hashSet;
    }

    public static boolean G(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        if (!abstractComponentCallbacksC1117gp.D || !abstractComponentCallbacksC1117gp.E) {
            ArrayList e = abstractComponentCallbacksC1117gp.v.c.e();
            int size = e.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = e.get(i);
                i++;
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = (AbstractComponentCallbacksC1117gp) obj;
                if (abstractComponentCallbacksC1117gp2 != null) {
                    z = G(abstractComponentCallbacksC1117gp2);
                }
                if (z) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public static boolean I(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        if (abstractComponentCallbacksC1117gp != null) {
            if (abstractComponentCallbacksC1117gp.E) {
                if (abstractComponentCallbacksC1117gp.t == null || I(abstractComponentCallbacksC1117gp.w)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean J(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        if (abstractComponentCallbacksC1117gp != null) {
            C0301Lp c0301Lp = abstractComponentCallbacksC1117gp.t;
            if (abstractComponentCallbacksC1117gp.equals(c0301Lp.z) && J(c0301Lp.y)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final AbstractComponentCallbacksC1117gp A(int i) {
        C0508Tp c0508Tp = this.c;
        ArrayList arrayList = c0508Tp.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = (AbstractComponentCallbacksC1117gp) arrayList.get(size);
            if (abstractComponentCallbacksC1117gp != null && abstractComponentCallbacksC1117gp.x == i) {
                return abstractComponentCallbacksC1117gp;
            }
        }
        for (C0482Sp c0482Sp : c0508Tp.b.values()) {
            if (c0482Sp != null) {
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = c0482Sp.c;
                if (abstractComponentCallbacksC1117gp2.x == i) {
                    return abstractComponentCallbacksC1117gp2;
                }
            }
        }
        return null;
    }

    public final void B() {
        Iterator it = d().iterator();
        while (it.hasNext()) {
            C0852cj c0852cj = (C0852cj) it.next();
            if (c0852cj.f) {
                c0852cj.f = false;
                c0852cj.e();
            }
        }
    }

    public final ViewGroup D(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        ViewGroup viewGroup = abstractComponentCallbacksC1117gp.G;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (abstractComponentCallbacksC1117gp.y > 0 && this.x.f()) {
            View e = this.x.e(abstractComponentCallbacksC1117gp.y);
            if (e instanceof ViewGroup) {
                return (ViewGroup) e;
            }
            return null;
        }
        return null;
    }

    public final C0067Cp E() {
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.y;
        if (abstractComponentCallbacksC1117gp != null) {
            return abstractComponentCallbacksC1117gp.t.E();
        }
        return this.A;
    }

    public final C0093Dp F() {
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.y;
        if (abstractComponentCallbacksC1117gp != null) {
            return abstractComponentCallbacksC1117gp.t.F();
        }
        return this.B;
    }

    public final boolean H() {
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.y;
        if (abstractComponentCallbacksC1117gp == null) {
            return true;
        }
        if (abstractComponentCallbacksC1117gp.n() && this.y.k().H()) {
            return true;
        }
        return false;
    }

    public final void K(int i, boolean z) {
        HashMap hashMap;
        C1374kp c1374kp;
        if (this.w == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.v) {
            this.v = i;
            C0508Tp c0508Tp = this.c;
            ArrayList arrayList = c0508Tp.a;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                hashMap = c0508Tp.b;
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                C0482Sp c0482Sp = (C0482Sp) hashMap.get(((AbstractComponentCallbacksC1117gp) obj).e);
                if (c0482Sp != null) {
                    c0482Sp.k();
                }
            }
            for (C0482Sp c0482Sp2 : hashMap.values()) {
                if (c0482Sp2 != null) {
                    c0482Sp2.k();
                    AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = c0482Sp2.c;
                    if (abstractComponentCallbacksC1117gp.l && !abstractComponentCallbacksC1117gp.p()) {
                        c0508Tp.h(c0482Sp2);
                    }
                }
            }
            X();
            if (this.G && (c1374kp = this.w) != null && this.v == 7) {
                c1374kp.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void L() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp : this.c.f()) {
                if (abstractComponentCallbacksC1117gp != null) {
                    abstractComponentCallbacksC1117gp.v.L();
                }
            }
        }
    }

    public final boolean M() {
        y(false);
        x(true);
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.z;
        if (abstractComponentCallbacksC1117gp != null && abstractComponentCallbacksC1117gp.g().M()) {
            return true;
        }
        boolean N = N(this.L, this.M, -1, 0);
        if (N) {
            this.b = true;
            try {
                P(this.L, this.M);
            } finally {
                c();
            }
        }
        Z();
        if (this.K) {
            this.K = false;
            X();
        }
        this.c.b.values().removeAll(Collections.singleton(null));
        return N;
    }

    public final boolean N(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z;
        if ((i2 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        int i3 = -1;
        if (!this.d.isEmpty()) {
            if (i < 0) {
                i3 = z ? 0 : this.d.size() - 1;
            } else {
                int size = this.d.size() - 1;
                while (size >= 0) {
                    V9 v9 = (V9) this.d.get(size);
                    if (i >= 0 && i == v9.s) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    i3 = size;
                } else if (z) {
                    i3 = size;
                    while (i3 > 0) {
                        V9 v92 = (V9) this.d.get(i3 - 1);
                        if (i < 0 || i != v92.s) {
                            break;
                        }
                        i3--;
                    }
                } else if (size != this.d.size() - 1) {
                    i3 = size + 1;
                }
            }
        }
        if (i3 < 0) {
            return false;
        }
        for (int size2 = this.d.size() - 1; size2 >= i3; size2--) {
            arrayList.add((V9) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void O(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        boolean p = abstractComponentCallbacksC1117gp.p();
        if (abstractComponentCallbacksC1117gp.B && p) {
            return;
        }
        C0508Tp c0508Tp = this.c;
        synchronized (c0508Tp.a) {
            c0508Tp.a.remove(abstractComponentCallbacksC1117gp);
        }
        abstractComponentCallbacksC1117gp.k = false;
        if (G(abstractComponentCallbacksC1117gp)) {
            this.G = true;
        }
        abstractComponentCallbacksC1117gp.l = true;
        W(abstractComponentCallbacksC1117gp);
    }

    public final void P(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((V9) arrayList.get(i)).o) {
                        if (i2 != i) {
                            z(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((V9) arrayList.get(i2)).o) {
                                i2++;
                            }
                        }
                        z(arrayList, arrayList2, i, i2);
                        i = i2 - 1;
                    }
                    i++;
                }
                if (i2 != size) {
                    z(arrayList, arrayList2, i2, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [WV.Xp, java.lang.Object] */
    public final void Q(Bundle bundle) {
        C2013up c2013up;
        boolean z;
        C0482Sp c0482Sp;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle4 = bundle.getBundle(str)) != null) {
                bundle4.setClassLoader(this.w.b.getClassLoader());
                this.m.put(str.substring(7), bundle4);
            }
        }
        HashMap hashMap = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle3 = bundle.getBundle(str2)) != null) {
                bundle3.setClassLoader(this.w.b.getClassLoader());
                hashMap.put(str2.substring(9), bundle3);
            }
        }
        C0508Tp c0508Tp = this.c;
        HashMap hashMap2 = c0508Tp.c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        HashMap hashMap3 = c0508Tp.b;
        hashMap3.clear();
        ArrayList arrayList = fragmentManagerState.a;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            c2013up = this.o;
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            Bundle i2 = c0508Tp.i((String) obj, null);
            if (i2 != null) {
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = (AbstractComponentCallbacksC1117gp) this.O.b.get(((FragmentState) i2.getParcelable("state")).b);
                if (abstractComponentCallbacksC1117gp != null) {
                    c0482Sp = new C0482Sp(c2013up, c0508Tp, abstractComponentCallbacksC1117gp, i2);
                    bundle2 = i2;
                } else {
                    c0482Sp = new C0482Sp(this.o, this.c, this.w.b.getClassLoader(), E(), i2);
                    bundle2 = i2;
                }
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = c0482Sp.c;
                abstractComponentCallbacksC1117gp2.b = bundle2;
                abstractComponentCallbacksC1117gp2.t = this;
                c0482Sp.m(this.w.b.getClassLoader());
                c0508Tp.g(c0482Sp);
                c0482Sp.e = this.v;
            }
        }
        C0378Op c0378Op = this.O;
        c0378Op.getClass();
        ArrayList arrayList2 = new ArrayList(c0378Op.b.values());
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp3 = (AbstractComponentCallbacksC1117gp) obj2;
            if (hashMap3.get(abstractComponentCallbacksC1117gp3.e) == null) {
                C0378Op c0378Op2 = this.O;
                if (!c0378Op2.g) {
                    c0378Op2.b.remove(abstractComponentCallbacksC1117gp3.e);
                }
                abstractComponentCallbacksC1117gp3.t = this;
                C0482Sp c0482Sp2 = new C0482Sp(c2013up, c0508Tp, abstractComponentCallbacksC1117gp3);
                c0482Sp2.e = 1;
                c0482Sp2.k();
                abstractComponentCallbacksC1117gp3.l = true;
                c0482Sp2.k();
            }
        }
        ArrayList arrayList3 = fragmentManagerState.b;
        c0508Tp.a.clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                String str3 = (String) obj3;
                AbstractComponentCallbacksC1117gp b = c0508Tp.b(str3);
                if (b != null) {
                    c0508Tp.a(b);
                } else {
                    throw new IllegalStateException(AbstractC1915tH.a("No instantiated fragment for (", str3, ")"));
                }
            }
        }
        if (fragmentManagerState.c != null) {
            this.d = new ArrayList(fragmentManagerState.c.length);
            int i5 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.c;
                if (i5 >= backStackRecordStateArr.length) {
                    break;
                }
                BackStackRecordState backStackRecordState = backStackRecordStateArr[i5];
                backStackRecordState.getClass();
                V9 v9 = new V9(this);
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    int[] iArr = backStackRecordState.a;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    ?? obj4 = new Object();
                    obj4.a = iArr[i6];
                    obj4.h = EnumC0439Qy.b()[backStackRecordState.c[i7]];
                    obj4.i = EnumC0439Qy.b()[backStackRecordState.d[i7]];
                    int i8 = i6 + 2;
                    if (iArr[i6 + 1] != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    obj4.c = z;
                    int i9 = iArr[i8];
                    obj4.d = i9;
                    int i10 = iArr[i6 + 3];
                    obj4.e = i10;
                    int i11 = i6 + 5;
                    int i12 = iArr[i6 + 4];
                    obj4.f = i12;
                    i6 += 6;
                    int i13 = iArr[i11];
                    obj4.g = i13;
                    v9.b = i9;
                    v9.c = i10;
                    v9.d = i12;
                    v9.e = i13;
                    v9.b(obj4);
                    i7++;
                }
                v9.f = backStackRecordState.e;
                v9.h = backStackRecordState.f;
                v9.g = true;
                v9.i = backStackRecordState.h;
                v9.j = backStackRecordState.i;
                v9.k = backStackRecordState.j;
                v9.l = backStackRecordState.k;
                v9.m = backStackRecordState.l;
                v9.n = backStackRecordState.m;
                v9.o = backStackRecordState.n;
                v9.s = backStackRecordState.g;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList4 = backStackRecordState.b;
                    if (i14 < arrayList4.size()) {
                        String str4 = (String) arrayList4.get(i14);
                        if (str4 != null) {
                            ((C0612Xp) v9.a.get(i14)).b = c0508Tp.b(str4);
                        }
                        i14++;
                    }
                }
                v9.c(1);
                this.d.add(v9);
                i5++;
            }
        } else {
            this.d = new ArrayList();
        }
        this.k.set(fragmentManagerState.d);
        String str5 = fragmentManagerState.e;
        if (str5 != null) {
            AbstractComponentCallbacksC1117gp b2 = c0508Tp.b(str5);
            this.z = b2;
            q(b2);
        }
        ArrayList arrayList5 = fragmentManagerState.f;
        if (arrayList5 != null) {
            for (int i15 = 0; i15 < arrayList5.size(); i15++) {
                this.l.put((String) arrayList5.get(i15), (BackStackState) fragmentManagerState.g.get(i15));
            }
        }
        this.F = new ArrayDeque(fragmentManagerState.h);
    }

    public final Bundle R() {
        int i;
        BackStackRecordState[] backStackRecordStateArr;
        ArrayList arrayList;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        B();
        v();
        y(true);
        this.H = true;
        this.O.g = true;
        C0508Tp c0508Tp = this.c;
        c0508Tp.getClass();
        HashMap hashMap = c0508Tp.b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0482Sp c0482Sp = (C0482Sp) it.next();
            if (c0482Sp != null) {
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = c0482Sp.c;
                String str = abstractComponentCallbacksC1117gp.e;
                Bundle bundle3 = new Bundle();
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = c0482Sp.c;
                if (abstractComponentCallbacksC1117gp2.a == -1 && (bundle = abstractComponentCallbacksC1117gp2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new FragmentState(abstractComponentCallbacksC1117gp2));
                if (abstractComponentCallbacksC1117gp2.a > -1) {
                    Bundle bundle4 = new Bundle();
                    abstractComponentCallbacksC1117gp2.D(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    c0482Sp.a.j(abstractComponentCallbacksC1117gp2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    abstractComponentCallbacksC1117gp2.T.c(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle R = abstractComponentCallbacksC1117gp2.v.R();
                    if (!R.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", R);
                    }
                    if (abstractComponentCallbacksC1117gp2.H != null) {
                        c0482Sp.o();
                    }
                    SparseArray<? extends Parcelable> sparseArray = abstractComponentCallbacksC1117gp2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = abstractComponentCallbacksC1117gp2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = abstractComponentCallbacksC1117gp2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                c0508Tp.i(str, bundle3);
                arrayList2.add(abstractComponentCallbacksC1117gp.e);
            }
        }
        HashMap hashMap2 = this.c.c;
        if (!hashMap2.isEmpty()) {
            C0508Tp c0508Tp2 = this.c;
            synchronized (c0508Tp2.a) {
                try {
                    backStackRecordStateArr = null;
                    if (c0508Tp2.a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(c0508Tp2.a.size());
                        ArrayList arrayList3 = c0508Tp2.a;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((AbstractComponentCallbacksC1117gp) obj).e);
                        }
                    }
                } finally {
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                backStackRecordStateArr = new BackStackRecordState[size2];
                for (i = 0; i < size2; i++) {
                    backStackRecordStateArr[i] = new BackStackRecordState((V9) this.d.get(i));
                }
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.a = arrayList2;
            fragmentManagerState.b = arrayList;
            fragmentManagerState.c = backStackRecordStateArr;
            fragmentManagerState.d = this.k.get();
            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp3 = this.z;
            if (abstractComponentCallbacksC1117gp3 != null) {
                fragmentManagerState.e = abstractComponentCallbacksC1117gp3.e;
            }
            fragmentManagerState.f.addAll(this.l.keySet());
            fragmentManagerState.g.addAll(this.l.values());
            fragmentManagerState.h = new ArrayList(this.F);
            bundle2.putParcelable("state", fragmentManagerState);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(AbstractC0247Jn.a("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(AbstractC0247Jn.a("fragment_", str3), (Bundle) hashMap2.get(str3));
            }
        }
        return bundle2;
    }

    public final void S() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.w.c.removeCallbacks(this.P);
                    this.w.c.post(this.P);
                    Z();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void T(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp, boolean z) {
        ViewGroup D = D(abstractComponentCallbacksC1117gp);
        if (D != null && (D instanceof C1694pp)) {
            ((C1694pp) D).d = !z;
        }
    }

    public final void U(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp, EnumC0439Qy enumC0439Qy) {
        if (abstractComponentCallbacksC1117gp.equals(this.c.b(abstractComponentCallbacksC1117gp.e)) && (abstractComponentCallbacksC1117gp.u == null || abstractComponentCallbacksC1117gp.t == this)) {
            abstractComponentCallbacksC1117gp.P = enumC0439Qy;
            return;
        }
        throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC1117gp + " is not an active fragment of FragmentManager " + this);
    }

    public final void V(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        if (abstractComponentCallbacksC1117gp != null) {
            if (!abstractComponentCallbacksC1117gp.equals(this.c.b(abstractComponentCallbacksC1117gp.e)) || (abstractComponentCallbacksC1117gp.u != null && abstractComponentCallbacksC1117gp.t != this)) {
                throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC1117gp + " is not an active fragment of FragmentManager " + this);
            }
        }
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = this.z;
        this.z = abstractComponentCallbacksC1117gp;
        q(abstractComponentCallbacksC1117gp2);
        q(this.z);
    }

    public final void W(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup D = D(abstractComponentCallbacksC1117gp);
        if (D != null) {
            C1052fp c1052fp = abstractComponentCallbacksC1117gp.K;
            boolean z = false;
            if (c1052fp == null) {
                i = 0;
            } else {
                i = c1052fp.b;
            }
            if (c1052fp == null) {
                i2 = 0;
            } else {
                i2 = c1052fp.c;
            }
            int i5 = i2 + i;
            if (c1052fp == null) {
                i3 = 0;
            } else {
                i3 = c1052fp.d;
            }
            int i6 = i3 + i5;
            if (c1052fp == null) {
                i4 = 0;
            } else {
                i4 = c1052fp.e;
            }
            if (i4 + i6 > 0) {
                if (D.getTag(WJ.H1) == null) {
                    D.setTag(WJ.H1, abstractComponentCallbacksC1117gp);
                }
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = (AbstractComponentCallbacksC1117gp) D.getTag(WJ.H1);
                C1052fp c1052fp2 = abstractComponentCallbacksC1117gp.K;
                if (c1052fp2 != null) {
                    z = c1052fp2.a;
                }
                if (abstractComponentCallbacksC1117gp2.K != null) {
                    abstractComponentCallbacksC1117gp2.f().a = z;
                }
            }
        }
    }

    public final void X() {
        ArrayList d = this.c.d();
        int size = d.size();
        int i = 0;
        while (i < size) {
            Object obj = d.get(i);
            i++;
            C0482Sp c0482Sp = (C0482Sp) obj;
            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = c0482Sp.c;
            if (abstractComponentCallbacksC1117gp.I) {
                if (this.b) {
                    this.K = true;
                } else {
                    abstractComponentCallbacksC1117gp.I = false;
                    c0482Sp.k();
                }
            }
        }
    }

    public final void Y(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new DA());
        C1374kp c1374kp = this.w;
        if (c1374kp != null) {
            try {
                c1374kp.e.dump("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            u("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [WV.Qq, WV.qq] */
    /* JADX WARN: Type inference failed for: r4v5, types: [WV.Qq, WV.qq] */
    public final void Z() {
        int i;
        synchronized (this.a) {
            try {
                boolean z = true;
                if (!this.a.isEmpty()) {
                    C0015Ap c0015Ap = this.j;
                    c0015Ap.a = true;
                    ?? r4 = c0015Ap.c;
                    if (r4 != 0) {
                        r4.a();
                    }
                    return;
                }
                int size = this.d.size();
                if (this.h != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                if (size + i <= 0 || !J(this.y)) {
                    z = false;
                }
                C0015Ap c0015Ap2 = this.j;
                c0015Ap2.a = z;
                ?? r42 = c0015Ap2.c;
                if (r42 != 0) {
                    r42.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C0482Sp a(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        String str = abstractComponentCallbacksC1117gp.O;
        if (str != null) {
            AbstractC0586Wp.b(abstractComponentCallbacksC1117gp, str);
        }
        C0482Sp f = f(abstractComponentCallbacksC1117gp);
        abstractComponentCallbacksC1117gp.t = this;
        C0508Tp c0508Tp = this.c;
        c0508Tp.g(f);
        if (!abstractComponentCallbacksC1117gp.B) {
            c0508Tp.a(abstractComponentCallbacksC1117gp);
            abstractComponentCallbacksC1117gp.l = false;
            if (abstractComponentCallbacksC1117gp.H == null) {
                abstractComponentCallbacksC1117gp.L = false;
            }
            if (G(abstractComponentCallbacksC1117gp)) {
                this.G = true;
            }
        }
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, WV.S0] */
    public final void b(C1374kp c1374kp, AbstractC1630op abstractC1630op, AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        String str;
        C1374kp c1374kp2;
        if (this.w == null) {
            this.w = c1374kp;
            this.x = abstractC1630op;
            this.y = abstractComponentCallbacksC1117gp;
            CopyOnWriteArrayList copyOnWriteArrayList = this.p;
            if (abstractComponentCallbacksC1117gp != 0) {
                copyOnWriteArrayList.add(new C0145Fp(abstractComponentCallbacksC1117gp));
            } else if (c1374kp != null) {
                copyOnWriteArrayList.add(c1374kp);
            }
            if (this.y != null) {
                Z();
            }
            if (c1374kp != null) {
                C2042vG g = c1374kp.e.g();
                this.g = g;
                if (abstractComponentCallbacksC1117gp != 0) {
                    c1374kp2 = abstractComponentCallbacksC1117gp;
                } else {
                    c1374kp2 = c1374kp;
                }
                g.getClass();
                C0569Vy d = c1374kp2.d();
                if (d.c != EnumC0439Qy.a) {
                    C0015Ap c0015Ap = this.j;
                    c0015Ap.b.add(new C1850sG(g, d, c0015Ap));
                    g.d();
                    c0015Ap.c = new C1978uG(0, g, C2042vG.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
                }
            }
            boolean z = false;
            if (abstractComponentCallbacksC1117gp != 0) {
                C0378Op c0378Op = abstractComponentCallbacksC1117gp.t.O;
                HashMap hashMap = c0378Op.c;
                C0378Op c0378Op2 = (C0378Op) hashMap.get(abstractComponentCallbacksC1117gp.e);
                if (c0378Op2 == null) {
                    c0378Op2 = new C0378Op(c0378Op.e);
                    hashMap.put(abstractComponentCallbacksC1117gp.e, c0378Op2);
                }
                this.O = c0378Op2;
            } else if (c1374kp != null) {
                this.O = (C0378Op) new LY(c1374kp.e.c(), C0378Op.h).a(C0378Op.class);
            } else {
                this.O = new C0378Op(false);
            }
            C0378Op c0378Op3 = this.O;
            if (this.H || this.I) {
                z = true;
            }
            c0378Op3.g = z;
            this.c.d = c0378Op3;
            C1374kp c1374kp3 = this.w;
            if (c1374kp3 != null && abstractComponentCallbacksC1117gp == 0) {
                XM b = c1374kp3.b();
                b.c("android:support:fragments", new WM() { // from class: WV.wp
                    @Override // WV.WM
                    public final Bundle a() {
                        return C0301Lp.this.R();
                    }
                });
                Bundle a = b.a("android:support:fragments");
                if (a != null) {
                    Q(a);
                }
            }
            C1374kp c1374kp4 = this.w;
            if (c1374kp4 != null) {
                MainActivity mainActivity = c1374kp4.e;
                if (abstractComponentCallbacksC1117gp != 0) {
                    str = abstractComponentCallbacksC1117gp.e + ":";
                } else {
                    str = "";
                }
                String a2 = AbstractC0247Jn.a("FragmentManager:", str);
                String a3 = AbstractC1960u.a(a2, "StartActivityForResult");
                T0 t0 = new T0(1);
                C2333zp c2333zp = new C2333zp(this, 1);
                C0550Vf c0550Vf = mainActivity.h;
                this.C = c0550Vf.b(a3, t0, c2333zp);
                this.D = c0550Vf.b(AbstractC1960u.a(a2, "StartIntentSenderForResult"), new Object(), new C2333zp(this, 2));
                this.E = c0550Vf.b(AbstractC1960u.a(a2, "RequestPermissions"), new T0(0), new C2333zp(this, 0));
            }
            C1374kp c1374kp5 = this.w;
            if (c1374kp5 != null) {
                c1374kp5.e.f(this.q);
            }
            C1374kp c1374kp6 = this.w;
            if (c1374kp6 != null) {
                c1374kp6.e.j.add(this.r);
            }
            C1374kp c1374kp7 = this.w;
            if (c1374kp7 != null) {
                c1374kp7.e.l.add(this.s);
            }
            C1374kp c1374kp8 = this.w;
            if (c1374kp8 != null) {
                c1374kp8.e.m.add(this.t);
            }
            C1374kp c1374kp9 = this.w;
            if (c1374kp9 != null && abstractComponentCallbacksC1117gp == 0) {
                MainActivity mainActivity2 = c1374kp9.e;
                C0041Bp c0041Bp = this.u;
                DC dc = mainActivity2.c;
                dc.b.add(c0041Bp);
                dc.a.run();
                return;
            }
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    public final void c() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final HashSet d() {
        C0852cj c0852cj;
        HashSet hashSet = new HashSet();
        ArrayList d = this.c.d();
        int size = d.size();
        int i = 0;
        while (i < size) {
            Object obj = d.get(i);
            i++;
            ViewGroup viewGroup = ((C0482Sp) obj).c.G;
            if (viewGroup != null) {
                F();
                Object tag = viewGroup.getTag(WJ.j1);
                if (tag instanceof C0852cj) {
                    c0852cj = (C0852cj) tag;
                } else {
                    c0852cj = new C0852cj(viewGroup);
                    viewGroup.setTag(WJ.j1, c0852cj);
                }
                hashSet.add(c0852cj);
            }
        }
        return hashSet;
    }

    public final HashSet e(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        C0852cj c0852cj;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((V9) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = ((C0612Xp) obj).b;
                if (abstractComponentCallbacksC1117gp != null && (viewGroup = abstractComponentCallbacksC1117gp.G) != null) {
                    F();
                    Object tag = viewGroup.getTag(WJ.j1);
                    if (tag instanceof C0852cj) {
                        c0852cj = (C0852cj) tag;
                    } else {
                        c0852cj = new C0852cj(viewGroup);
                        viewGroup.setTag(WJ.j1, c0852cj);
                    }
                    hashSet.add(c0852cj);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final C0482Sp f(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        String str = abstractComponentCallbacksC1117gp.e;
        C0508Tp c0508Tp = this.c;
        C0482Sp c0482Sp = (C0482Sp) c0508Tp.b.get(str);
        if (c0482Sp != null) {
            return c0482Sp;
        }
        C0482Sp c0482Sp2 = new C0482Sp(this.o, c0508Tp, abstractComponentCallbacksC1117gp);
        c0482Sp2.m(this.w.b.getClassLoader());
        c0482Sp2.e = this.v;
        return c0482Sp2;
    }

    public final void g(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        if (!abstractComponentCallbacksC1117gp.B) {
            abstractComponentCallbacksC1117gp.B = true;
            if (abstractComponentCallbacksC1117gp.k) {
                C0508Tp c0508Tp = this.c;
                synchronized (c0508Tp.a) {
                    c0508Tp.a.remove(abstractComponentCallbacksC1117gp);
                }
                abstractComponentCallbacksC1117gp.k = false;
                if (G(abstractComponentCallbacksC1117gp)) {
                    this.G = true;
                }
                W(abstractComponentCallbacksC1117gp);
            }
        }
    }

    public final void h(boolean z) {
        if (z && this.w != null) {
            Y(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp : this.c.f()) {
            if (abstractComponentCallbacksC1117gp != null) {
                abstractComponentCallbacksC1117gp.F = true;
                if (z) {
                    abstractComponentCallbacksC1117gp.v.h(true);
                }
            }
        }
    }

    public final boolean i() {
        boolean z;
        if (this.v >= 1) {
            for (AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp : this.c.f()) {
                if (abstractComponentCallbacksC1117gp != null) {
                    if (!abstractComponentCallbacksC1117gp.A) {
                        z = abstractComponentCallbacksC1117gp.v.i();
                    } else {
                        z = false;
                    }
                    if (z) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public final boolean j(Menu menu, MenuInflater menuInflater) {
        boolean z;
        boolean z2;
        if (this.v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z3 = false;
        for (AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp : this.c.f()) {
            if (abstractComponentCallbacksC1117gp != null && I(abstractComponentCallbacksC1117gp)) {
                if (!abstractComponentCallbacksC1117gp.A) {
                    if (abstractComponentCallbacksC1117gp.D && abstractComponentCallbacksC1117gp.E) {
                        abstractComponentCallbacksC1117gp.v(menu, menuInflater);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z = z2 | abstractComponentCallbacksC1117gp.v.j(menu, menuInflater);
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(abstractComponentCallbacksC1117gp);
                    z3 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = (AbstractComponentCallbacksC1117gp) this.e.get(i);
                if (arrayList == null || !arrayList.contains(abstractComponentCallbacksC1117gp2)) {
                    abstractComponentCallbacksC1117gp2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z3;
    }

    public final void k() {
        boolean z = true;
        this.f0J = true;
        y(true);
        v();
        C1374kp c1374kp = this.w;
        C0508Tp c0508Tp = this.c;
        if (c1374kp != null) {
            z = c0508Tp.d.f;
        } else {
            MainActivity mainActivity = c1374kp.b;
            if (mainActivity != null) {
                z = true ^ mainActivity.isChangingConfigurations();
            }
        }
        if (z) {
            Iterator it = this.l.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = ((BackStackState) it.next()).a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    c0508Tp.d.c((String) obj, false);
                }
            }
        }
        t(-1);
        C1374kp c1374kp2 = this.w;
        if (c1374kp2 != null) {
            c1374kp2.e.j.remove(this.r);
        }
        C1374kp c1374kp3 = this.w;
        if (c1374kp3 != null) {
            c1374kp3.e.i.remove(this.q);
        }
        C1374kp c1374kp4 = this.w;
        if (c1374kp4 != null) {
            c1374kp4.e.l.remove(this.s);
        }
        C1374kp c1374kp5 = this.w;
        if (c1374kp5 != null) {
            c1374kp5.e.m.remove(this.t);
        }
        C1374kp c1374kp6 = this.w;
        if (c1374kp6 != null && this.y == null) {
            MainActivity mainActivity2 = c1374kp6.e;
            C0041Bp c0041Bp = this.u;
            DC dc = mainActivity2.c;
            dc.b.remove(c0041Bp);
            if (dc.c.remove(c0041Bp) == null) {
                dc.a.run();
            } else {
                throw new ClassCastException();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it2 = this.j.b.iterator();
            while (it2.hasNext()) {
                ((InterfaceC2256yc) it2.next()).cancel();
            }
            this.g = null;
        }
        V0 v0 = this.C;
        if (v0 != null) {
            v0.a();
            this.D.a();
            this.E.a();
        }
    }

    public final void l(boolean z) {
        if (z && this.w != null) {
            Y(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp : this.c.f()) {
            if (abstractComponentCallbacksC1117gp != null) {
                abstractComponentCallbacksC1117gp.F = true;
                if (z) {
                    abstractComponentCallbacksC1117gp.v.l(true);
                }
            }
        }
    }

    public final void m(boolean z) {
        if (z && this.w != null) {
            Y(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp : this.c.f()) {
            if (abstractComponentCallbacksC1117gp != null && z) {
                abstractComponentCallbacksC1117gp.v.m(true);
            }
        }
    }

    public final void n() {
        ArrayList e = this.c.e();
        int size = e.size();
        int i = 0;
        while (i < size) {
            Object obj = e.get(i);
            i++;
            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = (AbstractComponentCallbacksC1117gp) obj;
            if (abstractComponentCallbacksC1117gp != null) {
                abstractComponentCallbacksC1117gp.o();
                abstractComponentCallbacksC1117gp.v.n();
            }
        }
    }

    public final boolean o(MenuItem menuItem) {
        boolean z;
        if (this.v >= 1) {
            for (AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp : this.c.f()) {
                if (abstractComponentCallbacksC1117gp != null) {
                    if (!abstractComponentCallbacksC1117gp.A) {
                        if (abstractComponentCallbacksC1117gp.D && abstractComponentCallbacksC1117gp.E && abstractComponentCallbacksC1117gp.A(menuItem)) {
                            z = true;
                        } else {
                            z = abstractComponentCallbacksC1117gp.v.o(menuItem);
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void p() {
        if (this.v >= 1) {
            for (AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp : this.c.f()) {
                if (abstractComponentCallbacksC1117gp != null && !abstractComponentCallbacksC1117gp.A) {
                    abstractComponentCallbacksC1117gp.v.p();
                }
            }
        }
    }

    public final void q(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        if (abstractComponentCallbacksC1117gp != null) {
            if (abstractComponentCallbacksC1117gp.equals(this.c.b(abstractComponentCallbacksC1117gp.e))) {
                abstractComponentCallbacksC1117gp.t.getClass();
                boolean J2 = J(abstractComponentCallbacksC1117gp);
                Boolean bool = abstractComponentCallbacksC1117gp.j;
                if (bool == null || bool.booleanValue() != J2) {
                    abstractComponentCallbacksC1117gp.j = Boolean.valueOf(J2);
                    C0301Lp c0301Lp = abstractComponentCallbacksC1117gp.v;
                    c0301Lp.Z();
                    c0301Lp.q(c0301Lp.z);
                }
            }
        }
    }

    public final void r(boolean z) {
        if (z && this.w != null) {
            Y(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp : this.c.f()) {
            if (abstractComponentCallbacksC1117gp != null && z) {
                abstractComponentCallbacksC1117gp.v.r(true);
            }
        }
    }

    public final boolean s() {
        boolean z;
        boolean z2;
        if (this.v < 1) {
            return false;
        }
        boolean z3 = false;
        for (AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp : this.c.f()) {
            if (abstractComponentCallbacksC1117gp != null && I(abstractComponentCallbacksC1117gp)) {
                if (!abstractComponentCallbacksC1117gp.A) {
                    if (abstractComponentCallbacksC1117gp.D && abstractComponentCallbacksC1117gp.E) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z = abstractComponentCallbacksC1117gp.v.s() | z2;
                } else {
                    z = false;
                }
                if (z) {
                    z3 = true;
                }
            }
        }
        return z3;
    }

    public final void t(int i) {
        try {
            this.b = true;
            for (C0482Sp c0482Sp : this.c.b.values()) {
                if (c0482Sp != null) {
                    c0482Sp.e = i;
                }
            }
            K(i, false);
            Iterator it = d().iterator();
            while (it.hasNext()) {
                ((C0852cj) it.next()).h();
            }
            this.b = false;
            y(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.y;
        if (abstractComponentCallbacksC1117gp != null) {
            sb.append(abstractComponentCallbacksC1117gp.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            C1374kp c1374kp = this.w;
            if (c1374kp != null) {
                sb.append(c1374kp.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        int size;
        String str3;
        String a = AbstractC1960u.a(str, "    ");
        C0508Tp c0508Tp = this.c;
        c0508Tp.getClass();
        String str4 = str + "    ";
        HashMap hashMap = c0508Tp.b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C0482Sp c0482Sp : hashMap.values()) {
                printWriter.print(str);
                if (c0482Sp != null) {
                    AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = c0482Sp.c;
                    printWriter.println(abstractComponentCallbacksC1117gp);
                    abstractComponentCallbacksC1117gp.getClass();
                    printWriter.print(str4);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(abstractComponentCallbacksC1117gp.x));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(abstractComponentCallbacksC1117gp.y));
                    printWriter.print(" mTag=");
                    printWriter.println(abstractComponentCallbacksC1117gp.z);
                    printWriter.print(str4);
                    printWriter.print("mState=");
                    printWriter.print(abstractComponentCallbacksC1117gp.a);
                    printWriter.print(" mWho=");
                    printWriter.print(abstractComponentCallbacksC1117gp.e);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(abstractComponentCallbacksC1117gp.s);
                    printWriter.print(str4);
                    printWriter.print("mAdded=");
                    printWriter.print(abstractComponentCallbacksC1117gp.k);
                    printWriter.print(" mRemoving=");
                    printWriter.print(abstractComponentCallbacksC1117gp.l);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(abstractComponentCallbacksC1117gp.n);
                    printWriter.print(" mInLayout=");
                    printWriter.println(abstractComponentCallbacksC1117gp.o);
                    printWriter.print(str4);
                    printWriter.print("mHidden=");
                    printWriter.print(abstractComponentCallbacksC1117gp.A);
                    printWriter.print(" mDetached=");
                    printWriter.print(abstractComponentCallbacksC1117gp.B);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(abstractComponentCallbacksC1117gp.E);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(abstractComponentCallbacksC1117gp.D);
                    printWriter.print(str4);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(abstractComponentCallbacksC1117gp.C);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(abstractComponentCallbacksC1117gp.f6J);
                    if (abstractComponentCallbacksC1117gp.t != null) {
                        printWriter.print(str4);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(abstractComponentCallbacksC1117gp.t);
                    }
                    if (abstractComponentCallbacksC1117gp.u != null) {
                        printWriter.print(str4);
                        printWriter.print("mHost=");
                        printWriter.println(abstractComponentCallbacksC1117gp.u);
                    }
                    if (abstractComponentCallbacksC1117gp.w != null) {
                        printWriter.print(str4);
                        printWriter.print("mParentFragment=");
                        printWriter.println(abstractComponentCallbacksC1117gp.w);
                    }
                    if (abstractComponentCallbacksC1117gp.f != null) {
                        printWriter.print(str4);
                        printWriter.print("mArguments=");
                        printWriter.println(abstractComponentCallbacksC1117gp.f);
                    }
                    if (abstractComponentCallbacksC1117gp.b != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(abstractComponentCallbacksC1117gp.b);
                    }
                    if (abstractComponentCallbacksC1117gp.c != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(abstractComponentCallbacksC1117gp.c);
                    }
                    if (abstractComponentCallbacksC1117gp.d != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(abstractComponentCallbacksC1117gp.d);
                    }
                    Object obj = abstractComponentCallbacksC1117gp.g;
                    if (obj == null) {
                        C0301Lp c0301Lp = abstractComponentCallbacksC1117gp.t;
                        obj = (c0301Lp == null || (str3 = abstractComponentCallbacksC1117gp.h) == null) ? null : c0301Lp.c.b(str3);
                    }
                    if (obj != null) {
                        printWriter.print(str4);
                        printWriter.print("mTarget=");
                        printWriter.print(obj);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(abstractComponentCallbacksC1117gp.i);
                    }
                    printWriter.print(str4);
                    printWriter.print("mPopDirection=");
                    C1052fp c1052fp = abstractComponentCallbacksC1117gp.K;
                    printWriter.println(c1052fp == null ? false : c1052fp.a);
                    C1052fp c1052fp2 = abstractComponentCallbacksC1117gp.K;
                    if ((c1052fp2 == null ? 0 : c1052fp2.b) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getEnterAnim=");
                        C1052fp c1052fp3 = abstractComponentCallbacksC1117gp.K;
                        printWriter.println(c1052fp3 == null ? 0 : c1052fp3.b);
                    }
                    C1052fp c1052fp4 = abstractComponentCallbacksC1117gp.K;
                    if ((c1052fp4 == null ? 0 : c1052fp4.c) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getExitAnim=");
                        C1052fp c1052fp5 = abstractComponentCallbacksC1117gp.K;
                        printWriter.println(c1052fp5 == null ? 0 : c1052fp5.c);
                    }
                    C1052fp c1052fp6 = abstractComponentCallbacksC1117gp.K;
                    if ((c1052fp6 == null ? 0 : c1052fp6.d) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getPopEnterAnim=");
                        C1052fp c1052fp7 = abstractComponentCallbacksC1117gp.K;
                        printWriter.println(c1052fp7 == null ? 0 : c1052fp7.d);
                    }
                    C1052fp c1052fp8 = abstractComponentCallbacksC1117gp.K;
                    if ((c1052fp8 == null ? 0 : c1052fp8.e) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getPopExitAnim=");
                        C1052fp c1052fp9 = abstractComponentCallbacksC1117gp.K;
                        printWriter.println(c1052fp9 != null ? c1052fp9.e : 0);
                    }
                    if (abstractComponentCallbacksC1117gp.G != null) {
                        printWriter.print(str4);
                        printWriter.print("mContainer=");
                        printWriter.println(abstractComponentCallbacksC1117gp.G);
                    }
                    if (abstractComponentCallbacksC1117gp.H != null) {
                        printWriter.print(str4);
                        printWriter.print("mView=");
                        printWriter.println(abstractComponentCallbacksC1117gp.H);
                    }
                    if (abstractComponentCallbacksC1117gp.h() != null) {
                        C0129Ez.b(abstractComponentCallbacksC1117gp).a(str4, printWriter);
                    }
                    printWriter.print(str4);
                    printWriter.println("Child " + abstractComponentCallbacksC1117gp.v + ":");
                    abstractComponentCallbacksC1117gp.v.u(AbstractC1960u.a(str4, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = c0508Tp.a;
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = (AbstractComponentCallbacksC1117gp) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC1117gp2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp3 = (AbstractComponentCallbacksC1117gp) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC1117gp3.toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                V9 v9 = (V9) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(v9.toString());
                printWriter.print(a);
                printWriter.print("mName=");
                printWriter.print(v9.h);
                printWriter.print(" mIndex=");
                printWriter.print(v9.s);
                printWriter.print(" mCommitted=");
                printWriter.println(v9.r);
                if (v9.f != 0) {
                    printWriter.print(a);
                    printWriter.print("mTransition=#");
                    printWriter.print(Integer.toHexString(v9.f));
                }
                if (v9.b != 0 || v9.c != 0) {
                    printWriter.print(a);
                    printWriter.print("mEnterAnim=#");
                    printWriter.print(Integer.toHexString(v9.b));
                    printWriter.print(" mExitAnim=#");
                    printWriter.println(Integer.toHexString(v9.c));
                }
                if (v9.d != 0 || v9.e != 0) {
                    printWriter.print(a);
                    printWriter.print("mPopEnterAnim=#");
                    printWriter.print(Integer.toHexString(v9.d));
                    printWriter.print(" mPopExitAnim=#");
                    printWriter.println(Integer.toHexString(v9.e));
                }
                if (v9.i != 0 || v9.j != null) {
                    printWriter.print(a);
                    printWriter.print("mBreadCrumbTitleRes=#");
                    printWriter.print(Integer.toHexString(v9.i));
                    printWriter.print(" mBreadCrumbTitleText=");
                    printWriter.println(v9.j);
                }
                if (v9.k != 0 || v9.l != null) {
                    printWriter.print(a);
                    printWriter.print("mBreadCrumbShortTitleRes=#");
                    printWriter.print(Integer.toHexString(v9.k));
                    printWriter.print(" mBreadCrumbShortTitleText=");
                    printWriter.println(v9.l);
                }
                ArrayList arrayList3 = v9.a;
                if (!arrayList3.isEmpty()) {
                    printWriter.print(a);
                    printWriter.println("Operations:");
                    int size4 = arrayList3.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        C0612Xp c0612Xp = (C0612Xp) arrayList3.get(i4);
                        switch (c0612Xp.a) {
                            case 0:
                                str2 = "NULL";
                                break;
                            case 1:
                                str2 = "ADD";
                                break;
                            case 2:
                                str2 = "REPLACE";
                                break;
                            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                str2 = "REMOVE";
                                break;
                            case 4:
                                str2 = "HIDE";
                                break;
                            case 5:
                                str2 = "SHOW";
                                break;
                            case 6:
                                str2 = "DETACH";
                                break;
                            case 7:
                                str2 = "ATTACH";
                                break;
                            case 8:
                                str2 = "SET_PRIMARY_NAV";
                                break;
                            case 9:
                                str2 = "UNSET_PRIMARY_NAV";
                                break;
                            case 10:
                                str2 = "OP_SET_MAX_LIFECYCLE";
                                break;
                            default:
                                str2 = "cmd=" + c0612Xp.a;
                                break;
                        }
                        printWriter.print(a);
                        printWriter.print("  Op #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.print(str2);
                        printWriter.print(" ");
                        printWriter.println(c0612Xp.b);
                        if (c0612Xp.d != 0 || c0612Xp.e != 0) {
                            printWriter.print(a);
                            printWriter.print("enterAnim=#");
                            printWriter.print(Integer.toHexString(c0612Xp.d));
                            printWriter.print(" exitAnim=#");
                            printWriter.println(Integer.toHexString(c0612Xp.e));
                        }
                        if (c0612Xp.f != 0 || c0612Xp.g != 0) {
                            printWriter.print(a);
                            printWriter.print("popEnterAnim=#");
                            printWriter.print(Integer.toHexString(c0612Xp.f));
                            printWriter.print(" popExitAnim=#");
                            printWriter.println(Integer.toHexString(c0612Xp.g));
                        }
                    }
                }
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.k.get());
        synchronized (this.a) {
            try {
                int size5 = this.a.size();
                if (size5 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i5 = 0; i5 < size5; i5++) {
                        Object obj2 = (InterfaceC0223Ip) this.a.get(i5);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i5);
                        printWriter.print(": ");
                        printWriter.println(obj2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.x);
        if (this.y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.H);
        printWriter.print(" mStopped=");
        printWriter.print(this.I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f0J);
        if (this.G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.G);
        }
    }

    public final void v() {
        Iterator it = d().iterator();
        while (it.hasNext()) {
            ((C0852cj) it.next()).h();
        }
    }

    public final void w(InterfaceC0223Ip interfaceC0223Ip, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.f0J) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            if (this.H || this.I) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.a) {
            try {
                if (this.w == null) {
                    if (z) {
                    } else {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(interfaceC0223Ip);
                    S();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(boolean z) {
        if (!this.b) {
            if (this.w == null) {
                if (this.f0J) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            if (Looper.myLooper() == this.w.c.getLooper()) {
                if (!z && (this.H || this.I)) {
                    throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
                }
                if (this.L == null) {
                    this.L = new ArrayList();
                    this.M = new ArrayList();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    public final boolean y(boolean z) {
        boolean z2;
        V9 v9;
        x(z);
        if (!this.i && (v9 = this.h) != null) {
            v9.r = false;
            v9.d();
            this.h.e(false, false);
            this.a.add(0, this.h);
            ArrayList arrayList = this.h.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = ((C0612Xp) obj).b;
                if (abstractComponentCallbacksC1117gp != null) {
                    abstractComponentCallbacksC1117gp.m = false;
                }
            }
            this.h = null;
        }
        boolean z3 = false;
        while (true) {
            ArrayList arrayList2 = this.L;
            ArrayList arrayList3 = this.M;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    z2 = false;
                } else {
                    try {
                        int size2 = this.a.size();
                        z2 = false;
                        for (int i2 = 0; i2 < size2; i2++) {
                            z2 |= ((InterfaceC0223Ip) this.a.get(i2)).a(arrayList2, arrayList3);
                        }
                    } finally {
                    }
                }
            }
            if (!z2) {
                break;
            }
            z3 = true;
            this.b = true;
            try {
                P(this.L, this.M);
            } finally {
                c();
            }
        }
        Z();
        if (this.K) {
            this.K = false;
            X();
        }
        this.c.b.values().removeAll(Collections.singleton(null));
        return z3;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:142:0x023a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:186:0x0343. Please report as an issue. */
    public final void z(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        Object obj;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        boolean z3;
        int i7;
        int i8;
        int i9 = i;
        boolean z4 = ((V9) arrayList.get(i9)).o;
        ArrayList arrayList3 = this.N;
        if (arrayList3 == null) {
            this.N = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.N;
        C0508Tp c0508Tp = this.c;
        arrayList4.addAll(c0508Tp.f());
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.z;
        int i10 = i9;
        boolean z5 = false;
        while (true) {
            int i11 = 1;
            if (i10 < i2) {
                V9 v9 = (V9) arrayList.get(i10);
                if (!((Boolean) arrayList2.get(i10)).booleanValue()) {
                    ArrayList arrayList5 = this.N;
                    int i12 = 0;
                    while (true) {
                        ArrayList arrayList6 = v9.a;
                        if (i12 < arrayList6.size()) {
                            C0612Xp c0612Xp = (C0612Xp) arrayList6.get(i12);
                            boolean z6 = z4;
                            int i13 = c0612Xp.a;
                            if (i13 != i11) {
                                i5 = i10;
                                if (i13 != 2) {
                                    if (i13 == 3 || i13 == 6) {
                                        arrayList5.remove(c0612Xp.b);
                                        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = c0612Xp.b;
                                        if (abstractComponentCallbacksC1117gp2 == abstractComponentCallbacksC1117gp) {
                                            arrayList6.add(i12, new C0612Xp(9, abstractComponentCallbacksC1117gp2));
                                            i12++;
                                            z3 = z5;
                                            abstractComponentCallbacksC1117gp = null;
                                            i6 = 1;
                                        }
                                    } else if (i13 == 7) {
                                        i6 = 1;
                                    } else if (i13 == 8) {
                                        arrayList6.add(i12, new C0612Xp(9, abstractComponentCallbacksC1117gp, 0));
                                        c0612Xp.c = true;
                                        i12++;
                                        abstractComponentCallbacksC1117gp = c0612Xp.b;
                                    }
                                    z3 = z5;
                                    i6 = 1;
                                } else {
                                    AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp3 = c0612Xp.b;
                                    int i14 = abstractComponentCallbacksC1117gp3.y;
                                    int size = arrayList5.size() - 1;
                                    boolean z7 = false;
                                    while (size >= 0) {
                                        int i15 = size;
                                        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp4 = (AbstractComponentCallbacksC1117gp) arrayList5.get(size);
                                        boolean z8 = z5;
                                        if (abstractComponentCallbacksC1117gp4.y != i14) {
                                            i7 = i14;
                                        } else if (abstractComponentCallbacksC1117gp4 == abstractComponentCallbacksC1117gp3) {
                                            i7 = i14;
                                            z7 = true;
                                        } else {
                                            if (abstractComponentCallbacksC1117gp4 == abstractComponentCallbacksC1117gp) {
                                                i7 = i14;
                                                i8 = 0;
                                                arrayList6.add(i12, new C0612Xp(9, abstractComponentCallbacksC1117gp4, 0));
                                                i12++;
                                                abstractComponentCallbacksC1117gp = null;
                                            } else {
                                                i7 = i14;
                                                i8 = 0;
                                            }
                                            C0612Xp c0612Xp2 = new C0612Xp(3, abstractComponentCallbacksC1117gp4, i8);
                                            c0612Xp2.d = c0612Xp.d;
                                            c0612Xp2.f = c0612Xp.f;
                                            c0612Xp2.e = c0612Xp.e;
                                            c0612Xp2.g = c0612Xp.g;
                                            arrayList6.add(i12, c0612Xp2);
                                            arrayList5.remove(abstractComponentCallbacksC1117gp4);
                                            i12++;
                                            abstractComponentCallbacksC1117gp = abstractComponentCallbacksC1117gp;
                                        }
                                        size = i15 - 1;
                                        i14 = i7;
                                        z5 = z8;
                                    }
                                    z3 = z5;
                                    i6 = 1;
                                    if (z7) {
                                        arrayList6.remove(i12);
                                        i12--;
                                    } else {
                                        c0612Xp.a = 1;
                                        c0612Xp.c = true;
                                        arrayList5.add(abstractComponentCallbacksC1117gp3);
                                    }
                                }
                                i12 += i6;
                                i11 = i6;
                                z4 = z6;
                                i10 = i5;
                                z5 = z3;
                            } else {
                                i5 = i10;
                                i6 = i11;
                            }
                            z3 = z5;
                            arrayList5.add(c0612Xp.b);
                            i12 += i6;
                            i11 = i6;
                            z4 = z6;
                            i10 = i5;
                            z5 = z3;
                        } else {
                            z = z4;
                            i4 = i10;
                            z2 = z5;
                        }
                    }
                } else {
                    z = z4;
                    i4 = i10;
                    z2 = z5;
                    int i16 = 1;
                    ArrayList arrayList7 = this.N;
                    ArrayList arrayList8 = v9.a;
                    int size2 = arrayList8.size() - 1;
                    while (size2 >= 0) {
                        C0612Xp c0612Xp3 = (C0612Xp) arrayList8.get(size2);
                        int i17 = c0612Xp3.a;
                        if (i17 != i16) {
                            if (i17 != 3) {
                                switch (i17) {
                                    case 8:
                                        abstractComponentCallbacksC1117gp = null;
                                        break;
                                    case 9:
                                        abstractComponentCallbacksC1117gp = c0612Xp3.b;
                                        break;
                                    case 10:
                                        c0612Xp3.i = c0612Xp3.h;
                                        break;
                                }
                                size2--;
                                i16 = 1;
                            }
                            arrayList7.add(c0612Xp3.b);
                            size2--;
                            i16 = 1;
                        }
                        arrayList7.remove(c0612Xp3.b);
                        size2--;
                        i16 = 1;
                    }
                }
                z5 = z2 || v9.g;
                i10 = i4 + 1;
                z4 = z;
            } else {
                boolean z9 = z4;
                boolean z10 = z5;
                this.N.clear();
                if (!z9 && this.v >= 1) {
                    for (int i18 = i9; i18 < i2; i18++) {
                        ArrayList arrayList9 = ((V9) arrayList.get(i18)).a;
                        int size3 = arrayList9.size();
                        int i19 = 0;
                        while (i19 < size3) {
                            Object obj2 = arrayList9.get(i19);
                            i19++;
                            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp5 = ((C0612Xp) obj2).b;
                            if (abstractComponentCallbacksC1117gp5 != null && abstractComponentCallbacksC1117gp5.t != null) {
                                c0508Tp.g(f(abstractComponentCallbacksC1117gp5));
                            }
                        }
                    }
                }
                int i20 = i9;
                while (i20 < i2) {
                    V9 v92 = (V9) arrayList.get(i20);
                    if (((Boolean) arrayList2.get(i20)).booleanValue()) {
                        v92.c(-1);
                        ArrayList arrayList10 = v92.a;
                        boolean z11 = true;
                        for (int size4 = arrayList10.size() - 1; size4 >= 0; size4--) {
                            C0612Xp c0612Xp4 = (C0612Xp) arrayList10.get(size4);
                            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp6 = c0612Xp4.b;
                            if (abstractComponentCallbacksC1117gp6 != null) {
                                if (abstractComponentCallbacksC1117gp6.K != null) {
                                    abstractComponentCallbacksC1117gp6.f().a = z11;
                                }
                                int i21 = v92.f;
                                int i22 = 8194;
                                int i23 = 4097;
                                if (i21 != 4097) {
                                    if (i21 != 8194) {
                                        i22 = 4100;
                                        i23 = 8197;
                                        if (i21 != 8197) {
                                            if (i21 == 4099) {
                                                i22 = 4099;
                                            } else if (i21 != 4100) {
                                                i22 = 0;
                                            }
                                        }
                                    }
                                    i22 = i23;
                                }
                                if (abstractComponentCallbacksC1117gp6.K != null || i22 != 0) {
                                    abstractComponentCallbacksC1117gp6.f();
                                    abstractComponentCallbacksC1117gp6.K.f = i22;
                                }
                                abstractComponentCallbacksC1117gp6.f();
                                abstractComponentCallbacksC1117gp6.K.getClass();
                            }
                            int i24 = c0612Xp4.a;
                            C0301Lp c0301Lp = v92.q;
                            switch (i24) {
                                case 1:
                                    abstractComponentCallbacksC1117gp6.L(c0612Xp4.d, c0612Xp4.e, c0612Xp4.f, c0612Xp4.g);
                                    z11 = true;
                                    c0301Lp.T(abstractComponentCallbacksC1117gp6, true);
                                    c0301Lp.O(abstractComponentCallbacksC1117gp6);
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + c0612Xp4.a);
                                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                    abstractComponentCallbacksC1117gp6.L(c0612Xp4.d, c0612Xp4.e, c0612Xp4.f, c0612Xp4.g);
                                    c0301Lp.a(abstractComponentCallbacksC1117gp6);
                                    z11 = true;
                                case 4:
                                    abstractComponentCallbacksC1117gp6.L(c0612Xp4.d, c0612Xp4.e, c0612Xp4.f, c0612Xp4.g);
                                    c0301Lp.getClass();
                                    if (abstractComponentCallbacksC1117gp6.A) {
                                        abstractComponentCallbacksC1117gp6.A = false;
                                        abstractComponentCallbacksC1117gp6.L = !abstractComponentCallbacksC1117gp6.L;
                                    }
                                    z11 = true;
                                case 5:
                                    abstractComponentCallbacksC1117gp6.L(c0612Xp4.d, c0612Xp4.e, c0612Xp4.f, c0612Xp4.g);
                                    c0301Lp.T(abstractComponentCallbacksC1117gp6, true);
                                    if (!abstractComponentCallbacksC1117gp6.A) {
                                        abstractComponentCallbacksC1117gp6.A = true;
                                        abstractComponentCallbacksC1117gp6.L = !abstractComponentCallbacksC1117gp6.L;
                                        c0301Lp.W(abstractComponentCallbacksC1117gp6);
                                    }
                                    z11 = true;
                                case 6:
                                    abstractComponentCallbacksC1117gp6.L(c0612Xp4.d, c0612Xp4.e, c0612Xp4.f, c0612Xp4.g);
                                    c0301Lp.getClass();
                                    if (abstractComponentCallbacksC1117gp6.B) {
                                        abstractComponentCallbacksC1117gp6.B = false;
                                        if (!abstractComponentCallbacksC1117gp6.k) {
                                            c0301Lp.c.a(abstractComponentCallbacksC1117gp6);
                                            if (G(abstractComponentCallbacksC1117gp6)) {
                                                c0301Lp.G = true;
                                            }
                                        }
                                    }
                                    z11 = true;
                                case 7:
                                    abstractComponentCallbacksC1117gp6.L(c0612Xp4.d, c0612Xp4.e, c0612Xp4.f, c0612Xp4.g);
                                    c0301Lp.T(abstractComponentCallbacksC1117gp6, true);
                                    c0301Lp.g(abstractComponentCallbacksC1117gp6);
                                    z11 = true;
                                case 8:
                                    c0301Lp.V(null);
                                    z11 = true;
                                case 9:
                                    c0301Lp.V(abstractComponentCallbacksC1117gp6);
                                    z11 = true;
                                case 10:
                                    c0301Lp.U(abstractComponentCallbacksC1117gp6, c0612Xp4.h);
                                    z11 = true;
                            }
                        }
                    } else {
                        v92.c(1);
                        ArrayList arrayList11 = v92.a;
                        int size5 = arrayList11.size();
                        int i25 = 0;
                        while (i25 < size5) {
                            C0612Xp c0612Xp5 = (C0612Xp) arrayList11.get(i25);
                            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp7 = c0612Xp5.b;
                            if (abstractComponentCallbacksC1117gp7 != null) {
                                if (abstractComponentCallbacksC1117gp7.K != null) {
                                    abstractComponentCallbacksC1117gp7.f().a = false;
                                }
                                int i26 = v92.f;
                                if (abstractComponentCallbacksC1117gp7.K != null || i26 != 0) {
                                    abstractComponentCallbacksC1117gp7.f();
                                    abstractComponentCallbacksC1117gp7.K.f = i26;
                                }
                                abstractComponentCallbacksC1117gp7.f();
                                abstractComponentCallbacksC1117gp7.K.getClass();
                            }
                            int i27 = c0612Xp5.a;
                            C0301Lp c0301Lp2 = v92.q;
                            switch (i27) {
                                case 1:
                                    i3 = i20;
                                    abstractComponentCallbacksC1117gp7.L(c0612Xp5.d, c0612Xp5.e, c0612Xp5.f, c0612Xp5.g);
                                    c0301Lp2.T(abstractComponentCallbacksC1117gp7, false);
                                    c0301Lp2.a(abstractComponentCallbacksC1117gp7);
                                    i25++;
                                    i20 = i3;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + c0612Xp5.a);
                                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                    i3 = i20;
                                    abstractComponentCallbacksC1117gp7.L(c0612Xp5.d, c0612Xp5.e, c0612Xp5.f, c0612Xp5.g);
                                    c0301Lp2.O(abstractComponentCallbacksC1117gp7);
                                    i25++;
                                    i20 = i3;
                                case 4:
                                    i3 = i20;
                                    abstractComponentCallbacksC1117gp7.L(c0612Xp5.d, c0612Xp5.e, c0612Xp5.f, c0612Xp5.g);
                                    c0301Lp2.getClass();
                                    if (!abstractComponentCallbacksC1117gp7.A) {
                                        abstractComponentCallbacksC1117gp7.A = true;
                                        abstractComponentCallbacksC1117gp7.L = !abstractComponentCallbacksC1117gp7.L;
                                        c0301Lp2.W(abstractComponentCallbacksC1117gp7);
                                    }
                                    i25++;
                                    i20 = i3;
                                case 5:
                                    i3 = i20;
                                    abstractComponentCallbacksC1117gp7.L(c0612Xp5.d, c0612Xp5.e, c0612Xp5.f, c0612Xp5.g);
                                    c0301Lp2.T(abstractComponentCallbacksC1117gp7, false);
                                    if (abstractComponentCallbacksC1117gp7.A) {
                                        abstractComponentCallbacksC1117gp7.A = false;
                                        abstractComponentCallbacksC1117gp7.L = !abstractComponentCallbacksC1117gp7.L;
                                    }
                                    i25++;
                                    i20 = i3;
                                case 6:
                                    i3 = i20;
                                    abstractComponentCallbacksC1117gp7.L(c0612Xp5.d, c0612Xp5.e, c0612Xp5.f, c0612Xp5.g);
                                    c0301Lp2.g(abstractComponentCallbacksC1117gp7);
                                    i25++;
                                    i20 = i3;
                                case 7:
                                    i3 = i20;
                                    abstractComponentCallbacksC1117gp7.L(c0612Xp5.d, c0612Xp5.e, c0612Xp5.f, c0612Xp5.g);
                                    c0301Lp2.T(abstractComponentCallbacksC1117gp7, false);
                                    if (abstractComponentCallbacksC1117gp7.B) {
                                        abstractComponentCallbacksC1117gp7.B = false;
                                        if (!abstractComponentCallbacksC1117gp7.k) {
                                            c0301Lp2.c.a(abstractComponentCallbacksC1117gp7);
                                            if (G(abstractComponentCallbacksC1117gp7)) {
                                                c0301Lp2.G = true;
                                            }
                                        }
                                    }
                                    i25++;
                                    i20 = i3;
                                case 8:
                                    c0301Lp2.V(abstractComponentCallbacksC1117gp7);
                                    i3 = i20;
                                    i25++;
                                    i20 = i3;
                                case 9:
                                    c0301Lp2.V(null);
                                    i3 = i20;
                                    i25++;
                                    i20 = i3;
                                case 10:
                                    c0301Lp2.U(abstractComponentCallbacksC1117gp7, c0612Xp5.i);
                                    i3 = i20;
                                    i25++;
                                    i20 = i3;
                            }
                        }
                    }
                    i20++;
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                ArrayList arrayList12 = this.n;
                if (z10 && !arrayList12.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int size6 = arrayList.size();
                    int i28 = 0;
                    while (i28 < size6) {
                        Object obj3 = arrayList.get(i28);
                        i28++;
                        linkedHashSet.addAll(C((V9) obj3));
                    }
                    if (this.h == null) {
                        int size7 = arrayList12.size();
                        int i29 = 0;
                        while (i29 < size7) {
                            Object obj4 = arrayList12.get(i29);
                            i29++;
                            if (obj4 == null) {
                                Iterator it = linkedHashSet.iterator();
                                if (it.hasNext()) {
                                    throw null;
                                }
                            } else {
                                throw new ClassCastException();
                            }
                        }
                        int size8 = arrayList12.size();
                        int i30 = 0;
                        while (i30 < size8) {
                            Object obj5 = arrayList12.get(i30);
                            i30++;
                            if (obj5 == null) {
                                Iterator it2 = linkedHashSet.iterator();
                                if (it2.hasNext()) {
                                    throw null;
                                }
                            } else {
                                throw new ClassCastException();
                            }
                        }
                    }
                }
                for (int i31 = i9; i31 < i2; i31++) {
                    V9 v93 = (V9) arrayList.get(i31);
                    if (booleanValue) {
                        for (int size9 = v93.a.size() - 1; size9 >= 0; size9--) {
                            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp8 = ((C0612Xp) v93.a.get(size9)).b;
                            if (abstractComponentCallbacksC1117gp8 != null) {
                                f(abstractComponentCallbacksC1117gp8).k();
                            }
                        }
                    } else {
                        ArrayList arrayList13 = v93.a;
                        int size10 = arrayList13.size();
                        int i32 = 0;
                        while (i32 < size10) {
                            Object obj6 = arrayList13.get(i32);
                            i32++;
                            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp9 = ((C0612Xp) obj6).b;
                            if (abstractComponentCallbacksC1117gp9 != null) {
                                f(abstractComponentCallbacksC1117gp9).k();
                            }
                        }
                    }
                }
                K(this.v, true);
                Iterator it3 = e(arrayList, i9, i2).iterator();
                while (it3.hasNext()) {
                    C0852cj c0852cj = (C0852cj) it3.next();
                    c0852cj.e = booleanValue;
                    synchronized (c0852cj.b) {
                        try {
                            c0852cj.k();
                            ArrayList arrayList14 = c0852cj.b;
                            ListIterator listIterator = arrayList14.listIterator(arrayList14.size());
                            while (true) {
                                if (listIterator.hasPrevious()) {
                                    obj = listIterator.previous();
                                    C2180xQ c2180xQ = (C2180xQ) obj;
                                    View view = c2180xQ.c.H;
                                    char c = 4;
                                    if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                                        int visibility = view.getVisibility();
                                        if (visibility == 0) {
                                            c = 2;
                                        } else if (visibility != 4) {
                                            if (visibility != 8) {
                                                throw new IllegalArgumentException("Unknown visibility " + visibility);
                                            }
                                            c = 3;
                                        }
                                    }
                                    if (c2180xQ.a != 2 || c == 2) {
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            c0852cj.f = false;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    c0852cj.e();
                }
                while (i9 < i2) {
                    V9 v94 = (V9) arrayList.get(i9);
                    if (((Boolean) arrayList2.get(i9)).booleanValue() && v94.s >= 0) {
                        v94.s = -1;
                    }
                    if (v94.p != null) {
                        for (int i33 = 0; i33 < v94.p.size(); i33++) {
                            ((Runnable) v94.p.get(i33)).run();
                        }
                        v94.p = null;
                    }
                    i9++;
                }
                if (!z10 || arrayList12.size() <= 0) {
                    return;
                }
                arrayList12.get(0).getClass();
                throw new ClassCastException();
            }
        }
    }
}
