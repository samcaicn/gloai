package org.chromium.android_webview.services;

import WV.AbstractC0721ah;
import WV.AbstractC1455m4;
import WV.B9;
import WV.BX;
import WV.C0109Ef;
import WV.TX;
import WV.UX;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Log;
import java.io.File;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.chromium.base.PathUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class AwVariationsSeedFetcher extends JobService {
    public static final long b = TimeUnit.HOURS.toMillis(12);
    public static final long c = TimeUnit.MINUTES.toMillis(5);
    public static final int d = new Random().nextInt((int) BX.a);
    public B9 a;

    public static void a(boolean z) {
        boolean z2;
        JobScheduler jobScheduler = (JobScheduler) AbstractC0721ah.a.getSystemService("jobscheduler");
        if (jobScheduler == null) {
            return;
        }
        JobInfo pendingJob = jobScheduler.getPendingJob(83);
        if (pendingJob != null) {
            PersistableBundle extras = pendingJob.getExtras();
            if (extras == null) {
                z2 = false;
            } else {
                z2 = extras.getBoolean("RequestFastMode");
            }
            if (C0109Ef.d.c("finch-seed-ignore-pending-download")) {
                if (z2) {
                    jobScheduler.cancel(83);
                }
            } else if (!z2 && z) {
                jobScheduler.cancel(83);
                UX.b("Regular seed download job already scheduled. Canceling for Fast Mode job.");
            } else {
                UX.b("Seed download job already scheduled");
                return;
            }
        }
        if (!z) {
            long lastModified = new File(PathUtils.b(0), "variations_stamp").lastModified();
            if (lastModified != 0 && System.currentTimeMillis() < UX.c(b, "finch-seed-min-download-period") + lastModified) {
                UX.b("Throttling seed download job");
                return;
            }
        }
        UX.b("Scheduling seed download job");
        b(jobScheduler, z, false);
    }

    public static void b(JobScheduler jobScheduler, boolean z, boolean z2) {
        JobInfo.Builder requiresCharging;
        Context context = AbstractC0721ah.a;
        ComponentName componentName = new ComponentName(context, (Class<?>) AwVariationsSeedFetcher.class);
        PersistableBundle persistableBundle = new PersistableBundle(2);
        persistableBundle.putInt("RequestCount", 0);
        persistableBundle.putBoolean("RequestFastMode", z);
        persistableBundle.putBoolean("PeriodicFastMode", z2);
        JobInfo.Builder backoffCriteria = new JobInfo.Builder(83, componentName).setRequiredNetworkType(1).setBackoffCriteria(c, 1);
        if (z) {
            JobInfo.Builder persisted = backoffCriteria.setBackoffCriteria(TimeUnit.MINUTES.toMillis(1L), 0).setPersisted(true);
            if (!z2) {
                requiresCharging = persisted.setMinimumLatency(d);
            } else {
                requiresCharging = persisted.setPeriodic(BX.a);
            }
        } else {
            requiresCharging = backoffCriteria.setRequiresCharging(!C0109Ef.d.c("finch-seed-no-charging-requirement"));
        }
        if (jobScheduler.schedule(requiresCharging.setExtras(persistableBundle).build()) == 1) {
            TX a = TX.a(context);
            a.a.putLong("last_enqueue_time", System.currentTimeMillis());
            if (!a.b(context)) {
                Log.e("cr_AwVariationsSeedFet-", "Failed to write variations SharedPreferences to disk");
                return;
            }
            return;
        }
        Log.e("cr_AwVariationsSeedFet-", "Failed to schedule job");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        boolean z;
        this.a = new B9(this, jobParameters);
        if (jobParameters != null) {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null) {
                z = false;
            } else {
                z = extras.getBoolean("RequestFastMode");
            }
            if (z) {
                this.a.c(new Object());
                return true;
            }
        }
        this.a.c(AbstractC1455m4.e);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        B9 b9 = this.a;
        if (b9 != null) {
            b9.a(true);
            this.a = null;
            return false;
        }
        return false;
    }
}
