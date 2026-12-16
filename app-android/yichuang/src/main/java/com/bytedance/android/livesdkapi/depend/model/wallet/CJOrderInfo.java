package com.bytedance.android.livesdkapi.depend.model.wallet;

import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CJOrderInfo {

    @SerializedName("order_id")
    String orderId;

    @SerializedName(Api.COL_PARAM)
    String params;

    public String getOrderId() {
        return this.orderId;
    }

    public String getParams() {
        return this.params;
    }
}
