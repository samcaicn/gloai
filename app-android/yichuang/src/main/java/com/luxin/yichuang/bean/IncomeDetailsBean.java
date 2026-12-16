package com.luxin.yichuang.bean;

import java.io.Serializable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class IncomeDetailsBean implements Serializable {
    private List<DetailsBean> list;
    private double sumAmount;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class DetailsBean {
        private String authorName;
        private String color;
        private long createDate;
        private String createTime;
        private Integer days;
        private String goodsId;
        private String goodsName;
        private int level;
        private Integer mainStatus;
        private String orderId;
        private long orderNo;
        private String payUserId;
        private String payUserName;
        private double rewardAmount;
        private String shouru;
        private int status;
        private String statusDest;

        public String getAuthorName() {
            return this.authorName;
        }

        public String getColor() {
            return this.color;
        }

        public long getCreateDate() {
            return this.createDate;
        }

        public String getCreateTime() {
            return this.createTime;
        }

        public Integer getDays() {
            return this.days;
        }

        public String getGoodsId() {
            return this.goodsId;
        }

        public String getGoodsName() {
            return this.goodsName;
        }

        public int getLevel() {
            return this.level;
        }

        public Integer getMainStatus() {
            return this.mainStatus;
        }

        public String getOrderId() {
            return this.orderId;
        }

        public long getOrderNo() {
            return this.orderNo;
        }

        public String getPayUserId() {
            return this.payUserId;
        }

        public String getPayUserName() {
            return this.payUserName;
        }

        public double getRewardAmount() {
            return this.rewardAmount;
        }

        public String getShouru() {
            return this.shouru;
        }

        public int getStatus() {
            return this.status;
        }

        public String getStatusDest() {
            return this.statusDest;
        }

        public void setAuthorName(String str) {
            this.authorName = str;
        }

        public void setColor(String str) {
            this.color = str;
        }

        public void setCreateDate(long j) {
            this.createDate = j;
        }

        public void setCreateTime(String str) {
            this.createTime = str;
        }

        public void setDays(Integer num) {
            this.days = num;
        }

        public void setGoodsId(String str) {
            this.goodsId = str;
        }

        public void setGoodsName(String str) {
            this.goodsName = str;
        }

        public void setLevel(int i) {
            this.level = i;
        }

        public void setMainStatus(Integer num) {
            this.mainStatus = num;
        }

        public void setOrderId(String str) {
            this.orderId = str;
        }

        public void setOrderNo(long j) {
            this.orderNo = j;
        }

        public void setPayUserId(String str) {
            this.payUserId = str;
        }

        public void setPayUserName(String str) {
            this.payUserName = str;
        }

        public void setRewardAmount(double d) {
            this.rewardAmount = d;
        }

        public void setShouru(String str) {
            this.shouru = str;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setStatusDest(String str) {
            this.statusDest = str;
        }
    }

    public List<DetailsBean> getList() {
        return this.list;
    }

    public double getSumAmount() {
        return this.sumAmount;
    }

    public void setList(List<DetailsBean> list) {
        this.list = list;
    }

    public void setSumAmount(int i) {
        this.sumAmount = i;
    }
}
