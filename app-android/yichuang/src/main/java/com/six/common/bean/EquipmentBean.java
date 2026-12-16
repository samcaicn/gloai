package com.six.common.bean;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class EquipmentBean implements Serializable {
    private String equipmentToken;
    private UserBean user;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class UserBean {
        private String channel;
        private String createTime;
        private String freeCount;
        private String headImage;
        private int id;
        private String name;
        private String openid;
        private String phone;
        private String pid;
        private String sex;
        private String unionid;
        private String vipId;
        private String vipTimeout;

        public String getChannel() {
            return this.channel;
        }

        public String getCreateTime() {
            return this.createTime;
        }

        public String getFreeCount() {
            return this.freeCount;
        }

        public String getHeadImage() {
            return this.headImage;
        }

        public int getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public String getOpenid() {
            return this.openid;
        }

        public String getPhone() {
            return this.phone;
        }

        public String getPid() {
            return this.pid;
        }

        public String getSex() {
            return this.sex;
        }

        public String getUnionid() {
            return this.unionid;
        }

        public Object getVipId() {
            return this.vipId;
        }

        public String getVipTimeout() {
            return this.vipTimeout;
        }

        public void setChannel(String str) {
            this.channel = str;
        }

        public void setCreateTime(String str) {
            this.createTime = str;
        }

        public void setFreeCount(String str) {
            this.freeCount = str;
        }

        public void setHeadImage(String str) {
            this.headImage = str;
        }

        public void setId(int i2) {
            this.id = i2;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setOpenid(String str) {
            this.openid = str;
        }

        public void setPhone(String str) {
            this.phone = str;
        }

        public void setPid(String str) {
            this.pid = str;
        }

        public void setSex(String str) {
            this.sex = str;
        }

        public void setUnionid(String str) {
            this.unionid = str;
        }

        public void setVipId(String str) {
            this.vipId = str;
        }

        public void setVipTimeout(String str) {
            this.vipTimeout = str;
        }
    }

    public String getEquipmentToken() {
        return this.equipmentToken;
    }

    public UserBean getUserInfo() {
        return this.user;
    }

    public void setEquipmentToken(String str) {
        this.equipmentToken = str;
    }

    public void setUser(UserBean userBean) {
        this.user = userBean;
    }
}
