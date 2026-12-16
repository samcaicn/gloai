package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomePageHelpBean {
    private String courseUrl;
    private String cover;
    private int id;
    private String remark;
    private String title;

    public String getCourseUrl() {
        return this.courseUrl;
    }

    public String getCover() {
        return this.cover;
    }

    public int getId() {
        return this.id;
    }

    public String getRemark() {
        return this.remark;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCourseUrl(String str) {
        this.courseUrl = str;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "HomePageHelpBean{id=" + this.id + ", cover='" + this.cover + "', title='" + this.title + "', remark='" + this.remark + "', courseUrl='" + this.courseUrl + "'}";
    }
}
