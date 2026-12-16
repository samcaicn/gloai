package org.chromium.android_webview.nonembedded;

import J.N;
import WV.AbstractC1043fg;
import WV.AbstractC1252iw;
import WV.AbstractC1663pK;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import org.chromium.android_webview.nonembedded.AwComponentUpdateService;
import org.chromium.android_webview.services.ComponentsProviderPathUtil;
import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class AwComponentUpdateService extends JobService {
    public static final /* synthetic */ int e = 0;
    public ResultReceiver a;
    public int b;
    public JobParameters c;
    public boolean d;

    public final boolean a(boolean z) {
        if (this.d) {
            return true;
        }
        if (AbstractC1043fg.a(new File(ComponentsProviderPathUtil.a()))) {
            return false;
        }
        SharedPreferences sharedPreferences = getSharedPreferences("AwComponentUpdateServicePreferences", 0);
        if (sharedPreferences.contains("UnexpectedExit")) {
            AbstractC1663pK.c("Android.WebView.ComponentUpdater.UnexpectedExit", sharedPreferences.getBoolean("UnexpectedExit", false));
        }
        if (WebViewApkApplication.a()) {
            b(true);
            this.d = true;
            final long uptimeMillis = SystemClock.uptimeMillis();
            N.VOZ(1, new Callback() { // from class: WV.q6
                @Override // org.chromium.base.Callback
                /* renamed from: onResult */
                public final void a(Object obj) {
                    int i = AwComponentUpdateService.e;
                    AwComponentUpdateService awComponentUpdateService = AwComponentUpdateService.this;
                    awComponentUpdateService.getClass();
                    AbstractC1663pK.k(SystemClock.uptimeMillis() - uptimeMillis, "Android.WebView.ComponentUpdater.UpdateJobDuration");
                    AbstractC1663pK.d(((Integer) obj).intValue(), "Android.WebView.ComponentUpdater.UpdateJobFilesChanged");
                    long a = AbstractC0350Nn.a(new File(ComponentsProviderPathUtil.getComponentsServingDirectoryPath()));
                    long a2 = AbstractC0350Nn.a(new File(ComponentsProviderPathUtil.a()));
                    FW.a.f(2, "Android.WebView.ComponentUpdater.CPSDirectorySize", (int) (a / 1024), 100, 500000, 50);
                    FW.a.f(2, "Android.WebView.ComponentUpdater.CUSDirectorySize", (int) (a2 / 1024), 100, 500000, 50);
                    awComponentUpdateService.b(false);
                    awComponentUpdateService.d = false;
                    ResultReceiver resultReceiver = awComponentUpdateService.a;
                    if (resultReceiver != null) {
                        resultReceiver.send(0, null);
                        awComponentUpdateService.a = null;
                    }
                    int i2 = awComponentUpdateService.b;
                    if (i2 > 0) {
                        awComponentUpdateService.stopSelf(i2);
                        awComponentUpdateService.b = 0;
                    }
                    JobParameters jobParameters = awComponentUpdateService.c;
                    if (jobParameters != null) {
                        awComponentUpdateService.jobFinished(jobParameters, false);
                        awComponentUpdateService.c = null;
                    }
                }
            }, z);
            return true;
        }
        Log.e("cr_AwCUS", "couldn't init native, aborting starting AwComponentUpdaterService");
        return false;
    }

    public final void b(boolean z) {
        getSharedPreferences("AwComponentUpdateServicePreferences", 0).edit().putBoolean("UnexpectedExit", z).apply();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        this.b = i2;
        this.a = (ResultReceiver) AbstractC1252iw.c(intent, "SERVICE_FINISH_CALLBACK");
        try {
            z = intent.getBooleanExtra("ON_DEMAND_UPDATE_REQUEST", false);
        } catch (Throwable unused) {
            Log.e("cr_IntentUtils", "getBooleanExtra failed on intent ".concat(String.valueOf(intent)));
            z = false;
        }
        if (!a(z)) {
            stopSelf(i2);
            this.b = 0;
            return 1;
        }
        return 1;
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        this.c = jobParameters;
        return a(false);
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        AbstractC1043fg.a(new File(ComponentsProviderPathUtil.a()));
        b(false);
        this.c = null;
        return true;
    }
}
