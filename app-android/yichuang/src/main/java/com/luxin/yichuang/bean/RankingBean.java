package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RankingBean {
    private String headImg;
    private String name;
    private int number;
    private double rewordAmount;
    private int type;

    public String getHeadImg() {
        return this.headImg;
    }

    public String getName() {
        return this.name;
    }

    public int getNumber() {
        return this.number;
    }

    public double getRewordAmount() {
        return this.rewordAmount;
    }

    public int getType() {
        return this.type;
    }

    public void setHeadImg(String str) {
        this.headImg = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNumber(int i) {
        this.number = i;
    }

    public void setRewordAmount(double d) {
        this.rewordAmount = d;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "RankingBean{name='" + this.name + "', headImg='" + this.headImg + "', number=" + this.number + ", rewordAmount=" + this.rewordAmount + ", type=" + this.type + '}';
    }
}
