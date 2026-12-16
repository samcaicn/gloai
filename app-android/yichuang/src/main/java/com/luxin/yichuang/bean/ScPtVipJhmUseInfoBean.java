package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScPtVipJhmUseInfoBean {
    private List<ListDTO> list;
    private int sevenCount;
    private int toDayCount;
    private int yesDayCount;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class ListDTO {
        private long create_date;
        private String head_image;
        private String name;
        private String phone;
        private int vip_id;

        public long getCreateDate() {
            return this.create_date;
        }

        public String getHeadImage() {
            return this.head_image;
        }

        public String getName() {
            return this.name;
        }

        public String getPhone() {
            return this.phone;
        }

        public int getVipId() {
            return this.vip_id;
        }

        public void setCreateDate(long j) {
            this.create_date = j;
        }

        public void setHeadImage(String str) {
            this.head_image = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setPhone(String str) {
            this.phone = str;
        }

        public void setVipId(int i) {
            this.vip_id = i;
        }
    }

    public List<ListDTO> getList() {
        return this.list;
    }

    public int getSevenCount() {
        return this.sevenCount;
    }

    public int getToDayCount() {
        return this.toDayCount;
    }

    public int getYesDayCount() {
        return this.yesDayCount;
    }

    public void setList(List<ListDTO> list) {
        this.list = list;
    }

    public void setSevenCount(int i) {
        this.sevenCount = i;
    }

    public void setToDayCount(int i) {
        this.toDayCount = i;
    }

    public void setYesDayCount(int i) {
        this.yesDayCount = i;
    }
}
