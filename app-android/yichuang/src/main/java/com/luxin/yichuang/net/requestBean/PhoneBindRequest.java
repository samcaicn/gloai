package com.luxin.yichuang.net.requestBean;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PhoneBindRequest implements Serializable {
    private String code;
    private String discountCode;
    private String phone;

    public String getCode() {
        return this.code;
    }

    public String getDiscountCode() {
        return this.discountCode;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setDiscountCode(String str) {
        this.discountCode = str;
    }

    public void setPhone(String str) {
        this.phone = str;
    }
}
