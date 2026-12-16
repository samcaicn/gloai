package android.net.connectivity.org.chromium.base.memory;

import android.net.connectivity.org.chromium.base.Log;
import android.os.Debug;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class JavaHeapDumpGenerator {
    private static final String TAG = "JavaHprofGenerator";

    private JavaHeapDumpGenerator() {
    }

    public static boolean generateHprof(String filePath) {
        try {
            Debug.dumpHprofData(filePath);
            return true;
        } catch (IOException e) {
            Log.i(TAG, "Error writing to file " + filePath + ". Error: " + e.getMessage());
            return false;
        }
    }
}
