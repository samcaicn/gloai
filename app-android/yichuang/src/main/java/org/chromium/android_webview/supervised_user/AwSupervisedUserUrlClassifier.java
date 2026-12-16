package org.chromium.android_webview.supervised_user;

import WV.AbstractC0406Pr;
import WV.AbstractC0721ah;
import WV.AbstractC1455m4;
import WV.C0380Or;
import WV.C0515Tw;
import WV.C0686a8;
import WV.C1469mI;
import WV.C1524n9;
import WV.C2035v9;
import WV.ExecutorC1263j4;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.safebrowsing.SafeBrowsingResponse;
import java.util.concurrent.TimeoutException;
import org.chromium.base.task.PostTask;
import org.chromium.url.GURL;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwSupervisedUserUrlClassifier {
    public static AwSupervisedUserUrlClassifier b;
    public static final Object c = new Object();
    public static boolean d;
    public final C2035v9 a;

    public AwSupervisedUserUrlClassifier(C2035v9 c2035v9) {
        this.a = c2035v9;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [WV.z2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [WV.Pr, WV.Tw] */
    public static AwSupervisedUserUrlClassifier a() {
        AwSupervisedUserUrlClassifier awSupervisedUserUrlClassifier;
        C2035v9 c2035v9 = null;
        if (AbstractC0721ah.b()) {
            return null;
        }
        synchronized (c) {
            try {
                if (!d) {
                    if (C0686a8.b.b("WebViewSupervisedUserSiteBlock")) {
                        if (C1469mI.a().a) {
                            if (C2035v9.f == null) {
                                ExecutorC1263j4 executorC1263j4 = AbstractC1455m4.e;
                                C2035v9.f = new C2035v9(new AbstractC0406Pr(AbstractC0721ah.a, C0515Tw.l, new Object(), C0380Or.c));
                            }
                            c2035v9 = C2035v9.f;
                        }
                        if (c2035v9 != null) {
                            b = new AwSupervisedUserUrlClassifier(c2035v9);
                        }
                    }
                    d = true;
                }
                awSupervisedUserUrlClassifier = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return awSupervisedUserUrlClassifier;
    }

    public static void shouldBlockUrl(GURL gurl, long j) {
        final C2035v9 c2035v9 = a().a;
        final C1524n9 c1524n9 = new C1524n9(j);
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        final Uri build = Uri.parse(gurl.b()).buildUpon().query(null).fragment(null).build();
        Runnable runnable = new Runnable() { // from class: WV.r9
            @Override // java.lang.Runnable
            public final void run() {
                final C2035v9 c2035v92 = C2035v9.this;
                ET c2 = MT.c(c2035v92.a.d(build.toString(), C2035v9.g, 5), c2035v92.b, c2035v92.c);
                final C1524n9 c1524n92 = c1524n9;
                final long j2 = elapsedRealtime;
                c2.a(c2035v92.e, new AG() { // from class: WV.s9
                    @Override // WV.AG
                    public final void a(ET et) {
                        boolean z;
                        C2035v9 c2035v93 = C2035v9.this;
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - j2;
                        AbstractC1663pK.k(elapsedRealtime2, "Android.WebView.SupervisedUser.UrlCheckTime");
                        if (c2035v93.d.getAndSet(false)) {
                            AbstractC1663pK.k(elapsedRealtime2, "Android.WebView.SupervisedUser.UrlCheckTime.FirstRequest");
                        } else {
                            AbstractC1663pK.k(elapsedRealtime2, "Android.WebView.SupervisedUser.UrlCheckTime.SubsequentRequest");
                        }
                        boolean j3 = et.j();
                        C1524n9 c1524n93 = c1524n92;
                        if (j3) {
                            if (((SafeBrowsingResponse) et.i()).b != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (C0686a8.b.b("WebViewSupervisedUserSiteBlock")) {
                                if (!z) {
                                    C2035v9.a(0);
                                    c1524n93.a(Boolean.FALSE);
                                    return;
                                } else {
                                    C2035v9.a(2);
                                    c1524n93.a(Boolean.TRUE);
                                    return;
                                }
                            }
                            if (!z) {
                                C2035v9.a(1);
                                c1524n93.a(Boolean.FALSE);
                                return;
                            } else {
                                C2035v9.a(3);
                                c1524n93.a(Boolean.FALSE);
                                return;
                            }
                        }
                        Exception h = et.h();
                        if (h instanceof TimeoutException) {
                            C2035v9.a(4);
                        } else {
                            C2035v9.a(5);
                        }
                        Log.e("cr_AwSupervisedUserDel", "Unable to determine if url is allowed. Exception: ".concat(String.valueOf(h)));
                        c1524n93.a(Boolean.FALSE);
                    }
                });
            }
        };
        c2035v9.e.getClass();
        PostTask.c(1, runnable);
    }

    public static boolean shouldCreateThrottle() {
        if (a() != null) {
            return true;
        }
        return false;
    }
}
