package com.six.common.bean;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UserInfoBean implements Serializable {
    private int useCdk;
    private UserBean user;
    private String user_token;

    public int getUseCdk() {
        return this.useCdk;
    }

    public UserBean getUserInfo() {
        return this.user;
    }

    public String getUser_token() {
        return this.user_token;
    }

    public void setUseCdk(int i2) {
        this.useCdk = i2;
    }

    public void setUser(UserBean userBean) {
        this.user = userBean;
    }

    public void setUser_token(String str) {
        this.user_token = str;
    }
}
