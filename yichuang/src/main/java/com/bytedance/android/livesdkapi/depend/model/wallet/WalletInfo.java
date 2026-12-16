package com.bytedance.android.livesdkapi.depend.model.wallet;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WalletInfo {

    @SerializedName("diamond")
    private long diamond;

    @SerializedName("money")
    private long money;

    public long getDiamond() {
        return this.diamond;
    }

    public void setDiamond(long j) {
        this.diamond = j;
    }

    public long getMoney() {
        return this.money;
    }

    public void setMoney(long j) {
        this.money = j;
    }
}
