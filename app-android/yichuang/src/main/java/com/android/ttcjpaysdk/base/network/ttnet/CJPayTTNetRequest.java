package com.android.ttcjpaysdk.base.network.ttnet;

import com.android.ttcjpaysdk.base.network.ICJPayRequest;
import com.bytedance.retrofit2.Call;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayTTNetRequest implements ICJPayRequest {
    private Call mCall;

    public CJPayTTNetRequest(Call call) {
        this.mCall = (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.network.ICJPayRequest
    public void cancel() {
        Call call = this.mCall;
        if (call == null || call.isCanceled() || this.mCall.isExecuted()) {
            return;
        }
        this.mCall.cancel();
    }
}
