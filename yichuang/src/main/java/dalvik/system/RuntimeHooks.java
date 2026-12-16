package dalvik.system;

import android.annotation.SystemApi;
import java.lang.Thread;
import java.util.Objects;
import java.util.TimeZone;
import java.util.function.Supplier;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class RuntimeHooks {
    private static Supplier<String> zoneIdSupplier;

    private RuntimeHooks() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setTimeZoneIdSupplier(Supplier<String> zoneIdSupplier2) {
        if (zoneIdSupplier != null) {
            throw new UnsupportedOperationException("zoneIdSupplier instance already set");
        }
        zoneIdSupplier = (Supplier) Objects.requireNonNull(zoneIdSupplier2);
        TimeZone.setDefault(null);
    }

    public static void clearTimeZoneIdSupplier() {
        zoneIdSupplier = null;
    }

    public static Supplier<String> getTimeZoneIdSupplier() {
        return zoneIdSupplier;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setUncaughtExceptionPreHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        Thread.setUncaughtExceptionPreHandler(uncaughtExceptionHandler);
    }
}
