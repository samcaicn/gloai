package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: GiftVoteMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bd extends i {

    @SerializedName("msg_type")
    public long a;

    @SerializedName("vote_id")
    public long b;

    @SerializedName("results")
    public List<be> c;

    @SerializedName("finish_time")
    public long d;

    public bd() {
        this.type = MessageType.GIFT_VOTE_MESSAGE;
    }
}
