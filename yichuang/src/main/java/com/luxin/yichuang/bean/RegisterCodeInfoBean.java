package com.luxin.yichuang.bean;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RegisterCodeInfoBean implements Serializable {
    private int isRegister;
    private String phone;
    private int type;

    public int getIsRegister() {
        return this.isRegister;
    }

    public String getPhone() {
        return this.phone;
    }

    public int getType() {
        return this.type;
    }

    public void setIsRegister(int i2) {
        this.isRegister = i2;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setType(int i2) {
        this.type = i2;
    }
}
