package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveDrainageBean {
    private int vipStatus = 1;
    private int sumNumber = 20;
    private int chargeNumber = 0;
    private double amount = 1000.0d;

    public double getAmount() {
        return this.amount;
    }

    public int getChargeNumber() {
        return this.chargeNumber;
    }

    public int getSumNumber() {
        return this.sumNumber;
    }

    public int getVipStatus() {
        return this.vipStatus;
    }

    public void setAmount(double d2) {
        this.amount = d2;
    }

    public void setChargeNumber(int i2) {
        this.chargeNumber = i2;
    }

    public void setSumNumber(int i2) {
        this.sumNumber = i2;
    }

    public void setVipStatus(int i2) {
        this.vipStatus = i2;
    }

    public String toString() {
        return "LiveDrainageBean{vipStatus=" + this.vipStatus + ", sumNumber=" + this.sumNumber + ", chargeNumber=" + this.chargeNumber + ", amount=" + this.amount + '}';
    }
}
