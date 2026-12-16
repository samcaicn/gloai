package com.luxin.yichuang.bean;

import com.luxin.yichuang.bean.PendantBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddPendantBean {
    private String buyGjJson;
    private String buyGjUrl;
    private PendantBean.ListDTO listDTO;
    private String localPath;
    private String pendantBeanName;
    private PendantCustomEntity pendantCustomEntity;
    private int tgGjDetailsBeanId;

    public String getBuyGjJson() {
        return this.buyGjJson;
    }

    public String getBuyGjUrl() {
        return this.buyGjUrl;
    }

    public PendantBean.ListDTO getListDTO() {
        return this.listDTO;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public String getPendantBeanName() {
        return this.pendantBeanName;
    }

    public PendantCustomEntity getPendantCustomEntity() {
        return this.pendantCustomEntity;
    }

    public int getTgGjDetailsBeanId() {
        return this.tgGjDetailsBeanId;
    }

    public void setBuyGjJson(String str) {
        this.buyGjJson = str;
    }

    public void setBuyGjUrl(String str) {
        this.buyGjUrl = str;
    }

    public void setListDTO(PendantBean.ListDTO listDTO) {
        this.listDTO = listDTO;
    }

    public void setLocalPath(String str) {
        this.localPath = str;
    }

    public void setPendantBeanName(String str) {
        this.pendantBeanName = str;
    }

    public void setPendantCustomEntity(PendantCustomEntity pendantCustomEntity) {
        this.pendantCustomEntity = pendantCustomEntity;
    }

    public void setTgGjDetailsBeanId(int i2) {
        this.tgGjDetailsBeanId = i2;
    }
}
