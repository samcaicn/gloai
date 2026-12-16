package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: UpdateFanTicketMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class er extends i {

    @SerializedName("room_fan_ticket_count_text")
    public String a;

    @SerializedName("room_fan_ticket_count")
    public Long b;

    @SerializedName("force_update")
    public boolean c;

    public er() {
        this.type = MessageType.UPDATE_FAN_TICKET_MESSAGE;
    }
}
