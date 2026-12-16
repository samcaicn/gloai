package com.luxin.yichuang.bean;

import java.io.Serializable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PartnerBean implements Serializable {
    private List<ItemBean> list;
    private int sumNumber;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class ItemBean {
        private int level;
        private int orderNumber;
        private double sumAmount;
        private String userName;

        public int getLevel() {
            return this.level;
        }

        public int getOrderNumber() {
            return this.orderNumber;
        }

        public double getSumAmount() {
            return this.sumAmount;
        }

        public String getUserName() {
            return this.userName;
        }

        public void setLevel(int i) {
            this.level = i;
        }

        public void setOrderNumber(int i) {
            this.orderNumber = i;
        }

        public void setSumAmount(double d) {
            this.sumAmount = d;
        }

        public void setUserName(String str) {
            this.userName = str;
        }

        public String toString() {
            return "ItemBean{userName='" + this.userName + "', sumAmount=" + this.sumAmount + ", level=" + this.level + ", orderNumber=" + this.orderNumber + '}';
        }
    }

    public List<ItemBean> getList() {
        return this.list;
    }

    public int getSumNumber() {
        return this.sumNumber;
    }

    public void setList(List<ItemBean> list) {
        this.list = list;
    }

    public void setSumNumber(int i) {
        this.sumNumber = i;
    }
}
