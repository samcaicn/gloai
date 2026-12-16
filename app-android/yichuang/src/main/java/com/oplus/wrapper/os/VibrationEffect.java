package com.oplus.wrapper.os;

import android.content.Context;
import android.net.Uri;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class VibrationEffect {
    public static final int EFFECT_TEXTURE_TICK = getEffectTextureTick();

    public static android.os.VibrationEffect get(int effectId) {
        return android.os.VibrationEffect.get(effectId);
    }

    public static android.os.VibrationEffect get(int effectId, boolean fallback) {
        return android.os.VibrationEffect.get(effectId, fallback);
    }

    public static android.os.VibrationEffect get(Uri uri, Context context) {
        return android.os.VibrationEffect.get(uri, context);
    }

    private static int getEffectTextureTick() {
        return 21;
    }
}
