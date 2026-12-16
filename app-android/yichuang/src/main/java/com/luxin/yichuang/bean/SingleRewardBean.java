package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SingleRewardBean {
    public List<ShareAwardDetailBean> list;
    public PlanDetailBean map;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class PlanDetailBean {
        public long create_date;
        public String name;
        public String remark;

        public long getCreate_date() {
            return this.create_date;
        }

        public String getName() {
            return this.name;
        }

        public String getRemark() {
            return this.remark;
        }

        public void setCreate_date(long j) {
            this.create_date = j;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setRemark(String str) {
            this.remark = str;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class ShareAwardDetailBean {
        public double money;
        public String name;

        public ShareAwardDetailBean(double d, String str) {
            this.money = d;
            this.name = str;
        }

        public double getMoney() {
            return this.money;
        }

        public String getName() {
            return this.name;
        }

        public void setMoney(double d) {
            this.money = d;
        }

        public void setName(String str) {
            this.name = str;
        }
    }

    public List<ShareAwardDetailBean> getList() {
        return this.list;
    }

    public PlanDetailBean getMap() {
        return this.map;
    }

    public void setList(List<ShareAwardDetailBean> list) {
        this.list = list;
    }

    public void setMap(PlanDetailBean planDetailBean) {
        this.map = planDetailBean;
    }
}
