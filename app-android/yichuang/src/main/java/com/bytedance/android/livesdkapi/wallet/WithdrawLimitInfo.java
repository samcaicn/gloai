package com.bytedance.android.livesdkapi.wallet;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WithdrawLimitInfo {

    @SerializedName(AuthResultEvent.ALIPAY)
    String alipay = "";

    @SerializedName("yunzhanghu")
    String bank = "";

    @SerializedName(AuthResultEvent.WEIXIN)
    String weixin = "";

    public String getAlipay() {
        return this.alipay;
    }

    public void setAlipay(String str) {
        this.alipay = str;
    }

    public String getBank() {
        return this.bank;
    }

    public void setBank(String str) {
        this.bank = str;
    }

    public String getWeixin() {
        return this.weixin;
    }

    public void setWeixin(String str) {
        this.weixin = str;
    }

    public String toString() {
        return toJson().toString();
    }

    private JsonObject toJson() {
        JsonObject jsonObject = new JsonObject();
        try {
            jsonObject.addProperty(AuthResultEvent.ALIPAY, this.alipay);
            jsonObject.addProperty("yunzhanghu", this.bank);
            jsonObject.addProperty(AuthResultEvent.WEIXIN, this.weixin);
            return jsonObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
