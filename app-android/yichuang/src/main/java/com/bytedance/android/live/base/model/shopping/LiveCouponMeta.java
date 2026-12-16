package com.bytedance.android.live.base.model.shopping;

import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LiveCouponMeta {

    @SerializedName(CJOuterPayManager.KEY_AVATAR)
    String avatar;

    @SerializedName("can_continue_apply")
    boolean canContinueApply;

    @SerializedName("channel_id")
    long channelId;

    @SerializedName("coupon_meta_id")
    String couponMetaId;

    @SerializedName("coupon_name")
    String couponName;

    @SerializedName("coupon_reset")
    boolean couponReset;

    @SerializedName("coupon_source")
    int couponSource;

    @SerializedName("coupon_status")
    boolean couponStatus;

    @SerializedName("coupon_string")
    String couponString;

    @SerializedName("credit")
    long credit;

    @SerializedName("discount")
    double discount;

    @SerializedName("end_apply_time")
    String endApplyTime;

    @SerializedName("expire_time")
    String expireTime;

    @SerializedName("expire_time_timestamp")
    long expireTimeStamp;

    @SerializedName("has_applied")
    long hasApplied;

    @SerializedName("has_available_goods")
    boolean hasAvailableGoods;

    @SerializedName("is_show")
    long isShow;

    @SerializedName("kol_uid")
    long kolUid;

    @SerializedName("left_amount")
    long leftAmount;

    @SerializedName("live_coupon_status")
    int liveCouponStatus;

    @SerializedName("max_apply_times")
    long maxApplyTimes;

    @SerializedName("max_discount_limit")
    long maxDiscountLimit;

    @SerializedName("pay_type")
    long payType;

    @SerializedName("period_type")
    long periodType;

    @SerializedName("platform_sub_type")
    long platformSubType;

    @SerializedName("product_ids")
    List<Long> productIds;

    @SerializedName("shop_id")
    String shopId;

    @SerializedName("shop_logo")
    String shopLogo;

    @SerializedName("shop_name")
    String shopName;

    @SerializedName("start_apply_time")
    String startApplyTime;

    @SerializedName("start_time")
    String startTime;

    @SerializedName("start_time_timestamp")
    long startTimeStamp;

    @SerializedName(NotificationCompat.CATEGORY_STATUS)
    long status;

    @SerializedName("threshold")
    long threshold;

    @SerializedName("total_amount")
    long totalAmount;

    @SerializedName("type")
    long type;

    @SerializedName("type_detail")
    String typeDetail;

    @SerializedName("type_string")
    String typeString;

    @SerializedName("type_title")
    String typeTitle;

    @SerializedName("url")
    String url;

    @SerializedName("user_apply_times")
    long userApplyTimes;

    @SerializedName("valid_period")
    long validPeriod;

    @SerializedName("what_coupon")
    String whatCoupon;

    public String getCouponMetaId() {
        return this.couponMetaId;
    }

    public void setCouponMetaId(String str) {
        this.couponMetaId = str;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public String getExpireTime() {
        return this.expireTime;
    }

    public void setExpireTime(String str) {
        this.expireTime = str;
    }

    public long getPeriodType() {
        return this.periodType;
    }

    public void setPeriodType(long j) {
        this.periodType = j;
    }

    public long getValidPeriod() {
        return this.validPeriod;
    }

    public void setValidPeriod(long j) {
        this.validPeriod = j;
    }

    public String getStartApplyTime() {
        return this.startApplyTime;
    }

    public void setStartApplyTime(String str) {
        this.startApplyTime = str;
    }

    public String getEndApplyTime() {
        return this.endApplyTime;
    }

    public void setEndApplyTime(String str) {
        this.endApplyTime = str;
    }

    public String getCouponName() {
        return this.couponName;
    }

    public void setCouponName(String str) {
        this.couponName = str;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public long getThreshold() {
        return this.threshold;
    }

    public void setThreshold(long j) {
        this.threshold = j;
    }

    public long getCredit() {
        return this.credit;
    }

    public void setCredit(long j) {
        this.credit = j;
    }

    public long getMaxApplyTimes() {
        return this.maxApplyTimes;
    }

    public void setMaxApplyTimes(long j) {
        this.maxApplyTimes = j;
    }

    public long getType() {
        return this.type;
    }

    public void setType(long j) {
        this.type = j;
    }

    public String getTypeDetail() {
        return this.typeDetail;
    }

    public void setTypeDetail(String str) {
        this.typeDetail = str;
    }

    public double getDiscount() {
        return this.discount;
    }

    public void setDiscount(double d) {
        this.discount = d;
    }

    public String getShopId() {
        return this.shopId;
    }

    public void setShopId(String str) {
        this.shopId = str;
    }

    public long getPayType() {
        return this.payType;
    }

    public void setPayType(long j) {
        this.payType = j;
    }

    public long getMaxDiscountLimit() {
        return this.maxDiscountLimit;
    }

    public void setMaxDiscountLimit(long j) {
        this.maxDiscountLimit = j;
    }

    public String getShopName() {
        return this.shopName;
    }

    public void setShopName(String str) {
        this.shopName = str;
    }

    public String getTypeString() {
        return this.typeString;
    }

    public void setTypeString(String str) {
        this.typeString = str;
    }

    public String getWhatCoupon() {
        return this.whatCoupon;
    }

    public void setWhatCoupon(String str) {
        this.whatCoupon = str;
    }

    public String getCouponString() {
        return this.couponString;
    }

    public void setCouponString(String str) {
        this.couponString = str;
    }

    public long getChannelId() {
        return this.channelId;
    }

    public void setChannelId(long j) {
        this.channelId = j;
    }

    public long getLeftAmount() {
        return this.leftAmount;
    }

    public void setLeftAmount(long j) {
        this.leftAmount = j;
    }

    public long getHasApplied() {
        return this.hasApplied;
    }

    public void setHasApplied(long j) {
        this.hasApplied = j;
    }

    public long getStatus() {
        return this.status;
    }

    public void setStatus(long j) {
        this.status = j;
    }

    public String getShopLogo() {
        return this.shopLogo;
    }

    public void setShopLogo(String str) {
        this.shopLogo = str;
    }

    public long getIsShow() {
        return this.isShow;
    }

    public void setIsShow(long j) {
        this.isShow = j;
    }

    public long getTotalAmount() {
        return this.totalAmount;
    }

    public void setTotalAmount(long j) {
        this.totalAmount = j;
    }

    public int getLiveCouponStatus() {
        return this.liveCouponStatus;
    }

    public void setLiveCouponStatus(int i) {
        this.liveCouponStatus = i;
    }

    public int getCouponSource() {
        return this.couponSource;
    }

    public void setCouponSource(int i) {
        this.couponSource = i;
    }

    public long getUserApplyTimes() {
        return this.userApplyTimes;
    }

    public void setUserApplyTimes(long j) {
        this.userApplyTimes = j;
    }

    public boolean isCanContinueApply() {
        return this.canContinueApply;
    }

    public void setCanContinueApply(boolean z) {
        this.canContinueApply = z;
    }

    public boolean isCouponStatus() {
        return this.couponStatus;
    }

    public void setCouponStatus(boolean z) {
        this.couponStatus = z;
    }

    public boolean isCouponReset() {
        return this.couponReset;
    }

    public void setCouponReset(boolean z) {
        this.couponReset = z;
    }

    public long getStartTimeStamp() {
        return this.startTimeStamp;
    }

    public void setStartTimeStamp(long j) {
        this.startTimeStamp = j;
    }

    public long getExpireTimeStamp() {
        return this.expireTimeStamp;
    }

    public void setExpireTimeStamp(long j) {
        this.expireTimeStamp = j;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public long getKolUid() {
        return this.kolUid;
    }

    public void setKolUid(long j) {
        this.kolUid = j;
    }

    public List<Long> getProductIds() {
        return this.productIds;
    }

    public void setProductIds(List<Long> list) {
        this.productIds = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public long getPlatformSubType() {
        return this.platformSubType;
    }

    public void setPlatformSubType(long j) {
        this.platformSubType = j;
    }

    public boolean isHasAvailableGoods() {
        return this.hasAvailableGoods;
    }

    public void setHasAvailableGoods(boolean z) {
        this.hasAvailableGoods = z;
    }

    public String getTypeTitle() {
        return this.typeTitle;
    }

    public void setTypeTitle(String str) {
        this.typeTitle = str;
    }
}
