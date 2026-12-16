package android.os.vibrator;

import android.os.VibratorInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class VibratorInfoFactory {
    public static VibratorInfo create(int id, VibratorInfo[] vibratorInfos) {
        if (vibratorInfos.length == 0) {
            return new VibratorInfo.Builder(id).build();
        }
        if (vibratorInfos.length == 1) {
            return new VibratorInfo(id, vibratorInfos[0]);
        }
        return new MultiVibratorInfo(id, vibratorInfos);
    }

    private VibratorInfoFactory() {
    }
}
