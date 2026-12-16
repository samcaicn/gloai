package com.six.common.net.requestBean;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PhoneLoginRequest implements Serializable {
    private String cdk;
    private String code;
    private int fufeiUpdate;
    private int isYongjiu;
    private String phone;
    private String remark;
    private int status;

    public String getCdk() {
        return this.cdk;
    }

    public String getCode() {
        return this.code;
    }

    public int getFufeiUpdate() {
        return this.fufeiUpdate;
    }

    public int getIsYongjiu() {
        return this.isYongjiu;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getRemark() {
        return this.remark;
    }

    public int getStatus() {
        return this.status;
    }

    public void setCdk(String str) {
        this.cdk = str;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setFufeiUpdate(int i2) {
        this.fufeiUpdate = i2;
    }

    public void setIsYongjiu(int i2) {
        this.isYongjiu = i2;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public void setStatus(int i2) {
        this.status = i2;
    }
}
