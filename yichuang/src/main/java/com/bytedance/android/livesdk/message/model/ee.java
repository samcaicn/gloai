package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: RoomUserSeqMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ee extends i {

    @SerializedName("total")
    public long a;

    @SerializedName("ranks")
    public List<z> b;

    @SerializedName("pop_str")
    public String c;

    @SerializedName("seats")
    public List<z> d;

    @SerializedName("popularity")
    public long e;

    @SerializedName("total_user")
    public long f;

    @SerializedName("total_user_str")
    public String g;

    @SerializedName("total_str")
    public String h;

    @SerializedName("online_user_for_anchor")
    public String i;

    @SerializedName("total_pv_for_anchor")
    public String j;

    public ee() {
        setType(MessageType.USER_SEQ);
    }
}
