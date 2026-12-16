package com.bytedance.geckox.statistic.model;

import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class EventMessageModel {

    @SerializedName(Api.KEY_DURATION)
    private long duration;

    @SerializedName("err_msg")
    private String errMsg;

    @SerializedName("event_type")
    private int eventType;

    @SerializedName("extra")
    private String extra;

    @SerializedName("sub_type")
    private int subType;

    public EventMessageModel(int i, int i2) {
        this.eventType = i;
        this.subType = i2;
    }

    public void setEventType(int i) {
        this.eventType = i;
    }

    public void setSubType(int i) {
        this.subType = i;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setDuration(long j) {
        this.duration = j;
    }
}
