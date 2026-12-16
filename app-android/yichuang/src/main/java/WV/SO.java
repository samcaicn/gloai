package WV;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Looper;
import android.util.Log;
import java.util.List;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.android_webview.AwBrowserProcess;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SO {
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static volatile boolean c;
    public V7 a;

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.concurrent.Callable] */
    public static Uri a() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_SAFE_BROWSING_PRIVACY_POLICY_URL", null);
        try {
            e(5);
            ?? obj = new Object();
            Object obj2 = PostTask.a;
            FutureTask futureTask = new FutureTask(obj);
            PostTask.d(7, futureTask);
            try {
                Uri uri = (Uri) futureTask.get();
                if (i != null) {
                    i.close();
                }
                return uri;
            } catch (Exception e) {
                throw new RuntimeException(e.getCause());
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    public static String b() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_VARIATIONS_HEADER", null);
        try {
            e(10);
            String str = (String) J.N.O(10);
            AbstractC1663pK.e(str.length(), "Android.WebView.VariationsHeaderLength");
            if (i != null) {
                i.close();
            }
            return str;
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    public static void c(Context context, C1425lc c1425lc) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.START_SAFE_BROWSING", null);
        try {
            e(7);
            PostTask.d(7, new QO(context, c1425lc, 0));
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    public static boolean d() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.IS_MULTI_PROCESS_ENABLED", null);
        try {
            e(9);
            boolean Z = J.N.Z(1);
            if (i != null) {
                i.close();
            }
            return Z;
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    public static void e(int i) {
        AbstractC1663pK.h(i, 14, "Android.WebView.ApiCall.Static");
        if (c && b.compareAndSet(false, true)) {
            AbstractC1663pK.h(i, 14, "Android.WebView.ApiCall.Static.First");
        }
    }

    public static void f(List list, C1425lc c1425lc) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_SAFE_BROWSING_ALLOWLIST", null);
        try {
            e(8);
            PostTask.d(7, new QO(list, c1425lc, 1));
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [WV.V7, java.lang.Object] */
    public final void g(boolean z) {
        if (Looper.myLooper() == ThreadUtils.c()) {
            if (this.a == null) {
                if (z) {
                    this.a = new Object();
                } else {
                    return;
                }
            }
            V7 v7 = this.a;
            v7.getClass();
            if (C0109Ef.d.c("net-log")) {
                if (z) {
                    AbstractC2226y8.a = true;
                    Context context = AbstractC0721ah.a;
                    Intent intent = new Intent();
                    intent.setClassName(AwBrowserProcess.b(), "org.chromium.android_webview.services.AwNetLogService");
                    try {
                        if (!BO.a(context, intent, new ServiceConnectionC2162x8(context))) {
                            Log.w("cr_AwNetLogsConnection", "Could not bind to NetLogService ".concat(String.valueOf(intent)));
                        }
                    } catch (RuntimeException e) {
                        Log.e("cr_AwNetLogsConnection", "Exception during stream net log process", e);
                    }
                } else {
                    if (AbstractC2226y8.a) {
                        J.N.V(4);
                    }
                    AbstractC2226y8.a = false;
                }
            }
            J.N.VOZ(0, v7, z);
            return;
        }
        throw new RuntimeException("Toggling of Web Contents Debugging must be done on the UI thread");
    }
}
