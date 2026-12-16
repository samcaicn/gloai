package org.chromium.android_webview.variations;

import J.N;
import WV.AbstractC1663pK;
import WV.NX;
import WV.OX;
import WV.UX;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.util.Date;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class VariationsSeedLoader {
    public static final long c;
    public static final long d;
    public static long e;
    public static long f;
    public static final /* synthetic */ int g = 0;
    public FutureTask a;
    public OX b;

    static {
        TimeUnit timeUnit = TimeUnit.HOURS;
        c = timeUnit.toMillis(6L);
        d = timeUnit.toMillis(1L);
    }

    public static void a() {
        long j = e;
        if (j != 0) {
            long j2 = f;
            if (j2 != 0) {
                AbstractC1663pK.f((int) (j - j2), "Variations.SeedFreshnessDiff", (int) TimeUnit.DAYS.toMinutes(30L), 50);
                e = 0L;
                f = 0L;
            }
        }
    }

    public static void c(long j) {
        if (j != 0) {
            long minutes = TimeUnit.MILLISECONDS.toMinutes(new Date().getTime() - j);
            AbstractC1663pK.f((int) minutes, "Variations.AppSeedFreshness", (int) TimeUnit.DAYS.toMinutes(30L), 50);
            if (minutes >= 0) {
                f = minutes;
                a();
            }
        }
    }

    public static void cacheSeedFreshness(long j) {
        if (j < 0) {
            return;
        }
        e = j;
        a();
    }

    public static boolean d(File file) {
        if (!N.ZO(2, file.getPath())) {
            UX.b("Failed reading seed file \"" + String.valueOf(file) + "\"");
            return false;
        }
        return true;
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            try {
                FutureTask futureTask = this.a;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                NX nx = (NX) futureTask.get(20L, timeUnit);
                c(nx.c);
                boolean z = nx.a;
                long j = nx.b;
                if (z && j > 0) {
                    UX.b("Loaded seed with age " + timeUnit.toSeconds(new Date().getTime() - j) + "s");
                }
            } finally {
                AbstractC1663pK.k(SystemClock.elapsedRealtime() - elapsedRealtime, "Variations.SeedLoadBlockingTime");
            }
        } catch (InterruptedException unused) {
            AbstractC1663pK.h(8, 10, "Variations.SeedLoadResult");
            Log.e("cr_VariationsSeedLoader", "Failed loading variations seed. Variations disabled.");
        } catch (ExecutionException unused2) {
            AbstractC1663pK.h(9, 10, "Variations.SeedLoadResult");
            Log.e("cr_VariationsSeedLoader", "Failed loading variations seed. Variations disabled.");
        } catch (TimeoutException unused3) {
            AbstractC1663pK.h(7, 10, "Variations.SeedLoadResult");
            Log.e("cr_VariationsSeedLoader", "Failed loading variations seed. Variations disabled.");
        }
    }
}
