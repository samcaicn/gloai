package com.android.internal.telephony.gsm;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IUsimPhoneBookManagerWrapper {
    default boolean isPbrPresent() {
        return false;
    }

    default boolean isUsimPhbEfAndNeedReset(int i) {
        return false;
    }
}
