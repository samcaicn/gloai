package org.chromium.content.browser;

import J.N;
import WV.AB;
import WV.AbstractC0125Ev;
import WV.AbstractC0137Fh;
import WV.AbstractC0494Tb;
import WV.AbstractC0721ah;
import WV.AbstractC0918dk;
import WV.AbstractC0952eG;
import WV.AbstractC1663pK;
import WV.AbstractC1686ph;
import WV.BB;
import WV.BZ;
import WV.C0047Bv;
import WV.C1157hQ;
import WV.C1432lj;
import WV.C1681pc;
import WV.C1774r4;
import WV.C2293zB;
import WV.C2317zZ;
import WV.CB;
import WV.DB;
import WV.EB;
import WV.FB;
import WV.FZ;
import WV.HZ;
import WV.LK;
import WV.RunnableC0561Vq;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import android.view.MotionEvent;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.chromium.url.GURL;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class AttributionOsLevelManager {
    public long a;
    public FB b;

    public AttributionOsLevelManager(long j) {
        this.a = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(java.lang.Throwable r5) {
        /*
            java.lang.String r0 = r5.getMessage()
            r1 = 21
            r2 = 6
            r3 = 1
            if (r0 != 0) goto Ld
        La:
            r0 = r3
            goto L97
        Ld:
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r0 = r0.toLowerCase(r4)
            java.lang.String r4 = "background"
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L1f
            r0 = 9
            goto L97
        L1f:
            java.lang.String r4 = "unable to find the service"
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L2b
            r0 = 20
            goto L97
        L2b:
            java.lang.String r4 = "service is not available"
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L37
            r0 = 12
            goto L97
        L37:
            java.lang.String r4 = "api rate limit exceeded"
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L42
            r0 = 13
            goto L97
        L42:
            java.lang.String r4 = "server rate limit exceeded"
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L4d
            r0 = 14
            goto L97
        L4d:
            java.lang.String r4 = "caller is not authorized to access information from another user"
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L58
            r0 = 15
            goto L97
        L58:
            java.lang.String r4 = "caller is not allowed to perform this operation on behalf of the given package"
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L63
            r0 = 16
            goto L97
        L63:
            java.lang.String r4 = "permission was not requested"
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L6e
            r0 = 17
            goto L97
        L6e:
            java.lang.String r4 = "caller is not allowed"
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L79
            r0 = 18
            goto L97
        L79:
            java.lang.String r4 = "api time out"
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L83
            r0 = r2
            goto L97
        L83:
            java.lang.String r4 = "failed to encrypt responses"
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L8e
            r0 = 19
            goto L97
        L8e:
            java.lang.String r4 = "service received an invalid object from the server"
            boolean r0 = r0.contains(r4)
            if (r0 == 0) goto La
            r0 = r1
        L97:
            if (r0 == r3) goto L9a
            return r0
        L9a:
            boolean r0 = r5 instanceof java.lang.IllegalArgumentException
            if (r0 == 0) goto La0
            r5 = 2
            return r5
        La0:
            boolean r0 = r5 instanceof java.io.IOException
            if (r0 == 0) goto La6
            r5 = 3
            return r5
        La6:
            boolean r0 = r5 instanceof java.lang.IllegalStateException
            if (r0 == 0) goto Lac
            r5 = 4
            return r5
        Lac:
            boolean r0 = r5 instanceof java.lang.SecurityException
            if (r0 == 0) goto Lb2
            r5 = 5
            return r5
        Lb2:
            boolean r0 = r5 instanceof java.util.concurrent.TimeoutException
            if (r0 == 0) goto Lb7
            return r2
        Lb7:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r0 < r2) goto Lc5
            boolean r0 = WV.AbstractC1711q4.a(r5)
            if (r0 == 0) goto Lc5
            r5 = 7
            return r5
        Lc5:
            boolean r5 = r5 instanceof java.io.InvalidObjectException
            if (r5 == 0) goto Lca
            return r1
        Lca:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.content.browser.AttributionOsLevelManager.a(java.lang.Throwable):int");
    }

    public static void addWebSourceParams(List list, GURL gurl, boolean z) {
        if (!h()) {
            return;
        }
        list.add(new C2317zZ(Uri.parse(gurl.b()), z));
    }

    public static void addWebTriggerParams(List list, GURL gurl, boolean z) {
        if (!h()) {
            return;
        }
        list.add(new FZ(Uri.parse(gurl.b()), z));
    }

    public static List createWebSourceParamsList(int i) {
        if (!h()) {
            return null;
        }
        return new ArrayList(i);
    }

    public static List createWebTriggerParamsList(int i) {
        if (!h()) {
            return null;
        }
        return new ArrayList(i);
    }

    public static void e(int i, int i2) {
        g(4, i2);
        N.VI(5, i);
    }

    public static void g(int i, int i2) {
        String str;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                str = "";
                            } else {
                                str = "DeleteRegistrations";
                            }
                        } else {
                            str = "GetMeasurementApiStatus";
                        }
                    } else {
                        str = "RegisterWebTrigger";
                    }
                } else {
                    str = "RegisterTrigger";
                }
            } else {
                str = "RegisterWebSource";
            }
        } else {
            str = "RegisterSource";
        }
        AbstractC1663pK.h(i2, 22, "Conversions.AndroidOperationResult2.".concat(str));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, WV.Tq] */
    public static void getMeasurementApiStatus() {
        FB fb;
        if (!h()) {
            e(0, 10);
            return;
        }
        if (AbstractC0721ah.a.checkPermission("android.permission.ACCESS_ADSERVICES_ATTRIBUTION", Process.myPid(), Process.myUid()) != 0) {
            e(0, 11);
            return;
        }
        C1681pc c1681pc = null;
        try {
            fb = FB.a(AbstractC0721ah.a);
        } catch (Throwable th) {
            Log.i("cr_AttributionManager", "Failed to get measurement manager", th);
            fb = null;
        }
        if (fb == null) {
            e(0, 8);
            return;
        }
        try {
            c1681pc = AbstractC1686ph.a(AbstractC0494Tb.a(AbstractC0137Fh.a(AbstractC0918dk.a), new AB(fb, null)));
        } catch (IllegalStateException e) {
            Log.i("cr_AttributionManager", "Failed to get measurement API status", e);
        }
        if (c1681pc == null) {
            e(0, 8);
            return;
        }
        c1681pc.a(new RunnableC0561Vq(c1681pc, new Object()), AbstractC0721ah.a.getMainExecutor());
    }

    public static boolean h() {
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    public final void b(int i, int i2, C1681pc c1681pc) {
        if (!h()) {
            return;
        }
        C1774r4 c1774r4 = new C1774r4(this, i, i2, 0);
        c1681pc.a(new RunnableC0561Vq(c1681pc, c1774r4), AbstractC0721ah.a.getMainExecutor());
    }

    public final FB c() {
        if (!h()) {
            return null;
        }
        FB fb = this.b;
        if (fb != null) {
            return fb;
        }
        try {
            this.b = FB.a(AbstractC0721ah.a);
        } catch (Throwable th) {
            Log.i("cr_AttributionManager", "Failed to get measurement manager", th);
        }
        return this.b;
    }

    public final void d(int i) {
        long j = this.a;
        if (j != 0) {
            N.VIJ(13, i, j);
        }
    }

    public final void deleteRegistrations(int i, long j, long j2, GURL[] gurlArr, String[] strArr, int i2, int i3) {
        LK n;
        if (!h()) {
            g(5, 10);
            d(i);
            return;
        }
        FB c = c();
        if (c == null) {
            g(5, 8);
            d(i);
            return;
        }
        if (gurlArr.length == 0 && strArr.length == 0) {
            if (i3 != 0) {
                if (i3 != 1) {
                    Log.e("cr_AttributionManager", "Received invalid match behavior: ");
                    g(5, 1);
                    d(i);
                    return;
                } else {
                    C0047Bv c0047Bv = AbstractC0125Ev.b;
                    Object[] objArr = {0, 1};
                    AbstractC0952eG.a(2, objArr);
                    n = AbstractC0125Ev.i(2, objArr);
                }
            } else {
                g(5, 0);
                d(i);
                return;
            }
        } else {
            n = AbstractC0125Ev.n(Integer.valueOf(i3));
        }
        ArrayList arrayList = new ArrayList(gurlArr.length);
        for (GURL gurl : gurlArr) {
            arrayList.add(Uri.parse(gurl.b()));
        }
        ArrayList arrayList2 = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList2.add(Uri.parse(str));
        }
        C1774r4 c1774r4 = new C1774r4(this, n.d, i, 1);
        C0047Bv listIterator = n.listIterator(0);
        while (listIterator.hasNext()) {
            C1681pc a = AbstractC1686ph.a(AbstractC0494Tb.a(AbstractC0137Fh.a(AbstractC0918dk.a), new C2293zB(c, new C1432lj(i2, ((Integer) listIterator.next()).intValue(), Instant.ofEpochMilli(j), Instant.ofEpochMilli(j2), arrayList2, arrayList), null)));
            a.a(new RunnableC0561Vq(a, c1774r4), AbstractC0721ah.a.getMainExecutor());
        }
    }

    public final void f(int i, int i2, int i3) {
        boolean z;
        g(i2, i3);
        long j = this.a;
        if (j != 0) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            N.VIJZ(3, i, j, z);
        }
    }

    public final void nativeDestroyed() {
        this.a = 0L;
    }

    public final void registerAttributionSource(int i, GURL[] gurlArr, MotionEvent motionEvent) {
        if (!h()) {
            f(i, 0, 10);
            return;
        }
        FB c = c();
        if (c == null) {
            f(i, 0, 8);
            return;
        }
        ArrayList arrayList = new ArrayList(gurlArr.length);
        for (GURL gurl : gurlArr) {
            arrayList.add(Uri.parse(gurl.b()));
        }
        b(i, 0, AbstractC1686ph.a(AbstractC0494Tb.a(AbstractC0137Fh.a(AbstractC0918dk.a), new BB(c, new C1157hQ(arrayList, motionEvent), null))));
    }

    public final void registerAttributionTrigger(int i, GURL gurl) {
        if (!h()) {
            f(i, 2, 10);
            return;
        }
        FB c = c();
        if (c == null) {
            f(i, 2, 8);
        } else {
            b(i, 2, AbstractC1686ph.a(AbstractC0494Tb.a(AbstractC0137Fh.a(AbstractC0918dk.a), new CB(c, Uri.parse(gurl.b()), null))));
        }
    }

    public final void registerWebAttributionSource(int i, List list, GURL gurl, MotionEvent motionEvent) {
        if (!h()) {
            f(i, 1, 10);
            return;
        }
        FB c = c();
        if (c == null) {
            f(i, 1, 8);
        } else {
            b(i, 1, AbstractC1686ph.a(AbstractC0494Tb.a(AbstractC0137Fh.a(AbstractC0918dk.a), new DB(c, new BZ(list, Uri.parse(gurl.b()), motionEvent), null))));
        }
    }

    public final void registerWebAttributionTrigger(int i, List list, GURL gurl) {
        if (!h()) {
            f(i, 3, 10);
            return;
        }
        FB c = c();
        if (c == null) {
            f(i, 3, 8);
        } else {
            b(i, 3, AbstractC1686ph.a(AbstractC0494Tb.a(AbstractC0137Fh.a(AbstractC0918dk.a), new EB(c, new HZ(list, Uri.parse(gurl.b())), null))));
        }
    }
}
