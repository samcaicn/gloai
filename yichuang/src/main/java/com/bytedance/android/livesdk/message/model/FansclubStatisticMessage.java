package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class FansclubStatisticMessage extends i {

    @SerializedName("fans_count")
    public long fansCount;

    @SerializedName("name")
    public String name;

    public FansclubStatisticMessage() {
        setType(MessageType.FANS_CLUB_STATISTICS);
    }
}
