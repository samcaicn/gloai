package com.luxin.yichuang.template.db.entity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameAncientEntity {
    private String ancientFamilyHeirloom;
    private String ancientId;
    private String ancientMethod;
    private String ancientName;
    private String ancientOrigin;
    private String ancientProperty;
    private String ancientSex;
    private int ancientType;
    private String ancientWorkIng;
    private String ancientYears;
    private Long id;

    public GameAncientEntity() {
    }

    public GameAncientEntity(Long l2, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.id = l2;
        this.ancientType = i2;
        this.ancientMethod = str;
        this.ancientYears = str2;
        this.ancientName = str3;
        this.ancientSex = str4;
        this.ancientId = str5;
        this.ancientOrigin = str6;
        this.ancientProperty = str7;
        this.ancientFamilyHeirloom = str8;
        this.ancientWorkIng = str9;
    }

    public String getAncientFamilyHeirloom() {
        return this.ancientFamilyHeirloom;
    }

    public String getAncientId() {
        return this.ancientId;
    }

    public String getAncientMethod() {
        return this.ancientMethod;
    }

    public String getAncientName() {
        return this.ancientName;
    }

    public String getAncientOrigin() {
        return this.ancientOrigin;
    }

    public String getAncientProperty() {
        return this.ancientProperty;
    }

    public String getAncientSex() {
        return this.ancientSex;
    }

    public int getAncientType() {
        return this.ancientType;
    }

    public String getAncientWorkIng() {
        return this.ancientWorkIng;
    }

    public String getAncientYears() {
        return this.ancientYears;
    }

    public Long getId() {
        return this.id;
    }

    public void setAncientFamilyHeirloom(String str) {
        this.ancientFamilyHeirloom = str;
    }

    public void setAncientId(String str) {
        this.ancientId = str;
    }

    public void setAncientMethod(String str) {
        this.ancientMethod = str;
    }

    public void setAncientName(String str) {
        this.ancientName = str;
    }

    public void setAncientOrigin(String str) {
        this.ancientOrigin = str;
    }

    public void setAncientProperty(String str) {
        this.ancientProperty = str;
    }

    public void setAncientSex(String str) {
        this.ancientSex = str;
    }

    public void setAncientType(int i2) {
        this.ancientType = i2;
    }

    public void setAncientWorkIng(String str) {
        this.ancientWorkIng = str;
    }

    public void setAncientYears(String str) {
        this.ancientYears = str;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public String toString() {
        return "GameAncientEntity{id=" + ((Object) this.id) + ", ancientType=" + this.ancientType + ", ancientMethod='" + this.ancientMethod + "', ancientYears='" + this.ancientYears + "', ancientName='" + this.ancientName + "', ancientSex='" + this.ancientSex + "', ancientId='" + this.ancientId + "', ancientOrigin='" + this.ancientOrigin + "', ancientProperty='" + this.ancientProperty + "', ancientFamilyHeirloom='" + this.ancientFamilyHeirloom + "', ancientWorkIng='" + this.ancientWorkIng + "'}";
    }
}
