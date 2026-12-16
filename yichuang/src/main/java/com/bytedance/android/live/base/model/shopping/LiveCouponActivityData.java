package com.bytedance.android.live.base.model.shopping;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LiveCouponActivityData {

    @SerializedName("activity_type")
    public long activityType;

    @SerializedName("after_button")
    public String afterButton;

    @SerializedName("after_text")
    public String afterText;

    @SerializedName("before_button")
    public String beforeButton;

    @SerializedName("before_text")
    public String beforeText;

    public long getActivityType() {
        return this.activityType;
    }

    public void setActivityType(long j) {
        this.activityType = j;
    }

    public String getBeforeText() {
        return this.beforeText;
    }

    public void setBeforeText(String str) {
        this.beforeText = str;
    }

    public String getBeforeButton() {
        return this.beforeButton;
    }

    public void setBeforeButton(String str) {
        this.beforeButton = str;
    }

    public String getAfterText() {
        return this.afterText;
    }

    public void setAfterText(String str) {
        this.afterText = str;
    }

    public String getAfterButton() {
        return this.afterButton;
    }

    public void setAfterButton(String str) {
        this.afterButton = str;
    }
}
