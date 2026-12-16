package WV;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.no, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1565no {
    public final ArrayList a = new ArrayList();
    public final C1837s3 b;

    public C1565no(C1837s3 c1837s3) {
        this.b = c1837s3;
    }

    public final C1437lo a(ArrayList arrayList) {
        C1437lo c1437lo = new C1437lo();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            try {
                C0558Vn c0558Vn = (C0558Vn) ((InterfaceFutureC1704pz) obj).get();
                C1837s3 c1837s3 = this.b;
                if (c1837s3 != null) {
                    c1837s3.a(c0558Vn);
                }
                c1437lo.b(c0558Vn);
            } catch (InterruptedException | CancellationException | ExecutionException e) {
                Log.e("AppDoctorFixerFramework", "applyFixes future failed", e);
                Thread.currentThread().interrupt();
            }
        }
        return c1437lo;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [WV.pz, java.lang.Object, com.google.common.util.concurrent.m] */
    public final C1501mo b(final C0662Zn c0662Zn) {
        InterfaceFutureC1704pz interfaceFutureC1704pz;
        C1437lo c1437lo;
        Context context = c0662Zn.b;
        final C1437lo c1437lo2 = new C1437lo();
        try {
            AbstractC0125Ev l = AbstractC0125Ev.l(this.a);
            final ArrayList arrayList = new ArrayList(l.size());
            try {
                C0047Bv listIterator = l.listIterator(0);
                do {
                    boolean hasNext = listIterator.hasNext();
                    interfaceFutureC1704pz = C2147wv.b;
                    if (!hasNext) {
                        C1501mo c1501mo = new C1501mo(false, interfaceFutureC1704pz);
                        if (c1437lo2.a()) {
                            c1437lo2.c(context);
                        }
                        return c1501mo;
                    }
                } while (!((C0610Xn) listIterator.next()).b(c0662Zn));
                C1245io c1245io = new C1245io(context);
                C0047Bv listIterator2 = l.listIterator(0);
                boolean z = false;
                boolean z2 = false;
                while (listIterator2.hasNext()) {
                    C0584Wn a = ((C0610Xn) listIterator2.next()).a(c0662Zn, c1245io);
                    InterfaceFutureC1704pz interfaceFutureC1704pz2 = a.b;
                    if (a.a) {
                        z2 = true;
                    }
                    if (!interfaceFutureC1704pz2.isDone()) {
                        z = true;
                    }
                    arrayList.add(interfaceFutureC1704pz2);
                }
                if (!z) {
                    c1437lo = a(arrayList);
                } else {
                    C1437lo c1437lo3 = new C1437lo();
                    try {
                        interfaceFutureC1704pz = AbstractC0843ca.a(Executors.callable(new Runnable() { // from class: WV.ko
                            @Override // java.lang.Runnable
                            public final void run() {
                                C1437lo c1437lo4 = c1437lo2;
                                ArrayList arrayList2 = arrayList;
                                Context context2 = c0662Zn.b;
                                C1565no c1565no = C1565no.this;
                                c1565no.getClass();
                                try {
                                    C1437lo a2 = c1565no.a(arrayList2);
                                    c1437lo4.a |= a2.a;
                                    c1437lo4.b = a2.b | c1437lo4.b;
                                } finally {
                                    if (c1437lo4.a()) {
                                        c1437lo4.c(context2);
                                    }
                                }
                            }
                        }));
                        c1437lo = c1437lo3;
                    } catch (Throwable th) {
                        th = th;
                        c1437lo2 = c1437lo3;
                        if (c1437lo2.a()) {
                            c1437lo2.c(context);
                        }
                        throw th;
                    }
                }
                C1501mo c1501mo2 = new C1501mo(z2, interfaceFutureC1704pz);
                if (c1437lo.a()) {
                    c1437lo.c(context);
                }
                return c1501mo2;
            } catch (RuntimeException e) {
                AbstractC0348Nl.a(e, c0662Zn, "AppDoctorFixerFramework");
                ?? obj = new Object();
                obj.v(e);
                C1501mo c1501mo3 = new C1501mo(false, obj);
                if (c1437lo2.a()) {
                    c1437lo2.c(context);
                }
                return c1501mo3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
