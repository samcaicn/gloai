package WV;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.clearcut.LogEventParcelable;
import com.google.android.gms.clearcut.internal.PlayLoggerContext;
import java.io.IOException;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.se, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1874se {
    public final C1938te a;
    public final C0056Ce b;
    public boolean c;
    public final boolean d;
    public final String e;
    public boolean f;
    public final C1106ge g;
    public C1405lI h;

    public C1874se(C1938te c1938te, C1106ge c1106ge) {
        C0108Ee c0108Ee = C0108Ee.y;
        c0108Ee.getClass();
        C0056Ce c0056Ce = (C0056Ce) new C1376kr(c0108Ee);
        this.b = c0056Ce;
        this.c = false;
        this.d = true;
        this.f = false;
        this.a = c1938te;
        this.e = c1938te.f;
        Context context = c1938te.d;
        context.getApplicationContext();
        if (AbstractC0291Lf.a.get() == null) {
            c1938te.c.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (!c0056Ce.b.k()) {
                c0056Ce.f();
            }
            C0108Ee c0108Ee2 = (C0108Ee) c0056Ce.b;
            c0108Ee2.f |= 1;
            c0108Ee2.g = currentTimeMillis;
            c1938te.i.getClass();
            long seconds = TimeUnit.MILLISECONDS.toSeconds(TimeZone.getDefault().getOffset(currentTimeMillis));
            if (!c0056Ce.b.k()) {
                c0056Ce.f();
            }
            C0108Ee c0108Ee3 = (C0108Ee) c0056Ce.b;
            c0108Ee3.f |= 131072;
            c0108Ee3.r = seconds;
            if (!AbstractC0269Kj.a(context)) {
                if (!c0056Ce.b.k()) {
                    c0056Ce.f();
                }
                C0108Ee c0108Ee4 = (C0108Ee) c0056Ce.b;
                c0108Ee4.f |= 8388608;
                c0108Ee4.u = true;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime != 0) {
                if (!c0056Ce.b.k()) {
                    c0056Ce.f();
                }
                C0108Ee c0108Ee5 = (C0108Ee) c0056Ce.b;
                c0108Ee5.f |= 2;
                c0108Ee5.h = elapsedRealtime;
            }
            this.g = c1106ge;
            return;
        }
        throw new ClassCastException();
    }

    public final void a() {
        Iterator it = this.a.l.iterator();
        if (!it.hasNext()) {
            Iterator it2 = C1938te.m.iterator();
            if (!it2.hasNext()) {
                return;
            }
            it2.next().getClass();
            throw new ClassCastException();
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    public final LogEventParcelable b() {
        int i;
        C0056Ce c0056Ce = this.b;
        C1106ge c1106ge = this.g;
        c1106ge.getClass();
        try {
            if (c1106ge.k()) {
                i = c1106ge.g(null);
                if (i < 0) {
                    throw new IllegalStateException("serialized size must be non-negative, was " + i);
                }
            } else {
                i = c1106ge.b & Integer.MAX_VALUE;
                if (i == Integer.MAX_VALUE) {
                    i = c1106ge.g(null);
                    if (i >= 0) {
                        c1106ge.b = (c1106ge.b & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
                    } else {
                        throw new IllegalStateException("serialized size must be non-negative, was " + i);
                    }
                }
            }
            C0716ac c0716ac = C0716ac.c;
            byte[] bArr = new byte[i];
            boolean z = AbstractC0575We.b;
            C0523Ue c0523Ue = new C0523Ue(bArr, i);
            c1106ge.n(c0523Ue);
            if (c0523Ue.F() == 0) {
                C0716ac c0716ac2 = new C0716ac(bArr);
                if (!c0056Ce.b.k()) {
                    c0056Ce.f();
                }
                C0108Ee c0108Ee = (C0108Ee) c0056Ce.b;
                c0108Ee.getClass();
                c0108Ee.f |= 2048;
                c0108Ee.m = c0716ac2;
                C0108Ee c0108Ee2 = (C0108Ee) this.b.c();
                C1938te c1938te = this.a;
                String str = c1938te.g;
                Context context = c1938te.d;
                int i2 = 0;
                if (AbstractC1128h.j == -1) {
                    synchronized (AbstractC1128h.class) {
                        if (AbstractC1128h.j == -1) {
                            try {
                                AbstractC1128h.j = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                            } catch (PackageManager.NameNotFoundException e) {
                                Log.wtf("AbstractClearcutLogger", "This can't happen.", e);
                            }
                        }
                    }
                }
                int i3 = AbstractC1128h.j;
                String str2 = this.e;
                C1938te c1938te2 = this.a;
                int i4 = c1938te2.b;
                C1018fH c1018fH = c1938te2.h;
                boolean contains = c1018fH.a.contains(EnumC1083gH.c);
                boolean equals = c1018fH.equals(C1018fH.c);
                int c = AbstractC2244yQ.c(i4);
                if (!c1018fH.equals(C1018fH.b)) {
                    QW it = c1018fH.a.iterator();
                    i2 = -1;
                    while (it.hasNext()) {
                        i2 &= ~((EnumC1083gH) it.next()).a;
                    }
                }
                return new LogEventParcelable(new PlayLoggerContext(str, i3, -1, null, contains, str2, equals, c, null, false, i2), c0108Ee2, c0108Ee2.b(), this.d, c0108Ee2.j);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            throw new RuntimeException(AbstractC1915tH.a("Serializing ", c1106ge.getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [WV.pz, com.google.common.util.concurrent.m, WV.F] */
    /* JADX WARN: Type inference failed for: r5v1, types: [WV.H, java.lang.Runnable] */
    public final ET c() {
        C2147wv c2147wv;
        if (!this.c) {
            this.c = true;
            C1938te c1938te = this.a;
            C0004Ae c0004Ae = (C0004Ae) c1938te.e;
            c0004Ae.getClass();
            c1938te.getClass();
            C2130we c2130we = new C2130we(c0004Ae);
            boolean z = this.f;
            EnumC0295Lj enumC0295Lj = EnumC0295Lj.a;
            C2147wv c2147wv2 = C2147wv.b;
            if (z) {
                Log.e("AbstractLogEventBuilder", "resolveComplianceData should not be invoked more than once per log.");
                c2147wv = c2147wv2;
            } else {
                this.f = true;
                c1938te.getClass();
                c2147wv = c2147wv2;
                if (!c1938te.h.equals(C1018fH.c)) {
                    ?? d = AbstractC0587Wq.d(c2147wv2, new InterfaceC0940e4() { // from class: WV.n
                        @Override // WV.InterfaceC0940e4
                        public final InterfaceFutureC1704pz apply(Object obj) {
                            C2147wv c2147wv3 = C2147wv.b;
                            if (obj == null) {
                                C1874se.this.getClass();
                                return c2147wv3;
                            }
                            throw new ClassCastException();
                        }
                    }, enumC0295Lj);
                    InterfaceC0379Oq interfaceC0379Oq = new InterfaceC0379Oq() { // from class: WV.o
                        @Override // WV.InterfaceC0379Oq
                        public final Object apply(Object obj) {
                            if (obj == null) {
                                C1874se.this.getClass();
                                return null;
                            }
                            throw new ClassCastException();
                        }
                    };
                    int i = H.g;
                    ?? h = new H(d, interfaceC0379Oq);
                    d.a(h, enumC0295Lj);
                    c2147wv = h;
                }
            }
            if (c2147wv.isDone() && !c2147wv.isCancelled()) {
                try {
                    KW.a(c2147wv);
                    return (ET) c2130we.apply(this);
                } catch (RuntimeException | ExecutionException unused) {
                }
            }
            C0054Cc c0054Cc = new C0054Cc();
            C2183xT c2183xT = new C2183xT(c0054Cc.a);
            c2147wv.a(new RunnableC0561Vq(c2147wv, new C0535Uq(c2183xT, c2147wv, c0054Cc)), enumC0295Lj);
            C2194xe c2194xe = new C2194xe(c2130we, this);
            ET et = c2183xT.a;
            et.getClass();
            ET et2 = new ET();
            et.b.a(new C1174hh(c2194xe, et2));
            et.g();
            return et2;
        }
        throw new IllegalStateException("do not reuse LogEventBuilder");
    }

    public final String toString() {
        return "AbstractLogEventBuilderuploadAccount: null, logSourceName: " + this.e + ", qosTier: " + AbstractC2244yQ.c(this.a.b) + ", veMessage: null, testCodes: null, mendelPackages: null, experimentIds: null, experimentTokens: null, addPhenotype: " + this.d + "]";
    }
}
