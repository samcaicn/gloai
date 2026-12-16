package com.six.common.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VipRetainBean {
    private String button_text;
    private int count_down;
    private String pic_url;
    private int status;

    public String getButton_text() {
        return this.button_text;
    }

    public int getCount_down() {
        return this.count_down;
    }

    public String getPic_url() {
        return this.pic_url;
    }

    public int getStatus() {
        return this.status;
    }

    public void setButton_text(String str) {
        this.button_text = str;
    }

    public void setCount_down(int i2) {
        this.count_down = i2;
    }

    public void setPic_url(String str) {
        this.pic_url = str;
    }

    public void setStatus(int i2) {
        this.status = i2;
    }

    public String toString() {
        return "VipRetainBean{count_down=" + this.count_down + ", button_text='" + this.button_text + "', pic_url='" + this.pic_url + "', status=" + this.status + '}';
    }
}
