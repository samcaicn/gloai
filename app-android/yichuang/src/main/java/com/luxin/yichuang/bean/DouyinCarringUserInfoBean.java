package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DouyinCarringUserInfoBean {
    private int level;
    private String sumAmount;
    private String sumStu;
    private String todaySumAmount;
    private String todaySumStu;
    private UserDouyin userDouyin;
    private String withdrawalAmount;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class UserDouyin {
        private String avatar;
        private String nickname;
        private String rewardLevelName;
        private String uid;
        private String uniqueId;

        public String getAvatar() {
            return this.avatar;
        }

        public String getNickname() {
            return this.nickname;
        }

        public String getRewardLevelName() {
            return this.rewardLevelName;
        }

        public String getUid() {
            return this.uid;
        }

        public String getUniqueId() {
            return this.uniqueId;
        }

        public void setAvatar(String str) {
            this.avatar = str;
        }

        public void setNickname(String str) {
            this.nickname = str;
        }

        public void setRewardLevelName(String str) {
            this.rewardLevelName = str;
        }

        public void setUid(String str) {
            this.uid = str;
        }

        public void setUniqueId(String str) {
            this.uniqueId = str;
        }

        public String toString() {
            return "UserDouyin{nickname='" + this.nickname + "', avatar='" + this.avatar + "', uid='" + this.uid + "', uniqueId='" + this.uniqueId + "', rewardLevelName='" + this.rewardLevelName + "'}";
        }
    }

    public int getLevel() {
        return this.level;
    }

    public String getSumAmount() {
        return this.sumAmount;
    }

    public String getSumStu() {
        return this.sumStu;
    }

    public String getTodaySumAmount() {
        return this.todaySumAmount;
    }

    public String getTodaySumStu() {
        return this.todaySumStu;
    }

    public UserDouyin getUserDouyin() {
        return this.userDouyin;
    }

    public String getWithdrawalAmount() {
        return this.withdrawalAmount;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public void setSumAmount(String str) {
        this.sumAmount = str;
    }

    public void setSumStu(String str) {
        this.sumStu = str;
    }

    public void setTodaySumAmount(String str) {
        this.todaySumAmount = str;
    }

    public void setTodaySumStu(String str) {
        this.todaySumStu = str;
    }

    public void setUserDouyin(UserDouyin userDouyin) {
        this.userDouyin = userDouyin;
    }

    public void setWithdrawalAmount(String str) {
        this.withdrawalAmount = str;
    }

    public String toString() {
        return "DouyinCarringUserInfoBean{sumAmount='" + this.sumAmount + "', withdrawalAmount='" + this.withdrawalAmount + "', todaySumAmount='" + this.todaySumAmount + "', sumStu='" + this.sumStu + "', todaySumStu='" + this.todaySumStu + "', userDouyin=" + this.userDouyin + '}';
    }
}
