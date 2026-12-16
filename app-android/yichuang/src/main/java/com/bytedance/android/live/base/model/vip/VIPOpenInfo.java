package com.bytedance.android.live.base.model.vip;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class VIPOpenInfo {

    @SerializedName("open_price")
    long openPrice;

    @SerializedName("renew_price")
    long reNewPrice;

    public long getOpenPrice() {
        return this.openPrice;
    }

    public void setOpenPrice(long j) {
        this.openPrice = j;
    }

    public long getReNewPrice() {
        return this.reNewPrice;
    }

    public void setReNewPrice(long j) {
        this.reNewPrice = j;
    }
}
