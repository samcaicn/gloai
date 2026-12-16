package org.chromium.content.browser.framehost;

import J.N;
import WV.AbstractC1663pK;
import WV.BK;
import WV.C0051Bz;
import WV.C1529nE;
import android.graphics.Bitmap;
import android.os.SystemClock;
import org.chromium.content_public.browser.NavigationController;
import org.chromium.content_public.browser.NavigationEntry;
import org.chromium.content_public.browser.NavigationHandle;
import org.chromium.url.GURL;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NavigationControllerImpl implements NavigationController {
    public long a;

    public static void addToNavigationHistory(Object obj, Object obj2) {
        ((C1529nE) obj).a.add((NavigationEntry) obj2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [org.chromium.content.browser.framehost.NavigationControllerImpl, java.lang.Object] */
    public static NavigationControllerImpl create(long j) {
        ?? obj = new Object();
        obj.a = j;
        return obj;
    }

    public static NavigationEntry createNavigationEntry(int i, GURL gurl, GURL gurl2, GURL gurl3, String str, Bitmap bitmap, int i2, long j, boolean z) {
        return new NavigationEntry(gurl, gurl3, str, bitmap, z);
    }

    @Override // org.chromium.content_public.browser.NavigationController
    public final void a(int i) {
        long j = this.a;
        if (j != 0) {
            N.VIJO(17, i, j, this);
        }
    }

    @Override // org.chromium.content_public.browser.NavigationController
    public final boolean b(int i) {
        long j = this.a;
        if (j != 0 && N.ZIJO(2, i, j, this)) {
            return true;
        }
        return false;
    }

    @Override // org.chromium.content_public.browser.NavigationController
    public final void c() {
        long j = this.a;
        if (j != 0) {
            N.VJO(93, j, this);
        }
    }

    @Override // org.chromium.content_public.browser.NavigationController
    public final boolean canGoBack() {
        long j = this.a;
        if (j != 0 && N.ZJO(25, j, this)) {
            return true;
        }
        return false;
    }

    @Override // org.chromium.content_public.browser.NavigationController
    public final boolean canGoForward() {
        long j = this.a;
        if (j != 0 && N.ZJO(26, j, this)) {
            return true;
        }
        return false;
    }

    @Override // org.chromium.content_public.browser.NavigationController
    public final void clearHistory() {
        long j = this.a;
        if (j != 0) {
            N.VJO(94, j, this);
        }
    }

    @Override // org.chromium.content_public.browser.NavigationController
    public final void clearSslPreferences() {
        long j = this.a;
        if (j != 0) {
            N.VJO(95, j, this);
        }
    }

    @Override // org.chromium.content_public.browser.NavigationController
    public final NavigationHandle d(C0051Bz c0051Bz) {
        String c;
        if (this.a == 0) {
            return null;
        }
        if (c0051Bz.e == null) {
            c = null;
        } else {
            c = c0051Bz.c("\n", false);
        }
        AbstractC1663pK.k(SystemClock.uptimeMillis(), "Android.Omnibox.InputToNavigationControllerStart");
        long j = this.a;
        String str = c0051Bz.a;
        String str2 = null;
        int i = c0051Bz.b;
        int i2 = 0;
        int i3 = c0051Bz.c;
        BK bk = c0051Bz.d;
        if (bk != null) {
            str2 = bk.a;
        }
        String str3 = str2;
        if (bk != null) {
            i2 = bk.b;
        }
        return (NavigationHandle) N.OIIIIJJJOOOOOOOOOOZZZZZZ(0, i, i3, i2, c0051Bz.f, j, 0L, 0L, this, str, str3, c, c0051Bz.g, c0051Bz.h, c0051Bz.i, c0051Bz.j, null, null, c0051Bz.k, false, false, false, false, false);
    }

    public final void destroy() {
        this.a = 0L;
    }

    @Override // org.chromium.content_public.browser.NavigationController
    public final void e() {
        long j = this.a;
        if (j != 0) {
            N.VJO(96, j, this);
        }
    }

    @Override // org.chromium.content_public.browser.NavigationController
    public final C1529nE f() {
        if (this.a == 0) {
            return null;
        }
        C1529nE c1529nE = new C1529nE();
        c1529nE.b = N.IJOO(4, this.a, this, c1529nE);
        return c1529nE;
    }

    @Override // org.chromium.content_public.browser.NavigationController
    public final void goBack() {
        long j = this.a;
        if (j != 0) {
            N.VJO(97, j, this);
        }
    }

    @Override // org.chromium.content_public.browser.NavigationController
    public final void goForward() {
        long j = this.a;
        if (j != 0) {
            N.VJO(98, j, this);
        }
    }

    @Override // org.chromium.content_public.browser.NavigationController
    public final void reload() {
        long j = this.a;
        if (j != 0) {
            N.VJOZ(15, j, this, true);
        }
    }
}
