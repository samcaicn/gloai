package com.luxin.yichuang.template.db.entity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GamePhoneEntity {
    private Long id;
    private String phoneLevel;
    private String phoneNum;
    private String phonePrice;
    private String phoneProposal;

    public GamePhoneEntity() {
    }

    public GamePhoneEntity(Long l2, String str, String str2, String str3, String str4) {
        this.id = l2;
        this.phoneNum = str;
        this.phonePrice = str2;
        this.phoneLevel = str3;
        this.phoneProposal = str4;
    }

    public Long getId() {
        return this.id;
    }

    public String getPhoneLevel() {
        return this.phoneLevel;
    }

    public String getPhoneNum() {
        return this.phoneNum;
    }

    public String getPhonePrice() {
        return this.phonePrice;
    }

    public String getPhoneProposal() {
        return this.phoneProposal;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setPhoneLevel(String str) {
        this.phoneLevel = str;
    }

    public void setPhoneNum(String str) {
        this.phoneNum = str;
    }

    public void setPhonePrice(String str) {
        this.phonePrice = str;
    }

    public void setPhoneProposal(String str) {
        this.phoneProposal = str;
    }
}
