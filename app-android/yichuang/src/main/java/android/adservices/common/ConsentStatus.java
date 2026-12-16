package android.adservices.common;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class ConsentStatus {
    public static final int GIVEN = 3;
    public static final int REVOKED = 2;
    public static final int SERVICE_NOT_ENABLED = 4;
    public static final int UNKNOWN = 0;
    public static final int UNSET = 1;
    public static final int WAS_RESET = 5;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface ConsentStatusCode {
    }
}
