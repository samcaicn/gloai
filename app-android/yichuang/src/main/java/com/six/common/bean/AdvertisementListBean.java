package com.six.common.bean;

import android.text.TextUtils;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AdvertisementListBean implements Serializable {
    private int code;
    private int id;
    private long loopTime;
    private Object materialId;
    private String name;
    private String pictureUrl;
    private String remark;
    private int resourceId;
    private String url;

    public AdvertisementListBean(int i) {
        this.resourceId = i;
    }

    public int getCode() {
        return this.code;
    }

    public int getId() {
        return this.id;
    }

    public long getLoopTime() {
        if (!TextUtils.isEmpty(this.remark)) {
            long parseLong = Long.parseLong(this.remark);
            this.loopTime = parseLong;
            this.loopTime = parseLong * 1000;
        }
        if (this.loopTime == 0) {
            this.loopTime = 3000L;
        }
        return this.loopTime;
    }

    public Object getMaterialId() {
        return this.materialId;
    }

    public String getName() {
        return this.name;
    }

    public String getPictureUrl() {
        return this.pictureUrl;
    }

    public String getRemark() {
        return this.remark;
    }

    public int getResourceId() {
        return this.resourceId;
    }

    public String getUrl() {
        return this.url;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setMaterialId(Object obj) {
        this.materialId = obj;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPictureUrl(String str) {
        this.pictureUrl = str;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public void setResourceId(int i) {
        this.resourceId = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "AdvertisementListBean{id=" + this.id + ", code=" + this.code + ", materialId=" + this.materialId + ", name='" + this.name + "', pictureUrl='" + this.pictureUrl + "', url='" + this.url + "', remark='" + this.remark + "', loopTime=" + this.loopTime + ", resourceId=" + this.resourceId + '}';
    }
}
