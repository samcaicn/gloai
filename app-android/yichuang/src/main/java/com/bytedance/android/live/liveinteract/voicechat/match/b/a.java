package com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.g.e;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: FastMatchData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {

    @SerializedName("stop_match")
    public boolean a;

    @SerializedName("matched_anchor")
    public User b;

    @SerializedName("matched_room_id")
    public long c;

    @SerializedName("toast")
    public String d;

    @SerializedName("req_id")
    public String e;

    @SerializedName("topic_str")
    public List<String> f;

    @SerializedName("scene")
    public int g;

    @SerializedName("linked_user")
    public List<e> h;

    @SerializedName("count_down_seconds")
    public int i;

    @SerializedName("live_room_mode")
    public int j;
}
