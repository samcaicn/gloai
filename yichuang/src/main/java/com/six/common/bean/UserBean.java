package com.six.common.bean;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UserBean implements Serializable {
    private int audit;
    private Object channel;
    private String createTime;
    private String discountCode;
    private int freeCount;
    private int giveCount;
    private String headImage;
    private String id;
    private String name;
    private String oneLevel;
    private String oneRate;
    private String openid;
    private String phone;
    private int pid;
    private int productId;
    private String pwd;
    private String sex;
    private String sumAmount;
    private String sumPartner;
    private String todayAmount;
    private String todayPartner;
    private int topicPermission;
    private String twoLevel;
    private String twoRate;
    private String unionid;
    private String upUserId;
    private String upUserName;
    private Object version;
    private int vipId;
    private int vipStatus;
    private String vipTimeout;
    private int vipType;
    private int vipType2;
    private String wechatNike;
    private String withdrawalAmount;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UserBean userBean = (UserBean) obj;
        return this.audit == userBean.audit && this.freeCount == userBean.freeCount && this.giveCount == userBean.giveCount && this.id == userBean.id && this.pid == userBean.pid && this.productId == userBean.productId && this.vipId == userBean.vipId && this.vipStatus == userBean.vipStatus && this.vipType == userBean.vipType && this.vipType2 == userBean.vipType2 && Objects.equals(this.channel, userBean.channel) && Objects.equals(this.createTime, userBean.createTime) && Objects.equals(this.headImage, userBean.headImage) && Objects.equals(this.name, userBean.name) && Objects.equals(this.openid, userBean.openid) && Objects.equals(this.phone, userBean.phone) && Objects.equals(this.sex, userBean.sex) && Objects.equals(this.unionid, userBean.unionid) && Objects.equals(this.version, userBean.version) && Objects.equals(this.vipTimeout, userBean.vipTimeout) && Objects.equals(this.discountCode, userBean.discountCode) && Objects.equals(this.withdrawalAmount, userBean.withdrawalAmount) && Objects.equals(this.oneLevel, userBean.oneLevel) && Objects.equals(this.twoLevel, userBean.twoLevel) && Objects.equals(this.sumAmount, userBean.sumAmount) && Objects.equals(this.todayAmount, userBean.todayAmount) && Objects.equals(this.sumPartner, userBean.sumPartner) && Objects.equals(this.todayPartner, userBean.todayPartner) && Objects.equals(this.upUserName, userBean.upUserName) && this.topicPermission == userBean.topicPermission;
    }

    public int getAudit() {
        return this.audit;
    }

    public Object getChannel() {
        return this.channel;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getDiscountCode() {
        if (TextUtils.isEmpty(this.discountCode)) {
            this.discountCode = "";
        }
        return this.discountCode;
    }

    public int getFreeCount() {
        return this.freeCount;
    }

    public int getGiveCount() {
        return this.giveCount;
    }

    public String getHeadImage() {
        return this.headImage;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getOneLevel() {
        return this.oneLevel;
    }

    public String getOneRate() {
        return this.oneRate;
    }

    public String getOpenid() {
        return this.openid;
    }

    public String getPhone() {
        return this.phone;
    }

    public int getPid() {
        return this.pid;
    }

    public int getProductId() {
        return this.productId;
    }

    public String getPwd() {
        return this.pwd;
    }

    public String getSex() {
        return this.sex;
    }

    public String getSumAmount() {
        return this.sumAmount;
    }

    public String getSumPartner() {
        return this.sumPartner;
    }

    public String getTodayAmount() {
        return this.todayAmount;
    }

    public String getTodayPartner() {
        return this.todayPartner;
    }

    public int getTopicPermission() {
        return this.topicPermission;
    }

    public String getTwoLevel() {
        return this.twoLevel;
    }

    public String getTwoRate() {
        return this.twoRate;
    }

    public String getUnionid() {
        return this.unionid;
    }

    public String getUpUserId() {
        return this.upUserId;
    }

    public String getUpUserName() {
        return this.upUserName;
    }

    public Object getVersion() {
        return this.version;
    }

    public int getVipId() {
        return this.vipId;
    }

    public int getVipStatus() {
        return this.vipStatus;
    }

    public String getVipTimeout() {
        return this.vipTimeout;
    }

    public int getVipType() {
        return this.vipType;
    }

    public int getVipType2() {
        return this.vipType2;
    }

    public String getWechatNike() {
        return this.wechatNike;
    }

    public String getWithdrawalAmount() {
        return this.withdrawalAmount;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.audit), this.channel, this.createTime, Integer.valueOf(this.freeCount), Integer.valueOf(this.giveCount), this.headImage, this.id, this.name, this.openid, this.phone, Integer.valueOf(this.pid), Integer.valueOf(this.productId), this.sex, this.unionid, this.version, Integer.valueOf(this.vipId), Integer.valueOf(this.vipStatus), this.vipTimeout, Integer.valueOf(this.vipType), Integer.valueOf(this.vipType2), this.discountCode, this.withdrawalAmount, this.oneLevel, this.twoLevel, this.sumAmount, this.todayAmount, this.sumPartner, this.todayPartner, this.upUserName, Integer.valueOf(this.topicPermission));
    }

    public void setAudit(int i2) {
        this.audit = i2;
    }

    public void setChannel(Object obj) {
        this.channel = obj;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setDiscountCode(String str) {
        this.discountCode = str;
    }

    public void setFreeCount(int i2) {
        this.freeCount = i2;
    }

    public void setGiveCount(int i2) {
        this.giveCount = i2;
    }

    public void setHeadImage(String str) {
        this.headImage = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOneLevel(String str) {
        this.oneLevel = str;
    }

    public void setOneRate(String str) {
        this.oneRate = str;
    }

    public void setOpenid(String str) {
        this.openid = str;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setPid(int i2) {
        this.pid = i2;
    }

    public void setProductId(int i2) {
        this.productId = i2;
    }

    public void setPwd(String str) {
        this.pwd = str;
    }

    public void setSex(String str) {
        this.sex = str;
    }

    public void setSumAmount(String str) {
        this.sumAmount = str;
    }

    public void setSumPartner(String str) {
        this.sumPartner = str;
    }

    public void setTodayAmount(String str) {
        this.todayAmount = str;
    }

    public void setTodayPartner(String str) {
        this.todayPartner = str;
    }

    public void setTopicPermission(int i2) {
        this.topicPermission = i2;
    }

    public void setTwoLevel(String str) {
        this.twoLevel = str;
    }

    public void setTwoRate(String str) {
        this.twoRate = str;
    }

    public void setUnionid(String str) {
        this.unionid = str;
    }

    public void setUpUserId(String str) {
        this.upUserId = str;
    }

    public void setUpUserName(String str) {
        this.upUserName = str;
    }

    public void setVersion(Object obj) {
        this.version = obj;
    }

    public void setVipId(int i2) {
        this.vipId = i2;
    }

    public void setVipStatus(int i2) {
        this.vipStatus = i2;
    }

    public void setVipTimeout(String str) {
        this.vipTimeout = str;
    }

    public void setVipType(int i2) {
        this.vipType = i2;
    }

    public void setVipType2(int i2) {
        this.vipType2 = i2;
    }

    public void setWechatNike(String str) {
        this.wechatNike = str;
    }

    public void setWithdrawalAmount(String str) {
        this.withdrawalAmount = str;
    }

    public String toString() {
        return "UserBean{audit=" + this.audit + ", channel=" + this.channel + ", createTime='" + this.createTime + "', freeCount=" + this.freeCount + ", giveCount=" + this.giveCount + ", headImage='" + this.headImage + "', id=" + this.id + ", name='" + this.name + "', openid='" + this.openid + "', phone=" + this.phone + ", pid=" + this.pid + ", productId=" + this.productId + ", sex='" + this.sex + "', unionid='" + this.unionid + "', version=" + this.version + ", vipId=" + this.vipId + ", vipStatus=" + this.vipStatus + ", vipTimeout='" + this.vipTimeout + "', vipType=" + this.vipType + ", vipType2=" + this.vipType2 + ", discountCode='" + this.discountCode + "', withdrawalAmount='" + this.withdrawalAmount + "', oneLevel='" + this.oneLevel + "', twoLevel='" + this.twoLevel + "', sumAmount='" + this.sumAmount + "', todayAmount='" + this.todayAmount + "', sumPartner='" + this.sumPartner + "', todayPartner='" + this.todayPartner + "', upUserName='" + this.upUserName + "', topicPermission='" + this.topicPermission + "'}";
    }
}
