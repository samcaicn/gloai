package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdzInfoBean {
    private int count;
    private List<FilesDTO> files;
    private int id;
    private String jianjie;
    private String nickName;
    private int payState;
    private int size;
    private String timeout;
    private int timoOutStatus;
    private String touXiang;
    private int userId;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class FilesDTO {
        private int bianpaiAuthId;
        private Long createDate;
        private int id;
        private String reason;
        private int state;
        private int type;
        private String url;

        public int getBianpaiAuthId() {
            return this.bianpaiAuthId;
        }

        public Long getCreateDate() {
            return this.createDate;
        }

        public int getId() {
            return this.id;
        }

        public String getReason() {
            return this.reason;
        }

        public int getState() {
            return this.state;
        }

        public int getType() {
            return this.type;
        }

        public String getUrl() {
            return this.url;
        }

        public void setBianpaiAuthId(int i2) {
            this.bianpaiAuthId = i2;
        }

        public void setCreateDate(Long l2) {
            this.createDate = l2;
        }

        public void setId(int i2) {
            this.id = i2;
        }

        public void setReason(String str) {
            this.reason = str;
        }

        public void setState(int i2) {
            this.state = i2;
        }

        public void setType(int i2) {
            this.type = i2;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public int getCount() {
        return this.count;
    }

    public List<FilesDTO> getFiles() {
        return this.files;
    }

    public int getId() {
        return this.id;
    }

    public String getJianjie() {
        return this.jianjie;
    }

    public String getNickName() {
        return this.nickName;
    }

    public int getPayState() {
        return this.payState;
    }

    public int getSize() {
        return this.size;
    }

    public String getTimeout() {
        return this.timeout;
    }

    public int getTimoOutStatus() {
        return this.timoOutStatus;
    }

    public String getTouXiang() {
        return this.touXiang;
    }

    public int getUserId() {
        return this.userId;
    }

    public void setCount(int i2) {
        this.count = i2;
    }

    public void setFiles(List<FilesDTO> list) {
        this.files = list;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setJianjie(String str) {
        this.jianjie = str;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setPayState(int i2) {
        this.payState = i2;
    }

    public void setSize(int i2) {
        this.size = i2;
    }

    public void setTimeout(String str) {
        this.timeout = str;
    }

    public void setTimoOutStatus(int i2) {
        this.timoOutStatus = i2;
    }

    public void setTouXiang(String str) {
        this.touXiang = str;
    }

    public void setUserId(int i2) {
        this.userId = i2;
    }
}
