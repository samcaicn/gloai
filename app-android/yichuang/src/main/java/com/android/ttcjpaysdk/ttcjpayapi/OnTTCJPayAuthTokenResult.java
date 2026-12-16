package com.android.ttcjpaysdk.ttcjpayapi;

import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import kotlin.Metadata;

/* compiled from: ITTCJPayPhoneCarrierService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&¨\u0006\t"}, d2 = {"Lcom/android/ttcjpaysdk/ttcjpayapi/OnTTCJPayAuthTokenResult;", "", "onResult", "", CJOuterPayManager.KEY_TOKEN, "", "fromTelecomCarrierType", "errorCode", "errorMsg", "base-context_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface OnTTCJPayAuthTokenResult {
    void onResult(String token, String fromTelecomCarrierType, String errorCode, String errorMsg);
}
