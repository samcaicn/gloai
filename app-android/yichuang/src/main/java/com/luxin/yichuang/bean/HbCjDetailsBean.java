package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HbCjDetailsBean {
    private String content;
    private Long createDate;
    private String fengmiantu;
    private int id;
    private int status;
    private List<SucaiListDTO> sucaiList;
    private String title;
    private List<LiveThemeBean> topicList;
    private int vip;
    private String wenzi;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class SucaiListDTO {
        private String fengmiantu;
        private int hotChangjingId;
        private int id;
        private int type;
        private String url;

        public String getFengmiantu() {
            return this.fengmiantu;
        }

        public int getHotChangjingId() {
            return this.hotChangjingId;
        }

        public int getId() {
            return this.id;
        }

        public int getType() {
            return this.type;
        }

        public String getUrl() {
            return this.url;
        }

        public void setFengmiantu(String str) {
            this.fengmiantu = str;
        }

        public void setHotChangjingId(int i2) {
            this.hotChangjingId = i2;
        }

        public void setId(int i2) {
            this.id = i2;
        }

        public void setType(int i2) {
            this.type = i2;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public String getContent() {
        return this.content;
    }

    public Long getCreateDate() {
        return this.createDate;
    }

    public String getFengmiantu() {
        return this.fengmiantu;
    }

    public int getId() {
        return this.id;
    }

    public int getStatus() {
        return this.status;
    }

    public List<SucaiListDTO> getSucaiList() {
        return this.sucaiList;
    }

    public String getTitle() {
        return this.title;
    }

    public List<LiveThemeBean> getTopicList() {
        return this.topicList;
    }

    public int getVip() {
        return this.vip;
    }

    public String getWenzi() {
        return this.wenzi;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreateDate(Long l2) {
        this.createDate = l2;
    }

    public void setFengmiantu(String str) {
        this.fengmiantu = str;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setStatus(int i2) {
        this.status = i2;
    }

    public void setSucaiList(List<SucaiListDTO> list) {
        this.sucaiList = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTopicList(List<LiveThemeBean> list) {
        this.topicList = list;
    }

    public void setVip(int i2) {
        this.vip = i2;
    }

    public void setWenzi(String str) {
        this.wenzi = str;
    }
}
