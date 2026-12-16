package android.adservices.common;

import java.lang.Throwable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface AdServicesOutcomeReceiver<R, E extends Throwable> {
    void onResult(R r);

    default void onError(E error) {
    }
}
