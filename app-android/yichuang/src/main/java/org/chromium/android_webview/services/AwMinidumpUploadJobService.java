package org.chromium.android_webview.services;

import WV.C1469mI;
import WV.C1906t8;
import WV.GD;
import WV.HD;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.SystemClock;
import android.util.Log;
import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class AwMinidumpUploadJobService extends JobService {
    public static final /* synthetic */ int e = 0;
    public final Object a = new Object();
    public HD b;
    public JobParameters c;
    public boolean d;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        boolean z;
        synchronized (this.a) {
            try {
                if (this.b != null) {
                    z = true;
                } else {
                    z = false;
                }
                this.d = z;
                if (z) {
                    return false;
                }
                jobParameters.getExtras();
                this.b = new HD(new C1906t8());
                this.c = jobParameters;
                SystemClock.uptimeMillis();
                HD hd = this.b;
                hd.b = false;
                final C1906t8 c1906t8 = hd.a;
                final GD gd = new GD(hd, this, 0);
                C1469mI.a().b(new Callback() { // from class: WV.r8
                    @Override // org.chromium.base.Callback
                    /* renamed from: onResult */
                    public final void a(Object obj) {
                        C1906t8.this.b = Boolean.TRUE.equals((Boolean) obj);
                        gd.run();
                    }
                });
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean z;
        Log.i("cr_MinidumpJobService", "Canceling pending uploads due to change in networking status.");
        synchronized (this.a) {
            HD hd = this.b;
            z = true;
            if (hd != null) {
                hd.b = true;
            } else if (!this.d) {
                z = false;
            }
        }
        return z;
    }
}
