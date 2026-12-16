package android.net.connectivity.org.chromium.base.library_loader;

import android.net.connectivity.org.chromium.base.CommandLine;
import android.net.connectivity.org.chromium.base.ContextUtils;
import android.net.connectivity.org.chromium.base.SysUtils;
import android.net.connectivity.org.chromium.base.TraceEvent;
import android.net.connectivity.org.chromium.base.metrics.RecordHistogram;
import android.net.connectivity.org.chromium.base.task.PostTask;
import android.net.connectivity.org.jni_zero.JNINamespace;
import java.util.concurrent.atomic.AtomicBoolean;

@JNINamespace("base::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class LibraryPrefetcher {
    private static final String TAG = "LibraryPrefetcher";
    private static final AtomicBoolean sPrefetchLibraryHasBeenCalled = new AtomicBoolean();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface Natives {
        void forkAndPrefetchNativeLibrary();

        int percentageOfResidentNativeLibraryCode();

        void periodicallyCollectResidency();
    }

    public static void asyncPrefetchLibrariesToMemory() {
        SysUtils.logPageFaultCountToTracing();
        final boolean coldStart = sPrefetchLibraryHasBeenCalled.compareAndSet(false, true);
        if (coldStart && CommandLine.getInstance().hasSwitch("log-native-library-residency")) {
            new Thread(new Runnable() { // from class: android.net.connectivity.org.chromium.base.library_loader.LibraryPrefetcher$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    LibraryPrefetcherJni.get().periodicallyCollectResidency();
                }
            }).start();
        } else {
            PostTask.postTask(4, new Runnable() { // from class: android.net.connectivity.org.chromium.base.library_loader.LibraryPrefetcher$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    LibraryPrefetcher.lambda$asyncPrefetchLibrariesToMemory$1(coldStart);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$asyncPrefetchLibrariesToMemory$1(boolean coldStart) {
        int percentage = LibraryPrefetcherJni.get().percentageOfResidentNativeLibraryCode();
        TraceEvent e = TraceEvent.scoped("LibraryPrefetcher.asyncPrefetchLibrariesToMemory", Integer.toString(percentage));
        boolean prefetch = coldStart && percentage < 90;
        if (prefetch) {
            try {
                LibraryPrefetcherJni.get().forkAndPrefetchNativeLibrary();
            } catch (Throwable th) {
                if (e != null) {
                    try {
                        e.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        if (percentage != -1) {
            String histogram = "LibraryLoader.PercentageOfResidentCodeBeforePrefetch" + (coldStart ? ".ColdStartup" : ".WarmStartup");
            RecordHistogram.recordPercentageHistogram(histogram, percentage);
        }
        if (e != null) {
            e.close();
        }
        ContextUtils.getAppSharedPreferences().edit().remove("dont_prefetch_libraries").apply();
    }
}
