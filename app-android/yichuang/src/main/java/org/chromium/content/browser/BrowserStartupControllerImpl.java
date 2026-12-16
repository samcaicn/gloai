package org.chromium.content.browser;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC1410lN;
import WV.AbstractC1663pK;
import WV.AbstractC2135wj;
import WV.C0109Ef;
import WV.C0284Ky;
import WV.C0338Nb;
import WV.C1670pR;
import WV.GO;
import WV.RunnableC0364Ob;
import android.content.Context;
import android.os.StrictMode;
import android.os.Trace;
import java.util.ArrayList;
import org.chromium.base.BuildInfo;
import org.chromium.base.library_loader.ProcessInitException;
import org.chromium.base.task.PostTask;
import org.chromium.content.browser.BrowserStartupControllerImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BrowserStartupControllerImpl {
    public static BrowserStartupControllerImpl i;
    public static boolean j;
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public TracingControllerAndroidImpl h;

    public BrowserStartupControllerImpl() {
        if (BuildInfo.a() && !AbstractC0721ah.b()) {
            PostTask.c(7, new RunnableC0364Ob(this));
        }
    }

    public static void b() {
        GO go = GO.c;
        go.b = true;
        for (int i2 = 0; i2 < 4; i2++) {
            int[] iArr = go.a;
            if (iArr[i2] > 0) {
                for (int i3 = 0; i3 < iArr[i2]; i3++) {
                    AbstractC1663pK.h(i2, 4, "Servicification.Startup2");
                }
                iArr[i2] = 0;
            }
        }
    }

    public static void browserStartupComplete(int i2) {
        BrowserStartupControllerImpl browserStartupControllerImpl = i;
        if (browserStartupControllerImpl != null) {
            browserStartupControllerImpl.a(i2);
        }
    }

    public static void minimalBrowserStartupComplete() {
        BrowserStartupControllerImpl browserStartupControllerImpl = i;
        if (browserStartupControllerImpl != null) {
            browserStartupControllerImpl.g = true;
            b();
        }
    }

    public static boolean shouldStartGpuProcessOnBrowserStartup() {
        return j;
    }

    public final void a(int i2) {
        boolean z;
        boolean z2 = true;
        this.e = true;
        int i3 = 0;
        if (i2 > 0) {
            z2 = false;
        }
        this.f = z2;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            C0338Nb c0338Nb = (C0338Nb) obj;
            if (this.f) {
                c0338Nb.a();
            } else {
                c0338Nb.getClass();
            }
        }
        arrayList.clear();
        int i4 = 0;
        if (i2 <= 0) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        ArrayList arrayList2 = this.b;
        int size2 = arrayList2.size();
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            C0338Nb c0338Nb2 = (C0338Nb) obj2;
            if (this.f) {
                c0338Nb2.a();
            } else {
                c0338Nb2.getClass();
            }
        }
        arrayList2.clear();
        b();
    }

    public final void c(boolean z) {
        int i2;
        C0284Ky c0284Ky = C0284Ky.i;
        c0284Ky.getClass();
        j = j;
        GO go = GO.c;
        boolean z2 = this.e;
        boolean z3 = this.g;
        if (z2) {
            i2 = -1;
        } else if (z3) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (i2 >= 0) {
            if (go.b) {
                AbstractC1663pK.h(i2, 4, "Servicification.Startup2");
            } else {
                int[] iArr = go.a;
                iArr[i2] = iArr[i2] + 1;
            }
        }
        if (!this.e) {
            if (!this.c) {
                this.c = true;
                AbstractC1410lN.a("prepareToStartBrowserProcess");
                try {
                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        c0284Ky.b();
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        Context context = AbstractC0721ah.a;
                        C1670pR c = C1670pR.c();
                        try {
                            if (AbstractC2135wj.a(context)) {
                                C0109Ef.d.e("use-mobile-user-agent");
                            } else {
                                C0109Ef.d.a("use-mobile-user-agent", null);
                            }
                            c.close();
                            N.VZ(3, z);
                            Trace.endSection();
                        } catch (Throwable th) {
                            try {
                                c.close();
                            } catch (Throwable unused) {
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        throw th2;
                    }
                } finally {
                }
            }
            if (!this.d) {
                int IZ = N.IZ(0, false);
                this.d = true;
                if (IZ > 0) {
                    PostTask.c(7, new Runnable() { // from class: WV.Mb
                        @Override // java.lang.Runnable
                        public final void run() {
                            BrowserStartupControllerImpl.this.a(1);
                        }
                    });
                }
            }
            AbstractC1410lN.a("flushStartupTasks");
            try {
                N.V(22);
                Trace.endSection();
            } finally {
            }
        }
        if (this.f) {
        } else {
            throw new ProcessInitException(4);
        }
    }
}
