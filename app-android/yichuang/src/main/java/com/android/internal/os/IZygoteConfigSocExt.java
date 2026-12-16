package com.android.internal.os;

import android.content.ContentResolver;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IZygoteConfigSocExt {
    default boolean isApp32BoostEnabled() {
        return false;
    }

    default boolean shouldAttemptApp32Boost(int zygotePolicyFlags, int runtimeFlags) {
        return false;
    }

    default boolean shouldAllowUSAP() {
        return true;
    }

    default int updateZygotePolicyFlags(ContentResolver cr, int zygotePolicyFlags) {
        return zygotePolicyFlags;
    }

    default boolean checkPolicy(String packageName) {
        return false;
    }

    default ZygoteServer createTertiaryZygote(String zygoteSocketName) {
        return null;
    }
}
