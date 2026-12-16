package com.luxin.yichuang.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ListDTO {
    private List<Byte> content;
    private int endIndex;

    @SerializedName("id")
    private int idX;
    private String materialUrl;
    private int startIndex;

    public List<Byte> getContent() {
        return this.content;
    }

    public int getEndIndex() {
        return this.endIndex;
    }

    public int getIdX() {
        return this.idX;
    }

    public String getMaterialUrl() {
        return this.materialUrl;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public void setContent(List<Byte> list) {
        this.content = list;
    }

    public void setEndIndex(int i) {
        this.endIndex = i;
    }

    public void setIdX(int i) {
        this.idX = i;
    }

    public void setMaterialUrl(String str) {
        this.materialUrl = str;
    }

    public void setStartIndex(int i) {
        this.startIndex = i;
    }
}
