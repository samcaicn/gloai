package WV;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.Executor;
import org.chromium.mojo.bindings.DeserializationException;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class G1 extends AbstractC1573nw {
    /* JADX WARN: Type inference failed for: r3v7, types: [WV.E1, WV.tR] */
    @Override // WV.InterfaceC0885dD
    public final boolean A(NC nc, InterfaceC0820cD interfaceC0820cD) {
        CO a;
        PC pc;
        int i;
        C0294Li c0294Li;
        try {
            a = nc.a();
            pc = a.d;
            if (pc.a(4)) {
                i = 5;
            } else {
                i = 1;
            }
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
        if (pc.b(i)) {
            int i2 = pc.b;
            CoreImpl coreImpl = this.a;
            if (i2 != -1) {
                InterfaceC1637ow interfaceC1637ow = this.b;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            NC b = a.b();
                            C0008Ai[] c0008AiArr = C2219y1.b;
                            c0294Li = new C0294Li(b);
                            c0294Li.b();
                            try {
                                c0294Li.c(C2219y1.b);
                                c0294Li.a();
                                final C2091w1 c2091w1 = (C2091w1) interfaceC1637ow;
                                final B1 b1 = new B1(coreImpl, interfaceC0820cD, pc.d);
                                c2091w1.getClass();
                                final long elapsedRealtime = SystemClock.elapsedRealtime();
                                final CoreImpl coreImpl2 = AbstractC1430lh.a;
                                final Executor a2 = AbstractC0726am.a(coreImpl2);
                                c2091w1.f.execute(new Runnable() { // from class: WV.s1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C2091w1 c2091w12 = C2091w1.this;
                                        c2091w12.getClass();
                                        HashMap hashMap = new HashMap();
                                        HashSet hashSet = c2091w12.d;
                                        for (String str : (String[]) hashSet.toArray(new String[hashSet.size()])) {
                                            C1343kK c = c2091w12.c(str, coreImpl2);
                                            if (c != null) {
                                                hashMap.put(str, c);
                                            }
                                        }
                                        AbstractC1663pK.k(SystemClock.elapsedRealtime() - elapsedRealtime, "Android.FontLookup.FetchAllFontFiles.Time");
                                        a2.execute(new RunnableC1963u1(0, b1, hashMap));
                                    }
                                });
                                return true;
                            } finally {
                            }
                        }
                    } else {
                        NC b2 = a.b();
                        C0008Ai[] c0008AiArr2 = E1.c;
                        c0294Li = new C0294Li(b2);
                        c0294Li.b();
                        try {
                            c0294Li.c(E1.c);
                            ?? abstractC1925tR = new AbstractC1925tR(16);
                            abstractC1925tR.b = c0294Li.q(8, false);
                            c0294Li.a();
                            final C2091w1 c2091w12 = (C2091w1) interfaceC1637ow;
                            final String str = abstractC1925tR.b;
                            final B1 b12 = new B1(coreImpl, interfaceC0820cD, pc.d);
                            c2091w12.getClass();
                            final long elapsedRealtime2 = SystemClock.elapsedRealtime();
                            final CoreImpl coreImpl3 = AbstractC1430lh.a;
                            final Executor a3 = AbstractC0726am.a(coreImpl3);
                            c2091w12.f.execute(new Runnable() { // from class: WV.t1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1343kK c = C2091w1.this.c(str, coreImpl3);
                                    AbstractC1663pK.k(SystemClock.elapsedRealtime() - elapsedRealtime2, "Android.FontLookup.MatchLocalFontByUniqueName.Time");
                                    a3.execute(new RunnableC1963u1(1, b12, c));
                                }
                            });
                            return true;
                        } finally {
                        }
                    }
                } else {
                    NC b3 = a.b();
                    C0008Ai[] c0008AiArr3 = C1.b;
                    c0294Li = new C0294Li(b3);
                    c0294Li.b();
                    try {
                        c0294Li.c(C1.b);
                        c0294Li.a();
                        ((C2091w1) interfaceC1637ow).e(new B1(coreImpl, interfaceC0820cD, pc.d));
                        return true;
                    } finally {
                    }
                }
                System.err.println(e.toString());
                return false;
            }
            return AbstractC1701pw.a(coreImpl, H1.a, a, interfaceC0820cD);
        }
        return false;
    }

    @Override // WV.InterfaceC0820cD
    public final boolean R(NC nc) {
        try {
            CO a = nc.a();
            PC pc = a.d;
            int i = 4;
            if (!pc.a(4)) {
                i = 0;
            }
            if (pc.b(i) && pc.b == -2) {
                return AbstractC1701pw.b(H1.a, a);
            }
            return false;
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
    }
}
