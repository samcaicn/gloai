package android.nearby;

import android.annotation.SystemApi;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface ScanCallback {
    public static final int ERROR_INVALID_ARGUMENT = 2;
    public static final int ERROR_PERMISSION_DENIED = 3;
    public static final int ERROR_RESOURCE_EXHAUSTED = 4;
    public static final int ERROR_UNKNOWN = 0;
    public static final int ERROR_UNSUPPORTED = 1;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface ErrorCode {
    }

    void onDiscovered(NearbyDevice nearbyDevice);

    void onLost(NearbyDevice nearbyDevice);

    void onUpdated(NearbyDevice nearbyDevice);

    default void onError(int errorCode) {
    }
}
