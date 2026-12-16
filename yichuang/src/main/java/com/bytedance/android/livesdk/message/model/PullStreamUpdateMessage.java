package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class PullStreamUpdateMessage extends i {

    @SerializedName("push_stream_level")
    public int pushStreamLevel;

    @SerializedName("random_seconds")
    public int recommendSeconds;

    public PullStreamUpdateMessage() {
        this.type = MessageType.PULL_STREAM_UPDATE;
    }
}
