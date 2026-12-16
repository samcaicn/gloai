package com.android.internal.telephony.gsm;

import com.android.internal.telephony.gsm.SmsMessage;
import java.io.ByteArrayOutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IGsmSmsMessageExt {
    default SmsMessage.SubmitPdu oemGetSubmitPdu(ByteArrayOutputStream bo, SmsMessage.SubmitPdu ret, byte[] data) {
        return null;
    }

    default String getUserDataOem8bit(byte[] mUserData, byte[] mPdu, int mCur, int byteCount) {
        return null;
    }

    default boolean isEnable8BitMtSms() {
        return false;
    }

    default Boolean isAmlDataMessage(byte[] data) {
        return false;
    }
}
