package com.luxin.yichuang.bean;

import java.io.Serializable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class StudentDetailsBean implements Serializable {
    private List<StudentBean> list;
    private List<StudentBean> list1;
    private List<StudentBean> list2;
    private int sumStudent;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class StudentBean {
        private double amountSum;
        private int level;
        private String name;
        private String orderNo;
        private int orderSum;
        private String upUserName;
        private int userId;

        public double getAmountSum() {
            return this.amountSum;
        }

        public int getLevel() {
            return this.level;
        }

        public String getName() {
            return this.name;
        }

        public String getOrderNo() {
            return this.orderNo;
        }

        public int getOrderSum() {
            return this.orderSum;
        }

        public String getUpUserName() {
            return this.upUserName;
        }

        public int getUserId() {
            return this.userId;
        }

        public void setAmountSum(double d) {
            this.amountSum = d;
        }

        public void setLevel(int i) {
            this.level = i;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setOrderNo(String str) {
            this.orderNo = str;
        }

        public void setOrderSum(int i) {
            this.orderSum = i;
        }

        public void setUpUserName(String str) {
            this.upUserName = str;
        }

        public void setUserId(int i) {
            this.userId = i;
        }
    }

    public List<StudentBean> getList() {
        return this.list;
    }

    public List<StudentBean> getList1() {
        return this.list1;
    }

    public List<StudentBean> getList2() {
        return this.list2;
    }

    public int getSumStudent() {
        return this.sumStudent;
    }

    public void setList(List<StudentBean> list) {
        this.list = list;
    }

    public void setList1(List<StudentBean> list) {
        this.list1 = list;
    }

    public void setList2(List<StudentBean> list) {
        this.list2 = list;
    }

    public void setSumStudent(int i) {
        this.sumStudent = i;
    }
}
