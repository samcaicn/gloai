package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: CeremonyMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class r extends i {

    @SerializedName("items")
    public List<Object> a;

    @SerializedName("max_push_delay_time")
    public long b;

    public r() {
        this.type = MessageType.CEREMONY_MESSAGE;
    }

    public String toString() {
        return "CeremonyMessage{items=" + this.a + ", maxPushDelayTime=" + this.b + ", isLocalInsertMsg=" + this.isLocalInsertMsg + ", type=" + this.type + ", timestamp=" + this.timestamp + ", localTimestamp=" + this.localTimestamp + ", baseMessage=" + this.baseMessage + '}';
    }
}
