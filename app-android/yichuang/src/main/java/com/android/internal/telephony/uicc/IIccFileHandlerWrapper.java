package com.android.internal.telephony.uicc;

import android.os.AsyncResult;
import android.os.Message;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IIccFileHandlerWrapper {
    default String getAid() {
        return null;
    }

    default String getEFPath(int i) {
        return null;
    }

    default int getPhoneId() {
        return -1;
    }

    default boolean processException(Message message, AsyncResult asyncResult) {
        return false;
    }
}
