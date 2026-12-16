package com.six.common.bean;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VipInfoBean implements Serializable {
    private int audit;
    private int freeCount;
    private int giveCount;
    private int id;
    private String typeName;
    private Object vipId;
    private int vipStatus;
    private String vipTimeout;

    public int getAudit() {
        return this.audit;
    }

    public int getFreeCount() {
        return this.freeCount;
    }

    public int getGiveCount() {
        return this.giveCount;
    }

    public int getId() {
        return this.id;
    }

    public String getTypeName() {
        return this.typeName;
    }

    public Object getVipId() {
        return this.vipId;
    }

    public int getVipStatus() {
        return this.vipStatus;
    }

    public String getVipTimeout() {
        return this.vipTimeout;
    }

    public void setAudit(int i2) {
        this.audit = i2;
    }

    public void setFreeCount(int i2) {
        this.freeCount = i2;
    }

    public void setGiveCount(int i2) {
        this.giveCount = i2;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }

    public void setVipId(Object obj) {
        this.vipId = obj;
    }

    public void setVipStatus(int i2) {
        this.vipStatus = i2;
    }

    public void setVipTimeout(String str) {
        this.vipTimeout = str;
    }
}
