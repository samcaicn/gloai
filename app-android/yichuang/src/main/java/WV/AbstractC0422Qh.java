package WV;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.util.Log;
import org.chromium.android_webview.services.AwMinidumpUploadJobService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Qh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0422Qh {
    public static void a(Context context, boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        JobInfo.Builder requiredNetworkType = new JobInfo.Builder(42, new ComponentName(context, "org.chromium.android_webview.services.AwMinidumpUploadJobService")).setRequiredNetworkType(i);
        int i2 = AwMinidumpUploadJobService.e;
        Log.i("cr_MinidumpJobService", "Scheduling upload of all pending minidumps.");
        ((JobScheduler) AbstractC0721ah.a.getSystemService("jobscheduler")).schedule(requiredNetworkType.setBackoffCriteria(1800000L, 1).build());
    }
}
