package android.net.connectivity.org.chromium.net;

import android.net.TrafficStats;
import android.net.connectivity.org.jni_zero.JNINamespace;
import android.os.Process;

@JNINamespace("net::android::traffic_stats")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class AndroidTrafficStats {
    private AndroidTrafficStats() {
    }

    private static long getTotalTxBytes() {
        long bytes = TrafficStats.getTotalTxBytes();
        if (bytes != -1) {
            return bytes;
        }
        return 0L;
    }

    private static long getTotalRxBytes() {
        long bytes = TrafficStats.getTotalRxBytes();
        if (bytes != -1) {
            return bytes;
        }
        return 0L;
    }

    private static long getCurrentUidTxBytes() {
        long bytes = TrafficStats.getUidTxBytes(Process.myUid());
        if (bytes != -1) {
            return bytes;
        }
        return 0L;
    }

    private static long getCurrentUidRxBytes() {
        long bytes = TrafficStats.getUidRxBytes(Process.myUid());
        if (bytes != -1) {
            return bytes;
        }
        return 0L;
    }
}
