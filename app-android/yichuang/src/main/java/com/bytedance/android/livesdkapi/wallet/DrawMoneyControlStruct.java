package com.bytedance.android.livesdkapi.wallet;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DrawMoneyControlStruct {

    @SerializedName("allow_alipay")
    private int allowAlipay;

    @SerializedName("allow_bank_card")
    private int allowBankCard;

    @SerializedName("allow_draw_money")
    private int allowDrawMoney;

    @SerializedName("allow_wx_pay")
    private int allowWxPay;

    @SerializedName("is_high_risk_user")
    private int highRiskUser;

    @SerializedName("not_allow_draw_money_context")
    private String notAllowDrawMoneyContext;

    @SerializedName("reach_limit")
    private int reachLimit;

    @SerializedName("reach_limit_context")
    private String reachLimitContext;

    public int getAllowAlipay() {
        return this.allowAlipay;
    }

    public void setAllowAlipay(int i) {
        this.allowAlipay = i;
    }

    public int getAllowWxPay() {
        return this.allowWxPay;
    }

    public void setAllowWxPay(int i) {
        this.allowWxPay = i;
    }

    public int getAllowBankCard() {
        return this.allowBankCard;
    }

    public void setAllowBankCard(int i) {
        this.allowBankCard = i;
    }

    public int getReachLimit() {
        return this.reachLimit;
    }

    public void setReachLimit(int i) {
        this.reachLimit = i;
    }

    public String getReachLimitContext() {
        return this.reachLimitContext;
    }

    public void setReachLimitContext(String str) {
        this.reachLimitContext = str;
    }

    public int getAllowDrawMoney() {
        return this.allowDrawMoney;
    }

    public void setAllowDrawMoney(int i) {
        this.allowDrawMoney = i;
    }

    public String getNotAllowDrawMoneyContext() {
        return this.notAllowDrawMoneyContext;
    }

    public void setNotAllowDrawMoneyContext(String str) {
        this.notAllowDrawMoneyContext = str;
    }

    public boolean isHighRiskUser() {
        return this.highRiskUser != 0;
    }

    public void setHighRiskUser(int i) {
        this.highRiskUser = i;
    }
}
