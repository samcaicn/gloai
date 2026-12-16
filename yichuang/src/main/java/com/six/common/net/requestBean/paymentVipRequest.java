package com.six.common.net.requestBean;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class paymentVipRequest implements Serializable {
    private double price;
    private int sellerUserId;
    private int sice;
    private int vipId;
    private int vipItemId;

    public double getPrice() {
        return this.price;
    }

    public int getSellerUserId() {
        return this.sellerUserId;
    }

    public int getSice() {
        return this.sice;
    }

    public int getVipId() {
        return this.vipId;
    }

    public int getVipItemId() {
        return this.vipItemId;
    }

    public void setPrice(double d2) {
        this.price = d2;
    }

    public void setSellerUserId(int i2) {
        this.sellerUserId = i2;
    }

    public void setSice(int i2) {
        this.sice = i2;
    }

    public void setVipId(int i2) {
        this.vipId = i2;
    }

    public void setVipItemId(int i2) {
        this.vipItemId = i2;
    }
}
