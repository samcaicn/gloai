package com.android.internal.telephony.cat;

import com.android.internal.telephony.uicc.IccCardStatus;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface ICatServiceWrapper {
    default void clearCurrentCmd() {
    }

    default void handleCommand(CommandParams commandParams, boolean z) {
    }

    default void sendTerminalResponse(CommandDetails commandDetails, ResultCode resultCode, boolean z, int i, ResponseData responseData) {
    }

    default void updateCardState(IccCardStatus.CardState cardState) {
    }
}
