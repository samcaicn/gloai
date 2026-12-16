package com.bytedance.android.live.base.model.shopping;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class UpdatedCampaignInfo {

    @SerializedName("campaign_id")
    public String campaignId;

    @SerializedName("time_end_label")
    public String endLabel;

    @SerializedName("end_time")
    public String endTime;

    @SerializedName("is_preheat")
    public String isPreheat;

    @SerializedName("is_valid")
    public boolean isValid;

    @SerializedName("label")
    public String label;

    @SerializedName("pic")
    public String pic;

    @SerializedName("price")
    public String price;

    @SerializedName("time_start_label")
    public String startLabel;

    @SerializedName("start_time")
    public String startTime;

    @SerializedName("user_limit")
    public String userLimit;

    public String getCampaignId() {
        return this.campaignId;
    }

    public void setCampaignId(String str) {
        this.campaignId = str;
    }

    public String getLabel() {
        return this.label;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public String getPrice() {
        return this.price;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public String getPic() {
        return this.pic;
    }

    public void setPic(String str) {
        this.pic = str;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public String getStartLabel() {
        return this.startLabel;
    }

    public void setStartLabel(String str) {
        this.startLabel = str;
    }

    public String getEndLabel() {
        return this.endLabel;
    }

    public void setEndLabel(String str) {
        this.endLabel = str;
    }

    public String getUserLimit() {
        return this.userLimit;
    }

    public void setUserLimit(String str) {
        this.userLimit = str;
    }

    public String getIsPreheat() {
        return this.isPreheat;
    }

    public void setIsPreheat(String str) {
        this.isPreheat = str;
    }

    public boolean getIsValid() {
        return this.isValid;
    }

    public void setIsValid(boolean z) {
        this.isValid = z;
    }
}
