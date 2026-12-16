package com.ttnet.org.chromium.base.metrics;

import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ttnet.org.chromium.base.TimeUtils;
import com.ttnet.org.chromium.base.annotations.JNINamespace;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@JNINamespace("base::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class RecordHistogram {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static Map<String, Long> sCache = Collections.synchronizedMap(new HashMap());
    private static Throwable sDisabledBy;

    private static int clampToInt(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    private static long getCachedHistogramKey(String str) {
        Long l = (Long) ZeusTransformUtils.preCheckCast(sCache.get(str), Long.class, "com.byted.broadcast.lite");
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public static int getHistogramTotalCountForTesting(String str) {
        return nativeGetHistogramTotalCountForTesting(str);
    }

    public static int getHistogramValueCountForTesting(String str, int i) {
        return nativeGetHistogramValueCountForTesting(str, i);
    }

    private static native int nativeGetHistogramTotalCountForTesting(String str);

    private static native int nativeGetHistogramValueCountForTesting(String str, int i);

    private static native long nativeRecordBooleanHistogram(String str, long j, boolean z);

    private static native long nativeRecordCustomCountHistogram(String str, long j, int i, int i2, int i3, int i4);

    private static native long nativeRecordCustomTimesHistogramMilliseconds(String str, long j, int i, int i2, int i3, int i4);

    private static native long nativeRecordEnumeratedHistogram(String str, long j, int i, int i2);

    private static native long nativeRecordLinearCountHistogram(String str, long j, int i, int i2, int i3, int i4);

    private static native long nativeRecordSparseHistogram(String str, long j, int i);

    public static void recordBooleanHistogram(String str, boolean z) {
        if (sDisabledBy != null) {
            return;
        }
        long cachedHistogramKey = getCachedHistogramKey(str);
        long nativeRecordBooleanHistogram = nativeRecordBooleanHistogram(str, cachedHistogramKey, z);
        if (nativeRecordBooleanHistogram != cachedHistogramKey) {
            sCache.put(str, Long.valueOf(nativeRecordBooleanHistogram));
        }
    }

    public static void recordCount1000Histogram(String str, int i) {
        recordCustomCountHistogram(str, i, 1, 1000, 50);
    }

    public static void recordCount100Histogram(String str, int i) {
        recordCustomCountHistogram(str, i, 1, 100, 50);
    }

    public static void recordCountHistogram(String str, int i) {
        recordCustomCountHistogram(str, i, 1, TimeUtils.NANOSECONDS_PER_MILLISECOND, 50);
    }

    public static void recordCustomCountHistogram(String str, int i, int i2, int i3, int i4) {
        if (sDisabledBy != null) {
            return;
        }
        long cachedHistogramKey = getCachedHistogramKey(str);
        long nativeRecordCustomCountHistogram = nativeRecordCustomCountHistogram(str, cachedHistogramKey, i, i2, i3, i4);
        if (nativeRecordCustomCountHistogram != cachedHistogramKey) {
            sCache.put(str, Long.valueOf(nativeRecordCustomCountHistogram));
        }
    }

    public static void recordCustomTimesHistogram(String str, long j, long j2, long j3, int i) {
        recordCustomTimesHistogramMilliseconds(str, j, j2, j3, i);
    }

    private static void recordCustomTimesHistogramMilliseconds(String str, long j, long j2, long j3, int i) {
        if (sDisabledBy != null) {
            return;
        }
        long cachedHistogramKey = getCachedHistogramKey(str);
        long nativeRecordCustomTimesHistogramMilliseconds = nativeRecordCustomTimesHistogramMilliseconds(str, cachedHistogramKey, clampToInt(j), clampToInt(j2), clampToInt(j3), i);
        if (nativeRecordCustomTimesHistogramMilliseconds != cachedHistogramKey) {
            sCache.put(str, Long.valueOf(nativeRecordCustomTimesHistogramMilliseconds));
        }
    }

    public static void recordEnumeratedHistogram(String str, int i, int i2) {
        if (sDisabledBy != null) {
            return;
        }
        long cachedHistogramKey = getCachedHistogramKey(str);
        long nativeRecordEnumeratedHistogram = nativeRecordEnumeratedHistogram(str, cachedHistogramKey, i, i2);
        if (nativeRecordEnumeratedHistogram != cachedHistogramKey) {
            sCache.put(str, Long.valueOf(nativeRecordEnumeratedHistogram));
        }
    }

    public static void recordLinearCountHistogram(String str, int i, int i2, int i3, int i4) {
        if (sDisabledBy != null) {
            return;
        }
        long cachedHistogramKey = getCachedHistogramKey(str);
        long nativeRecordLinearCountHistogram = nativeRecordLinearCountHistogram(str, cachedHistogramKey, i, i2, i3, i4);
        if (nativeRecordLinearCountHistogram != cachedHistogramKey) {
            sCache.put(str, Long.valueOf(nativeRecordLinearCountHistogram));
        }
    }

    public static void recordLongTimesHistogram(String str, long j) {
        recordCustomTimesHistogramMilliseconds(str, j, 1L, DownloadConstants.HOUR, 50);
    }

    public static void recordLongTimesHistogram100(String str, long j) {
        recordCustomTimesHistogramMilliseconds(str, j, 1L, DownloadConstants.HOUR, 100);
    }

    public static void recordMediumTimesHistogram(String str, long j) {
        recordCustomTimesHistogramMilliseconds(str, j, 10L, 180000L, 50);
    }

    public static void recordMemoryKBHistogram(String str, int i) {
        recordCustomCountHistogram(str, i, 1000, 500000, 50);
    }

    public static void recordPercentageHistogram(String str, int i) {
        if (sDisabledBy != null) {
            return;
        }
        long cachedHistogramKey = getCachedHistogramKey(str);
        long nativeRecordEnumeratedHistogram = nativeRecordEnumeratedHistogram(str, cachedHistogramKey, i, 101);
        if (nativeRecordEnumeratedHistogram != cachedHistogramKey) {
            sCache.put(str, Long.valueOf(nativeRecordEnumeratedHistogram));
        }
    }

    public static void recordSparseHistogram(String str, int i) {
        if (sDisabledBy != null) {
            return;
        }
        long cachedHistogramKey = getCachedHistogramKey(str);
        long nativeRecordSparseHistogram = nativeRecordSparseHistogram(str, cachedHistogramKey, i);
        if (nativeRecordSparseHistogram != cachedHistogramKey) {
            sCache.put(str, Long.valueOf(nativeRecordSparseHistogram));
        }
    }

    public static void recordTimesHistogram(String str, long j) {
        recordCustomTimesHistogramMilliseconds(str, j, 1L, 10000L, 50);
    }

    public static void setDisabledForTests(boolean z) {
        Throwable th;
        if (z && (th = sDisabledBy) != null) {
            throw new IllegalStateException("Histograms are already disabled.", th);
        }
        sDisabledBy = z ? new Throwable() : null;
    }
}
