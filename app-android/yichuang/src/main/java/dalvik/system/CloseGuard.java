package dalvik.system;

import android.annotation.SystemApi;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class CloseGuard {
    private static final String MESSAGE = "A resource was acquired at attached stack trace but never released. See java.io.Closeable for information on avoiding resource leaks.";
    private Object closerNameOrAllocationInfo;
    private static volatile boolean stackAndTrackingEnabled = true;
    private static volatile Reporter reporter = new DefaultReporter();
    private static volatile Tracker currentTracker = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public interface Tracker {
        void close(Throwable th);

        void open(Throwable th);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static CloseGuard get() {
        return new CloseGuard();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setEnabled(boolean enabled) {
        stackAndTrackingEnabled = enabled;
    }

    public static boolean isEnabled() {
        return stackAndTrackingEnabled;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setReporter(Reporter rep) {
        if (rep == null) {
            throw new NullPointerException("reporter == null");
        }
        reporter = rep;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static Reporter getReporter() {
        return reporter;
    }

    public static void setTracker(Tracker tracker) {
        currentTracker = tracker;
    }

    public static Tracker getTracker() {
        return currentTracker;
    }

    private CloseGuard() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void open(String closer) {
        openWithCallSite(closer, null);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void openWithCallSite(String closer, String callsite) {
        if (closer == null) {
            throw new NullPointerException("closer == null");
        }
        if (!stackAndTrackingEnabled) {
            this.closerNameOrAllocationInfo = closer;
            return;
        }
        Tracker tracker = currentTracker;
        if (callsite == null || tracker != null) {
            String message = "Explicit termination method '" + closer + "' not called";
            Throwable stack = new Throwable(message);
            this.closerNameOrAllocationInfo = stack;
            if (tracker != null) {
                tracker.open(stack);
                return;
            }
            return;
        }
        this.closerNameOrAllocationInfo = callsite;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void close() {
        Tracker tracker = currentTracker;
        if (tracker != null && (this.closerNameOrAllocationInfo instanceof Throwable)) {
            tracker.close((Throwable) this.closerNameOrAllocationInfo);
        }
        this.closerNameOrAllocationInfo = null;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void warnIfOpen() {
        if (this.closerNameOrAllocationInfo != null) {
            if (this.closerNameOrAllocationInfo instanceof Throwable) {
                reporter.report(MESSAGE, (Throwable) this.closerNameOrAllocationInfo);
            } else if (stackAndTrackingEnabled) {
                reporter.report("A resource was acquired at attached stack trace but never released. See java.io.Closeable for information on avoiding resource leaks. Callsite: " + this.closerNameOrAllocationInfo);
            } else {
                System.logW("A resource failed to call " + ((String) this.closerNameOrAllocationInfo) + ". ");
            }
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public interface Reporter {
        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        void report(String str, Throwable th);

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        default void report(String message) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    private static final class DefaultReporter implements Reporter {
        private DefaultReporter() {
        }

        @Override // dalvik.system.CloseGuard.Reporter
        public void report(String message, Throwable allocationSite) {
            System.logW(message, allocationSite);
        }

        @Override // dalvik.system.CloseGuard.Reporter
        public void report(String message) {
            System.logW(message);
        }
    }
}
