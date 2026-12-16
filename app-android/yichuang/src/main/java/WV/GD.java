package WV;

import android.app.job.JobParameters;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.chromium.android_webview.services.AwMinidumpUploadJobService;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class GD implements Runnable {
    public final /* synthetic */ int a;
    public final AwMinidumpUploadJobService b;
    public final /* synthetic */ HD c;

    public /* synthetic */ GD(HD hd, AwMinidumpUploadJobService awMinidumpUploadJobService, int i) {
        this.a = i;
        this.b = awMinidumpUploadJobService;
        this.c = hd;
    }

    public void a(boolean z) {
        JobParameters jobParameters;
        boolean z2;
        this.c.getClass();
        AwMinidumpUploadJobService awMinidumpUploadJobService = this.b;
        if (z) {
            Log.i("cr_MinidumpJobService", "Some minidumps remain un-uploaded; rescheduling.");
        }
        synchronized (awMinidumpUploadJobService.a) {
            try {
                jobParameters = awMinidumpUploadJobService.c;
                if (!z && !awMinidumpUploadJobService.d) {
                    z2 = false;
                    awMinidumpUploadJobService.b = null;
                    awMinidumpUploadJobService.c = null;
                }
                z2 = true;
                awMinidumpUploadJobService.b = null;
                awMinidumpUploadJobService.c = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        awMinidumpUploadJobService.jobFinished(jobParameters, z2);
        SystemClock.uptimeMillis();
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [WV.s8, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        String concat;
        switch (this.a) {
            case 0:
                PostTask.c(1, new GD(this.c, this.b, 1));
                return;
            default:
                C1906t8 c1906t8 = this.c.a;
                File b = AbstractC1416lT.b();
                boolean z = false;
                if (!b.isDirectory()) {
                    Log.e("cr_MDUploadJobImpl", "Parent crash directory doesn't exist!");
                    a(false);
                    return;
                }
                this.c.getClass();
                C0267Kh c0267Kh = new C0267Kh(b);
                if (!c0267Kh.c().isDirectory()) {
                    Log.e("cr_MDUploadJobImpl", "Crash directory doesn't exist!");
                    a(false);
                    return;
                }
                File[] e = c0267Kh.e();
                Log.i("cr_MDUploadJobImpl", "Attempting to upload " + e.length + " minidumps.");
                int length = e.length;
                int i = 0;
                while (true) {
                    String str = null;
                    if (i < length) {
                        File file = e[i];
                        Log.i("cr_MDUploadJobImpl", "Attempting to upload " + file.getName());
                        HD hd = this.c;
                        File file2 = new File(c0267Kh.c(), "uploads.log");
                        C1906t8 c1906t82 = hd.a;
                        ?? obj = new Object();
                        obj.a = c1906t82;
                        int intValue = new FD(file, file2, obj).call().intValue();
                        if (intValue == 0) {
                            C1906t8 c1906t83 = this.c.a;
                        } else if (intValue == 1) {
                            int h = C0267Kh.h(file.getName());
                            if (h < 0) {
                                h = 0;
                            }
                            if (h + 1 == 3) {
                                C1906t8 c1906t84 = this.c.a;
                            }
                        }
                        if (this.c.b) {
                            this.c.getClass();
                            return;
                        }
                        if (intValue == 1) {
                            String path = file.getPath();
                            int h2 = C0267Kh.h(path);
                            if (h2 >= 0) {
                                concat = path.replace(AbstractC0657Zi.a(h2, ".try"), ".try" + (h2 + 1));
                            } else {
                                concat = path.concat(".try1");
                            }
                            if (file.renameTo(new File(concat))) {
                                str = concat;
                            }
                            if (str == null) {
                                Log.w("cr_MDUploadJobImpl", "Failed to increment attempt number of ".concat(String.valueOf(file)));
                            }
                        }
                        i++;
                    } else {
                        for (File file3 : c0267Kh.g(C0267Kh.f)) {
                            C0267Kh.b(file3);
                        }
                        for (File file4 : c0267Kh.g(C0267Kh.i)) {
                            C0267Kh.b(file4);
                        }
                        int i2 = 0;
                        for (File file5 : c0267Kh.g(null)) {
                            if (!file5.getName().equals("uploads.log")) {
                                if (TimeUnit.DAYS.convert(new Date().getTime() - file5.lastModified(), TimeUnit.MILLISECONDS) > 30) {
                                    C0267Kh.b(file5);
                                } else if (i2 < 10) {
                                    i2++;
                                } else {
                                    C0267Kh.b(file5);
                                }
                            }
                        }
                        if (c0267Kh.e().length > 0) {
                            z = true;
                        }
                        a(z);
                        return;
                    }
                }
        }
    }
}
