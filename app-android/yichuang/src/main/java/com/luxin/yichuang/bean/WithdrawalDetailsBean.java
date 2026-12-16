package com.luxin.yichuang.bean;

import java.io.Serializable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class WithdrawalDetailsBean implements Serializable {
    private List<DetailsBean> userWithdrawalList;
    private double withdrawalAmounts;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class DetailsBean {
        private double brokerageAmount;
        private long createDate;
        private String remark;
        private boolean showWrong;
        private int status;
        private double sumAmount;
        private int type;
        private double withdrawalAmount;

        public double getBrokerageAmount() {
            return this.brokerageAmount;
        }

        public long getCreateDate() {
            return this.createDate;
        }

        public String getRemark() {
            return this.remark;
        }

        public int getStatus() {
            return this.status;
        }

        public double getSumAmount() {
            return this.sumAmount;
        }

        public int getType() {
            return this.type;
        }

        public double getWithdrawalAmount() {
            return this.withdrawalAmount;
        }

        public boolean isShowWrong() {
            return this.showWrong;
        }

        public void setBrokerageAmount(double d) {
            this.brokerageAmount = d;
        }

        public void setCreateDate(long j) {
            this.createDate = j;
        }

        public void setRemark(String str) {
            this.remark = str;
        }

        public void setShowWrong(boolean z) {
            this.showWrong = z;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setSumAmount(double d) {
            this.sumAmount = d;
        }

        public void setType(int i) {
            this.type = i;
        }

        public void setWithdrawalAmount(double d) {
            this.withdrawalAmount = d;
        }
    }

    public List<DetailsBean> getUserWithdrawalList() {
        return this.userWithdrawalList;
    }

    public double getWithdrawalAmounts() {
        return this.withdrawalAmounts;
    }

    public void setUserWithdrawalList(List<DetailsBean> list) {
        this.userWithdrawalList = list;
    }

    public void setWithdrawalAmounts(double d) {
        this.withdrawalAmounts = d;
    }
}
