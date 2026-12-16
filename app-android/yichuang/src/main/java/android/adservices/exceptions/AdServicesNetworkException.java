package android.adservices.exceptions;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AdServicesNetworkException extends AdServicesException {
    public static final int ERROR_CLIENT = 4;
    public static final int ERROR_OTHER = 999;
    public static final int ERROR_REDIRECTION = 3;
    public static final int ERROR_SERVER = 5;
    public static final int ERROR_TOO_MANY_REQUESTS = 429;
    public static final String INVALID_ERROR_CODE_MESSAGE = "Valid error code must be set.";
    private final int mErrorCode;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface ErrorCode {
    }

    public AdServicesNetworkException(int errorCode) {
        checkErrorCode(errorCode);
        this.mErrorCode = errorCode;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return String.format(Locale.ENGLISH, "%s: {Error code: %s}", getClass().getCanonicalName(), Integer.valueOf(getErrorCode()));
    }

    private void checkErrorCode(int errorCode) {
        switch (errorCode) {
            case 3:
            case 4:
            case 5:
            case ERROR_TOO_MANY_REQUESTS /* 429 */:
            case ERROR_OTHER /* 999 */:
                return;
            default:
                throw new IllegalArgumentException(INVALID_ERROR_CODE_MESSAGE);
        }
    }
}
