package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: RecommendUserMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dm extends i {

    @SerializedName("list_title")
    public String a;

    @SerializedName("users")
    public List<dl> b;

    @SerializedName("img_vertical")
    public ImageModel c;

    @SerializedName("img_horizontal")
    public ImageModel d;

    @SerializedName("display_time")
    public long e;

    @SerializedName("max_push_delay_time")
    public long f;

    @SerializedName("check_alive")
    public boolean g;

    @SerializedName("alive_scene")
    public String h;

    @SerializedName("alive_ids")
    public String i;

    public dm() {
        this.type = MessageType.RECOMMEND_USER_MESSAGE;
    }

    public String toString() {
        return "RecommendUserMessage{listTitle='" + this.a + "', users=" + this.b + ", imageModel=" + this.c + ", horizontalImage=" + this.d + ", displayTime=" + this.e + ", maxPushDelayTime=" + this.f + ", isCheckAlive=" + this.g + "，aliveScene=" + this.h + ", aliveIds=" + this.i + ", isLocalInsertMsg=" + this.isLocalInsertMsg + ", type=" + this.type + ", timestamp=" + this.timestamp + ", localTimestamp=" + this.localTimestamp + ", baseMessage=" + this.baseMessage + '}';
    }
}
