package WV;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
import org.chromium.content.browser.TracingControllerAndroidImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ZV extends BroadcastReceiver {
    public final /* synthetic */ TracingControllerAndroidImpl a;

    public ZV(TracingControllerAndroidImpl tracingControllerAndroidImpl) {
        this.a = tracingControllerAndroidImpl;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String replaceFirst;
        String str;
        String action = intent.getAction();
        boolean endsWith = action.endsWith("GPU_PROFILER_START");
        TracingControllerAndroidImpl tracingControllerAndroidImpl = this.a;
        if (endsWith) {
            String stringExtra = intent.getStringExtra("categories");
            if (TextUtils.isEmpty(stringExtra)) {
                replaceFirst = (String) J.N.OO(22, tracingControllerAndroidImpl);
            } else {
                replaceFirst = stringExtra.replaceFirst("_DEFAULT_CHROME_CATEGORIES", (String) J.N.OO(22, tracingControllerAndroidImpl));
            }
            if (intent.getStringExtra("continuous") == null) {
                str = "record-until-full";
            } else {
                str = "record-continuously";
            }
            String stringExtra2 = intent.getStringExtra("file");
            if (stringExtra2 != null) {
                tracingControllerAndroidImpl.a(stringExtra2, replaceFirst, str);
                return;
            } else {
                tracingControllerAndroidImpl.a(null, replaceFirst, str);
                return;
            }
        }
        if (action.endsWith("GPU_PROFILER_STOP")) {
            if (tracingControllerAndroidImpl.d) {
                J.N.VJOOOZZ(0, tracingControllerAndroidImpl.f, tracingControllerAndroidImpl, tracingControllerAndroidImpl.e, null, false, false);
            }
        } else {
            if (action.endsWith("GPU_PROFILER_LIST_CATEGORIES")) {
                if (tracingControllerAndroidImpl.f == 0) {
                    tracingControllerAndroidImpl.f = J.N.JO(5, tracingControllerAndroidImpl);
                }
                if (!J.N.ZJOO(6, tracingControllerAndroidImpl.f, tracingControllerAndroidImpl, null)) {
                    Log.e("cr_TracingController", "Unable to fetch tracing category list.");
                    return;
                }
                return;
            }
            Log.e("cr_TracingController", String.format(Locale.US, "Unexpected intent: %s", intent));
        }
    }
}
