package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class WithdrawalInfoBean {
    private double amount;
    private int brokerage;
    private double withdrawalAmount;

    public double getAmount() {
        return this.amount;
    }

    public int getBrokerage() {
        return this.brokerage;
    }

    public double getWithdrawalAmount() {
        return this.withdrawalAmount;
    }

    public void setAmount(double d) {
        this.amount = d;
    }

    public void setBrokerage(int i) {
        this.brokerage = i;
    }

    public void setWithdrawalAmount(double d) {
        this.withdrawalAmount = d;
    }

    public String toString() {
        return "WithdrawalInfoBean{amount=" + this.amount + "withdrawalAmount=" + this.withdrawalAmount + ", brokerage=" + this.brokerage + '}';
    }
}
