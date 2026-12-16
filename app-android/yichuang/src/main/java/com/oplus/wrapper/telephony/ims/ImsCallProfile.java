package com.oplus.wrapper.telephony.ims;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ImsCallProfile {
    public static final int CALL_TYPE_VT_RX = 6;

    public static int getCallTypeFromVideoState(int videoState) {
        return android.telephony.ims.ImsCallProfile.getCallTypeFromVideoState(videoState);
    }
}
