package com.android.internal.telephony.gsm;

import android.os.AsyncResult;
import com.android.internal.telephony.MmiCode;
import com.android.internal.telephony.uicc.IccRecords;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IGsmMmiCodeWrapper {
    default String formatLtr(String str) {
        return null;
    }

    default CharSequence getErrorMessage(AsyncResult asyncResult) {
        return null;
    }

    default IccRecords getIccRecords() {
        return null;
    }

    default CharSequence getScString() {
        return null;
    }

    default boolean isInterrogate() {
        return false;
    }

    default void setMessage(CharSequence charSequence) {
    }

    default void setState(MmiCode.State state) {
    }
}
