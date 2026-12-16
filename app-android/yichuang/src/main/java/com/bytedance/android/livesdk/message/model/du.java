package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.util.TextScrollConfigUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: RoomConfigMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class du extends i {

    @SerializedName("config_type")
    public long a;

    @SerializedName("config_info")
    public String b;

    public du() {
        this.type = MessageType.ROOM_CONFIG_MESSAGE;
    }

    public TextScrollConfigUtils.TextSpeed a() {
        if (this.a != 1) {
            return null;
        }
        return TextScrollConfigUtils.getTextSpeed(this.b);
    }
}
