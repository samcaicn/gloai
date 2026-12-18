package com.android.ttcjpaysdk.base.network.ttnet;

import com.android.ttcjpaysdk.base.network.ICJPayRequest;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.e_;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayOKHttpRequest implements ICJPayRequest {
    private e mCall;

    public CJPayOKHttpRequest(e eVar) {
        this.mCall = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.network.ICJPayRequest
    public void cancel() {
        e eVar = this.mCall;
        if (eVar == null || eVar.e() || this.mCall.d()) {
            return;
        }
        this.mCall.c();
    }
}
