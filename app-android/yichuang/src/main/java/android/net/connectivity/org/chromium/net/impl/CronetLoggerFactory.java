package android.net.connectivity.org.chromium.net.impl;

import android.content.Context;
import android.net.connectivity.org.chromium.net.impl.CronetLogger;
import android.net.connectivity.org.chromium.net.telemetry.CronetLoggerImpl;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class CronetLoggerFactory {
    private static final int SAMPLE_RATE_PER_SECOND = 1;
    private static final String TAG = CronetLoggerFactory.class.getSimpleName();
    private static final CronetLogger sDefaultLogger = new NoOpLogger();
    private static CronetLogger sTestingLogger;

    private CronetLoggerFactory() {
    }

    public static CronetLogger createNoOpLogger() {
        return sDefaultLogger;
    }

    public static CronetLogger createLogger(Context ctx, CronetLogger.CronetSource source) {
        if (sTestingLogger != null) {
            return sTestingLogger;
        }
        if (!CronetManifest.isAppOptedInForTelemetry(ctx, source)) {
            return sDefaultLogger;
        }
        try {
            return new CronetLoggerImpl(1);
        } catch (Exception e) {
            Log.e(TAG, "Exception creating an instance of CronetLoggerImpl", e);
            return sDefaultLogger;
        }
    }

    public static void setLoggerForTesting(CronetLogger testingLogger) {
        sTestingLogger = testingLogger;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class SwapLoggerForTesting implements AutoCloseable {
        public SwapLoggerForTesting(CronetLogger testLogger) {
            CronetLoggerFactory.setLoggerForTesting(testLogger);
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            CronetLoggerFactory.setLoggerForTesting(null);
        }
    }
}
