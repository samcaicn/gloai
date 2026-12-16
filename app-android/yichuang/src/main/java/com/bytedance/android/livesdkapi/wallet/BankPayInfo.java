package com.bytedance.android.livesdkapi.wallet;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BankPayInfo {

    @SerializedName("bank_name")
    private String bankName;

    @SerializedName("yunzhanghu_notice")
    private String bankNotice;

    @SerializedName("card_no")
    private String bankNum;

    public String getBankName() {
        return this.bankName;
    }

    public void setBankName(String str) {
        this.bankName = str;
    }

    public String getBankNum() {
        return this.bankNum;
    }

    public void setBankNum(String str) {
        this.bankNum = str;
    }

    public String getBankNotice() {
        return this.bankNotice;
    }

    public void setBankNotice(String str) {
        this.bankNotice = str;
    }
}
