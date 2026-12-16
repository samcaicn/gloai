package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class StampMessage extends i {

    @SerializedName("stamps")
    public List<StampMessageInfo> stamps;

    public StampMessage() {
        this.type = MessageType.STAMP_MESSAGE;
    }
}
