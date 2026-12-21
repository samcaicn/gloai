package com.android.internal.telephony.imsphone;

import com.android.ims.internal.ImsVideoCallProviderWrapper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IImsPhoneConnectionWrapper {
    default ImsRttTextHandler getImsRttTextHandler() {
        return null;
    }

    default ImsVideoCallProviderWrapper getImsVideoCallProviderWrapper() {
        return null;
    }

    default void releaseWakeLock() {
    }
}
