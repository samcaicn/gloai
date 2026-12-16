package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveWordsTypeBean {
    private long createDate;
    private int id;
    private int serial;
    private int status;
    private long updateDate;
    private String wordsTypeName;

    public long getCreateDate() {
        return this.createDate;
    }

    public int getId() {
        return this.id;
    }

    public int getSerial() {
        return this.serial;
    }

    public int getStatus() {
        return this.status;
    }

    public long getUpdateDate() {
        return this.updateDate;
    }

    public String getWordsTypeName() {
        return this.wordsTypeName;
    }

    public void setCreateDate(long j2) {
        this.createDate = j2;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setSerial(int i2) {
        this.serial = i2;
    }

    public void setStatus(int i2) {
        this.status = i2;
    }

    public void setUpdateDate(long j2) {
        this.updateDate = j2;
    }

    public void setWordsTypeName(String str) {
        this.wordsTypeName = str;
    }

    public String toString() {
        return "LiveWordsTypeBean{id=" + this.id + ", wordsTypeName='" + this.wordsTypeName + "', status=" + this.status + ", serial=" + this.serial + ", createDate=" + this.createDate + ", updateDate=" + this.updateDate + '}';
    }
}
