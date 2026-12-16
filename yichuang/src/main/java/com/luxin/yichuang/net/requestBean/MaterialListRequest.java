package com.luxin.yichuang.net.requestBean;

import java.io.Serializable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialListRequest implements Serializable {
    private int flot;
    private int id;
    private List<Integer> ids;
    private int liveType;
    private String name;
    private Integer newType;
    private int pageNum;
    private int pageSize;
    private int reourceId;
    private int typeId;

    public int getFlot() {
        return this.flot;
    }

    public int getLiveType() {
        return this.liveType;
    }

    public String getName() {
        return this.name;
    }

    public int getPageNum() {
        return this.pageNum;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public int getReourceId() {
        return this.reourceId;
    }

    public int getTypeId() {
        return this.typeId;
    }

    public void setFlot(int i2) {
        this.flot = i2;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setIds(List<Integer> list) {
        this.ids = list;
    }

    public void setLiveType(int i2) {
        this.liveType = i2;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNewType(int i2) {
        this.newType = Integer.valueOf(i2);
    }

    public void setPageNum(int i2) {
        this.pageNum = i2;
    }

    public void setPageSize(int i2) {
        this.pageSize = i2;
    }

    public void setReourceId(int i2) {
        this.reourceId = i2;
    }

    public void setTypeId(int i2) {
        this.typeId = i2;
    }
}
