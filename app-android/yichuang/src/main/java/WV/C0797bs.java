package WV;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.ConnectionInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.bs, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0797bs implements InterfaceC0536Ur, InterfaceC0562Vr {
    public final A2 b;
    public final R2 c;
    public final C0006Ag d;
    public final int g;
    public final BinderC1795rP h;
    public boolean i;
    public final /* synthetic */ C1055fs m;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList j = new ArrayList();
    public ConnectionResult k = null;
    public int l = 0;

    public C0797bs(C1055fs c1055fs, AbstractC0406Pr abstractC0406Pr) {
        this.m = c1055fs;
        Looper looper = c1055fs.m.getLooper();
        C0238Je a = abstractC0406Pr.a();
        A2 a2 = abstractC0406Pr.d.a.a(abstractC0406Pr.a, looper, new C0264Ke(a.a, a.b, a.c), abstractC0406Pr.e, this, this);
        C1902t4 c1902t4 = abstractC0406Pr.c;
        if (c1902t4 != null && (a2 instanceof com.google.android.gms.common.internal.a)) {
            ((com.google.android.gms.common.internal.a) a2).s = c1902t4;
        } else {
            String str = abstractC0406Pr.b;
            if (str != null && (a2 instanceof com.google.android.gms.common.internal.a)) {
                ((com.google.android.gms.common.internal.a) a2).r = str;
            }
        }
        this.b = a2;
        this.c = abstractC0406Pr.f;
        this.d = new C0006Ag();
        this.g = abstractC0406Pr.h;
        if (a2.a()) {
            Context context = c1055fs.e;
            HandlerC0710aW handlerC0710aW = c1055fs.m;
            C0238Je a3 = abstractC0406Pr.a();
            this.h = new BinderC1795rP(context, handlerC0710aW, new C0264Ke(a3.a, a3.b, a3.c));
            return;
        }
        this.h = null;
    }

    public final void a(ConnectionResult connectionResult) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (AbstractC1147hG.a(connectionResult, ConnectionResult.e)) {
                    com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) this.b;
                    if (!aVar.q() || aVar.b == null) {
                        throw new RuntimeException("Failed to connect when checking package");
                    }
                }
                throw null;
            }
            throw new ClassCastException();
        }
        hashSet.clear();
    }

    public final boolean b(I2 i2) {
        Feature feature;
        Feature[] featureArr;
        if (!(i2 instanceof E2)) {
            A2 a2 = this.b;
            i2.e(this.d, a2.a());
            try {
                i2.d(this);
                return true;
            } catch (DeadObjectException unused) {
                t(1);
                ((com.google.android.gms.common.internal.a) a2).g("DeadObjectException thrown while running ApiCallRunner.");
            }
        } else {
            E2 e2 = (E2) i2;
            Feature[] f = e2.f(this);
            if (f != null && f.length != 0) {
                ConnectionInfo connectionInfo = ((com.google.android.gms.common.internal.a) this.b).v;
                if (connectionInfo == null) {
                    featureArr = null;
                } else {
                    featureArr = connectionInfo.b;
                }
                if (featureArr == null) {
                    featureArr = new Feature[0];
                }
                C2243yP c2243yP = new C2243yP(featureArr.length);
                for (Feature feature2 : featureArr) {
                    c2243yP.put(feature2.a, Long.valueOf(feature2.S()));
                }
                int length = f.length;
                for (int i = 0; i < length; i++) {
                    feature = f[i];
                    Long l = (Long) c2243yP.get(feature.a);
                    if (l == null || l.longValue() < feature.S()) {
                        break;
                    }
                }
            }
            feature = null;
            if (feature == null) {
                A2 a22 = this.b;
                i2.e(this.d, a22.a());
                try {
                    i2.d(this);
                    return true;
                } catch (DeadObjectException unused2) {
                    t(1);
                    ((com.google.android.gms.common.internal.a) a22).g("DeadObjectException thrown while running ApiCallRunner.");
                }
            } else {
                Log.w("GoogleApiManager", this.b.getClass().getName() + " could not execute call because it requires feature (" + feature.a + ", " + feature.S() + ").");
                if (this.m.n && e2.g(this)) {
                    C0861cs c0861cs = new C0861cs(this.c, feature);
                    ArrayList arrayList = this.j;
                    int indexOf = arrayList.indexOf(c0861cs);
                    C1055fs c1055fs = this.m;
                    if (indexOf >= 0) {
                        C0861cs c0861cs2 = (C0861cs) arrayList.get(indexOf);
                        c1055fs.m.removeMessages(15, c0861cs2);
                        HandlerC0710aW handlerC0710aW = c1055fs.m;
                        handlerC0710aW.sendMessageDelayed(Message.obtain(handlerC0710aW, 15, c0861cs2), 5000L);
                    } else {
                        arrayList.add(c0861cs);
                        HandlerC0710aW handlerC0710aW2 = c1055fs.m;
                        handlerC0710aW2.sendMessageDelayed(Message.obtain(handlerC0710aW2, 15, c0861cs), 5000L);
                        HandlerC0710aW handlerC0710aW3 = c1055fs.m;
                        handlerC0710aW3.sendMessageDelayed(Message.obtain(handlerC0710aW3, 16, c0861cs), 120000L);
                        ConnectionResult connectionResult = new ConnectionResult(2, null);
                        if (!o(connectionResult)) {
                            c1055fs.f(connectionResult, this.g);
                        }
                    }
                    return false;
                }
                e2.c(new UnsupportedApiCallException(feature));
                return true;
            }
        }
        return true;
    }

    public final void c() {
        C1055fs c1055fs = this.m;
        HandlerC0710aW handlerC0710aW = c1055fs.m;
        A2 a2 = this.b;
        com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) a2;
        if (!aVar.q() && !aVar.r()) {
            try {
                int a = c1055fs.g.a(c1055fs.e, a2);
                if (a != 0) {
                    ConnectionResult connectionResult = new ConnectionResult(a, null);
                    Log.w("GoogleApiManager", "The service for " + a2.getClass().getName() + " is not available: " + String.valueOf(connectionResult));
                    i(connectionResult, null);
                    return;
                }
                C0990es c0990es = new C0990es(c1055fs, a2, this.c);
                if (a2.a()) {
                    BinderC1795rP binderC1795rP = this.h;
                    C1604oP c1604oP = binderC1795rP.f;
                    if (c1604oP != null) {
                        c1604oP.f();
                    }
                    Integer valueOf = Integer.valueOf(System.identityHashCode(binderC1795rP));
                    C0264Ke c0264Ke = binderC1795rP.e;
                    c0264Ke.f = valueOf;
                    HandlerC0710aW handlerC0710aW2 = binderC1795rP.b;
                    binderC1795rP.f = (C1604oP) binderC1795rP.c.a(binderC1795rP.a, handlerC0710aW2.getLooper(), c0264Ke, c0264Ke.e, binderC1795rP, binderC1795rP);
                    binderC1795rP.g = c0990es;
                    Set set = binderC1795rP.d;
                    if (set != null && !set.isEmpty()) {
                        C1604oP c1604oP2 = binderC1795rP.f;
                        c1604oP2.getClass();
                        c1604oP2.i = new C0208Ia(c1604oP2);
                        c1604oP2.t(2, null);
                    } else {
                        handlerC0710aW2.post(new RunnableC1668pP(binderC1795rP));
                    }
                }
                try {
                    com.google.android.gms.common.internal.a aVar2 = (com.google.android.gms.common.internal.a) a2;
                    aVar2.i = c0990es;
                    aVar2.t(2, null);
                } catch (SecurityException e) {
                    i(new ConnectionResult(10), e);
                }
            } catch (IllegalStateException e2) {
                i(new ConnectionResult(10), e2);
            }
        }
    }

    public final void d(I2 i2) {
        HandlerC0710aW handlerC0710aW = this.m.m;
        boolean q = ((com.google.android.gms.common.internal.a) this.b).q();
        LinkedList linkedList = this.a;
        if (q) {
            if (b(i2)) {
                l();
                return;
            } else {
                linkedList.add(i2);
                return;
            }
        }
        linkedList.add(i2);
        ConnectionResult connectionResult = this.k;
        if (connectionResult != null && connectionResult.b != 0 && connectionResult.c != null) {
            i(connectionResult, null);
        } else {
            c();
        }
    }

    public final void e(Status status) {
        HandlerC0710aW handlerC0710aW = this.m.m;
        f(status, null, false);
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        HandlerC0710aW handlerC0710aW = this.m.m;
        boolean z3 = false;
        if (status == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (runtimeException == null) {
            z3 = true;
        }
        if (z2 != z3) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                I2 i2 = (I2) it.next();
                if (!z || i2.a == 2) {
                    if (status != null) {
                        i2.b(status);
                    } else {
                        i2.c(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        throw new IllegalArgumentException("Status XOR exception should be null");
    }

    public final void g() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            I2 i2 = (I2) obj;
            if (((com.google.android.gms.common.internal.a) this.b).q()) {
                if (b(i2)) {
                    linkedList.remove(i2);
                }
            } else {
                return;
            }
        }
    }

    public final void h() {
        A2 a2 = this.b;
        C1055fs c1055fs = this.m;
        HandlerC0710aW handlerC0710aW = c1055fs.m;
        this.k = null;
        a(ConnectionResult.e);
        if (this.i) {
            HandlerC0710aW handlerC0710aW2 = c1055fs.m;
            R2 r2 = this.c;
            handlerC0710aW2.removeMessages(11, r2);
            c1055fs.m.removeMessages(9, r2);
            this.i = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            GK gk = ((EK) it.next()).a;
            try {
                gk.b.a.accept(a2, new C2183xT());
            } catch (DeadObjectException unused) {
                t(3);
                ((com.google.android.gms.common.internal.a) a2).g("DeadObjectException thrown while calling register listener method.");
            } catch (RemoteException | RuntimeException e) {
                Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                it.remove();
            }
        }
        g();
        l();
    }

    public final void i(ConnectionResult connectionResult, RuntimeException runtimeException) {
        C1604oP c1604oP;
        HandlerC0710aW handlerC0710aW = this.m.m;
        BinderC1795rP binderC1795rP = this.h;
        if (binderC1795rP != null && (c1604oP = binderC1795rP.f) != null) {
            c1604oP.f();
        }
        C1055fs c1055fs = this.m;
        HandlerC0710aW handlerC0710aW2 = c1055fs.m;
        this.k = null;
        C0484Sr c0484Sr = c1055fs.g;
        synchronized (c0484Sr.a) {
            c0484Sr.a.clear();
        }
        a(connectionResult);
        if ((this.b instanceof C0902dU) && connectionResult.b != 24) {
            C1055fs c1055fs2 = this.m;
            c1055fs2.b = true;
            HandlerC0710aW handlerC0710aW3 = c1055fs2.m;
            handlerC0710aW3.sendMessageDelayed(handlerC0710aW3.obtainMessage(19), 300000L);
        }
        int i = connectionResult.b;
        if (i == 4) {
            e(C1055fs.p);
            return;
        }
        if (i == 25) {
            e(C1055fs.g(this.c, connectionResult));
            return;
        }
        if (this.a.isEmpty()) {
            this.k = connectionResult;
            return;
        }
        if (runtimeException != null) {
            HandlerC0710aW handlerC0710aW4 = this.m.m;
            f(null, runtimeException, false);
            return;
        }
        if (!this.m.n) {
            e(C1055fs.g(this.c, connectionResult));
            return;
        }
        f(C1055fs.g(this.c, connectionResult), null, true);
        if (!this.a.isEmpty() && !o(connectionResult) && !this.m.f(connectionResult, this.g)) {
            if (connectionResult.b == 18) {
                this.i = true;
            }
            if (this.i) {
                HandlerC0710aW handlerC0710aW5 = this.m.m;
                Message obtain = Message.obtain(handlerC0710aW5, 9, this.c);
                this.m.getClass();
                handlerC0710aW5.sendMessageDelayed(obtain, 5000L);
                return;
            }
            e(C1055fs.g(this.c, connectionResult));
        }
    }

    public final void j(int i) {
        HandlerC0710aW handlerC0710aW = this.m.m;
        this.k = null;
        this.i = true;
        C0006Ag c0006Ag = this.d;
        String str = ((com.google.android.gms.common.internal.a) this.b).a;
        c0006Ag.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        c0006Ag.a(true, new Status(20, sb.toString(), null, null));
        HandlerC0710aW handlerC0710aW2 = this.m.m;
        Message obtain = Message.obtain(handlerC0710aW2, 9, this.c);
        this.m.getClass();
        handlerC0710aW2.sendMessageDelayed(obtain, 5000L);
        HandlerC0710aW handlerC0710aW3 = this.m.m;
        Message obtain2 = Message.obtain(handlerC0710aW3, 11, this.c);
        this.m.getClass();
        handlerC0710aW3.sendMessageDelayed(obtain2, 120000L);
        C0484Sr c0484Sr = this.m.g;
        synchronized (c0484Sr.a) {
            c0484Sr.a.clear();
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            FK fk = ((EK) it.next()).c;
        }
    }

    public final void k(ConnectionResult connectionResult) {
        HandlerC0710aW handlerC0710aW = this.m.m;
        A2 a2 = this.b;
        ((com.google.android.gms.common.internal.a) a2).g("onSignInFailed for " + a2.getClass().getName() + " with " + String.valueOf(connectionResult));
        i(connectionResult, null);
    }

    public final void l() {
        C1055fs c1055fs = this.m;
        HandlerC0710aW handlerC0710aW = c1055fs.m;
        R2 r2 = this.c;
        handlerC0710aW.removeMessages(12, r2);
        HandlerC0710aW handlerC0710aW2 = c1055fs.m;
        handlerC0710aW2.sendMessageDelayed(handlerC0710aW2.obtainMessage(12, r2), c1055fs.a);
    }

    public final void m() {
        C1055fs c1055fs = this.m;
        HandlerC0710aW handlerC0710aW = c1055fs.m;
        Status status = C1055fs.o;
        e(status);
        this.d.a(false, status);
        for (C1895sz c1895sz : (C1895sz[]) this.f.keySet().toArray(new C1895sz[0])) {
            d(new G2(c1895sz, new C2183xT()));
        }
        a(new ConnectionResult(4));
        com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) this.b;
        if (aVar.q()) {
            C0732as c0732as = new C0732as(this);
            aVar.getClass();
            c1055fs.m.post(new RunnableC0640Yr(1, c0732as));
        }
    }

    @Override // WV.InterfaceC0562Vr
    public final void n(ConnectionResult connectionResult) {
        i(connectionResult, null);
    }

    public final boolean o(ConnectionResult connectionResult) {
        synchronized (C1055fs.q) {
            this.m.getClass();
        }
        return false;
    }

    @Override // WV.InterfaceC0536Ur
    public final void t(int i) {
        Looper myLooper = Looper.myLooper();
        C1055fs c1055fs = this.m;
        if (myLooper == c1055fs.m.getLooper()) {
            j(i);
        } else {
            c1055fs.m.post(new RunnableC0666Zr(this, i));
        }
    }

    @Override // WV.InterfaceC0536Ur
    public final void w() {
        Looper myLooper = Looper.myLooper();
        C1055fs c1055fs = this.m;
        if (myLooper == c1055fs.m.getLooper()) {
            h();
        } else {
            c1055fs.m.post(new RunnableC0640Yr(0, this));
        }
    }
}
