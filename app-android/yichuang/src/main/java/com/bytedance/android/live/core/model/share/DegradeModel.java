package com.bytedance.android.live.core.model.share;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class DegradeModel {

    @SerializedName("desc")
    private String desc;

    @SerializedName("weixin")
    private int weiXin;

    @SerializedName("weixin_timeline")
    private int weiXinMoment;

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public int getWeiXin() {
        return this.weiXin;
    }

    public void setWeiXin(int i) {
        this.weiXin = i;
    }

    public int getWeiXinMoment() {
        return this.weiXinMoment;
    }

    public void setWeiXinMoment(int i) {
        this.weiXinMoment = i;
    }

    public boolean isWeixinDegrade() {
        return this.weiXin == 1;
    }

    public boolean isWeixinTimelineDegrade() {
        return this.weiXinMoment == 1;
    }

    public String toJsonString() {
        return "{\"weixin\":" + this.weiXin + ",\"weixin_timeline\":" + this.weiXinMoment + "}";
    }
}
