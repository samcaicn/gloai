package android.net.connectivity.org.chromium.net.telemetry;

import android.net.NetworkAgent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class SizeBuckets {
    public static int calcRequestHeadersSizeBucket(long sizeBytes) {
        checkSizeIsValid(sizeBytes, "Request header size is negative");
        double sizeKB = sizeBytes / 1024.0d;
        if (isInClosedOpenRange(sizeKB, 0, 1)) {
            return 1;
        }
        if (!isInClosedOpenRange(sizeKB, 1, 10)) {
            if (!isInClosedOpenRange(sizeKB, 10, 25)) {
                if (!isInClosedOpenRange(sizeKB, 25, 50)) {
                    if (isInClosedOpenRange(sizeKB, 50, 100)) {
                        return 5;
                    }
                    return 6;
                }
                return 4;
            }
            return 3;
        }
        return 2;
    }

    public static int calcResponseHeadersSizeBucket(long sizeBytes) {
        checkSizeIsValid(sizeBytes, "Response header size is negative");
        double sizeKB = sizeBytes / 1024.0d;
        if (isInClosedOpenRange(sizeKB, 0, 1)) {
            return 1;
        }
        if (!isInClosedOpenRange(sizeKB, 1, 10)) {
            if (!isInClosedOpenRange(sizeKB, 10, 25)) {
                if (!isInClosedOpenRange(sizeKB, 25, 50)) {
                    if (isInClosedOpenRange(sizeKB, 50, 100)) {
                        return 5;
                    }
                    return 6;
                }
                return 4;
            }
            return 3;
        }
        return 2;
    }

    public static int calcRequestBodySizeBucket(long sizeBytes) {
        checkSizeIsValid(sizeBytes, "Request body size is negative");
        double sizeKB = sizeBytes / 1024.0d;
        if (sizeKB == 0.0d) {
            return 1;
        }
        if (sizeKB > 0.0d && sizeKB < 10.0d) {
            return 2;
        }
        if (isInClosedOpenRange(sizeKB, 10, 50)) {
            return 3;
        }
        if (!isInClosedOpenRange(sizeKB, 50, NetworkAgent.CMD_SUSPECT_BAD)) {
            if (!isInClosedOpenRange(sizeKB, NetworkAgent.CMD_SUSPECT_BAD, 500)) {
                if (!isInClosedOpenRange(sizeKB, 500, 1000)) {
                    if (isInClosedOpenRange(sizeKB, 1000, NetworkAgent.MAX_TEARDOWN_DELAY_MS)) {
                        return 7;
                    }
                    return 8;
                }
                return 6;
            }
            return 5;
        }
        return 4;
    }

    public static int calcResponseBodySizeBucket(long sizeBytes) {
        checkSizeIsValid(sizeBytes, "Response body size is negative");
        double sizeKB = sizeBytes / 1024.0d;
        if (sizeKB == 0.0d) {
            return 1;
        }
        if (sizeKB > 0.0d && sizeKB < 10.0d) {
            return 2;
        }
        if (isInClosedOpenRange(sizeKB, 10, 50)) {
            return 3;
        }
        if (!isInClosedOpenRange(sizeKB, 50, NetworkAgent.CMD_SUSPECT_BAD)) {
            if (!isInClosedOpenRange(sizeKB, NetworkAgent.CMD_SUSPECT_BAD, 500)) {
                if (!isInClosedOpenRange(sizeKB, 500, 1000)) {
                    if (isInClosedOpenRange(sizeKB, 1000, NetworkAgent.MAX_TEARDOWN_DELAY_MS)) {
                        return 7;
                    }
                    return 8;
                }
                return 6;
            }
            return 5;
        }
        return 4;
    }

    private static void checkSizeIsValid(long sizeBytes, String errMessage) {
        if (sizeBytes < 0) {
            throw new IllegalArgumentException(errMessage);
        }
    }

    private static boolean isInClosedOpenRange(double value, int lowerBound, int upperBound) {
        return value >= ((double) lowerBound) && value < ((double) upperBound);
    }

    private SizeBuckets() {
    }
}
