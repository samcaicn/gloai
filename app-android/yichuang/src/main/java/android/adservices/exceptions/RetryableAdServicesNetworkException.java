package android.adservices.exceptions;

import com.android.internal.util.Preconditions;
import java.time.Duration;
import java.util.Locale;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class RetryableAdServicesNetworkException extends AdServicesNetworkException {
    public static final String INVALID_RETRY_AFTER_MESSAGE = "Retry-after time duration must be strictly greater than zero.";
    private Duration mRetryAfter;
    public static final Duration UNSET_RETRY_AFTER_VALUE = Duration.ZERO;
    public static final Duration DEFAULT_RETRY_AFTER_VALUE = Duration.ofMillis(30000);

    public RetryableAdServicesNetworkException(int errorCode, Duration retryAfter) {
        super(errorCode);
        Objects.requireNonNull(retryAfter);
        Preconditions.checkArgument(retryAfter.compareTo(UNSET_RETRY_AFTER_VALUE) > 0, INVALID_RETRY_AFTER_MESSAGE);
        this.mRetryAfter = retryAfter;
    }

    public void setRetryAfterToValidDuration(long defaultDuration, long maxDuration) {
        this.mRetryAfter = Duration.ofMillis(Math.min(Math.max(this.mRetryAfter.toMillis(), defaultDuration), maxDuration));
    }

    public Duration getRetryAfter() {
        return this.mRetryAfter;
    }

    @Override // android.adservices.exceptions.AdServicesNetworkException, java.lang.Throwable
    public String toString() {
        return String.format(Locale.ENGLISH, "%s: {Error code: %s, Retry after: %sms}", getClass().getCanonicalName(), Integer.valueOf(getErrorCode()), Long.valueOf(getRetryAfter().toMillis()));
    }
}
