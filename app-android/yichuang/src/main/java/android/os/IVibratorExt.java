package android.os;

import android.media.AudioAttributes;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IVibratorExt {
    default boolean vibrate(VibrationEffect vibe) {
        return false;
    }

    default boolean vibrate(VibrationEffect vibe, AudioAttributes attributes) {
        return false;
    }
}
