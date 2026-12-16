package com.luxin.yichuang.net.requestBean;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SYLoginRequest implements Serializable {
    private String code;
    private String discountCode;
    private String phone;
    private String pwd;
    private String token;
    private int type;

    public String getCode() {
        return this.code;
    }

    public String getDiscountCode() {
        return this.discountCode;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getToken() {
        return this.token;
    }

    public int getType() {
        return this.type;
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

    public void setPwd(String str) {
        this.pwd = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setType(int i2) {
        this.type = i2;
    }

    public String toString() {
        return "SYLoginRequest{phone='" + this.phone + "', code='" + this.code + "', token='" + this.token + "', type=" + this.type + ", discountCode='" + this.discountCode + "'}";
    }
}
