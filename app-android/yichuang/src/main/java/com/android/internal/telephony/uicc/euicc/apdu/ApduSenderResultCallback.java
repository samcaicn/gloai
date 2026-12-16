package com.android.internal.telephony.uicc.euicc.apdu;

import com.android.internal.telephony.uicc.IccIoResult;
import com.android.internal.telephony.uicc.euicc.async.AsyncResultCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public abstract class ApduSenderResultCallback extends AsyncResultCallback<byte[]> {
    public abstract boolean shouldContinueOnIntermediateResult(IccIoResult iccIoResult);
}
