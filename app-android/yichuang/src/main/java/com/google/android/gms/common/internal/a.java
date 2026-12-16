package com.google.android.gms.common.internal;

import WV.A2;
import WV.AbstractC0078Da;
import WV.AbstractC0247Jn;
import WV.AbstractC0277Kr;
import WV.AbstractC0467Sa;
import WV.BinderC0156Ga;
import WV.C0147Fr;
import WV.C0173Gr;
import WV.C0234Ja;
import WV.C0251Jr;
import WV.C0260Ka;
import WV.C0264Ke;
import WV.C0328Mr;
import WV.C0458Rr;
import WV.C0510Tr;
import WV.C1902t4;
import WV.HandlerC0104Ea;
import WV.InterfaceC0130Fa;
import WV.InterfaceC0382Ot;
import WV.InterfaceC0536Ur;
import WV.InterfaceC0562Vr;
import WV.InterfaceC0862ct;
import WV.ServiceConnectionC0182Ha;
import WV.ServiceConnectionC0199Hr;
import WV.XP;
import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class a implements A2 {
    public static final Feature[] y = new Feature[0];
    public volatile String a;
    public C0328Mr b;
    public final Context c;
    public final C0251Jr d;
    public final HandlerC0104Ea e;
    public final Object f;
    public final Object g;
    public InterfaceC0382Ot h;
    public InterfaceC0130Fa i;
    public IInterface j;
    public final ArrayList k;
    public ServiceConnectionC0182Ha l;
    public int m;
    public final C0147Fr n;
    public final C0147Fr o;
    public final int p;
    public final String q;
    public volatile String r;
    public volatile C1902t4 s;
    public ConnectionResult t;
    public boolean u;
    public volatile ConnectionInfo v;
    public final AtomicInteger w;
    public final Set x;

    public a(Context context, Looper looper, int i, C0264Ke c0264Ke, InterfaceC0536Ur interfaceC0536Ur, InterfaceC0562Vr interfaceC0562Vr) {
        C0147Fr c0147Fr;
        C0147Fr c0147Fr2;
        synchronized (C0251Jr.g) {
            try {
                if (C0251Jr.h == null) {
                    C0251Jr.h = new C0251Jr(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C0251Jr c0251Jr = C0251Jr.h;
        Object obj = C0458Rr.c;
        if (interfaceC0536Ur == null) {
            c0147Fr = null;
        } else {
            c0147Fr = new C0147Fr(interfaceC0536Ur);
        }
        if (interfaceC0562Vr == null) {
            c0147Fr2 = null;
        } else {
            c0147Fr2 = new C0147Fr(interfaceC0562Vr);
        }
        String str = c0264Ke.d;
        this.a = null;
        this.f = new Object();
        this.g = new Object();
        this.k = new ArrayList();
        this.m = 1;
        this.t = null;
        this.u = false;
        this.v = null;
        this.w = new AtomicInteger(0);
        this.c = context;
        this.d = c0251Jr;
        this.e = new HandlerC0104Ea(this, looper);
        this.p = i;
        this.n = c0147Fr;
        this.o = c0147Fr2;
        this.q = str;
        Set set = c0264Ke.b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.x = set;
    }

    public static boolean c(a aVar, int i, int i2, IInterface iInterface) {
        synchronized (aVar.f) {
            try {
                if (aVar.m != i) {
                    return false;
                }
                aVar.t(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // WV.A2
    public boolean a() {
        return false;
    }

    public final void d() {
        Bundle bundle;
        ConnectionResult connectionResult;
        C0328Mr c0328Mr;
        ServiceConnectionC0182Ha serviceConnectionC0182Ha = this.l;
        if (serviceConnectionC0182Ha != null && (c0328Mr = this.b) != null) {
            Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + c0328Mr.a + " on com.google.android.gms");
            C0251Jr c0251Jr = this.d;
            C0328Mr c0328Mr2 = this.b;
            String str = c0328Mr2.a;
            c0328Mr2.getClass();
            if (this.q == null) {
                this.c.getClass();
            }
            c0251Jr.a(str, serviceConnectionC0182Ha, this.b.b);
            this.w.incrementAndGet();
        }
        ServiceConnectionC0182Ha serviceConnectionC0182Ha2 = new ServiceConnectionC0182Ha(this, this.w.get());
        this.l = serviceConnectionC0182Ha2;
        String o = o();
        boolean p = p();
        this.b = new C0328Mr(o, p);
        if (p && b() < 17895000) {
            throw new IllegalStateException(AbstractC0247Jn.a("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ", this.b.a));
        }
        C0251Jr c0251Jr2 = this.d;
        C0328Mr c0328Mr3 = this.b;
        String str2 = c0328Mr3.a;
        c0328Mr3.getClass();
        String str3 = this.q;
        if (str3 == null) {
            str3 = this.c.getClass().getName();
        }
        boolean z = this.b.b;
        Executor i = i();
        c0251Jr2.getClass();
        C0173Gr c0173Gr = new C0173Gr(str2, z);
        synchronized (c0251Jr2.a) {
            try {
                ServiceConnectionC0199Hr serviceConnectionC0199Hr = (ServiceConnectionC0199Hr) c0251Jr2.a.get(c0173Gr);
                bundle = null;
                if (i == null) {
                    i = null;
                }
                if (serviceConnectionC0199Hr == null) {
                    serviceConnectionC0199Hr = new ServiceConnectionC0199Hr(c0251Jr2, c0173Gr);
                    serviceConnectionC0199Hr.a.put(serviceConnectionC0182Ha2, serviceConnectionC0182Ha2);
                    connectionResult = ServiceConnectionC0199Hr.a(serviceConnectionC0199Hr, str3, i);
                    c0251Jr2.a.put(c0173Gr, serviceConnectionC0199Hr);
                } else {
                    c0251Jr2.c.removeMessages(0, c0173Gr);
                    if (!serviceConnectionC0199Hr.a.containsKey(serviceConnectionC0182Ha2)) {
                        serviceConnectionC0199Hr.a.put(serviceConnectionC0182Ha2, serviceConnectionC0182Ha2);
                        int i2 = serviceConnectionC0199Hr.b;
                        if (i2 != 1) {
                            if (i2 == 2) {
                                connectionResult = ServiceConnectionC0199Hr.a(serviceConnectionC0199Hr, str3, i);
                            }
                        } else {
                            serviceConnectionC0182Ha2.onServiceConnected(serviceConnectionC0199Hr.f, serviceConnectionC0199Hr.d);
                        }
                        connectionResult = null;
                    } else {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(String.valueOf(c0173Gr)));
                    }
                }
                if (serviceConnectionC0199Hr.c) {
                    connectionResult = ConnectionResult.e;
                } else if (connectionResult == null) {
                    connectionResult = new ConnectionResult(-1);
                }
            } finally {
            }
        }
        if (connectionResult.b == 0) {
            return;
        }
        Log.w("GmsClient", "unable to connect to service: " + this.b.a + " on com.google.android.gms");
        int i3 = connectionResult.b;
        if (i3 == -1) {
            i3 = 16;
        }
        if (connectionResult.c != null) {
            bundle = new Bundle();
            bundle.putParcelable("pendingIntent", connectionResult.c);
        }
        int i4 = this.w.get();
        C0260Ka c0260Ka = new C0260Ka(this, i3, bundle);
        HandlerC0104Ea handlerC0104Ea = this.e;
        handlerC0104Ea.sendMessage(handlerC0104Ea.obtainMessage(7, i4, -1, c0260Ka));
    }

    public abstract IInterface e(IBinder iBinder);

    public void f() {
        this.w.incrementAndGet();
        synchronized (this.k) {
            try {
                int size = this.k.size();
                for (int i = 0; i < size; i++) {
                    AbstractC0078Da abstractC0078Da = (AbstractC0078Da) this.k.get(i);
                    synchronized (abstractC0078Da) {
                        abstractC0078Da.a = null;
                    }
                }
                this.k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.g) {
            this.h = null;
        }
        t(1, null);
    }

    public final void g(String str) {
        this.a = str;
        f();
    }

    public Feature[] h() {
        return y;
    }

    public Executor i() {
        return null;
    }

    public Bundle j() {
        return new Bundle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(InterfaceC0862ct interfaceC0862ct, Set set) {
        String attributionTag;
        String attributionTag2;
        Bundle j = j();
        int i = this.p;
        if (Build.VERSION.SDK_INT < 31) {
            attributionTag2 = this.r;
        } else if (this.s == null) {
            attributionTag2 = this.r;
        } else {
            AttributionSource attributionSource = this.s.a;
            if (attributionSource != null) {
                attributionTag = attributionSource.getAttributionTag();
                if (attributionTag != null) {
                    attributionTag2 = attributionSource.getAttributionTag();
                } else {
                    attributionTag2 = this.r;
                }
            } else {
                attributionTag2 = this.r;
            }
        }
        String str = attributionTag2;
        int i2 = C0510Tr.a;
        Scope[] scopeArr = GetServiceRequest.o;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.p;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i, i2, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.d = this.c.getPackageName();
        getServiceRequest.g = j;
        if (set != null) {
            getServiceRequest.f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (a()) {
            getServiceRequest.h = new Account("<<default account>>", "com.google");
            if (interfaceC0862ct != 0) {
                getServiceRequest.e = ((AbstractC0467Sa) interfaceC0862ct).a;
            }
        }
        getServiceRequest.i = l();
        getServiceRequest.j = h();
        if (u()) {
            getServiceRequest.m = true;
        }
        try {
            try {
                synchronized (this.g) {
                    try {
                        InterfaceC0382Ot interfaceC0382Ot = this.h;
                        if (interfaceC0382Ot != null) {
                            AbstractC0277Kr.a(interfaceC0382Ot, new BinderC0156Ga(this, this.w.get()), getServiceRequest);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RemoteException | RuntimeException e) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
                int i3 = this.w.get();
                C0234Ja c0234Ja = new C0234Ja(this, 8, null, null);
                HandlerC0104Ea handlerC0104Ea = this.e;
                handlerC0104Ea.sendMessage(handlerC0104Ea.obtainMessage(1, i3, -1, c0234Ja));
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            HandlerC0104Ea handlerC0104Ea2 = this.e;
            handlerC0104Ea2.sendMessage(handlerC0104Ea2.obtainMessage(6, this.w.get(), 3));
        } catch (SecurityException e3) {
            throw e3;
        }
    }

    public Feature[] l() {
        return new Feature[0];
    }

    public final IInterface m() {
        IInterface iInterface;
        synchronized (this.f) {
            try {
                if (this.m != 5) {
                    if (q()) {
                        iInterface = this.j;
                    } else {
                        throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                    }
                } else {
                    throw new DeadObjectException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String n();

    public abstract String o();

    public boolean p() {
        if (b() >= 211700000) {
            return true;
        }
        return false;
    }

    public final boolean q() {
        boolean z;
        synchronized (this.f) {
            if (this.m == 4) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final boolean r() {
        boolean z;
        synchronized (this.f) {
            int i = this.m;
            if (i != 2 && i != 3) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    public void s() {
        System.currentTimeMillis();
    }

    public final void t(int i, IInterface iInterface) {
        synchronized (this.f) {
            try {
                this.m = i;
                this.j = iInterface;
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        if (i == 4) {
                            System.currentTimeMillis();
                        }
                    } else {
                        d();
                    }
                } else {
                    ServiceConnectionC0182Ha serviceConnectionC0182Ha = this.l;
                    if (serviceConnectionC0182Ha != null) {
                        String str = this.b.a;
                        if (this.q == null) {
                            this.c.getClass();
                        }
                        this.d.a(str, serviceConnectionC0182Ha, this.b.b);
                        this.l = null;
                    }
                }
            } finally {
            }
        }
    }

    public boolean u() {
        return this instanceof XP;
    }
}
