package android.service.autofill.augmented;

import android.content.ComponentName;
import android.metrics.LogMaker;
import com.android.internal.logging.MetricsLogger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class Helper {
    private static final MetricsLogger sMetricsLogger = new MetricsLogger();

    public static void logResponse(int type, String servicePackageName, ComponentName componentName, int mSessionId, long durationMs) {
        ComponentName sanitizedComponentName = new ComponentName(componentName.getPackageName(), "");
        LogMaker log = new LogMaker(1724).setType(type).setComponentName(sanitizedComponentName).addTaggedData(1456, Integer.valueOf(mSessionId)).addTaggedData(908, servicePackageName).addTaggedData(1145, Long.valueOf(durationMs));
        sMetricsLogger.write(log);
    }

    private Helper() {
        throw new UnsupportedOperationException("contains only static methods");
    }
}
