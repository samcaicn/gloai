package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FansCarInfoBean {
    private String carNumber;
    private int countDown;
    private long createDate;
    private long departDate;
    private int id;
    private int isCar;
    private long nowDate;
    private int penalties;
    private int status;
    private int sumNumber;
    private String title;
    private long updateDate;
    private List<User> userList;
    private int userNumber;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class User {
        private String avatar;
        private int isUser;
        private String uid;
        private String uniqueId;
        private int userId;

        public String getAvatar() {
            return this.avatar;
        }

        public int getIsUser() {
            return this.isUser;
        }

        public String getUid() {
            return this.uid;
        }

        public String getUniqueId() {
            return this.uniqueId;
        }

        public int getUserId() {
            return this.userId;
        }

        public void setAvatar(String str) {
            this.avatar = str;
        }

        public void setIsUser(int i) {
            this.isUser = i;
        }

        public void setUid(String str) {
            this.uid = str;
        }

        public void setUniqueId(String str) {
            this.uniqueId = str;
        }

        public void setUserId(int i) {
            this.userId = i;
        }

        public String toString() {
            return "User{userId=" + this.userId + ", avatar='" + this.avatar + "', isUser=" + this.isUser + ", uid=" + this.uid + ", uniqueId=" + this.uniqueId + '}';
        }
    }

    public String getCarNumber() {
        return this.carNumber;
    }

    public int getCountDown() {
        return this.countDown;
    }

    public long getCreateDate() {
        return this.createDate;
    }

    public long getDepartDate() {
        return this.departDate;
    }

    public int getId() {
        return this.id;
    }

    public int getIsCar() {
        return this.isCar;
    }

    public long getNowDate() {
        return this.nowDate;
    }

    public int getPenalties() {
        return this.penalties;
    }

    public int getStatus() {
        return this.status;
    }

    public int getSumNumber() {
        return this.sumNumber;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUpdateDate() {
        return this.updateDate;
    }

    public List<User> getUserList() {
        return this.userList;
    }

    public int getUserNumber() {
        return this.userNumber;
    }

    public void setCarNumber(String str) {
        this.carNumber = str;
    }

    public void setCountDown(int i) {
        this.countDown = i;
    }

    public void setCreateDate(long j) {
        this.createDate = j;
    }

    public void setDepartDate(long j) {
        this.departDate = j;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setIsCar(int i) {
        this.isCar = i;
    }

    public void setNowDate(long j) {
        this.nowDate = j;
    }

    public void setPenalties(int i) {
        this.penalties = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setSumNumber(int i) {
        this.sumNumber = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUpdateDate(long j) {
        this.updateDate = j;
    }

    public void setUserList(List<User> list) {
        this.userList = list;
    }

    public void setUserNumber(int i) {
        this.userNumber = i;
    }

    public String toString() {
        return "FansCarInfoBean{id=" + this.id + ", carNumber='" + this.carNumber + "', title='" + this.title + "', status=" + this.status + ", createDate=" + this.createDate + ", updateDate=" + this.updateDate + ", departDate=" + this.departDate + ", penalties=" + this.penalties + ", sumNumber=" + this.sumNumber + ", userNumber=" + this.userNumber + ", countDown=" + this.countDown + ", isCar=" + this.isCar + ", nowDate=" + this.nowDate + ", userList=" + this.userList + '}';
    }
}
