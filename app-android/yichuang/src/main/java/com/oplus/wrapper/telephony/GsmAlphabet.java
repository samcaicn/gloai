package com.oplus.wrapper.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class GsmAlphabet {
    private GsmAlphabet() {
    }

    public static int charToGsm(char c) {
        return com.android.internal.telephony.GsmAlphabet.charToGsm(c);
    }

    public static int charToGsmExtended(char c) {
        return com.android.internal.telephony.GsmAlphabet.charToGsmExtended(c);
    }
}
