package android.media.internal.guava_common.util.concurrent;

import java.lang.Thread;
import java.util.Locale;
import java.util.logging.Level;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
final class UncaughtExceptionHandlers$Exiter implements Thread.UncaughtExceptionHandler {
    private static final LazyLogger logger = new LazyLogger(UncaughtExceptionHandlers$Exiter.class);
    private final Runtime runtime;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            logger.get().log(Level.SEVERE, String.format(Locale.ROOT, "Caught an exception in %s.  Shutting down.", thread), th);
        } finally {
            try {
            } finally {
            }
        }
    }
}
