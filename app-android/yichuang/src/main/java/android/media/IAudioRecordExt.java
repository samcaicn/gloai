package android.media;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface IAudioRecordExt {
    default boolean permInterceptInStartRecording() {
        return false;
    }

    default boolean permInterceptInStartRecordingWithEvent() {
        return false;
    }

    default void checkSignatureAllowCapture(Context context) {
    }
}
