package org.chromium.content.browser;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC0763bK;
import WV.C1670pR;
import WV.C1865sV;
import WV.ZV;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Environment;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TracingControllerAndroidImpl {
    public final Context a;
    public final ZV b = new ZV(this);
    public final TracingIntentFilter c;
    public boolean d;
    public String e;
    public long f;

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class TracingIntentFilter extends IntentFilter {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.IntentFilter, org.chromium.content.browser.TracingControllerAndroidImpl$TracingIntentFilter] */
    public TracingControllerAndroidImpl(Context context) {
        this.a = context;
        ?? intentFilter = new IntentFilter();
        intentFilter.addAction(context.getPackageName() + ".GPU_PROFILER_START");
        intentFilter.addAction(context.getPackageName() + ".GPU_PROFILER_STOP");
        intentFilter.addAction(context.getPackageName() + ".GPU_PROFILER_LIST_CATEGORIES");
        this.c = intentFilter;
    }

    public static String generateTracingFilePath(String str) {
        C1670pR e = C1670pR.e();
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                e.close();
                return null;
            }
            if (str.isEmpty()) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                str = "chrome-profile-results-" + simpleDateFormat.format(new Date());
            }
            String path = new File(AbstractC0721ah.a.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), str).getPath();
            e.close();
            return path;
        } catch (Throwable th) {
            try {
                e.close();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public final boolean a(String str, String str2, String str3) {
        Context context = this.a;
        if (str == null && (str = generateTracingFilePath("")) == null) {
            String string = context.getString(AbstractC0763bK.m0);
            Log.e("cr_TracingController", string);
            C1865sV.b(0, context, string).c();
            return false;
        }
        if (this.d) {
            Log.e("cr_TracingController", "Received startTracing, but we're already tracing");
            return false;
        }
        if (this.f == 0) {
            this.f = N.JO(5, this);
        }
        if (!N.ZJOOOZ(0, this.f, this, str2, str3, false)) {
            String string2 = context.getString(AbstractC0763bK.l0);
            Log.e("cr_TracingController", string2);
            C1865sV.b(0, context, string2).c();
            return false;
        }
        Log.i("cr_TracingController", "Profiler started: " + str2);
        C1865sV.b(0, context, context.getString(AbstractC0763bK.n0) + ": " + str2).c();
        this.e = str;
        this.d = true;
        return true;
    }

    public final void onKnownCategoriesReceived(String[] strArr, Object obj) {
        if (obj != null) {
            ((Callback) obj).a(strArr);
        }
    }

    public final void onTraceBufferUsageReceived(float f, long j, Object obj) {
        ((Callback) obj).a(new Pair(Float.valueOf(f), Long.valueOf(j)));
    }

    public final void onTracingStopped(Object obj) {
        if (!this.d) {
            Log.e("cr_TracingController", "Received onTracingStopped, but we aren't tracing");
            return;
        }
        Log.i("cr_TracingController", "Profiler finished. Results are in " + this.e + ".");
        int i = AbstractC0763bK.o0;
        Object[] objArr = {this.e};
        Context context = this.a;
        C1865sV.b(0, context, context.getString(i, objArr)).c();
        this.d = false;
        this.e = null;
        if (obj != null) {
            ((Callback) obj).a(null);
        }
    }
}
