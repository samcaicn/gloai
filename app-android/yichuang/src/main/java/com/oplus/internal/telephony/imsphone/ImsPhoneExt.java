package com.oplus.internal.telephony.imsphone;

import com.android.ims.ImsCall;
import com.android.ims.ImsConnectionStateListener;
import com.android.internal.telephony.CallStateException;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.imsphone.IOplusImsPhone;
import com.android.internal.telephony.imsphone.ImsPhone;
import com.android.internal.telephony.imsphone.ImsPhoneConnection;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ImsPhoneExt {
    public static void holdActiveCallOnly(ImsPhone imsPhone) throws CallStateException {
        imsPhone.holdActiveCallOnly();
    }

    public static void unholdHeldCall(ImsPhone imsPhone, ImsPhoneConnection connection) throws CallStateException {
        imsPhone.unholdHeldCall(connection);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class ImsDialArgsExt {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public enum DeferDial {
            INVALID,
            ENABLE,
            DISABLE
        }

        public static void setDeferDial(ImsPhone.ImsDialArgs.Builder builder, DeferDial deferDialExt) {
            ImsPhone.ImsDialArgs.DeferDial deferDial = ImsPhone.ImsDialArgs.DeferDial.INVALID;
            switch (deferDialExt) {
                case ENABLE:
                    deferDial = ImsPhone.ImsDialArgs.DeferDial.ENABLE;
                    break;
                case DISABLE:
                    deferDial = ImsPhone.ImsDialArgs.DeferDial.DISABLE;
                    break;
            }
            builder.setDeferDial(deferDial);
        }
    }

    public void addImsConnectionStateListener(ImsConnectionStateListener callback, int phoneId) {
        IOplusImsPhone interFcaeImpl = OplusTelephonyFactory.getFeatureFromCache(phoneId, IOplusImsPhone.DEFAULT);
        interFcaeImpl.addImsConnectionStateListener(callback);
    }

    public void removeImsConnectionStateListener(ImsConnectionStateListener callback, int phoneId) {
        IOplusImsPhone interFcaeImpl = OplusTelephonyFactory.getFeatureFromCache(phoneId, IOplusImsPhone.DEFAULT);
        interFcaeImpl.removeImsConnectionStateListener(callback);
    }

    public boolean isSupportMims(int phoneId) {
        IOplusImsPhone interFcaeImpl = OplusTelephonyFactory.getFeatureFromCache(phoneId, IOplusImsPhone.DEFAULT);
        return interFcaeImpl.isSupportMims();
    }

    public int getWfcRegErrorCode(int phoneId) {
        IOplusImsPhone interFcaeImpl = OplusTelephonyFactory.getFeatureFromCache(phoneId, IOplusImsPhone.DEFAULT);
        return interFcaeImpl.getWfcRegErrorCode();
    }

    public void approveEccRedial(boolean isAprroved, ImsCall call, int phoneId) {
        IOplusImsPhone interFcaeImpl = OplusTelephonyFactory.getFeatureFromCache(phoneId, IOplusImsPhone.DEFAULT);
        interFcaeImpl.approveEccRedial(isAprroved, call);
    }
}
