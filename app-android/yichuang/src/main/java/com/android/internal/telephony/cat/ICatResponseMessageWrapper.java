package com.android.internal.telephony.cat;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface ICatResponseMessageWrapper {
    default CommandDetails getCmdDetails() {
        return null;
    }

    default boolean getConfirmation() {
        return false;
    }

    default ResultCode getResultCode() {
        return null;
    }
}
