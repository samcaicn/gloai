package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DouyinAccountFollowBean {
    private int followNum;
    private List<AccountFollow> list;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class AccountFollow {
        private String avatar;
        private double createDate;
        private int fansCarId;
        private int flagStatus;
        private int followUserId;
        private int id;
        private String nickName;
        private int status;
        private String uid;
        private String uniqueId;
        private double updateDate;
        private int userId;

        public String getAvatar() {
            return this.avatar;
        }

        public double getCreateDate() {
            return this.createDate;
        }

        public int getFansCarId() {
            return this.fansCarId;
        }

        public int getFlagStatus() {
            return this.flagStatus;
        }

        public int getFollowUserId() {
            return this.followUserId;
        }

        public int getId() {
            return this.id;
        }

        public String getNickName() {
            return this.nickName;
        }

        public int getStatus() {
            return this.status;
        }

        public String getUid() {
            return this.uid;
        }

        public String getUniqueId() {
            return this.uniqueId;
        }

        public double getUpdateDate() {
            return this.updateDate;
        }

        public int getUserId() {
            return this.userId;
        }

        public void setAvatar(String str) {
            this.avatar = str;
        }

        public void setCreateDate(double d) {
            this.createDate = d;
        }

        public void setFansCarId(int i) {
            this.fansCarId = i;
        }

        public void setFlagStatus(int i) {
            this.flagStatus = i;
        }

        public void setFollowUserId(int i) {
            this.followUserId = i;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setNickName(String str) {
            this.nickName = str;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setUid(String str) {
            this.uid = str;
        }

        public void setUniqueId(String str) {
            this.uniqueId = str;
        }

        public void setUpdateDate(double d) {
            this.updateDate = d;
        }

        public void setUserId(int i) {
            this.userId = i;
        }

        public String toString() {
            return "AccountFollow{id=" + this.id + ", userId=" + this.userId + ", followUserId=" + this.followUserId + ", fansCarId=" + this.fansCarId + ", createDate=" + this.createDate + ", updateDate=" + this.updateDate + ", status=" + this.status + ", avatar='" + this.avatar + "', nickName='" + this.nickName + "', uid='" + this.uid + "', uniqueId='" + this.uniqueId + "', flagStatus='" + this.flagStatus + "'}";
        }
    }

    public int getFollowNum() {
        return this.followNum;
    }

    public List<AccountFollow> getList() {
        return this.list;
    }

    public void setFollowNum(int i) {
        this.followNum = i;
    }

    public void setList(List<AccountFollow> list) {
        this.list = list;
    }
}
