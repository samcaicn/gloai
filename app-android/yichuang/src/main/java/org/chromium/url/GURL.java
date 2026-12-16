package org.chromium.url;

import J.N;
import WV.AbstractC0613Xq;
import WV.AbstractC1663pK;
import WV.C0284Ky;
import android.os.SystemClock;
import android.text.TextUtils;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class GURL {
    public String a;
    public boolean b;
    public Parsed c;

    public GURL(String str) {
        if (TextUtils.isEmpty(str)) {
            this.a = "";
            this.c = new Parsed(0, -1, 0, -1, 0, -1, 0, -1, 0, -1, 0, -1, 0, -1, 0, -1, false, null);
        } else {
            a();
            N.VOO(11, str, this);
        }
    }

    public static void a() {
        C0284Ky c0284Ky = C0284Ky.i;
        if (!c0284Ky.e()) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            c0284Ky.c();
            if (ThreadUtils.f()) {
                AbstractC1663pK.k(SystemClock.elapsedRealtime() - elapsedRealtime, "Startup.Android.GURLEnsureMainDexInitialized");
            }
        }
    }

    public static GURL emptyGURL() {
        return AbstractC0613Xq.a;
    }

    public final String b() {
        if (!this.b && !this.a.isEmpty()) {
            return "";
        }
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GURL)) {
            return false;
        }
        return this.a.equals(((GURL) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void init(String str, boolean z, Parsed parsed) {
        this.a = str;
        this.b = z;
        this.c = parsed;
    }

    public final void toNativeGURL(long j, long j2) {
        boolean z;
        Parsed parsed = this.c;
        Parsed parsed2 = parsed;
        while (true) {
            Parsed parsed3 = parsed.q;
            if (parsed2 == parsed3) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            Parsed parsed4 = parsed;
            N.VIIIIIIIIIIIIIIIIJZZ(0, parsed2.a, parsed2.b, parsed2.c, parsed2.d, parsed2.e, parsed2.f, parsed2.g, parsed2.h, parsed2.i, parsed2.j, parsed2.k, parsed2.l, parsed2.m, parsed2.n, parsed2.o, parsed2.p, j2, z2, parsed2.r);
            if (z2 || parsed3 == null) {
                break;
            }
            parsed2 = parsed3;
            parsed = parsed4;
        }
        N.VJJOZ(2, j, j2, this.a, this.b);
    }

    public GURL() {
    }
}
