package com.luxin.yichuang.template.db.entity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameEntity {
    private String bankCardBalance;
    private String bbHeight;
    private long createTime;
    private int gameType;
    private Long id;
    private String idCard;
    private String mmHeight;
    private String name;
    private String phoneLevel;
    private String phoneNum;
    private String phonePrice;
    private String phoneProposal;
    private String sex;
    private String testHeight;

    public GameEntity() {
    }

    public GameEntity(Long l2, long j2, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.id = l2;
        this.createTime = j2;
        this.gameType = i2;
        this.name = str;
        this.sex = str2;
        this.bbHeight = str3;
        this.mmHeight = str4;
        this.testHeight = str5;
        this.phoneNum = str6;
        this.phonePrice = str7;
        this.phoneLevel = str8;
        this.phoneProposal = str9;
        this.idCard = str10;
        this.bankCardBalance = str11;
    }

    public String getBankCardBalance() {
        return this.bankCardBalance;
    }

    public String getBbHeight() {
        return this.bbHeight;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public int getGameType() {
        return this.gameType;
    }

    public Long getId() {
        return this.id;
    }

    public String getIdCard() {
        return this.idCard;
    }

    public String getMmHeight() {
        return this.mmHeight;
    }

    public String getName() {
        return this.name;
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

    public String getSex() {
        return this.sex;
    }

    public String getTestHeight() {
        return this.testHeight;
    }

    public void setBankCardBalance(String str) {
        this.bankCardBalance = str;
    }

    public void setBbHeight(String str) {
        this.bbHeight = str;
    }

    public void setCreateTime(long j2) {
        this.createTime = j2;
    }

    public void setGameType(int i2) {
        this.gameType = i2;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setIdCard(String str) {
        this.idCard = str;
    }

    public void setMmHeight(String str) {
        this.mmHeight = str;
    }

    public void setName(String str) {
        this.name = str;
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

    public void setSex(String str) {
        this.sex = str;
    }

    public void setTestHeight(String str) {
        this.testHeight = str;
    }
}
