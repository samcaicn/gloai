package com.bytedance.android.livesdk.chatroom.g_.a_;

import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: LinkInviteResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class o {

    @SerializedName("channel_id")
    public long a;

    @SerializedName("vendor")
    public int b;

    @SerializedName("scene")
    public int c;

    @SerializedName("rtc_join_channel")
    public boolean d;

    @SerializedName("rtc_ext_info")
    public String e;

    @SerializedName("room_tags")
    public List<BattleRivalTag> f;

    @SerializedName("user_tags")
    public List<BattleRivalTag> g;

    @SerializedName("recommend_reason")
    public String h;

    @SerializedName("linkmic_id_str")
    public String i;

    @SerializedName("rtc_push_stream")
    public boolean j;
}
