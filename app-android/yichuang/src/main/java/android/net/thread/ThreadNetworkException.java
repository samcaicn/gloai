package android.net.thread;

import android.annotation.SystemApi;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public class ThreadNetworkException extends Exception {
    public static final int ERROR_ABORTED = 2;
    public static final int ERROR_BUSY = 5;
    public static final int ERROR_FAILED_PRECONDITION = 6;
    public static final int ERROR_INTERNAL_ERROR = 1;
    private static final int ERROR_MAX = 13;
    private static final int ERROR_MIN = 1;
    public static final int ERROR_REJECTED_BY_PEER = 8;
    public static final int ERROR_RESOURCE_EXHAUSTED = 10;
    public static final int ERROR_RESPONSE_BAD_FORMAT = 9;
    public static final int ERROR_THREAD_DISABLED = 12;
    public static final int ERROR_TIMEOUT = 3;
    public static final int ERROR_UNAVAILABLE = 4;
    public static final int ERROR_UNKNOWN = 11;
    public static final int ERROR_UNSUPPORTED_CHANNEL = 7;
    public static final int ERROR_UNSUPPORTED_OPERATION = 13;
    private final int mErrorCode;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface ErrorCode {
    }

    public ThreadNetworkException(int errorCode, String message) {
        super((String) Objects.requireNonNull(message, "message cannot be null"));
        if (errorCode < 1 || errorCode > 13) {
            throw new IllegalArgumentException("errorCode cannot be " + errorCode + " (allowedRange = [1, 13])");
        }
        this.mErrorCode = errorCode;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }
}
