package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgCjzMainDetailsBean {
    private int auth;
    private String cover;
    private long createDate;
    private String describe;
    private String fileSize;
    private int id;
    private List<ListDTO> list;
    private String name;
    private double price;
    private String reason;
    private int sort;
    private int status;
    private int status1;
    private String topicJson;
    private int userId;
    private String yulanVideo;
    private String zipUrl;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class ListDTO {
        private String bgJson;
        private long createDate;
        private String fileSize;
        private int id;
        private String name;
        private List<PendantListDTO> pendantList;
        private String picUrl;
        private int status;
        private int type;
        private int userId;
        private String videoUrl;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static class PendantListDTO {
            private long createDate;
            private int id;
            private String pendantJson;
            private String pendantName;
            private String url;
        }

        public String getBgJson() {
            return this.bgJson;
        }

        public String getPicUrl() {
            return this.picUrl;
        }
    }

    public String getCover() {
        return this.cover;
    }

    public String getDescribe() {
        return this.describe;
    }

    public int getId() {
        return this.id;
    }

    public List<ListDTO> getList() {
        return this.list;
    }

    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }

    public String getReason() {
        return this.reason;
    }

    public int getStatus1() {
        return this.status1;
    }

    public String getTopicJson() {
        return this.topicJson;
    }

    public String getYulanVideo() {
        return this.yulanVideo;
    }

    public void setTopicJson(String str) {
        this.topicJson = str;
    }
}
